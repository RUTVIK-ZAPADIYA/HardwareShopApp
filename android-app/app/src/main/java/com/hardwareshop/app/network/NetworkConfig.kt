package com.hardwareshop.app.network

object NetworkConfig {
    // IMPORTANT: Update this IP address to your laptop's local IP address
    // You can find this by running 'ipconfig' on Windows or 'ifconfig' on Mac/Linux
    // Make sure your laptop and mobile devices are on the same WiFi network
    const val BASE_URL = "http://192.168.1.100:5000"
    
    // Alternative: You can also use your laptop's hostname if available
    // const val BASE_URL = "http://YOUR_LAPTOP_HOSTNAME:5000"
    
    // API Endpoints
    const val PRODUCTS_ENDPOINT = "/products"
    const val SEARCH_ENDPOINT = "/products/search"
    const val STATS_ENDPOINT = "/stats"
    
    // Connection timeout (in seconds)
    const val CONNECTION_TIMEOUT = 30L
    const val READ_TIMEOUT = 30L
    
    // Retry configuration
    const val MAX_RETRIES = 3
    const val RETRY_DELAY = 1000L // 1 second
}
