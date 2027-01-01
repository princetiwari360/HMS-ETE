# Hospital Management System

A Java Android project for practising patient registration, scheduling and billing with local SQLite storage. Use fictional records for demonstrations.

## Explore a patient visit

| Step | Android implementation |
| --- | --- |
| Register a patient | [AddPatientActivity](app/src/main/java/com/example/hmsete/AddPatientActivity.java) |
| Review saved patients | [PatientListActivity](app/src/main/java/com/example/hmsete/PatientListActivity.java) |
| Schedule a visit | [AddAppointmentActivity](app/src/main/java/com/example/hmsete/AddAppointmentActivity.java) |
| Prepare a bill | [BillingActivity](app/src/main/java/com/example/hmsete/BillingActivity.java) |

The [dashboard](app/src/main/java/com/example/hmsete/DashboardActivity.java) connects the screens. [DatabaseHelper](app/src/main/java/com/example/hmsete/DatabaseHelper.java) extends Android's SQLiteOpenHelper and defines the on-device data model.

## Run in Android Studio

1. Open the repository root and sync the Gradle project.
2. Install Android SDK Platform 36, as specified in the [app build configuration](app/build.gradle.kts).
3. Select an emulator or test device running API 24 or later and run the app module.
4. Create a demo account and add a fictional patient. Reopen the patient list to check persistence.

This is a learning project. Keep real patient data out of the app.
