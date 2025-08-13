package com.example.locationapp

import com.google.firebase.firestore.GeoPoint

data class User(
    val name: String = "",
    val email: String = "",
    // You can add val location: GeoPoint? = null later
    val location: GeoPoint = GeoPoint(0.0, 0.0)
)