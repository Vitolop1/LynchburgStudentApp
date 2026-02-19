<div align="center">

# 🎓 Lynchburg Student App

<img src="https://img.shields.io/badge/Kotlin-2.0-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white"/>
<img src="https://img.shields.io/badge/Compose_Multiplatform-1.6-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white"/>
<img src="https://img.shields.io/badge/Android-Supported-3DDC84?style=for-the-badge&logo=android&logoColor=white"/>
<img src="https://img.shields.io/badge/iOS-Compatible-000000?style=for-the-badge&logo=apple&logoColor=white"/>
<img src="https://img.shields.io/badge/Status-Active_Development-FF6B35?style=for-the-badge"/>

<br/>
<br/>

> **One app. One codebase. Every tool a Lynchburg student needs.**

The official cross-platform mobile companion for students at the **University of Lynchburg** — built from scratch with Kotlin Multiplatform, running natively on Android and iOS from a single shared codebase.

<br/>

---

</div>

## 🧭 What Is This?

The Lynchburg Student App is a passion project turned into something real. Built entirely by a CS student *at* the University of Lynchburg, for students *at* the University of Lynchburg.

No more jumping between five different portals. No more opening a browser just to check your schedule. Everything you need as a student — grades, dining, maps, events, your ID — in one clean, fast, native app.

---

## ✨ Features

| Feature | Description | Status |
|---|---|---|
| 🏠 Home Dashboard | Quick access hub for everything | ✅ Live |
| 🪪 Student ID | Digital student ID card | ✅ Live |
| 📅 Schedule | Your full class schedule at a glance | ✅ Live |
| 🍽️ Dining | Campus dining menus & hours | ✅ Live |
| 🗺️ Campus Map | Interactive University of Lynchburg map | ✅ Live |
| 📊 Grades | Academic performance tracker | ✅ Live |
| 🏆 Athletics | Hornets sports scores & schedules | ✅ Live |
| 🎉 Events | Campus events & activities | ✅ Live |
| 👨‍🏫 Professor Finder | Find faculty & contact info | ✅ Live |
| 🔒 Security | Campus safety & emergency contacts | ✅ Live |
| 💰 Tuition | Fees, payments & financial info | ✅ Live |
| 💻 Virtual Classroom | LMS integration | ✅ Live |
| ⚙️ Settings | App preferences & customization | ✅ Live |

---

## 🧠 Tech Stack

```
Language        →  Kotlin 2.0
UI Framework    →  Compose Multiplatform
Architecture    →  Feature-based modular structure
Platforms       →  Android + iOS (single codebase)
Build System    →  Gradle (KTS)
IDE             →  Android Studio / Xcode
Version Control →  Git + GitHub
```

This project uses **zero cross-platform compromises** — Compose Multiplatform renders native UI on both Android and iOS, meaning there's no WebView, no React Native bridge, no Cordova. Pure native performance from a single Kotlin codebase.

---

## 📂 Project Structure

```
LynchburgStudentApp/
│
├── composeApp/
│   ├── commonMain/
│   │   ├── kotlin/
│   │   │   └── com.vitoloprestti.lynchburgapp/
│   │   │       ├── app/                  # Root App + navigation
│   │   │       │   └── model/            # AppSections, routes
│   │   │       └── features/             # One folder per feature
│   │   │           ├── home/
│   │   │           ├── schedule/
│   │   │           ├── dining/
│   │   │           ├── grades/
│   │   │           ├── athletics/
│   │   │           ├── events/
│   │   │           ├── id/
│   │   │           ├── lms/
│   │   │           ├── map/
│   │   │           ├── professors/
│   │   │           ├── security/
│   │   │           ├── settings/
│   │   │           └── tuition/
│   │   └── composeResources/             # Shared assets & icons
│   │
│   ├── androidMain/                      # Android-specific entry point
│   └── iosMain/                          # iOS-specific entry point
│
├── iosApp/                               # Xcode project
└── gradle/                               # Build config
```

---

## 🚀 Running the Project

### Android

**Option 1 — Android Studio (recommended)**
Just open the project and hit ▶️ Run.

**Option 2 — Terminal (Windows)**
```bash
.\gradlew.bat :composeApp:assembleDebug
```

**Option 3 — Terminal (Mac / Linux)**
```bash
./gradlew :composeApp:assembleDebug
```

---

### iOS

> ⚠️ Requires macOS + Xcode installed.

Open `iosApp/` in Xcode and hit Run, or:

```bash
./gradlew :composeApp:iosDeployIphone
```

---

## 📱 Platform Support

| Platform | Status | Notes |
|---|---|---|
| Android | ✅ Fully Supported | Tested on physical device |
| iOS | 🔄 Compatible | Requires macOS to build |
| macOS | 🛠️ Planned | Compose Desktop target |
| Windows | 🛠️ Planned | Compose Desktop target |

---

## 🗺️ Roadmap

- [x] Core navigation system
- [x] All 13 feature screens
- [x] Custom bottom navigation bar
- [x] Splash screen
- [x] Material3 theming (University colors)
- [ ] Backend API integration
- [ ] Real-time data (dining, grades, events)
- [ ] Push notifications
- [ ] Dark mode
- [ ] Google Play deployment
- [ ] App Store deployment
- [ ] Official University adoption 👀

---

## 🎯 Vision

This started as a personal project. The goal is for it to become the **official mobile app** of the University of Lynchburg.

Every student should have instant access to everything they need — schedule, grades, campus map, events — without logging into three different websites. This app is that vision, built natively, built properly, built to last.

---

## 👨‍💻 Author

<div align="center">

**Vito Loprestti**
Computer Science Student — University of Lynchburg

[![GitHub](https://img.shields.io/badge/GitHub-Vitolop1-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/Vitolop1)

</div>

---

## 📌 Repository

```
https://github.com/Vitolop1/LynchburgStudentApp
```

---

<div align="center">

Made with ❤️ at the University of Lynchburg

*Go Hornets 🐝*

</div>
