# 🚍 Vidya-Vahini — Realtime Rural Student Transport Intelligence System

[![Kotlin](https://img.shields.io/badge/Kotlin-1.9+-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)](https://kotlinlang.org)
[![Jetpack Compose](https://img.shields.io/badge/Jetpack_Compose-1.6+-4285F4?style=for-the-badge&logo=android&logoColor=white)](https://developer.android.com/jetpack/compose)
[![Firebase](https://img.shields.io/badge/Firebase-Realtime_DB-FF6F00?style=for-the-badge&logo=firebase&logoColor=white)](https://firebase.google.com)
[![Material 3](https://img.shields.io/badge/Material_3-Design-757575?style=for-the-badge&logo=material-design&logoColor=white)](https://m3.material.io)
[![License](https://img.shields.io/badge/License-MIT-green?style=for-the-badge)](LICENSE)
[![Platform](https://img.shields.io/badge/Platform-Android_7.0+-3DDC84?style=for-the-badge&logo=android)](https://android.com)

> **Bridging the rural education transport gap** — A specialized real-time bus tracking Android app for student safety in low-connectivity rural areas.

---

## 📖 Table of Contents
- [Problem Statement](#-problem-statement)
- [Key Features](#-key-features)
- [App Screenshots](#-app-screenshots)
- [Tech Stack](#-tech-stack)
- [Architecture](#-architecture)
- [Project Structure](#-project-structure)
- [Installation & Setup](#-installation--setup)
- [Running the App](#-running-the-app)
- [Firebase Configuration](#-firebase-configuration)
- [Future Enhancements](#-future-enhancements)
- [Contributing](#-contributing)

---

## 🚩 Problem Statement

In many rural and semi-urban areas of India, school bus transport is unpredictable and opaque:

- 🕐 **Students wait for hours** at remote stops with no arrival information
- 😟 **Parents have no visibility** into bus location or safety status
- 🚨 **Breakdown emergencies** go unreported for long periods
- 📡 **Limited connectivity** makes cloud-heavy solutions impractical

**Vidya-Vahini** solves this by delivering a **lightweight, low-latency crowdsourced tracking system** that works even on basic Android devices with 3G/4G network conditions. Any student on the bus can ping the current location, and everyone on the route gets updated instantly.

---

## ✨ Key Features

| Feature | Description |
|---|---|
| 🔴 **Realtime Live Tracking** | Instant location updates via Firebase Realtime Database with delta-change listeners |
| ⏱ **Smart ETA Calculation** | Dynamic stop-by-stop arrival time estimates based on live bus position |
| 🚨 **Breakdown Alert System** | One-tap emergency reporting with reason selection; visible to all route members |
| ✅ **Safe Arrival Confirmation** | "Reached Safely" status sharing via WhatsApp/SMS with timestamp |
| 📶 **Data Freshness Monitoring** | Visual Fresh/Stale/Critical indicators showing reliability of last update |
| 👥 **Multi-Role Interface** | Shared screen for Drivers (location pinging) and Students (monitoring) |
| 🔐 **Google Sign-In Auth** | Secure authentication via Firebase + Google Credential Manager API |
| 📱 **Responsive Design** | Fully adaptive layouts for phones, tablets, and foldables |
| 🎨 **Glassmorphism UI** | Premium Material 3 dark theme with glass-card effects and micro-animations |
| 🔄 **Trip Reset & Management** | Admin-level route state reset between morning/afternoon trips |

---

## 📸 App Screenshots

<p align="center">
  <img src="screenshots/01_splash_screen.jpg" width="22%" alt="Splash Screen" />
  <img src="screenshots/02_login_screen.jpg" width="22%" alt="Login Screen" />
  <img src="screenshots/03_dashboard.jpg" width="22%" alt="Dashboard" />
  <img src="screenshots/04_live_tracking.jpg" width="22%" alt="Live Tracking" />
</p>

<p align="center">
  <img src="screenshots/05_stop_selection.jpg" width="22%" alt="Stop Selection" />
  <img src="screenshots/06_breakdown_alert.jpg" width="22%" alt="Breakdown Alert" />
  <img src="screenshots/07_safe_arrival.jpg" width="22%" alt="Safe Arrival" />
  <img src="screenshots/08_eta_tracking.jpg" width="22%" alt="ETA Tracking" />
</p>

<p align="center">
  <sub>Splash → Login → Dashboard → Live Tracking → Stop Selection → Breakdown Alert → Safe Arrival → ETA</sub>
</p>

---

## 🛠 Tech Stack

### Android & UI
| Technology | Version | Purpose |
|---|---|---|
| **Kotlin** | 1.9+ | Primary programming language |
| **Jetpack Compose** | 1.6+ | 100% declarative UI framework |
| **Material 3** | Latest | Design system with dynamic color |
| **Navigation Compose** | 2.7+ | Type-safe in-app navigation |
| **Compose Animation** | Latest | Spring-based micro-animations |
| **Coil Compose** | 2.x | Async image loading for avatars |

### Backend & Authentication
| Technology | Purpose |
|---|---|
| **Firebase Realtime Database** | Low-latency real-time bus state sync |
| **Firebase Authentication** | Secure Google Sign-In flow |
| **Firebase Firestore** | User profiles and route metadata |
| **Google Credential Manager** | Modern Google Sign-In API |

### Architecture & Quality
| Pattern | Usage |
|---|---|
| **MVVM** | Complete separation of UI from business logic |
| **Kotlin Coroutines + Flow** | Reactive async data streams from Firebase |
| **Repository Pattern** | Abstracted Firebase data access layer |

---

## 🏗 Architecture

The app follows **clean MVVM architecture** for maintainability and testability:

```
┌─────────────────────────────────────────┐
│                  UI Layer               │
│  Compose Screens → Observe StateFlow    │
│  SplashScreen, LoginScreen, Dashboard,  │
│  TrackerScreen                          │
└────────────────┬────────────────────────┘
                 │ collects
┌────────────────▼────────────────────────┐
│              ViewModel Layer            │
│  TrackerViewModel → Business Logic      │
│  State Management, ETA Calculation,     │
│  Data Freshness Monitoring              │
└────────────────┬────────────────────────┘
                 │ calls
┌────────────────▼────────────────────────┐
│             Repository Layer            │
│  FirebaseTrackerRepository              │
│  Firebase Flow emissions, Auth, DB ops  │
└─────────────────────────────────────────┘
```

### Firebase Realtime Sync Flow
```
Driver pings stop → Firebase RTDB updated → 
All observers notified → ViewModel state updated → 
UI recomposed → ETA recalculated in ~200ms
```

---

## 📁 Project Structure

```
VidyaVahini/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/vidya_vahini/
│   │       │   ├── MainActivity.kt              # App entry point + splash
│   │       │   ├── data/
│   │       │   │   └── FirebaseTrackerRepository.kt  # All Firebase operations
│   │       │   └── ui/
│   │       │       ├── animation/
│   │       │       │   └── Animations.kt        # Spring animations & transitions
│   │       │       ├── components/
│   │       │       │   ├── Avatars.kt           # User avatar composables
│   │       │       │   ├── Buttons.kt           # Reusable button components
│   │       │       │   ├── Cards.kt             # Glass card composables
│   │       │       │   └── StateIndicators.kt   # Freshness & status indicators
│   │       │       ├── navigation/
│   │       │       │   ├── NavHost.kt           # Navigation graph
│   │       │       │   └── Routes.kt            # Route constants
│   │       │       ├── responsive/
│   │       │       │   ├── ResponsiveComposables.kt  # Adaptive layouts
│   │       │       │   └── ResponsiveDesign.kt  # Window size utilities
│   │       │       ├── screens/
│   │       │       │   ├── SplashScreen.kt      # Animated splash with logo
│   │       │       │   ├── LoginScreen.kt       # Google Sign-In UI
│   │       │       │   ├── DashboardScreen.kt   # Route overview & management
│   │       │       │   └── TrackerScreen.kt     # Core live tracking interface
│   │       │       ├── theme/
│   │       │       │   ├── Color.kt             # Design token color palette
│   │       │       │   ├── Dimensions.kt        # Spacing & sizing tokens
│   │       │       │   ├── Shape.kt             # Corner radius definitions
│   │       │       │   ├── Theme.kt             # Material 3 theme setup
│   │       │       │   └── Type.kt              # Typography scale
│   │       │       └── viewmodel/
│   │       │           └── TrackerViewModel.kt  # State management & Firebase sink
│   │       └── res/
│   │           ├── drawable/                    # Vector icons & app logo
│   │           ├── mipmap-*/                    # Launcher icons (all densities)
│   │           ├── values/
│   │           │   ├── strings.xml              # All app strings
│   │           │   ├── colors.xml               # Color resources
│   │           │   └── themes.xml               # App theme definitions
│   │           └── xml/                         # Backup & data extraction rules
│   ├── build.gradle.kts                         # App-level Gradle config
│   └── proguard-rules.pro                       # ProGuard configuration
├── gradle/
│   └── libs.versions.toml                       # Version catalog (all deps)
├── screenshots/                                 # App screenshots (8 screens)
├── docs/                                        # Additional documentation
├── build.gradle.kts                             # Project-level Gradle config
├── settings.gradle.kts                          # Gradle settings
├── ACCESSIBILITY_AND_RESPONSIVE_GUIDE.md        # Accessibility implementation notes
├── ACCESSIBILITY_AUDIT.md                       # A11y audit results
├── PROJECT_COMPLETION_REPORT.md                 # Full project feature report
└── README.md                                    # This file
```

---

## 🚀 Installation & Setup

### Prerequisites

- **Android Studio** Iguana (2023.2.1) or newer
- **JDK 11** or newer
- **Android SDK** with API level 24+ (Android 7.0)
- **A Firebase project** (instructions below)
- **Git** installed

### Step 1 — Clone the Repository

```bash
git clone https://github.com/KIRANVALAKONDA/Vidya_Vahini.git
cd Vidya_Vahini
```

### Step 2 — Firebase Configuration

1. Go to [Firebase Console](https://console.firebase.google.com/) and create a new project named **Vidya-Vahini**
2. Click **Add App** → Choose **Android**
3. Enter package name: `com.example.vidya_vahini`
4. Download `google-services.json`
5. Place it inside the `app/` directory:
   ```
   Vidya_Vahini/
   └── app/
       └── google-services.json   ← place here
   ```
6. In Firebase Console, enable:
   - **Authentication** → Sign-in methods → **Google** (toggle ON)
   - **Realtime Database** → Create database → Start in **test mode**
7. Copy your Realtime Database URL (e.g., `https://your-project-default-rtdb.firebaseio.com`)

### Step 3 — Open in Android Studio

1. Open Android Studio
2. Click **File → Open** → Select the cloned `Vidya_Vahini` folder
3. Wait for Gradle sync to complete (may take 2-5 minutes on first run)
4. If prompted, update AGP/Gradle version — accept the update

### Step 4 — Build and Run

```bash
# Option A: Using Android Studio
# Click the green ▶ Run button (Shift+F10)

# Option B: Using Gradle command line
./gradlew assembleDebug
```

---

## ▶ Running the App

### On a Physical Device
1. Enable **Developer Options** on your Android device
2. Enable **USB Debugging**
3. Connect via USB → Android Studio will detect it
4. Click **Run** (▶)

### On an Emulator
1. In Android Studio → **Device Manager** → Create Virtual Device
2. Select **Pixel 7** (or any phone) → Choose **API 34** system image
3. Click **Run** (▶) — emulator launches automatically

### Expected App Flow
```
App Start → Animated Splash Screen (2s)
         → Login Screen (Google Sign-In required)
         → Dashboard (shows your joined bus routes)
         → Tap a Route → Live Tracker Screen
                      → Select your stop
                      → View real-time bus position & ETA
                      → Ping location (if you're on the bus)
                      → Report breakdown / Confirm safe arrival
```

---

## 🔥 Firebase Configuration Details

The app uses the following Firebase Realtime Database schema:

```json
{
  "routes": {
    "route_id_1": {
      "landmark": "Stop Name",
      "stopIndex": 2,
      "broken": false,
      "reason": null,
      "safeReachSent": false,
      "timestamp": 1715000000000,
      "userName": "Student Name",
      "userPhoto": "https://...",
      "isTripCompleted": false,
      "completionTimestamp": 0
    }
  },
  "route_members": {
    "route_id_1": {
      "user_uid_1": true,
      "user_uid_2": true
    }
  },
  "user_activity": {
    "route_id_1": {
      "user_uid": 1715000000000
    }
  }
}
```

### Realtime Database Rules (Test Mode)
```json
{
  "rules": {
    ".read": "auth != null",
    ".write": "auth != null"
  }
}
```

> ⚠️ **Security Note**: `google-services.json` and keystore files are excluded from this repository. You must provide your own Firebase configuration file when building from source.

---

## 🔮 Future Enhancements

- [ ] **Geofencing**: Auto-ping when bus enters/exits predefined geographic boundaries
- [ ] **FCM Push Notifications**: Breakdown alerts even when app is in background
- [ ] **Route Optimization**: Suggest fastest stop sequences using historical data
- [ ] **Multi-lingual Support**: Telugu, Hindi, Kannada for rural accessibility
- [ ] **Offline Mode**: Local caching of last-known bus position
- [ ] **Parent Dashboard**: Separate read-only view for parents to monitor child's route
- [ ] **Driver App**: Dedicated driver mode with GPS auto-ping every 60 seconds
- [ ] **Analytics**: Punctuality scores and delay trend analysis per route

---

## 📊 Project Stats

| Metric | Value |
|---|---|
| **Language** | Kotlin (100%) |
| **Kotlin Source Files** | 21 files |
| **Lines of Code** | 4,400+ lines |
| **Screens** | 4 (Splash, Login, Dashboard, Tracker) |
| **Reusable Components** | 10+ composable components |
| **Firebase Services Used** | Auth, Realtime DB, Firestore |
| **Min SDK** | API 24 (Android 7.0) |
| **Target SDK** | API 35 (Android 15) |

---

## 🤝 Contributing

Pull requests are welcome! For major changes, please open an issue first to discuss the proposed change.

1. Fork the repository
2. Create your feature branch: `git checkout -b feature/amazing-feature`
3. Commit your changes: `git commit -m 'Add amazing feature'`
4. Push to the branch: `git push origin feature/amazing-feature`
5. Open a Pull Request

---

## 📄 License

This project is licensed under the MIT License — see the [LICENSE](LICENSE) file for details.

---

## 👨‍💻 Developer

**Kiran Valakonda**
- GitHub: [@KIRANVALAKONDA](https://github.com/KIRANVALAKONDA)
- Project: [Vidya-Vahini](https://github.com/KIRANVALAKONDA/Vidya_Vahini)

---

<p align="center">
  Made with ❤️ for rural education safety in India<br/>
  <strong>Vidya-Vahini</strong> — Knowledge Carrier 🚍
</p>
