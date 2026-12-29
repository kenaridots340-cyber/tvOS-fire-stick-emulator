# tvOS 27.2-style Fire TV Experience

An original Android TV / Fire TV launcher-style app inspired by the visual language of tvOS. It is **not Apple's tvOS**, does not contain Apple firmware or proprietary assets, and does not replace Fire OS.

## Target
- Android / Fire OS app, landscape 16:9 layout, optimized for 1920×1080 displays (scales to device output)
- App versionName `27.2`, versionCode `2702`
- No ADB requirement: ordinary Android app installation and normal system permissions only
- Five original vector assets in `app/src/main/assets/art/`

## Remote
D-pad arrows navigate focus; OK/Enter selects; Back/Escape closes overlays; Menu opens quick controls. Hardware power and volume remain functions of the TV/remote and Fire OS. The app cannot turn a standard remote into an Apple Siri Remote or control unavailable hardware.

## Build
GitHub Actions builds universal + ARM64 APKs and attaches them to a GitHub Release. CI builds use debug signing for convenient sideload testing; for public distribution, configure a private release keystore in repository Actions secrets and change release signing accordingly. Never commit signing keys.

## Copyright
Uses original interface artwork and generic labels. Apple, tvOS and third-party service names belong to their respective owners.
