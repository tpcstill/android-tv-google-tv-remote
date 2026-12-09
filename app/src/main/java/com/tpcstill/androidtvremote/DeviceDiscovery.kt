package com.tpcstill.androidtvremote

import android.content.Context
import android.net.nsd.NsdManager
import android.net.nsd.NsdServiceInfo
import android.util.Log

/**
 * Discovers devices advertising _androidtvremote2._tcp.local
 * (Android TV / Google TV Remote Service).
 *
 * Call startDiscovery() when the app opens or user requests refresh.
 * Results arrive via onServiceFound.
 */
class DeviceDiscovery(private val context: Context) {
    private val nsdManager = context.getSystemService(Context.NSD_SERVICE) as NsdManager
    private val serviceType = "_androidtvremote2._tcp."

    private val discoveryListener = object : NsdManager.DiscoveryListener {
        override fun onDiscoveryStarted(regType: String) {
            Log.d("DeviceDiscovery", "Discovery started")
        }

        override fun onServiceFound(service: NsdServiceInfo) {
            Log.d("DeviceDiscovery", "Found: ${service.serviceName} at ${service.host}")
            // TODO: Resolve service, save to list, update UI dropdown
            // After resolve: store name + host (IP) + port
        }

        override fun onServiceLost(service: NsdServiceInfo) {
            Log.d("DeviceDiscovery", "Lost: ${service.serviceName}")
        }

        override fun onDiscoveryStopped(serviceType: String) {}
        override fun onStartDiscoveryFailed(serviceType: String, errorCode: Int) {
            Log.e("DeviceDiscovery", "Start failed: $errorCode")
        }
        override fun onStopDiscoveryFailed(serviceType: String, errorCode: Int) {}
    }

    fun startDiscovery() {
        nsdManager.discoverServices(serviceType, NsdManager.PROTOCOL_DNS_SD, discoveryListener)
    }

    fun stopDiscovery() {
        try {
            nsdManager.stopServiceDiscovery(discoveryListener)
        } catch (e: Exception) {
            // already stopped
        }
    }
}
