# 📋 TaskDesk – Task & Notes Manager  

TaskDesk is an Android app built with **Kotlin + Jetpack Compose** that helps you **manage daily tasks and notes** efficiently.  
It integrates **Firebase Authentication, Firestore, and Realtime Database** with support for **AdMob** and **local preferences**.  

---

## ✨ Features  

- ✅ User authentication with Firebase  
- ✅ Manage tasks (Add, Update, Delete)  
- ✅ Notes management synced with Firestore  
- ✅ Daily task reset (auto unchecks completed tasks)  
- ✅ Feedback system stored in Firestore  
- ✅ Clean UI built with Jetpack Compose & Material 3  
- ✅ AdMob integration  

---

## 🛠️ Tech Stack  

- **Kotlin**  
- **Jetpack Compose** (UI)  
- **Firebase Authentication**  
- **Firestore** (Notes & Feedback)  
- **Realtime Database** (Tasks)  
- **ViewModel + StateFlow** for state management  
- **Coroutines** for async work  
- **DataStore Preferences** for daily reset tracking  
- **AdMob (Google Mobile Ads SDK)**  

---

## 📸 Screenshots  

(Add your app screenshots inside a `screenshorts/` folder or upload via GitHub issues and replace the links below.)  

### Logo
<img src="screenshorts/logo.PNG" alt="Logo" width="200"/>

### 🔹 Splash Screen  
<img src="screenshorts/SplashScreen.jpg" alt="Splash Screen" width="300"/>

### Login Screen
<img src="screenshorts/LogingScreen.jpg" alt="Login Screen" width="300"/>

### Signup Screen
<img src="screenshorts/SignUpScreen.jpg" alt="Signup Screen" width="300"/>

### 🔹 Task List  
<img src="screenshorts/TaskScreen.jpg" alt="Task List" width="300"/>

### 🔹 Notes Page  
<img src="screenshorts/NoteScreen.jpg" alt="Notes Page" width="300"/>

---
## 🚀 Getting Started  

Follow these steps to set up the project locally:  

1. **Clone the repo**  
   ```bash
   git clone https://github.com/keshavparvat11/TaskDesk.git
   cd taskdesk
   ```

2. **Open in Android Studio**  
   - Use **Android Studio Giraffe or newer**.  
   - Make sure you have **Android SDK 24+**.  

3. **Setup Firebase**  
   - Create a Firebase project at [Firebase Console](https://console.firebase.google.com/).  
   - Enable **Authentication, Firestore, and Realtime Database**.  
   - Download `google-services.json` and place it inside:  
     ```
     app/
     ```

4. **Run the project**  
   - Connect a device/emulator.  
   - Hit **Run ▶** in Android Studio.  

---

## 📂 Project Structure  

```
📦 com.example.taskdesk
 ┣ 📂 model          # Data models (Task, Note, etc.)
 ┣ 📂 repository     # Firebase Repositories
 ┣ 📂 viewModel      # ViewModels (TaskViewModel, NotesViewModel, FeedbackViewModel)
 ┣ 📂 navigation     # App Navigation (Jetpack Compose Navigation)
 ┣ 📂 ui             # UI Theme, Components
 ┣ MainActivity.kt   # Entry point
 ┗ AndroidManifest.xml
```

---

## 📜 License  

This project is **free to use for personal and educational purposes**.  

- ✅ You may use, modify, and learn from this code.  
- ❌ You may **NOT re-upload, redistribute, or publish** this project as your own (on GitHub, Play Store, or elsewhere).  

If you’d like to contribute, please open a Pull Request instead of re-uploading.  

---

## 🤝 Contributing  

Contributions are welcome! 🚀  
- Fork the repo  
- Create a new branch (`feature/my-feature`)  
- Commit your changes  
- Open a Pull Request  

---

## ⭐ Support  

If you find this project useful, don’t forget to **star the repo** ⭐ on GitHub!  
