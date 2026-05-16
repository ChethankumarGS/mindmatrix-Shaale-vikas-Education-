# Shaale-Vikas Education App

## Project Overview

Shaale-Vikas is an Android application that serves as a "School-Alumni Bridge" - a transparency tool for school development. It enables alumni to view their school's infrastructure needs, contribute funds or items, and see the impact of their donations through before/after photos.

## Features

### 1. **Needs Dashboard**
- View all school infrastructure repair needs
- See cost estimates for each need
- Track collection progress for each item
- Real-time updates from Firebase

### 2. **Progress Tracking**
- Overall progress bar showing percentage of funds collected
- Individual progress bars for each need
- Real-time updates

### 3. **Donor Hall of Fame**
- Display list of all donors
- Show items/amounts donated
- Horizontal scrolling view

### 4. **Impact Photos**
- Before and after photos of completed work
- Date-wise organization
- Image gallery view with descriptions

### 5. **Admin Panel**
- Editable by school administrators
- Add new needs to the dashboard
- Delete needs when completed
- Easy-to-use form interface

### 6. **Pledge System**
- Alumni can make simulated pledges (no real money involved)
- Records commitment without actual transactions

## Technical Stack

- **Language**: Java
- **Framework**: Android (API 24+)
- **Database**: Firebase Realtime Database
- **Storage**: Firebase Cloud Storage
- **Image Loading**: Glide
- **UI Components**: RecyclerView, CardViews, ProgressBars

## Project Structure

```
mindmatrix-Shaale-vikas-Education/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/mindmatrix/shaalevikalseducation/
│   │   │   │   ├── MainActivity.java           # Main activity with dashboard
│   │   │   │   ├── AdminPanelActivity.java     # Admin panel for managing needs
│   │   │   │   ├── ImpactPhotosActivity.java   # Impact photos gallery
│   │   │   │   ├── Need.java                   # Need model class
│   │   │   │   ├── Donor.java                  # Donor model class
│   │   │   │   ├── ImpactPhoto.java            # Impact photo model class
│   │   │   │   ├── NeedsAdapter.java           # RecyclerView adapter for needs
│   │   │   │   ├── DonorAdapter.java           # RecyclerView adapter for donors
│   │   │   │   ├── AdminNeedsAdapter.java      # Admin panel adapter
│   │   │   │   └── ImpactPhotoAdapter.java     # Impact photos adapter
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   │   ├── activity_main.xml
│   │   │   │   │   ├── activity_admin_panel.xml
│   │   │   │   │   ├── activity_impact_photos.xml
│   │   │   │   │   ├── item_need.xml
│   │   │   │   │   ├── item_donor.xml
│   │   │   │   │   ├── item_admin_need.xml
│   │   │   │   │   └── item_impact_photo.xml
│   │   │   │   └── values/
│   │   │   │       ├── colors.xml
│   │   │   │       ├── strings.xml
│   │   │   │       └── styles.xml
│   │   │   └── AndroidManifest.xml
│   ├── build.gradle
│   ├── google-services.json
│   └── proguard-rules.pro
├── build.gradle
├── settings.gradle
└── README.md
```

## Firebase Setup

1. Create a Firebase project at [Firebase Console](https://console.firebase.google.com)
2. Add Android app to your Firebase project
3. Download `google-services.json` and place it in the `app/` directory
4. Enable Firebase Realtime Database and Cloud Storage in Firebase console

## Firebase Database Structure

```json
{
  "needs": {
    "need_id_1": {
      "id": "need_id_1",
      "title": "Roof Repair",
      "description": "School roof needs urgent repair",
      "costEstimate": 50000,
      "collectedAmount": 30000,
      "status": "In Progress"
    }
  },
  "donors": {
    "donor_id_1": {
      "id": "donor_id_1",
      "name": "John Doe",
      "amount": 10000,
      "itemDonated": "Roof Material"
    }
  },
  "progress": 60,
  "impactPhotos": {
    "photo_id_1": {
      "id": "photo_id_1",
      "title": "Classroom Renovation",
      "beforeUrl": "gs://...",
      "afterUrl": "gs://...",
      "date": "2024-05-15",
      "description": "Classroom renovation completed"
    }
  }
}
```

## Installation & Setup

### Prerequisites
- Android Studio Giraffe or later
- JDK 11 or higher
- Android SDK 24+

### Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/ChethankumarGS/mindmatrix-Shaale-vikas-Education-.git
   cd mindmatrix-Shaale-vikas-Education-
   ```

2. **Add Firebase Configuration**
   - Download `google-services.json` from Firebase Console
   - Place it in `app/` directory

3. **Open in Android Studio**
   - File → Open → Select project directory

4. **Build the project**
   - Build → Make Project

5. **Run the app**
   - Run → Run 'app'

## Usage

### For Users
1. **View Needs**: See all school infrastructure needs with cost estimates
2. **Make a Pledge**: Click "Make a Pledge" button to record your commitment
3. **View Donors**: See the donor hall of fame
4. **View Impact**: Check before/after photos of completed projects

### For Administrators
1. **Navigate to Admin Panel**: Click "Admin Panel" button from main screen
2. **Add Needs**: Fill in the form and click "Add Need"
3. **Delete Needs**: Click "Delete" on completed needs
4. **View Progress**: Monitor collection progress in real-time

## Success Criteria ✓

- ✓ Needs Dashboard is easily editable by Admin
- ✓ Pledge button simulates commitment without real money
- ✓ Professional and inspiring UI with progress tracking
- ✓ Real-time Firebase integration for data updates
- ✓ Before/After photo gallery for impact visibility

## Future Enhancements

- Photo upload functionality with Firebase Storage
- Payment gateway integration (optional)
- User authentication with email verification
- Notification system for fund updates
- Social sharing of impact photos
- Multi-language support
- Offline mode with data sync

## Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Support

For support, email support@shaaleviks.com or open an issue on GitHub.

## Authors

- **MindMatrix VTU Internship Program**
- Developed for transparent school development through alumni engagement

---

**Made with ❤️ for school development and alumni engagement**