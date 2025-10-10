package be.howest.mobilesecurity

import androidx.compose.runtime.remember
import androidx.compose.ui.window.ComposeUIViewController
import be.howest.mobilesecurity.App
import be.howest.mobilesecurity.bookpedia.di.initKoin
import io.ktor.client.engine.darwin.Darwin

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) { App() }