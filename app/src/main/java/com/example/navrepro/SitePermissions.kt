package com.example.navrepro

import java.io.Serializable

/**
 * A Serializable data class used as a navigation argument.
 * The Navigation Safe Args plugin will generate code that casts this
 * to Serializable?, triggering "No cast needed" warnings in Kotlin 2.3.
 */
data class SitePermissions(
    val origin: String,
    val camera: Int = 0,
    val microphone: Int = 0,
    val notification: Int = 0,
    val location: Int = 0,
) : Serializable
