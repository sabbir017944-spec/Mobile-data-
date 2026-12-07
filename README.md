# Mobile Data Switch

An Android helper app for opening Quick Settings. It does **not** silently or directly change mobile-data state.

## Important Android limitation
Ordinary third-party Android apps cannot directly toggle mobile data on modern Android without privileged/system access. This project deliberately opens Quick Settings and leaves the final Mobile data/Internet tap to the user. Quick Settings layouts vary by phone maker.

## Build APK
Open the **Actions** tab and run **Build Android APK**, or push a change to the main branch. Download the `Mobile-Data-Switch-debug` artifact from the completed workflow run.

## Install
Install the debug APK, open the app, and use the button to open Android Accessibility settings only if needed. Then use the app's Quick Settings button and tap Mobile data/Internet yourself.
