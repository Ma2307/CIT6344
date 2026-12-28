package com.example.myapplication

import android.animation.ObjectAnimator
import android.os.Bundle
import android.view.animation.LinearInterpolator
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var runnerImage: ImageView
    private lateinit var btnRun: Button
    private lateinit var btnStop: Button

    private var runnerAnimator: ObjectAnimator? = null
    private var isRunning = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        runnerImage = findViewById(R.id.runnerImage)
        btnRun = findViewById(R.id.btnRun)
        btnStop = findViewById(R.id.btnStop)

        btnRun.setOnClickListener {
            startRunner()
        }

        btnStop.setOnClickListener {
            stopRunner()
        }
    }

    private fun startRunner() {
        if (isRunning) return

        runnerAnimator = ObjectAnimator.ofFloat(
            runnerImage,
            "rotation",
            0f,
            360f
        ).apply {
            duration = 800
            repeatCount = ObjectAnimator.INFINITE
            interpolator = LinearInterpolator()
            start()
        }

        isRunning = true
    }

    private fun stopRunner() {
        runnerAnimator?.cancel()
        runnerImage.rotation = 0f
        isRunning = false
    }
}
