# RYUKO NINJA LAB

A standalone Kotlin companion app for manually tracking progress in Ninja Ryuko.

## Modules
- Player profile: level, health and energy.
- Currency tracker: coins, DC and other currency.
- Upgrade planner: weapon, upgrade, estimated cost and priority.
- Ability notes: skill, elixir and strategy notes.
- Device check: basic Android information.

The app stores only notes entered into this companion app using Android SharedPreferences. It does not access Ryuko's private data, modify game values, inject code, or interact with the game process.

## Build APK with GitHub Actions
1. Create a GitHub repository named `RYUKO-NINJA-LAB`.
2. Upload the contents of this folder to the repository root.
3. Open **Actions**.
4. Select **Build Ryuko Ninja Lab APK** and tap **Run workflow**.
5. When complete, download the `RYUKO-NINJA-LAB-debug-apk` artifact.
6. Extract the artifact ZIP and install `app-debug.apk`.

## Build settings
Android Gradle Plugin 8.7.3; Kotlin 2.0.21; Java 17; compile/target SDK 35; minimum SDK 23.
The workflow creates a debug APK. It must still be tested on the target device.
