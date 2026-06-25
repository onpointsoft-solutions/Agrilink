# AgriLink - Smart Tractor Hiring & Agricultural Service Management

A production-ready Android application connecting farmers with tractor owners across Kenya.

---

## Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Kotlin |
| UI | XML Layouts + Material Design 3 |
| Architecture | MVVM + Repository Pattern |
| Authentication | Firebase Authentication |
| Database | Firebase Realtime Database |
| Storage | Firebase Cloud Storage |
| Push Notifications | Firebase Cloud Messaging (FCM) |
| Maps | Google Maps API |
| Image Loading | Glide |
| Async | Kotlin Coroutines + Flow + LiveData |

---

## Project Structure

```
app/
├── activities/          # All Activity classes
├── fragments/
│   ├── farmer/          # Farmer-specific fragments
│   ├── owner/           # Owner-specific fragments
│   ├── admin/           # Admin fragments
│   └── shared/          # Shared fragments (Notifications, Profile)
├── viewmodels/          # MVVM ViewModels
├── repositories/        # Firebase data layer
├── models/              # Kotlin data classes
├── adapters/            # RecyclerView adapters
├── notifications/       # FCM Service
├── utils/               # Extensions, Constants, Validation
└── AgriLinkApp.kt       # Application class
```

---

## Setup Instructions

### 1. Firebase Setup

1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Create a new project named **AgriLink**
3. Add an Android app:
   - Package name: `com.agrilink.app`
4. Download `google-services.json` → place in `app/` folder
5. Enable the following services:
   - **Authentication** → Email/Password
   - **Realtime Database** → Create in your region
   - **Cloud Storage** → Default rules
   - **Cloud Messaging** → No setup required

### 2. Firebase Realtime Database Rules

Paste the contents of `firebase/database.rules.json` into the Firebase Console → Realtime Database → Rules.

### 3. Firebase Storage Rules

Paste the contents of `firebase/storage.rules` into the Firebase Console → Storage → Rules.

### 4. Google Maps API Key

1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Enable **Maps SDK for Android**
3. Create an API key restricted to your app's package name
4. Replace `YOUR_GOOGLE_MAPS_API_KEY` in `res/values/strings.xml`

### 5. Build the Project

```bash
# Sync Gradle
./gradlew sync

# Build debug APK
./gradlew assembleDebug

# Run on device/emulator
./gradlew installDebug
```

---

## User Roles

| Role | Capabilities |
|------|-------------|
| **Farmer** | Browse tractors, Submit bookings, Track status, Rate services, Chat |
| **Owner** | Manage tractors, Accept/reject bookings, Start/complete jobs, View earnings |
| **Admin** | Manage all users, View all tractors & bookings, Suspend accounts |

---

## Booking Status Flow

```
PENDING → ACCEPTED → ASSIGNED → IN_PROGRESS → COMPLETED → RATED
              ↓                                    ↓
           REJECTED                           CANCELLED
```

---

## Database Structure (Firebase Realtime DB)

```json
{
  "Users": { "<uid>": { ...userProfile } },
  "Farmers": { "<uid>": { ...farmerProfile } },
  "Owners": { "<uid>": { ...ownerProfile } },
  "Tractors": { "<tractorId>": { ...tractorData } },
  "Bookings": { "<bookingId>": { ...bookingData } },
  "Notifications": { "<userId>": { "<notifId>": { ...notif } } },
  "Reviews": { "<reviewId>": { ...reviewData } },
  "Chats": { "<chatId>": { "messages": { "<msgId>": {...} } } },
  "ChatRooms": { "<chatId>": { ...roomMeta } },
  "Favorites": { "<userId>": { "<tractorId>": true } },
  "Settings": { ...appSettings }
}
```

---

## Storage Structure

```
Firebase Storage/
├── profile_images/<uid>.jpg
├── tractor_images/<tractorId>.jpg
├── chat_images/<imageId>
└── documents/<docId>
```

---

## Key Features

- ✅ Email Authentication + Verification
- ✅ Role-based access (Farmer / Owner / Admin)
- ✅ Real-time booking status updates via Firebase streams
- ✅ Push notifications via FCM
- ✅ In-app notification center
- ✅ Real-time chat between farmer and owner
- ✅ Tractor search & filtering (county, type, price, rating)
- ✅ Profile image upload to Firebase Storage
- ✅ Star ratings & reviews with automatic average calculation
- ✅ Favorite tractors
- ✅ Google Maps integration for farm/tractor location
- ✅ Offline support via Firebase persistence
- ✅ Material Design 3 UI with dark mode
- ✅ Secure Firebase rules (role-based)
- ✅ MVVM + Repository architecture

---

## Notes

- Add Roboto font files (`roboto_regular.ttf`, `roboto_bold.ttf`) to `res/font/` or use system fonts
- Add drawable resources: `ic_agrilink_logo`, `placeholder_tractor`, `onboarding_1/2/3`, and all icon drawables (`ic_home`, `ic_person`, `ic_tractor`, `ic_notification`, etc.)
- For production: enable Firebase App Check for security
- For production: configure FCM server key for backend push notification sending
