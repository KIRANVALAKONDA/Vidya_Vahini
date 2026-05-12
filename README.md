# Vidya-Vahini 🚍
### Realtime Rural Student Transport Intelligence System

[![Kotlin](https://img.shields.io/badge/Kotlin-1.9+-blue.svg)](https://kotlinlang.org)
[![Compose](https://img.shields.io/badge/Jetpack-Compose-green.svg)](https://developer.android.com/jetpack/compose)
[![Firebase](https://img.shields.io/badge/Firebase-Realtime%20DB-orange.svg)](https://firebase.google.com)
[![Platform](https://img.shields.io/badge/Platform-Android-brightgreen.svg)](https://android.com)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

**Vidya-Vahini** is a specialized realtime tracking solution designed to bridge the communication gap in rural student transportation. Built with a focus on reliability in low-bandwidth areas, it provides live updates, safety alerts, and ETA intelligence for students, parents, and drivers.

---

## 📖 Table of Contents
- [Problem Statement](#-problem-statement)
- [Key Features](#-key-features)
- [Tech Stack](#-tech-stack)
- [Architecture](#-architecture)
- [Screenshots](#-screenshots)
- [Installation](#-installation)
- [GitHub Release (APK)](#-github-release-apk)
- [Future Enhancements](#-future-enhancements)
- [Security](#-security)

---

## 🚩 Problem Statement
In many rural areas, school transport lacks predictability. Students often wait for hours at remote stops, and parents have no way of knowing if a bus has broken down or already passed. **Vidya-Vahini** solves this by providing a lightweight, low-latency tracking system that works even on basic Android devices and fluctuating network conditions.

## ✨ Key Features
- **Realtime Live Tracking**: Instant location updates using Firebase Realtime Database.
- **Smart ETA Calculation**: Dynamic arrival time estimates based on stop-by-stop progress.
- **Breakdown Alerts**: Immediate notification to all users on the route if a vehicle encounters an issue.
- **Safe Arrival Sharing**: One-tap "Reached Safely" status sharing via messaging apps.
- **Data Freshness Monitoring**: Visual indicators (Fresh/Stale/Critical) showing the reliability of the last update.
- **Multi-Role Support**: Shared tracking interface for both drivers (pinging) and students (monitoring).

## 🛠 Tech Stack
- **Language**: [Kotlin](https://kotlinlang.org/)
- **UI Framework**: [Jetpack Compose](https://developer.android.com/jetpack/compose) (100% Declarative UI)
- **Backend**: [Firebase Realtime Database](https://firebase.google.com/docs/database) & [Authentication](https://firebase.google.com/docs/auth)
- **Architecture**: MVVM (Model-View-ViewModel)
- **Design**: Material 3 with custom Design Tokens (Glassmorphism & Responsive layouts)

## 🏗 Architecture
The project follows **MVVM Architecture** to ensure separation of concerns and testability:
- **Model**: Firebase Data Sources and Repository patterns.
- **View**: Jetpack Compose screens responding to state changes.
- **ViewModel**: Manages UI state, business logic, and Firebase Flow emissions.

### Firebase Realtime Sync
Unlike traditional polling, Vidya-Vahini uses **Firebase Kotlin Coroutines Flow** to listen for delta changes. This ensures:
1. Minimal battery consumption.
2. Near-zero latency for tracking updates.
3. Automatic offline persistence handling.

---

## 📸 Screenshots
<p align="center">
  <img src="screenshots/splash_screen.png" width="30%" />
  <img src="screenshots/login.png" width="30%" />
  <img src="screenshots/dashboard.png" width="30%" />
</p>
<p align="center">
  <img src="screenshots/live_tracking.png" width="30%" />
  <img src="screenshots/breakdown_alert.png" width="30%" />
  <img src="screenshots/safe_arrival.png" width="30%" />
</p>

---

## 🎬 Demo
[Watch the Demo Video](https://youtube.com/placeholder) | [View GIF Demo](demo/app_demo.gif)

---

## 🚀 Installation
1. **Clone the repository:**
   ```bash
   git clone https://github.com/KIRANVALAKONDA/Vidya-Vahini.git
   ```
2. **Setup Firebase:**
   - Create a project on [Firebase Console](https://console.firebase.google.com/).
   - Add an Android App with package name `com.example.vidya_vahini`.
   - Download `google-services.json` and place it in the `app/` directory.
   - Enable **Anonymous Auth** or **Email/Password** in Firebase Auth.
   - Enable **Realtime Database**.
3. **Build and Run:**
   - Open in Android Studio (Iguana or newer recommended).
   - Sync Gradle and Run on an emulator or physical device.

---

## 📦 GitHub Release (APK)
You can download the latest production-ready APK from the [Releases](https://github.com/KIRANVALAKONDA/Vidya-Vahini/releases) section.

[<img src="https://img.shields.io/badge/Download-APK-blue?style=for-the-badge&logo=android">](https://github.com/KIRANVALAKONDA/Vidya-Vahini/releases/download/v1.0/VidyaVahini-v1.0.apk)

---

## 🔮 Future Enhancements
- [ ] **Geofencing**: Automatic status updates based on GPS coordinates.
- [ ] **Push Notifications**: FCM integration for critical breakdown alerts even when app is closed.
- [ ] **Route Optimization**: Suggesting the fastest routes based on historical data.
- [ ] **Multi-lingual Support**: Regional language support for rural accessibility.

## 🛡 Security Note
Sensitive files like `google-services.json` and Keystores are excluded from this repository for security. Ensure you use your own Firebase configuration when building from source.

## 🤝 Credits
Developed with ❤️ for rural education safety.
- **Developer**: [Kiran Valakonda](https://github.com/KIRANVALAKONDA)
