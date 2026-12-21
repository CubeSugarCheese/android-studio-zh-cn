#!/usr/bin/env python3
"""Smoke-test the plugin in a separate Studio profile, never in the user's IDE."""
import argparse
import json
import os
from pathlib import Path
import shutil
import subprocess
from xml.sax.saxutils import quoteattr
from zipfile import ZipFile
from build import OUTPUT, PLUGIN, ROOT, studio_home

os.chdir(ROOT)
studio = studio_home()
profile = (ROOT/'build/ide').resolve()
results = ROOT/'build/results'
options = profile/'config/options'


def prepare(plugin_zip):
    if not plugin_zip.is_file():
        raise SystemExit(f'Missing plugin archive {plugin_zip}. Run python3 build.py or nix build first.')
    for d in (options,results,profile/'home',profile/'system',profile/'log',profile/'plugins'):
        d.mkdir(parents=True,exist_ok=True)
    installed = profile/'plugins'/PLUGIN
    if installed.exists():
        shutil.rmtree(installed)
    with ZipFile(plugin_zip) as archive:
        archive.extractall(profile/'plugins')
    dest = profile/'plugins/probe/lib/probe.jar'
    dest.parent.mkdir(parents=True,exist_ok=True)
    classes = ROOT/'build/test-classes'
    classes.mkdir(exist_ok=True)
    cp = os.pathsep.join(str(studio/p) for p in ['lib/*','plugins/android/lib/*'])
    subprocess.run(['javac','-proc:none','-encoding','UTF-8','-classpath',cp,'-d',classes,
                    *sorted(Path('tests/probe').glob('*.java'))],check=True)
    subprocess.run(['jar','cf',dest,'-C',classes,'.','-C','tests/probe','META-INF'],check=True)


def launch(env,mode,plugin_zip,lang='zh-CN'):
    ui = mode != 'headless'
    (profile/'config/early-access-registry.txt').write_text('i18n.locale\n'+lang+'\n')
    (options/'ide.general.xml').write_text('<application><component name="LocalizationStateService">'
        f'<option name="selectedLocale" value="{lang}"/></component></application>')
    info = json.loads((studio/'product-info.json').read_text())['launch'][0]
    cmd = [studio/'jbr/bin/java','@'+str(studio/'bin/studio64.vmoptions')]
    cmd += [opt.replace('$IDE_HOME',str(studio)) for opt in info['additionalJvmArguments']]
    props = {'idea.home.path':studio,'user.home':profile/'home','java.awt.headless':str(not ui).lower(),
        'idea.auto.reload.plugins':'false','idea.initially.ask.config':'false','splash':'false',
        'idea.trust.all.projects':'false','idea.no.platform.update':'true','idea.is.internal':'false',
        'http.proxyHost':'127.0.0.1','http.proxyPort':1,'https.proxyHost':'127.0.0.1','https.proxyPort':1,
        'probe.zip':plugin_zip.resolve(),'probe.dir':results,'probe.ui':str(ui).lower()}
    if ui:
        props.update({'sun.java2d.uiScale':1 if mode=='templates' else 2,'skiko.renderApi':'SOFTWARE',
                      'probe.templates':str(mode=='templates').lower()})
    for name in ['config','system','log','plugins']:
        props['idea.'+name+'.path'] = profile/name
    cmd += [f'-D{k}={v}' for k,v in props.items()]
    cmd += ['-cp',os.pathsep.join(str(studio/'lib'/j) for j in info['bootClassPathJarNames']),info['mainClass'],'checkZh']
    log = results/f'{mode}-{lang}.log'
    with log.open('w') as out:
        proc = subprocess.run(cmd,cwd=studio/'bin',env=env,timeout=85,stdout=out,stderr=subprocess.STDOUT)
    text = log.read_text()
    required = ['ZIP local.androidstudio.lang.zhCN','PROBE DONE']
    required += ['DEVICE 设备管理器','LOGCAT 清除 Logcat','WHATSNEW 新增功能','SYNCBANNER 正在同步 Gradle 项目…','BACKUPSYNC 备份与同步','AIV2 选择一个智能体以开始使用','STUDIOLABS Studio 实验室'] if lang=='zh-CN' else ['DEVICE Device Manager','LOGCAT Clear Logcat','WHATSNEW What\'s New','SYNCBANNER Gradle project sync in progress...','BACKUPSYNC Backup and Sync','STUDIOLABS Studio Labs']
    if mode=='templates':
        required += ['SDK true','NPW JBLabel 空白界面（Compose）','NPW JLabel 包名',
                     'NPW JTextField My Application','NPW JTextField com.example.myapplication','此应用可在约',
                     'API_DIALOG maxSet=false title=Android 平台 / API 版本分布','最后更新：','SIGNIN_DIALOG shown=true']
        if text.count('DIALOG ') < 8:
            raise RuntimeError(f'Incomplete wizard navigation. See {log}')
        last = (profile/'log/idea.log').read_text().rsplit('Loaded custom plugins:',1)[-1]
        if 'Localized Android project chooser' not in last:
            raise RuntimeError('Compose view not recognized. Check the Studio version.')
        if 'Patched ChooseApiLevelDialog maximum size for Wayland' not in last:
            raise RuntimeError('ChooseApiLevelDialog patch not applied. Check the Studio version.')
        if 'Localized Android API distribution chart' not in last:
            raise RuntimeError('DistributionChartComponent patch not applied. Check the Studio version.')
        if 'Localized startup sign-in dialog' not in last:
            raise RuntimeError('StartupSignInDialog patch not applied. Check the Studio version.')
        if "Localized editor sync banners and What's New tab" not in last:
            raise RuntimeError('EditorUi patch not applied. Check the Studio version.')
        if 'Localized Device Streaming actions' not in last:
            raise RuntimeError('DirectAccess patch not applied. Check the Studio version.')
    if mode=='welcome':
        required += ['HOMETEXT CreateNewProject 新建项目','HOMETEXT OpenProject 打开','SCREEN customize',
                     'SCREEN plugins','SCREEN learn','defaultsUnchanged=true']
        if 'OVERFLOW' in text.partition('SCREEN customize')[2]:
            raise RuntimeError(f'Welcome layout overflow. See {log}')
    missing = [s for s in required if s not in text]
    if proc.returncode or missing:
        raise RuntimeError(f'Failed {mode}/{lang}, missing {missing}. See {log}')
    print('PASS',mode,lang,flush=True)


def gui(env,plugin_zip):
    sdk = Path(os.environ.get("ANDROID_HOME",Path.home()/'Android/Sdk')).expanduser().resolve()
    if not (sdk/'platforms').is_dir():
        raise SystemExit('Set ANDROID_HOME to the SDK directory.')
    (options/'android.sdk.path.xml').write_text('<application><component name="AndroidSdkPathStore">'
        f'<option name="androidSdkAbsolutePath" value={quoteattr(str(sdk))}/></component></application>')
    (options/'other.xml').write_text('<application><component name="NotRoamableUiSettings">'
        '<option name="fontSize" value="14.0"/><option name="overrideLafFonts" value="true"/>'
        '<option name="fontFace" value="Microsoft YaHei UI"/></component></application>')
    binary = shutil.which('Xvfb')
    if not binary:
        raise SystemExit('Install Xvfb (or enter `nix develop`) to run --gui.')
    server = subprocess.Popen([binary,'-displayfd','1','-screen','0','2880x1800x24','-nolisten','tcp','-noreset'],
                              stdout=subprocess.PIPE,stderr=subprocess.DEVNULL)
    try:
        display = server.stdout.readline().decode().strip()
        if not display.isdigit():
            raise RuntimeError('Cannot start Xvfb')
        env['DISPLAY'] = ':'+display
        env.pop('WAYLAND_DISPLAY',None)
        launch(env,'templates',plugin_zip)
        launch(env,'welcome',plugin_zip)
    finally:
        server.terminate()
        server.wait()


if __name__=='__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--gui',action='store_true',help='also exercise the wizards and welcome screen on Xvfb')
    parser.add_argument('--zip',type=Path,default=OUTPUT,help='path to the built plugin zip archive')
    args = parser.parse_args()
    plugin_zip = args.zip.resolve()
    prepare(plugin_zip)
    environment = dict(os.environ)
    if environment.get('STUDIO_LD_LIBRARY_PATH'):
        existing = environment.get('LD_LIBRARY_PATH','')
        environment['LD_LIBRARY_PATH'] = environment['STUDIO_LD_LIBRARY_PATH'] + (os.pathsep + existing if existing else '')
    for locale in ('zh-CN','en'):
        launch(environment,'headless',plugin_zip,locale)
    if args.gui:
        gui(environment,plugin_zip)
