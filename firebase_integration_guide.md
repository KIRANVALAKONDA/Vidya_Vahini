# Firebase Integration Guide for Vidya-Vahini

This guide covers the necessary steps to integrate Firebase Realtime Database and Authentication into the Vidya-Vahini app. It is divided into manual steps you must perform on the Firebase Console, and code changes that will be implemented in the project.

## Part 1: Firebase Console Setup (Manual Steps)

### 1. Create a Firebase Project
1. Go to the [Firebase Console](https://console.firebase.google.com/).
2. Click **Add project** and name it `Vidya-Vahini`.
3. You can disable Google Analytics for now to speed up the process.
4. Once the project is ready, click **Continue**.

### 2. Register Your Android App
1. On the project overview page, click the **Android icon** to add an app.
2. Enter the Android package name: `com.example.vidya_vahini`.
3. (Optional but recommended for Google Sign-in) Enter your Debug signing certificate SHA-1. You can get this by running `./gradlew signingReport` in Android Studio.
4. Click **Register app**.
5. Download the `google-services.json` file.
6. Move this downloaded file into the `app/` directory of your Android project (`c:\Users\kurab\AndroidStudioProjects\VidyaVahini\app\google-services.json`).
7. Click **Next** through the remaining steps.

### 3. Enable Authentication
1. In the Firebase Console, navigate to **Build > Authentication**.
2. Click **Get Started**.
3. Go to the **Sign-in method** tab.
4. Click **Add new provider** and select **Google**.
5. Enable it, set a support email, and save.

### 4. Enable Realtime Database
1. Navigate to **Build > Realtime Database**.
2. Click **Create Database**.
3. Choose your preferred location and click **Next**.
4. Start in **Test mode** (we will configure security rules next) and click **Enable**.

### 5. Configure Security Rules
To ensure that only authenticated users can read/write data, update the Realtime Database rules.
1. Go to the **Rules** tab in the Realtime Database section.
2. Replace the default rules with the following to allow any authenticated user to read and write ping data for routes:
```json
{
  "rules": {
    "routes": {
      // Authenticated users can read all routes
      ".read": "auth != null",
      "$routeId": {
        // Authenticated users can write pings to any route
        ".write": "auth != null"
      }
    }
  }
}
```
3. Click **Publish**.

---

## Part 2: Code Implementation (Automated)

Once you approve the implementation plan, the following architectural changes will be made to the Android codebase:

### 1. Add Dependencies
We will add `firebase-database` to your `libs.versions.toml` and `build.gradle.kts`. The `firebase-auth` and google services plugin are already present.

### 2. Authentication Flow
We will implement the Android Credential Manager API in `LoginScreen.kt` to handle the "Sign in with Google" flow and authenticate with Firebase.

### 3. Database Syncing Logic
We will create a `FirebaseTrackerRepository` that connects to the Realtime Database path `routes/{routeId}`.
- **Reading**: It will listen to changes in `currentBusStopIndex`, `isBreakdown`, etc., and update the UI in real-time.
- **Writing**: When a user clicks "Ping Location", "Report Issue", or "Start Next Trip", the repository will write the new state back to Firebase, instantly syncing it for all users watching that route.

### 4. ViewModel Updates
The `MockTrackerViewModel` will be transformed to observe data from the new repository instead of relying on local hardcoded state, ensuring true instant sync across devices.
