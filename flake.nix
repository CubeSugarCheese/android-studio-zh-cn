{
  description = "Android Studio AI-262 Simplified Chinese language pack";

  inputs = {
    nixpkgs.url = "github:NixOS/nixpkgs/nixos-unstable";
  };

  outputs =
    { self, nixpkgs }:
    let
      systems = [
        "x86_64-linux"
        "aarch64-darwin"
      ];
      forAllSystems =
        f:
        nixpkgs.lib.genAttrs systems (
          system:
          let
            pkgs = import nixpkgs {
              inherit system;
              config.allowUnfreePredicate =
                pkg:
                builtins.elem (nixpkgs.lib.getName pkg) [
                  "android-studio"
                  "android-studio-unwrapped"
                ];
            };
            studioHome =
              if pkgs.stdenv.hostPlatform.isDarwin then
                "${pkgs.android-studio.unwrapped}/Applications/Android Studio.app/Contents"
              else
                pkgs.android-studio.unwrapped;
            baseJar = pkgs.fetchurl {
              name = "localization-zh-262.jar";
              url = "https://github.com/buffcow/AndroidStudioChineseLanguagePack/releases/download/zh.262/localization-zh-262.jar";
              hash = "sha256-qCRvWwKfgPoDJKRnsiok9BFTB/KZnPPrzi0R37ovasE=";
            };
          in
          f {
            inherit
              system
              pkgs
              studioHome
              baseJar
              ;
          }
        );
    in
    {
      packages = forAllSystems (
        {
          pkgs,
          studioHome,
          baseJar,
          ...
        }:
        let
          plugin = pkgs.stdenvNoCC.mkDerivation {
            pname = "android-studio-zh-cn";
            version = "262.11.0";

            src = pkgs.lib.fileset.toSource {
              root = ./.;
              fileset = pkgs.lib.fileset.unions [
                ./build.py
                ./LICENSE
                ./NOTICE.txt
                ./src
                ./tools/Resources.java
                ./translations
              ];
            };

            nativeBuildInputs = [
              pkgs.jdk25
              pkgs.python3
            ];

            STUDIO_HOME = studioHome;
            BASE_JAR = baseJar;

            buildPhase = ''
              runHook preBuild
              python3 build.py
              runHook postBuild
            '';

            installPhase = ''
              runHook preInstall
              install -Dm644 dist/AndroidStudio-zh-CN-262.zip "$out/AndroidStudio-zh-CN-262.zip"
              runHook postInstall
            '';

            meta = with pkgs.lib; {
              description = "Unofficial Simplified Chinese language pack for Android Studio AI-262";
              license = licenses.asl20;
              platforms = systems;
            };
          };
        in
        {
          default = plugin;
          android-studio-zh-cn = plugin;
        }
      );

      devShells = forAllSystems (
        {
          pkgs,
          studioHome,
          baseJar,
          ...
        }:
        let
          isLinux = pkgs.stdenv.hostPlatform.isLinux;
          guiLibs = with pkgs; [
            alsa-lib
            fontconfig
            freetype
            libGL
            libx11
            libxcomposite
            libxcursor
            libxext
            libxfixes
            libxi
            libxinerama
            libxkbcommon
            libxrandr
            libxrender
            libxscrnsaver
            libxtst
            stdenv.cc.cc.lib
            zlib
          ];
        in
        {
          default = pkgs.mkShellNoCC {
            packages = [
              pkgs.jdk25
              pkgs.python3
              pkgs.ruff
              pkgs.mypy
              pkgs.basedpyright
            ]
            ++ pkgs.lib.optionals isLinux [
              pkgs.xorg-server
            ];

            STUDIO_HOME = studioHome;
            BASE_JAR = baseJar;
            STUDIO_LD_LIBRARY_PATH = pkgs.lib.optionalString isLinux (pkgs.lib.makeLibraryPath guiLibs);
          };
        }
      );

      checks = forAllSystems (
        { system, ... }:
        {
          build = self.packages.${system}.default;
        }
      );
    };
}
