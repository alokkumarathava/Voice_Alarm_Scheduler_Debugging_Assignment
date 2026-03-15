# 🔔 Android Voice Alarm Scheduler — Debugging Assignment

## Overview

This Android application allows users to create spoken reminders. Users can enter a reminder message, pick a date and time, and choose a repeat interval. When the scheduled time arrives, the app triggers an `AlarmManager` alarm that speaks the reminder aloud using Text-to-Speech (TTS).

### Features

- Enter a custom reminder message
- Select a date and time
- Choose a repeat type: **Once**, **Every 5 minutes**, **Daily**, **Weekly**, or **Monthly**
- Text-to-Speech playback when the alarm fires

### Tech Stack

| Layer | Technology |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose |
| Architecture | MVVM |
| Database | Room |
| DI | Hilt |
| Scheduling | AlarmManager |
| Events | BroadcastReceivers |

---

## Architecture

## Architecture
 
The project follows a layered architecture:
 
![Voice Alarm Scheduler App Architecture](application_architecture.png)

### System Flow

1. User creates a reminder in the UI.
2. Reminder is saved to the Room Database.
3. `AlarmScheduler` schedules the alarm via `AlarmManager`.
4. `ReminderAlarmReceiver` receives the broadcast when the alarm fires.
5. Text-to-Speech speaks the reminder message.
6. If the reminder is recurring, the next alarm is automatically rescheduled.

---

## Assignment Objective

This assignment evaluates your ability to:

- Debug an Android application across multiple layers
- Understand Android system components (`AlarmManager`, `PendingIntent`, `BroadcastReceiver`)
- Reason about architecture and data flow
- Identify logical and runtime issues
- Propose clean, well-reasoned fixes

> **Note:** The project intentionally contains several bugs across multiple layers. Your task is to identify, fix, and explain them.

---

## Tasks

### 1. Run the Application

Build and run the project. Observe its behavior and look for issues such as:

- Alarms not triggering
- Incorrect reminder scheduling
- Unexpected or broken behavior
- Incorrect data handling
- Crashes or runtime errors

### 2. Identify Bugs

Investigate all of the following layers for issues:

- **UI Layer** — Jetpack Compose screens and user interactions
- **ViewModel Layer** — Reminder creation logic, scheduling logic, and data flow
- **Alarm Layer** — `AlarmManager` scheduling, `PendingIntent` handling, alarm rescheduling
- **Broadcast Layer** — `ReminderAlarmReceiver` behavior
- **Data Layer** — Room DAO queries and database interactions
- **Manifest Layer** — Component registration and system permissions

### 3. Fix the Issues

Fix all identified bugs while maintaining good architectural practices. Your solution should:

- Maintain clean architecture
- Follow Android best practices
- Avoid introducing new issues
- Preserve all existing application functionality

---

## Deliverables

### 1. Fixed Source Code

Submit the updated project with all your fixes applied.

### 2. Bug Report

Provide a document listing each bug in the following format:

```markdown
**Bug #N**
- **File:** `FileName.kt`
- **Problem:** Description of the issue and why it is a problem.
- **Fix:** What you changed and why.
```

**Example:**

```markdown
**Bug #1**
- **File:** `AlarmScheduler.kt`
- **Problem:** All alarms shared the same `PendingIntent` request code, causing new alarms to silently overwrite existing ones.
- **Fix:** Used `reminderId` as the `requestCode` when creating the `PendingIntent` so each alarm gets a unique intent.
```

### 3. Reasoning

For each fix, explain your reasoning. We are evaluating your **thinking process**, not just the final solution — so be clear and thorough.

------

> We are interested in **how you think and approach problems**, not just the final code. Take your time, analyze the system carefully, and explain your reasoning clearly. Good luck!
