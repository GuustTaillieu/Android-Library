package be.howest.mobilesecurity

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import be.howest.mobilesecurity.bookpedia.app.App
import be.howest.mobilesecurity.bookpedia.di.initKoin

fun main() {
    initKoin()
    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "Library",
        ) {
            App()
        }
    }}