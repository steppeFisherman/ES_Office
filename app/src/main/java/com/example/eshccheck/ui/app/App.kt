package com.example.eshccheck.ui.app

import android.app.Application
import com.example.eshccheck.utils.firebase.UsersService
import com.google.firebase.database.ktx.database
import com.google.firebase.ktx.Firebase
import com.google.firebase.storage.FirebaseStorage
import com.google.firebase.storage.ktx.storage
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class App : Application() {

    val usersService = UsersService()

    override fun onCreate() {
        super.onCreate()
        Firebase.database.setPersistenceEnabled(true)
        Firebase.storage
    }
}
