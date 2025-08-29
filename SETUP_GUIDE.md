# 🚀 Hardware Shop Management System - Setup Guide

This guide will help you set up the complete hardware shop management system with multiple mobile devices and a laptop server.

## 📋 Prerequisites

- **Laptop**: Windows/Mac/Linux with Python 3.7+
- **Mobile Devices**: Android phones/tablets (minimum Android 6.0)
- **Network**: All devices must be on the same WiFi network
- **Software**: Android Studio (for building the app)

## 🖥️ Step 1: Set Up the Laptop Server

### 1.1 Install Python Dependencies
```bash
cd HardwareShopApp/server
pip install -r requirements.txt
```

### 1.2 Find Your Laptop's IP Address

**Windows:**
```cmd
ipconfig
```
Look for "IPv4 Address" under your WiFi adapter (usually starts with 192.168.x.x)

**Mac/Linux:**
```bash
ifconfig
# or
ip addr show
```

### 1.3 Start the Server
```bash
cd HardwareShopApp/server
python app.py
```

The server will start and show your local IP address. Note this IP address!

### 1.4 Test the Server
Open your web browser and go to:
- `http://localhost:5000` (from laptop)
- `http://YOUR_IP_ADDRESS:5000` (from other devices on the same network)

You should see the API endpoints listed.

## 📱 Step 2: Set Up the Android App

### 2.1 Open Project in Android Studio
1. Open Android Studio
2. Select "Open an existing Android Studio project"
3. Navigate to `HardwareShopApp/android-app` and open it

### 2.2 Update Server IP Address
1. Open `app/src/main/java/com/hardwareshop/app/network/NetworkConfig.kt`
2. Change the `BASE_URL` to your laptop's IP address:
   ```kotlin
   const val BASE_URL = "http://YOUR_IP_ADDRESS:5000"
   ```
   Replace `YOUR_IP_ADDRESS` with the actual IP from Step 1.2

### 2.3 Build and Install
1. Connect your Android device via USB
2. Enable "Developer Options" and "USB Debugging" on your device
3. Click "Run" in Android Studio
4. Select your device and install the app

### 2.4 Repeat for Additional Devices
- Install the same app on all mobile devices you want to use
- Make sure all devices are on the same WiFi network as your laptop

## 🌐 Step 3: Access from Laptop Web Interface

### 3.1 Open Web Interface
1. Open the file `HardwareShopApp/web-interface/index.html` in your web browser
2. The interface will automatically connect to your local server
3. You can now view, add, edit, and delete products from your laptop

## 🔧 Step 4: Testing the System

### 4.1 Test Mobile App
1. Open the app on your mobile device
2. Tap the + button to add a new product
3. Fill in product details and save
4. The product should appear in the list

### 4.2 Test Web Interface
1. Refresh the web interface on your laptop
2. You should see the product you added from the mobile app
3. Try adding a product from the web interface
4. Check if it appears on the mobile app

### 4.3 Test Multiple Devices
1. Add products from different mobile devices simultaneously
2. All devices should see the updates in real-time
3. The web interface should also reflect all changes

## 📊 Features Available

### Mobile App Features
- ✅ Add new products
- ✅ View all products
- ✅ Real-time sync with server
- ✅ Product categories and search
- ✅ Inventory management
- ✅ Beautiful Material Design UI

### Web Interface Features
- ✅ View all products in a table format
- ✅ Add products from laptop
- ✅ Delete products
- ✅ Search and filter products
- ✅ Real-time statistics
- ✅ Responsive design

### Server Features
- ✅ RESTful API
- ✅ SQLite database
- ✅ CORS enabled for cross-origin requests
- ✅ Error handling and validation
- ✅ Automatic database creation

## 🚨 Troubleshooting

### Common Issues

**1. "Connection refused" error on mobile app**
- Check if the server is running on your laptop
- Verify the IP address in `NetworkConfig.kt`
- Ensure all devices are on the same WiFi network

**2. "Network error" on mobile app**
- Check your laptop's firewall settings
- Make sure port 5000 is not blocked
- Try disabling Windows Defender temporarily

**3. App crashes on startup**
- Check Android Studio logs for errors
- Ensure all dependencies are properly synced
- Try cleaning and rebuilding the project

**4. Products not syncing between devices**
- Check server logs for errors
- Verify database file permissions
- Restart the server

### Network Configuration Tips

**Windows Firewall:**
1. Open Windows Defender Firewall
2. Click "Allow an app through firewall"
3. Add Python and allow it on private networks

**Router Settings:**
- Ensure all devices are on the same network segment
- Check if your router blocks local device communication

## 🔄 Real-time Sync How It Works

1. **Mobile App** → **Server**: Sends product data via HTTP POST
2. **Server** → **Database**: Stores product in SQLite database
3. **Server** → **All Clients**: When any client requests data, gets latest from database
4. **Sync**: All devices get updated data on refresh or app restart

## 📱 Using Multiple Mobile Devices

1. **Install the app** on all devices using the same APK
2. **Same network**: Ensure all devices connect to the same WiFi
3. **Simultaneous use**: Multiple users can add products at the same time
4. **Real-time updates**: Refresh the app to see latest changes

## 🎯 Best Practices

1. **Regular backups**: The database file is in `server/hardware_shop.db`
2. **Network stability**: Use a stable WiFi connection
3. **Device management**: Keep track of which devices have the app installed
4. **Data validation**: Always verify product information before saving

## 🆘 Support

If you encounter issues:

1. Check the server console for error messages
2. Verify network connectivity between devices
3. Ensure all IP addresses are correct
4. Check if the database file has proper permissions

## 🎉 Success!

Once everything is working:
- ✅ Mobile devices can add products
- ✅ Laptop web interface shows all data
- ✅ Real-time sync between all devices
- ✅ Professional inventory management system

Your hardware shop now has a modern, efficient inventory management system that works seamlessly across multiple devices! 🎊
