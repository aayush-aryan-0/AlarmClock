# Java Alarm Clock

A simple **console-based Alarm Clock application written in Java**.
The program allows users to set an alarm time using the `HH:mm:ss` format and triggers a sound when the specified time is reached.

The application uses **Java's Date-Time API**, **multithreading**, and the **Java Sound API** to track time in real-time and play an alarm notification.

---

## Features

* Set alarm using `HH:mm:ss` time format
* Real-time clock countdown in the console
* Automatic adjustment to the **next day** if the time has already passed
* Alarm sound playback using `.wav` file
* Multithreaded alarm monitoring
* Simple console interaction to stop the alarm

---

## Technologies Used

* **Java**
* **Java Time API (`LocalDateTime`, `LocalTime`)**
* **Multithreading (`Runnable`, `Thread`)**
* **Java Sound API (`Clip`, `AudioInputStream`)**

---

## Project Structure

```
AlarmClock
│
├── Main.java
├── Alarm.java
└── resources
    └── alarm1.wav
```

---

## How It Works

1. The user enters an alarm time in `HH:mm:ss` format.
2. The program converts the input into a `LocalDateTime` object.
3. If the entered time has already passed today, the alarm is scheduled for the **next day**.
4. A separate thread continuously checks the current time.
5. When the alarm time is reached, a **sound is played**.
6. The user presses **ENTER** to stop the alarm.

---

## Installation

Clone the repository

```
git clone https://github.com/yourusername/java-alarm-clock.git
```

Navigate into the project

```
cd java-alarm-clock
```

Compile the program

```
javac AlarmClock/*.java
```

Run the program

```
java AlarmClock.Main
```

---

## Example

```
Enter time in (HH:mm:ss): 07:30:00
Alarm set for: 07:30
```

The console will display the running time until the alarm triggers.

```
07:29:55
07:29:56
07:29:57
```

When the alarm time is reached, the sound will play until the user presses **ENTER**.

---

## Future Improvements

* Multiple alarms
* GUI interface (JavaFX / Swing)
* Snooze functionality
* Alarm history
* Custom alarm sounds

---

