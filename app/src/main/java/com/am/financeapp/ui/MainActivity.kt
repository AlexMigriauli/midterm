package com.am.financeapp.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.am.financeapp.R

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.am_activity_main)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.am_fragment_container, InputFragment())
                .commit()
        }
    }
}
