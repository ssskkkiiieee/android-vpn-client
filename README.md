# Android VPN Client

## Overview
This project is an Android VPN client built using Kotlin, featuring support for the VLESS protocol. It provides users with a seamless experience for connecting to VPN servers, managing subscriptions, and monitoring connection status.

## Features
- **VLESS Support**: Implements the VLESS protocol for secure and efficient VPN connections.
- **Subscription Links**: Allows users to manage and parse subscription links for easy server access.
- **Server List Display**: Presents a user-friendly interface to view available VPN servers along with their ping times.
- **Ping Functionality**: Includes utilities to ping servers and display connection status in real-time.
- **Retro Dark Theme**: The app features a retro aesthetic with a dark color palette, enhancing user experience during nighttime usage.

## Project Structure
The project is organized into several modules, each responsible for different aspects of the application:

- **MainActivity.kt**: Entry point of the application, setting up the Jetpack Compose UI.
- **Dependency Injection**: Managed through `AppModule.kt` for providing necessary instances.
- **Data Management**: Local preferences and database management handled in `PreferencesManager.kt` and `Database.kt`.
- **Networking**: VLESS connections and subscription management are handled in `VlessClient.kt` and `SubscriptionManager.kt`.
- **UI Components**: Composable components for screens and server information display.
- **Security**: Encryption and certificate management to ensure secure data handling.

## Setup Instructions
1. Clone the repository:
   ```
   git clone <repository-url>
   ```
2. Open the project in Android Studio.
3. Sync the Gradle files.
4. Configure any necessary permissions in `AndroidManifest.xml`.
5. Build and run the application on an Android device or emulator.

## Requirements
- Android Studio with Kotlin support.
- Minimum SDK version: 21 (Lollipop).
- Internet access for server connections.

## License
This project is licensed under the MIT License. See the LICENSE file for more details.