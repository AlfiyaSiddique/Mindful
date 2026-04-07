Mindful - Notes App (Roll No 68)

This Android app lets users create notes with images, view them, and receive periodic reminders. It includes accelerometer shake detection to show a quick notification when the device is shaken.

How to build

- Open the project in Android Studio.
- Let Gradle sync; dependencies include Compose, Coil, and standard AndroidX libraries.
- Build and run on a device (camera required for capture).

Key files

- MainActivity.kt - Compose UI, image capture/select, accelerometer handling, schedules periodic notifications via AlarmManager.
- data/NotesDbHelper.kt - SQLiteOpenHelper implementation for NotesDB_68 and table notes_68.
- NotificationReceiver.kt & NotificationHelper.kt - create and show notifications.
- ui/NoteViewModel.kt - ViewModel to interact with repository.

Notes

- Roll number: 68 → DB name `NotesDB_68`, table `notes_68` with extra field `note_type`.
- Notification text determined by roll%3 = 2 → "Check your notes and stay prepared".
