# Parcel locker (Android, Kotlin)

Logs every decision for the recipients to an append-only file, with no images, and can purge by age.

## Decisions

**Everything runs on the device.** Opens the right locker for the person it was sent to, without a code. A phone at the locker bank should keep working when the network does not, and biometric images should not travel for a simple check.

**Liveness before the match.** A spoof should never get a similarity score to argue about.

**One thing per project.** `AuditLog` appends one JSON line per decision (time, person id, similarity, liveness, outcome) to the app's private storage, rotates the file by size, and offers `purgeOlderThan(days)`. Images are never written; the log stores numbers and ids only.

**Thresholds live in one file.** `Policy.kt`, because the right numbers depend on your cameras: 0.80 for matching and 0.55 for liveness are where I started.

**Lockers are outdoors, so glare and rain decide your accuracy. Keep a PIN fallback for those days.**

## Setup

- [ ] Download the Android SDK from the FaceOnLive repo (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and copy the aar files into `app/libs/`.
- [ ] You need a licence key. The machine code comes from `FaceSdk.machineCode(context)`; put the key you get back in `local.properties` as `face.license`.
- [ ] Sync Gradle in Android Studio (JDK 17).
- [ ] Deploy to a phone, not an emulator.
- [ ] Identify a few photos, then watch the history fill. *Purge* removes old entries.

## Credit and related

Face matching and liveness come from the FaceOnLive Android SDK, so the images never leave the phone: [Face-Recognition-SDK-Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android).

If a face check is only one step in your onboarding (ID scan, liveness, then match), the [idv-agent](https://github.com/faceonlive/idv-agent) repo chains those together on the server side.
