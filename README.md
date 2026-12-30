# FragmentExample

Developed by Dr. Zeeshan Bhatti

## Overview
`FragmentExample` (package: `com.myweb.fragmentexample`) is an Android Studio Java classroom example demonstrating dynamic Fragment switching with `FragmentManager`, plus a secondary `showWebPage` activity configured with a `WebView` loading local `assets/hello.html`.

## Learning Objectives
- Switching between multiple `Fragment` screens (`FeesFragment`, `ProfileFragment`, `ResultFragment`) inside a `FragmentContainerView`.
- Using `FragmentManager` transactions with `replace()`, `setReorderingAllowed(true)`, and `addToBackStack()`.
- Working with `WebView` and `WebSettings` in a dedicated activity (`showWebPage`).

## Technologies Used
- **Language:** Java (Java 11)
- **UI & Layouts:** XML, `ConstraintLayout`, `FragmentContainerView`, `WebView`
- **AndroidX Libraries:** `appcompat`, `activity`, `constraintlayout`, `fragment`
- **Design:** Material Components (`com.google.android.material:material`)
- **Assets:** `app/src/main/assets/hello.html`
- **Build System:** Gradle 8.13 (Kotlin DSL) with Android Gradle Plugin 8.11.2
- **Testing Dependencies:** JUnit 4, AndroidX JUnit, Espresso

## Project Features
- Fragment navigation buttons (`btnProfile`, `btnFees`, `btnResult`) switching `ProfileFragment`, `FeesFragment`, and `ResultFragment`.
- Additional `ProfileFragment2` fragment class and layout included.
- `showWebPage` activity containing `WebView` setup with `WebSettings` (local asset `hello.html` bundled in `assets/`).

## Project Structure
```text
FragmentExample/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── assets/hello.html
│       ├── java/com/myweb/fragmentexample/
│       │   ├── MainActivity.java
│       │   ├── showWebPage.java
│       │   ├── FeesFragment.java
│       │   ├── ProfileFragment.java
│       │   ├── ProfileFragment2.java
│       │   └── ResultFragment.java
│       └── res/layout/
│           ├── activity_main.xml
│           ├── activity_show_web_page.xml
│           ├── fragment_fees.xml
│           ├── fragment_profile.xml
│           ├── fragment_profile2.xml
│           └── fragment_result.xml
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradlew
└── gradlew.bat
```

## Requirements
- **Android Studio:** Compatible with AGP 8.11.2 (exact version Not specified in project files)
- **JDK:** Java 11 (`sourceCompatibility` / `targetCompatibility` = `JavaVersion.VERSION_11`)
- **Gradle:** 8.13 (configured via Gradle Wrapper)
- **Android SDK:** `minSdk 24`, `compileSdk 36`, `targetSdk 36`

## How to Run
1. Clone or download this repository.
2. Open **Android Studio** and select **Open**.
3. Choose the `FragmentExample` folder.
4. Wait for Gradle Sync to finish.
5. Select an emulator or Android device (API 24+) and click **Run**.

## Educational Purpose
This project is an educational example for teaching Android Fragments and `WebView` fundamentals.

## Author
Dr. Zeeshan Bhatti

GitHub:
https://github.com/DrZeeshanBhatti
