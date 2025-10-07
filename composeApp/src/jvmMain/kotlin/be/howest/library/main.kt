package be.howest.library

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import be.howest.mobilesecurity.App

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Library",
    ) {
        App()
    }
}