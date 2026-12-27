# Zentask

A small, calm task manager for Android, built with Kotlin and Jetpack Compose.
Tasks are stored on the phone in a Room database. There is no account and no server.

## Features

- Add a task with a title, a description and a due date
- See tasks grouped by due date, with Today, Tomorrow and Yesterday labels
- Edit or remove a task from the Manage tab
- Clear all tasks from Settings
- Light and dark themes that follow the system setting

The Notifications switch in Settings is a placeholder. The app does not send reminders yet.

## Tech stack

- Kotlin, Jetpack Compose, Material 3
- MVVM: `ViewModel`, `StateFlow` and a repository layer
- Room with KSP
- Navigation Compose

## Build

Requirements: a recent Android Studio, or JDK 21 and the Android SDK (platform 36.1).
The app runs on Android 7.0 (API 24) and later.

```sh
./gradlew assembleDebug
```

The APK is written to `app/build/outputs/apk/debug/`.

## Project layout

```
app/src/main/java/com/example/zentask/
  data/local/         Room database, DAO and entity
  data/repository/    Repository interface and implementation
  ui/navigation/      Routes and bottom navigation items
  ui/screens/         Tasks, Manage and Settings screens
  ui/theme/           Colours, type and theme
  ui/viewmodel/       TaskViewModel
```
