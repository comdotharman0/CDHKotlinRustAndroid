package com.cdh.kotlinrust

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val message = TextView(this).apply {
            text = "Tap the button to query the Rust core."
            textSize = 18f
        }
        val checkButton = Button(this).apply {
            text = "Check native core"
            setOnClickListener {
                message.text = try {
                    "Native core version: ${NativeBridge.coreVersion()}"
                } catch (error: UnsatisfiedLinkError) {
                    "Native library unavailable: ${error.message ?: error.javaClass.simpleName}"
                }
            }
        }

        setContentView(
            LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER
                setPadding(32, 32, 32, 32)
                addView(message)
                addView(checkButton)
            },
        )
    }
}
