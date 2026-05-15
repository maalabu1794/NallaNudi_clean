# Nalla-Nudi — Android App

## Setup Instructions

### 1. Download the Noto Sans Kannada Font
The app uses **Noto Sans Kannada** for Kannada script rendering.

Steps:
1. Download `NotoSansKannada-Regular.ttf` from:
   https://fonts.google.com/noto/specimen/Noto+Sans+Kannada
2. Place the file at:
   `app/src/main/res/font/noto_sans_kannada_regular.ttf`

### 2. Open in Android Studio
1. Open **Android Studio** (Hedgehog or newer recommended)
2. Click **File → Open** and select the `NallaNudi` folder
3. Wait for Gradle sync to complete

### 3. Run on Device or Emulator
```bash
# From project root — run on connected device:
./gradlew installDebug

# Or build APK:
./gradlew assembleDebug
# APK will be at: app/build/outputs/apk/debug/app-debug.apk
```

### 4. Emulator Setup (if no physical device)
In Android Studio:
- Tools → Device Manager → Create Virtual Device
- Choose Pixel 6, API 34
- Run the app

## Project Structure
```
NallaNudi/
├── app/src/main/
│   ├── java/com/nallanudi/app/
│   │   ├── data/
│   │   │   ├── db/          # Room DB, DAO
│   │   │   ├── model/       # GlossaryTerm entity
│   │   │   └── repository/  # Repository pattern
│   │   ├── ui/
│   │   │   ├── home/        # Word of the Day screen
│   │   │   ├── search/      # Search + filter screen
│   │   │   ├── mylist/      # Saved words screen
│   │   │   └── flashcard/   # Flip card revision
│   │   └── utils/           # TTS, Prefs, Data seed
│   └── res/
│       ├── layout/          # XML layouts
│       ├── navigation/      # Nav graph
│       ├── drawable/        # Icons & backgrounds
│       └── values/          # Colors, strings, themes
```

## Features
- 🔍 Instant search (<200ms) via Room DB
- 📚 Subject filters: Science, Math, Commerce
- 🔊 TTS pronunciation (Android built-in)
- 📌 Save difficult words to My List
- 🃏 Flashcard revision with flip animation
- 📖 Word of the Day on home screen
- 100% offline — no internet required
