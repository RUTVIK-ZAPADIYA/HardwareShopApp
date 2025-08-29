# Hardware Shop Management System

A complete solution for managing hardware shop inventory with multiple mobile devices and a central laptop server.

## Architecture

- **Android App**: Runs on mobile devices for adding/viewing products
- **Local Server**: Python Flask server running on laptop
- **Database**: SQLite database for storing product information
- **Network**: Local network communication between devices

## Features

- Add products with details (name, price, quantity, category)
- Real-time sync between multiple mobile devices
- Access data from both mobile apps and laptop
- Offline capability with sync when network available
- Product search and filtering
- Inventory management

## Setup Instructions

### 1. Start the Laptop Server
```bash
cd server
pip install -r requirements.txt
python app.py
```

### 2. Build and Install Android App
- Open project in Android Studio
- Update server IP address in `NetworkConfig.java`
- Build and install on mobile devices
- Ensure all devices are on the same WiFi network

### 3. Network Configuration
- Server runs on laptop's local IP (e.g., 192.168.1.100:5000)
- Mobile apps connect to this IP address
- All devices must be on the same local network

## File Structure

```
HardwareShopApp/
├── android-app/          # Android application
├── server/               # Python Flask server
├── database/             # Database files
└── README.md            # This file
```

## Requirements

- Android Studio
- Python 3.7+
- All devices on same WiFi network
- Laptop IP address accessible from mobile devices
