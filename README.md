# Store - Android E-commerce Application

An Android e-commerce application built with Java, featuring user authentication, product management, and statistics tracking. Demonstrates modern Android development using Room database, Navigation Components, and Material Design.

## 📱 Features

- **User Authentication**: Registration, login, and Google Sign-In integration
- **Product Management**: Browse, search, add, edit, and delete products
- **Product Categories**: Organized product groups with price sorting
- **User Dashboard**: Manage your own products and view statistics
- **Modern UI**: Material Design with navigation drawer and responsive layout

## 🛠️ Technical Stack

- **Language**: Java 8
- **Platform**: Android API 21+ (Android 5.0+)
- **Database**: Room (SQLite) with Repository pattern
- **Navigation**: Android Navigation Component
- **UI**: Material Design components with RecyclerView
- **Image Loading**: Picasso library
- **Authentication**: Google Play Services

## 🚀 Getting Started

### Prerequisites
- **Android Studio**: Arctic Fox (2020.3.1) or later
- **Android SDK**: API Level 21+ (Android 5.0+)
- **Java**: JDK 8 or later
- **Device/Emulator**: Android device with API 21+ or Android Virtual Device (AVD)

### Installation Steps

#### 1. Clone the Repository
```bash
git clone https://github.com/ialiakbar/android-e-commerce-store-application.git
cd Store
```

#### 2. Open in Android Studio
- Launch Android Studio
- Select "Open an existing Android Studio project"
- Navigate to the cloned `Store` folder and select it
- Wait for Gradle sync to complete (may take a few minutes on first run)

#### 3. Configure Google Sign-In (Optional)
If you want to use Google Sign-In functionality:
- Go to [Google Cloud Console](https://console.cloud.google.com/)
- Create a new project or select existing one
- Enable Google Sign-In API
- Create OAuth 2.0 credentials
- Download the `google-services.json` file
- Place it in the `app/` directory of the project

#### 4. Build and Run
- Connect an Android device via USB (with USB debugging enabled) or start an Android Virtual Device
- Click the "Run" button (green play icon) or press `Shift + F10`
- Select your target device/emulator
- The app will build and install automatically

### Build Configuration
The project is configured for:
- **Minimum SDK**: API 21 (Android 5.0)
- **Target SDK**: API 30 (Android 11)
- **Compile SDK**: API 30
- **Build Tools**: 30.0.3

## 📱 Usage

1. **Launch the app** - LoginActivity opens first
2. **Register a new account** or use Google Sign-In
3. **Browse products** on the home screen
4. **Add products** using the + FAB button
5. **Manage your products** from the drawer menu

## 🏗️ Project Structure

```
app/src/main/java/ir/aliakbar/store/
├── activities/          # Main Activities
├── content/            # UI Fragments (home, login, products, etc.)
├── data/              # Database (Room), DAOs, Entities, Repository
└── application/       # Application Class
```

## 👨‍💻 Author

**Aliakbar Golestani** - Student ID: 9913023
- Course: Advenced Programming (Amirkabir University of Technology)
- Academic Year: 2021

---

**Note**: This is an academic project developed for educational purposes.