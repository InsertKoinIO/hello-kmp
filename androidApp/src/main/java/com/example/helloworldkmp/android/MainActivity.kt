package com.example.helloworldkmp.android

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.helloworldkmp.ClickCounter
import org.koin.android.ext.android.inject

class MainActivity : AppCompatActivity() {

    private val presenter: GreetPresenter by inject()
    private val clicker: ClickCounter by inject()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<TextView>(R.id.text_view).run {
            text = presenter.print()
        }

        findViewById<Button>(R.id.button)?.run {
            text = clicker.getText()
            setOnClickListener {
                clicker.increment()
                text = clicker.getText()
            }
        }
    }
}
