package com.example.nearbyconnectionstest.connectivity

import android.content.Context
import com.google.android.gms.nearby.Nearby
import com.google.android.gms.nearby.connection.AdvertisingOptions
import com.google.android.gms.nearby.connection.ConnectionInfo
import com.google.android.gms.nearby.connection.ConnectionLifecycleCallback
import com.google.android.gms.nearby.connection.ConnectionResolution
import com.google.android.gms.nearby.connection.Strategy

class Advertiser(private val context: Context) {
    private val serviceID = "com.dprajzner.NearbyConnectionsTest"
    private val connectionLifecycleCallback = object : ConnectionLifecycleCallback() {
        override fun onConnectionInitiated(p0: String, p1: ConnectionInfo) {
            TODO("Not yet implemented")
        }

        override fun onConnectionResult(p0: String, p1: ConnectionResolution) {
            TODO("Not yet implemented")
        }

        override fun onDisconnected(p0: String) {
            TODO("Not yet implemented")
        }
    }

    fun startAdvertising() {
        val advertisingOptions = AdvertisingOptions.Builder().setStrategy(Strategy.P2P_STAR).build()

        Nearby.getConnectionsClient(context)
            .startAdvertising(
                "Android Advertiser",
                serviceID,
                connectionLifecycleCallback,
                advertisingOptions
            )
            .addOnSuccessListener { unused: Void? ->
                // ...
            }
            .addOnFailureListener { e: Exception ->
                // ...
            }
    }
}