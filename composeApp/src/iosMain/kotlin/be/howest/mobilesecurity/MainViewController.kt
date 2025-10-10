package be.howest.mobilesecurity

import androidx.compose.ui.window.ComposeUIViewController
import be.howest.mobilesecurity.bookpedia.app.App
import be.howest.mobilesecurity.bookpedia.di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) { App() }