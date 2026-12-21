#!/usr/bin/env python3
"""Build the AI-262 language plugin offline. Only --fetch allows a download."""
from pathlib import Path
from zipfile import ZipFile, ZipInfo, ZIP_DEFLATED
import argparse
import hashlib
import io
import json
import os
import re
import subprocess
import urllib.request

ROOT = Path(__file__).resolve().parent
BASE = Path("dependencies/localization-zh-262.jar")
SHA = "a8246f5b029f80fa0324a467b22a24f4115307f2999cf3ebce2d11dfba2f6ac1"
URL = "https://github.com/buffcow/AndroidStudioChineseLanguagePack/releases/download/zh.262/" + BASE.name
OUTPUT = Path("dist/AndroidStudio-zh-CN-262.zip")
PLUGIN = "studio-zh-cn"


def studio_home():
    if "STUDIO_HOME" in os.environ:
        return Path(os.environ["STUDIO_HOME"]).resolve()
    raise SystemExit("Set STUDIO_HOME to Android Studio 2026.2.2 (AI-262), or enter `nix develop`.")


def base_jar(fetch):
    if "BASE_JAR" in os.environ:
        path = Path(os.environ["BASE_JAR"]).resolve()
        if not path.is_file():
            raise SystemExit(f"BASE_JAR not found: {path}")
        if hashlib.sha256(path.read_bytes()).hexdigest() != SHA:
            raise SystemExit("Base JAR checksum mismatch")
        return path
    if BASE.exists():
        data = BASE.read_bytes()
    elif fetch:
        with urllib.request.urlopen(URL, timeout=90) as response:
            data = response.read()
    else:
        raise SystemExit(f"Missing {BASE}. Enter `nix develop`, set BASE_JAR, or run python3 build.py --fetch.")
    if hashlib.sha256(data).hexdigest() != SHA:
        raise SystemExit("Base JAR checksum mismatch")
    if not BASE.exists():
        BASE.parent.mkdir(exist_ok=True)
        BASE.write_bytes(data)
    return BASE


def signature(text):
    return set(re.findall(r'\{(\d+)\b', text))


def compatible(original, translated):
    return translated and signature(original) == signature(translated) and '\ufffd' not in translated


def escape(value, key=False):
    controls = {'\n':r'\n', '\r':r'\r', '\t':r'\t', '\f':r'\f'}
    return ''.join('\\'+c if c=='\\' or (key and c in ' =:#!') or (i==0 and c==' ')
                   else controls.get(c,c) for i,c in enumerate(value))


def merge():
    en, zh = json.loads(Path('build/source.json').read_text())
    custom = json.loads(Path('translations/overrides.json').read_text())
    if custom.keys() - en.keys():
        raise ValueError('Unknown resource bundle')
    result = {}
    for name, source in en.items():
        if re.search(r'_(?:zh_CN|ja|ko)\.properties$', name):
            continue
        values = {k:v for k,v in zh[name].items()
                  if (k in source and compatible(source[k],v)) or
                  (k not in source and k.startswith(('action.','group.','configurable.','toolwindow.','notification.group.')))}
        for key, val in custom.get(name,{}).items():
            if key in source and not compatible(source[key],val):
                raise ValueError(f"Placeholder mismatch in {name} / {key}")
            values[key] = val
        if 'FeedbackMessagesBundle' in name:
            for key in ('dialog.feedback.consent.withEmail','dialog.feedback.consent.withoutEmail'):
                values.pop(key,None)
        if values:
            result[name] = values
    return result


def archive(entries):
    target = io.BytesIO()
    with ZipFile(target, 'w') as jar:
        for name, data in sorted(entries.items()):
            jar.writestr(ZipInfo(name), data, compress_type=ZIP_DEFLATED, compresslevel=9)
    return target.getvalue()


def build():
    os.chdir(ROOT)
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--fetch',action='store_true',help='download the pinned base JAR if absent')
    args = parser.parse_args()
    studio = studio_home()
    base = base_jar(args.fetch)
    classes = Path("build/classes")
    classes.mkdir(parents=True,exist_ok=True)
    for path in (classes/'local/studio/zh').glob('*.class'):
        path.unlink()
    sources = sorted(Path('src/main/java').rglob('*.java'))
    subprocess.run(['javac','-encoding','UTF-8','-proc:none','-classpath',str(studio/'lib/*'),
                    '-d',classes,*sources,'tools/Resources.java'],check=True)
    java = ['java','-cp',str(classes)+os.pathsep+str(studio/'lib/intellij.libraries.gson.jar'),'Resources']
    subprocess.run([*java,studio,base,'build/source.json'],check=True)
    bundles = merge()
    paths = {name:jar for jar,name in (line.split('\t') for line in Path('translations/bundles.tsv').read_text().splitlines())}
    entries = {p.relative_to(classes).as_posix():p.read_bytes() for p in (classes/'local/studio/zh').glob('*.class')}
    entries.update({'META-INF/'+p.name:p.read_bytes() for p in sources})
    entries['META-INF/plugin.xml'] = Path('src/main/resources/META-INF/plugin.xml').read_bytes()
    entries['META-INF/LICENSE-Apache-2.0.txt'] = Path('LICENSE').read_bytes()
    entries['META-INF/NOTICE.txt'] = Path('NOTICE.txt').read_bytes()
    entries['studio-wizard.tsv'] = Path('translations/wizard.tsv').read_bytes()
    entries['studio-api-distribution.tsv'] = Path('translations/api-distribution.tsv').read_bytes()
    helper = 'local/studio/zh/TemplateText.class'
    side = {helper:entries[helper]}
    for name, values in bundles.items():
        body = '# Adapted for Android Studio AI-262. See META-INF/NOTICE.txt\n'
        body += ''.join(f'{escape(k,True)}={escape(v)}\n' for k,v in sorted(values.items()))
        entries[name] = body.encode()
        if paths[name].startswith(('plugins/android','plugins/design-tools','plugins/gemini')):
            for lang in ('en','zh'):
                side[name.replace('.properties','_'+lang+'.properties')] = entries[name]
    files = {PLUGIN+'/lib/studio-zh-cn.jar':archive(entries), PLUGIN+'/android-ui.jar':archive(side)}
    verify_jar = Path('build/studio-zh-cn.jar')
    verify_jar.write_bytes(files[PLUGIN+'/lib/studio-zh-cn.jar'])
    Path('build/expected.json').write_text(json.dumps(bundles,ensure_ascii=False))
    subprocess.run([*java,'verify','build/expected.json',verify_jar],check=True)
    OUTPUT.parent.mkdir(exist_ok=True)
    OUTPUT.write_bytes(archive(files))
    print(OUTPUT,hashlib.sha256(OUTPUT.read_bytes()).hexdigest())


if __name__ == '__main__':
    build()
