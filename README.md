# Sudoku for Android

A Sudoku game built with Kotlin and Jetpack Compose. It generates its own puzzles and checks that each one has exactly one solution.

<!-- Add a screenshot or short GIF of the game screen here -->

## Features

- **Generated puzzles** at three difficulty levels: Easy, Medium, and Hard
- **Mistake highlighting:** a number that repeats in its row, column, or box turns red
- **Hints** that point to an incorrect cell first, then to an empty one
- **Timer and fastest times** for each difficulty, kept until the app closes
- **Restart** the current puzzle or start a new one at any time

## How it works

**Puzzle generation** (`Algorithm.kt`): a backtracking algorithm fills a complete 9x9 board using shuffled numbers. The app then removes cells one at a time. After each removal, it solves the board again and puts the number back if the puzzle no longer has exactly one solution.

The target is 35 empty cells on Easy, 45 on Medium, and 55 on Hard. Generation stops after 100 removal attempts, so a puzzle can end up with fewer empty cells than its target.

**App structure:** a `ViewModel` holds the game state in a `StateFlow`, and the Compose screens read from it. Navigation Compose handles movement between the six screens. The timer runs in a coroutine.

## Built with

Kotlin, Jetpack Compose, Material 3, Navigation Compose, ViewModel, StateFlow, and Coroutines

## Run it

1. Clone the repo and open it in Android Studio.
2. Let Gradle sync.
3. Run the `app` configuration on an emulator or device with Android 7.0 (API 24) or later.

## Credits

Built in 2024 as a two-person final project for a high school mobile app development course:

- Sai ([S5Racer](https://github.com/S5Racer)) designed the screens
- Ryan ([RyanKim17920](https://github.com/RyanKim17920)) built the algorithms
