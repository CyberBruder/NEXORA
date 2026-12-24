# NEXORA

<p align="center">
<img src="https://img.shields.io/badge/NEXORA-PERSONAL%20SYSTEM-FF2A86?style=for-the-badge&labelColor=000000" />
<img src="https://img.shields.io/badge/CYBERBRUDER-DEVELOPED-999999?style=for-the-badge&labelColor=000000" />
</p>
<p align="center">
<strong>A personal environment. One application. Your data under your
control.</strong> <br> A local-first Android application for personal
organization, records, finances, and media.
</p>
<p align="center">
<img src="https://img.shields.io/badge/PLATFORM-ANDROID-FF2A86?style=flat-square" />
<img src="https://img.shields.io/badge/ARCHITECTURE-LOCAL--FIRST-999999?style=flat-square" />
<img src="https://img.shields.io/badge/INTERFACE-WEBVIEW-FF2A86?style=flat-square" />
<img src="https://img.shields.io/badge/STATUS-1.0.0-999999?style=flat-square" />
</p>

<div align="right">

<a href="README.md">Read in Portuguese</a>

</div>

------------------------------------------------------------------------

## 01. ABOUT THE PROJECT

**NEXORA** is a personal application designed to bring different areas
of everyday life together in a single digital environment.

Its purpose is to combine organization tools, personal records,
financial management, and media management in an integrated interface,
focusing on autonomy, local storage, and privacy.

The project uses web technologies alongside a native Android structure
and is distributed as a standalone APK.

**Developed by CyberBruder.**

## 02. FEATURES

| Module        | Description                                      |
|---------------|--------------------------------------------------|
| Diary         | Personal entries, notes, and memories.           |
| Finance       | Financial organization and tracking.             |
| Records       | Centralized personal information.                |
| Media         | Audio and video file storage.                    |
| Music         | Features related to music and external services. |
| Books         | Book information and lookups.                    |
| Entertainment | Organization and lookup features.                |
| Information   | Public data lookups, such as holidays.           |

## 03. TECHNOLOGY STACK

<p align="center">
<img src="https://img.shields.io/badge/KOTLIN-FF2A86?style=for-the-badge&logo=kotlin&logoColor=white" />
<img src="https://img.shields.io/badge/ANDROID-999999?style=for-the-badge&logo=android&logoColor=white" />
<img src="https://img.shields.io/badge/JAVASCRIPT-FF2A86?style=for-the-badge&logo=javascript&logoColor=white" />
<img src="https://img.shields.io/badge/HTML5-999999?style=for-the-badge&logo=html5&logoColor=white" />
<img src="https://img.shields.io/badge/CSS3-FF2A86?style=for-the-badge&logo=css3&logoColor=white" />
</p>
<p align="center">
<img src="https://img.shields.io/badge/LOCALSTORAGE-999999?style=flat-square" />
<img src="https://img.shields.io/badge/INDEXEDDB-FF2A86?style=flat-square" />
<img src="https://img.shields.io/badge/WEBVIEW-999999?style=flat-square" />
<img src="https://img.shields.io/badge/GRADLE-FF2A86?style=flat-square&logo=gradle&logoColor=white" />
<img src="https://img.shields.io/badge/GITHUB%20ACTIONS-999999?style=flat-square&logo=githubactions&logoColor=white" />
</p>

### Technologies and tools

- **Kotlin:** implementation of the native Android layer.
- **Android SDK:** application runtime and platform framework.
- **WebView:** loads the web interface inside the application.
- **HTML5, CSS3, and JavaScript:** interface and feature development.
- **localStorage:** stores the application’s main data.
- **IndexedDB:** stores media files.
- **Gradle:** Android project build and dependency management.
- **GitHub Actions:** automates APK generation.

### Android dependencies

| Dependency            | Version |
|-----------------------|---------|
| Android Gradle Plugin | 8.7.3   |
| Kotlin                | 2.0.21  |
| AndroidX WebKit       | 1.12.1  |
| AndroidX AppCompat    | 1.7.0   |
| Compile SDK           | 35      |
| Minimum SDK           | 23      |
| JDK                   | 17      |

## 04. ARCHITECTURE

NEXORA uses a hybrid architecture, combining a web application with a
native Android layer.

The interface is packaged inside the APK and loaded locally through a
WebView.

``` text
NEXORA
│
├── FRONTEND
│   ├── HTML
│   ├── CSS
│   └── JavaScript
│
├── STORAGE
│   ├── localStorage
│   └── IndexedDB
│
└── ANDROID
    ├── Kotlin
    ├── Android SDK
    └── WebView
```

### Storage

Data is divided between two storage mechanisms:

- **localStorage:** responsible for storing the application’s state and
  main data.
- **IndexedDB:** used to store media files, including audio and video.

The project does not have its own backend or automatic cloud
synchronization.

## 05. PRIVACY AND SECURITY

The local-first architecture reduces reliance on external infrastructure
and keeps personal records within the application’s local environment.

NEXORA does not send diary or financial data to its own server.

However, some features make requests to external services, such as:

- Open Library
- Wikipedia
- IBGE
- YouTube
- Spotify

These integrations may transmit the specific data required for each
request.

### Current measures and limitations

| Feature                  | Status          |
|--------------------------|-----------------|
| Local storage            | Implemented     |
| Own backend              | Not used        |
| Cloud synchronization    | Not implemented |
| Custom data encryption   | Not implemented |
| Backup encryption        | Not implemented |
| PIN authentication       | Not implemented |
| Biometric authentication | Not implemented |
| Standard Android Backup  | Disabled        |

The `android:allowBackup="false"` setting disables Android’s
conventional backup mechanism for the application. It does not replace
encryption or prevent every possible method of data extraction.

## 06. BACKUP AND MIGRATION

NEXORA includes a manual export and restore mechanism using JSON files.

This feature allows personal data to be transferred to another device.

### Export

1.  Open NEXORA.
2.  Access the backup feature.
3.  Generate the JSON file.
4.  Select the option to include media, if available.
5.  Save the file in a secure location.

### Transfer

1.  Install NEXORA on the new device.
2.  Transfer the JSON file to the device.
3.  Open the application.
4.  Access the restore feature.
5.  Select the backup file.
6.  Wait for the import process to finish.

### Important

Media files are stored separately in IndexedDB. Therefore, it is
important to verify whether they were included in the export.

Current backups are not encrypted.

The export and import process still needs to be validated in the Android
APK, especially regarding file downloads and document selection through
the WebView.

**Do not erase the data on the old device before confirming that the
restore process has completed successfully on the new device.**

## 07. PROJECT STRUCTURE

``` text
NEXORA/
│
├── index.html
├── manifest.webmanifest
├── sw.js
│
├── nexora-icon-192.png
├── nexora-icon-512.png
├── nexora-cat-cutout.png
│
├── NEXORA-Android/
│   │
│   ├── build.gradle.kts
│   ├── settings.gradle.kts
│   ├── gradle.properties
│   │
│   └── app/
│       ├── build.gradle.kts
│       │
│       └── src/
│           └── main/
│               ├── AndroidManifest.xml
│               │
│               ├── java/
│               │   └── com/cyberbruder/nexora/
│               │       └── MainActivity.kt
│               │
│               ├── assets/
│               │   └── assets/
│               │       ├── index.html
│               │       ├── manifest.webmanifest
│               │       ├── sw.js
│               │       ├── nexora-icon-192.png
│               │       ├── nexora-icon-512.png
│               │       └── nexora-cat-cutout.png
│               │
│               └── res/
│                   ├── drawable/
│                   ├── mipmap/
│                   └── values/
│
└── .github/
    └── workflows/
        └── build-apk.yml
```

## 08. BUILD

The Android project uses Gradle to generate the APK.

### Requirements

- JDK 17
- Android SDK
- Gradle 8.9

### Command

Run the following command from the `NEXORA-Android` directory:

``` bash
gradle assembleDebug
```

### APK output

The APK will be generated at:

``` text
app/build/outputs/apk/debug/app-debug.apk
```

### Automation

The repository includes a GitHub Actions workflow to automate the build
process.

The workflow can be started manually or triggered whenever changes are
pushed to the `main` branch.

Once the workflow completes, the APK is available in the run’s
artifacts.

## 09. FUTURE DEVELOPMENT

Potential future improvements:

- Backup encryption.
- Improvements to Android export and restore functionality.
- Expansion of organization tools.
- Improvements to local file management.
- Continuous refinement of the native experience.

## 10. ABOUT

<p align="center">
<img src="https://img.shields.io/badge/CYBERBRUDER-DEVELOPMENT-FF2A86?style=for-the-badge&labelColor=000000" />
</p>

**NEXORA** is a project developed by CyberBruder, exploring Android
integration, web technologies, local storage, and personal application
development.

<p align="center">
<a href="https://github.com/CyberBruder">
<img src="https://img.shields.io/badge/GITHUB-CYBERBRUDER-999999?style=for-the-badge&logo=github&logoColor=white" />
</a> <a href="https://github.com/CyberBruder/NEXORA">
<img src="https://img.shields.io/badge/REPOSITORY-NEXORA-FF2A86?style=for-the-badge&logo=github&logoColor=white" />
</a>
</p>

### Contact / Let’s Connect

<p align="center">
<a href="https://www.linkedin.com/in/ingrid-bruder" target="_blank">
<img src="https://img.shields.io/badge/LinkedIn-C71585?style=for-the-badge&logo=linkedin&logoColor=white" />
</a> <a href="mailto:ibruder83@gmail.com">
<img src="https://img.shields.io/badge/Email-C71585?style=for-the-badge&logo=gmail&logoColor=white" />
</a> <a href="https://www.instagram.com/Cyber.Bruder" target="_blank">
<img src="https://img.shields.io/badge/Instagram-C71585?style=for-the-badge&logo=instagram&logoColor=white" />
</a> <a href="https://www.tiktok.com/@Cyber.Bruder" target="_blank">
<img src="https://img.shields.io/badge/TikTok-C71585?style=for-the-badge&logo=tiktok&logoColor=white" />
</a>
</p>
<p align="center">
<sub>Developed by Bruder</sub> <br> <sub>CYBERBRUDER // NEXORA</sub>
<br> <sub>Clean code and MEOW</sub>
</p>
