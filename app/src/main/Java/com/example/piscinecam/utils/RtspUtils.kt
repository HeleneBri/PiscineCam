package com.example.piscinecam.utils

fun buildRtspUrl(ip: String, user: String, pass: String): String {
    return "rtsp://$user:$pass@$ip:554/stream"
}

fun testRtspConnection(url: String, onResult: (Boolean) -> Unit) {
    Thread {
        try {
            val connection = java.net.URL(url).openConnection()
            connection.connectTimeout = 3000
            connection.readTimeout = 3000
            connection.getInputStream().close()
            onResult(true)
        } catch (e: Exception) {
            onResult(false)
        }
    }.start()
}


