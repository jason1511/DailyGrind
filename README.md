# Daily Grind

Daily Grind is an Android faith-building prototype that turns a seven-day devotional journey into a small progression loop. Each day, the player reads a passage summary, explores a short explanation, writes a private reflection, and earns progress toward completing the journey.

## Prototype status

The current version is a functional vertical slice. It demonstrates the complete daily loop:

1. Read the day's lesson.
2. Review its explanation.
3. Write a personal reflection.
4. Complete the day and receive a reward.
5. Return home with updated progress.
6. Review saved entries in the reflection journal.

Player progress and reflections are stored locally on the device with Android DataStore.

## Features

- Seven prototype devotional lessons
- Reading, explanation, reflection, and reward screens
- XP, coins, streak, and journey progress
- Persistent on-device progress
- Private reflection journal
- Android back-navigation handling
- Jetpack Compose previews for UI development
- Material 3 interface

## Technology

- Kotlin
- Jetpack Compose
- Material 3
- Android DataStore Preferences
- Gradle version catalogue
- Minimum Android version: Android 8.0 (API 26)

## Getting started

### Requirements

- Android Studio
- JDK 17 or the JDK bundled with Android Studio
- Android SDK 36
- An Android emulator or physical device running Android 8.0 or newer

### Run the project

```bash
git clone https://github.com/jason1511/DailyGrind.git
cd DailyGrind
```

Open the project in Android Studio, allow Gradle to sync, then run the `app` configuration on an emulator or connected Android device.

No API key, account, or network connection is required.

## Project structure

```text
app/src/main/java/com/jason0977/dailygrind/
├── data/       Lesson content and local progress storage
├── model/      Lesson and player-progress models
├── ui/         App navigation and Compose UI
│   ├── screens/
│   └── theme/
└── MainActivity.kt
```

## Player progression

Each newly completed lesson currently awards:

- 100 XP
- 25 coins
- One additional streak point

A lesson cannot award its reward more than once. The current streak is prototype behaviour and does not yet check calendar dates.

## Character artwork

The current home screen uses an emoji placeholder. The planned prototype character artwork is [Kenney's Toon Characters](https://www.kenney.nl/assets/toon-characters).

The pack contains 270 2D character and pose files and is released under [Creative Commons CC0 1.0](https://creativecommons.org/publicdomain/zero/1.0/). Attribution is not required, but Kenney is credited here as the asset creator.

Planned progression states:

| Journey progress | Character state |
| --- | --- |
| 0 completed days | Tired Beginner |
| 1–2 completed days | Taking the First Steps |
| 3–4 completed days | Growing in Strength |
| 5–6 completed days | Steady and Confident |
| 7 completed days | Journey Complete |

The final asset files have not yet been added to the repository.

## Current limitations

- The streak increases per newly completed lesson, not per calendar day.
- Lesson passages are prototype summaries rather than full Bible translations.
- Progress is stored only on the device and has no account sync.
- Reflections may be included in Android backup or device transfer while app backup remains enabled.
- The home screen still uses placeholder character artwork.
- Automated tests have not yet been added.

## Roadmap

- [ ] Add the CC0 character artwork and progression states
- [ ] Make the home screen scroll safely on smaller devices
- [ ] Replace the prototype streak with date-aware streak logic
- [ ] Exclude private reflections from cloud backup
- [ ] Add unit tests for progress and persistence
- [ ] Add screenshots to this README
- [ ] Improve the reward animation and character transformation
- [ ] Review lesson wording and Scripture licensing before release

## Privacy

Daily Grind does not currently require an account or send reflection text to a server. Progress and journal entries are saved using Android DataStore on the user's device. Backup handling still needs to be tightened before the app can make a strict device-only privacy promise.

## Project stage

This repository is an early prototype intended for learning, demonstration, and user feedback. It is not yet a production release.
