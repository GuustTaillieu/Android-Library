package be.howest.mobilesecurity

import androidx.compose.runtime.remember
import androidx.compose.ui.window.ComposeUIViewController
import be.howest.mobilesecurity.App
import io.ktor.client.engine.darwin.Darwin

fun MainViewController() = ComposeUIViewController { App(
    engine = remember { 
        Darwin.create()
    }
) }