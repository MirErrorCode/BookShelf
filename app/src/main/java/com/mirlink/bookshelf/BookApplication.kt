package com.mirlink.bookshelf

import android.app.Application
import com.mirlink.bookshelf.data.AppContainer
import com.mirlink.bookshelf.data.DefaultAppContainer

class BookApplication: Application() {
    lateinit var container: AppContainer
    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer()
    }
}