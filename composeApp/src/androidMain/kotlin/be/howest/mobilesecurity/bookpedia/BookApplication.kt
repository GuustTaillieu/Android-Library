package be.howest.mobilesecurity.bookpedia

import android.app.Application
import be.howest.mobilesecurity.bookpedia.di.initKoin
import org.koin.android.ext.koin.androidContext

class BookApplication: Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin{
            androidContext(this@BookApplication)
        }
    }
}