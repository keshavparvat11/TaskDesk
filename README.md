📌 TaskDesk – Productivity App

TaskDesk is a modern Android app built with Jetpack Compose that helps you stay productive by managing tasks and notes in one place. It also includes daily reset, feedback submission, and AdMob integration for monetization.

✨ Features

✅ Authentication – Secure login & signup with Firebase Authentication
✅ Task Management – Add, update, delete tasks in real time (Firebase Realtime Database)
✅ Daily Reset – Completed tasks automatically reset every new day
✅ Notes Management – Create and manage notes with Firestore (real-time sync)
✅ Feedback System – Send feedback directly to Firestore
✅ AdMob Integration – Banner/Interstitial ads with Google Mobile Ads SDK
✅ Jetpack Compose UI – Clean, reactive, and modern UI design
✅ MVVM Architecture – ViewModel + Repository + StateFlow pattern
✅ DataStore Preferences – Persist last reset date locally

🛠️ Tech Stack

Kotlin (2.0.21)

Jetpack Compose (Material 3, Navigation, StateFlow)

Firebase

Authentication

Firestore (for notes)

Realtime Database (for tasks)

Analytics

Google Mobile Ads SDK (AdMob)

Coroutines & Flow

DataStore (Preferences)

📂 Project Structure
com.example.taskdesk/
│
├── model/          # Data classes (Task, Note, etc.)
├── repository/     # Firebase Repositories (TaskRepository, NotesRepository)
├── viewModel/      # ViewModels (TaskViewModel, NotesViewModel, FeedbackViewModel)
├── navigation/     # AppNavigation (Compose Navigation graph)
├── ui/             # Composables for Tasks, Notes, Feedback, etc.
└── MainActivity.kt # Entry point

⚙️ Setup Instructions

Clone the repository

git clone https://github.com/keshavparvat11/TaskDesk.git
cd taskdesk


Add Firebase to the project

Create a Firebase project in the Firebase Console

Add an Android app with package name com.example.taskdesk

Download google-services.json and place it in:

app/google-services.json


Enable Firebase services

Authentication → Enable Email/Password

Firestore Database → Start in test mode (or set rules)

Realtime Database → Start in test mode (or set rules)

AdMob Setup

Replace the test App ID in AndroidManifest.xml with your own from AdMob Console

Build & Run

Open the project in Android Studio (latest version recommended)

Run on emulator or real device (min SDK 24)

📸 Screenshots

(You can add screenshots of your app here for better presentation!)

🚀 Future Improvements

Dark mode UI

Push notifications (Firebase Cloud Messaging)

Google Sign-In

Offline-first support with Room DB cache

🤝 Contributing

Contributions are welcome! If you’d like to improve TaskDesk:

Fork the repo

Create a new branch (feature/your-feature)

Commit changes

Push and open a PR

📜 License
This project is free to use for personal and educational purposes.

✅ You can use, modify, and learn from this code.

❌ You are not allowed to upload or redistribute this project as your own on GitHub, Play Store, or any other platform.

If you want to contribute or collaborate, please open a Pull Request instead of re-uploading.
