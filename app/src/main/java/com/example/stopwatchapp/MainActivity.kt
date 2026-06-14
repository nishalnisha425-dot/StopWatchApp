package com.example.stopwatchapp

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var tvTimer: TextView
    private lateinit var btnStart: Button
    private lateinit var btnPause: Button
    private lateinit var btnReset: Button

    private var time = 0L
    private var running = false

    private val handler = Handler(Looper.getMainLooper())

    private val updateTimer = object : Runnable {
        override fun run() {
            if (running) {

                time += 10

                val minutes = (time / 60000).toInt()
                val seconds = ((time % 60000) / 1000).toInt()
                val milliseconds = (time % 1000).toInt()

                tvTimer.text = String.format(
                    "%02d:%02d:%03d",
                    minutes,
                    seconds,
                    milliseconds
                )

                handler.postDelayed(this, 10)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvTimer = findViewById(R.id.tvTimer)
        btnStart = findViewById(R.id.btnStart)
        btnPause = findViewById(R.id.btnPause)
        btnReset = findViewById(R.id.btnReset)

        btnStart.setOnClickListener {
            if (!running) {
                running = true
                handler.post(updateTimer)
            }
        }

        btnPause.setOnClickListener {
            running = false
        }

        btnReset.setOnClickListener {
            running = false
            time = 0
            tvTimer.text = "00:00:000"
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        handler.removeCallbacks(updateTimer)
    }
}