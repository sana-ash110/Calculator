# Calculator

A clean, modern Android calculator app built in Java with an iOS-inspired dark UI.

---

## Screenshots

<img width="354" height="755" alt="image" src="https://github.com/user-attachments/assets/ec746f2a-738f-43ce-b8ab-fff72d191c9a" />


---

## Features

- Basic arithmetic — addition, subtraction, multiplication, division
- Chained operations (e.g. `5 + 3 × 2 =`)
- Percentage (`%`) and sign toggle (`+/−`)
- Backspace to delete last digit
- Expression history shown above the result
- Divide-by-zero error handling
- Input capped at 12 digits to prevent overflow
- Smart number formatting — no unnecessary trailing decimals

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java |
| Min SDK | 24 (Android 7.0) |
| Target SDK | 35 |
| UI | XML Layouts + ConstraintLayout + GridLayout |
| Styling | Material Components |
| Build | Gradle (Kotlin DSL) |

---

## Project Structure

```
app/src/main/
├── java/com/example/calculator/
│   └── MainActivity.java        # All calculator logic
└── res/
    ├── layout/
    │   └── activity_main.xml    # UI layout
    └── values/
        ├── colors.xml           # Color palette
        ├── strings.xml          # App strings
        └── styles.xml           # Button & theme styles
```

---

## Getting Started

### Prerequisites
- Android Studio Hedgehog or newer
- JDK 11+

### Run the App
1. Clone or download this repository
2. Open the project in Android Studio
3. Let Gradle sync complete
4. Run on an emulator or physical device (API 24+)

### Font Setup (Optional)
The app uses `sans-serif-light` (system Roboto Light, no download needed).  
If you want to bundle the font locally instead:
1. Download **Roboto Light** from [fonts.google.com](https://fonts.google.com/specimen/Roboto)
2. Place `roboto_light.ttf` in `app/src/main/res/font/`
3. Replace `android:fontFamily="sans-serif-light"` with `@font/roboto_light` in `styles.xml` and `activity_main.xml`

---

## UI Design

The interface follows an iOS Calculator-inspired dark theme:

| Element | Color |
|---|---|
| Background | `#1C1C1E` (near-black) |
| Number buttons | `#2C2C2E` (dark gray) |
| Utility buttons | `#3A3A3C` (medium gray) |
| Operator / Equals | `#FF9F0A` (amber orange) |
| Result text | White, Roboto Light 58sp |
| Expression text | Gray, 18sp |

Buttons use a pill shape (`cornerRadius=50dp`) and Material ripple for press feedback.  
The layout is fully responsive — buttons scale proportionally on all screen sizes via `GridLayout` with `columnWeight` and `rowWeight`.

---

## How It Works

### State Variables

| Variable | Purpose |
|---|---|
| `currentInput` | Digits being typed right now |
| `firstOperand` | Left-hand side of the pending operation |
| `operator` | Active operator (`+`, `−`, `×`, `÷`) |
| `isOperatorClicked` | Prevents double-operator input |
| `isResultDisplayed` | Clears input on next digit after `=` |

### Operation Flow

```
User types:  8 → ÷ → 2 → =
             │    │   │   └─ compute(8, 2, "÷") → display 4
             │    │   └───── currentInput = "2"
             │    └───────── firstOperand = 8, operator = "÷"
             └────────────── currentInput = "8"
```

### Chained Operations
Pressing an operator when one is already pending computes the intermediate result first:
```
5 + 3 × ...  →  computes 5+3=8 first, then sets firstOperand=8, operator=×
```

### Error Handling
Division by zero sets the display to `"Can't divide by zero"` and resets all state.

---

## License

This project is open source and free to use for personal or academic purposes.
