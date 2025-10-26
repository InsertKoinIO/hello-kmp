package com.example.helloworldkmp

import org.koin.core.annotation.Singleton

@Singleton
class ClickCounter {

    private var clicks = 0

    fun increment() {
        clicks = clicks + 1
    }

    fun getText(): String {
        return "Clicked $clicks times"
    }
}