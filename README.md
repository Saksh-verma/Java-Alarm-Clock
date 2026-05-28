# Java Alarm Clock

A simple multithreaded alarm clock application built using Java.

## Features

* Set alarm using HH:MM:SS format
* Real-time clock display
* Alarm sound support using WAV files
* Stop alarm by pressing Enter
* Input validation and exception handling
* Exit option for users

## Technologies Used

* Java
* Multithreading
* Java Time API
* Java Sound API

## Project Structure

```text
src/
 ├── Main.java
 └── AlarmClock.java

alarm.wav
README.md
```

## How to Run

1. Compile Java files

```bash
javac Main.java AlarmClock.java
```

2. Run application

```bash
java Main
```

## Sample Output

```text
Enter an alarm time (HH:MM:SS): 18:30:00
Alarm set for 18:30
```

## Future Improvements

* GUI using JavaFX
* Multiple alarms
* Snooze feature
* Custom alarm tones
* Notifications
