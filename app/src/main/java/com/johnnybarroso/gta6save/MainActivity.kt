package com.johnnybarroso.gta6save

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

/** UI shell only; conversion stays disabled until the Rust engine is ported and tested. */
class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(TextView(this).apply {
            text = "GTA6 Save Android\n\nPorting in progress.\nConversion engine not connected."
            textSize = 18f
            setPadding(32, 48, 32, 32)
        })
    }
}