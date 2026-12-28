package com.example.lab5_application
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var imageView: ImageView

    private val images = intArrayOf(
        R.drawable.image1,
        R.drawable.image2,
        R.drawable.image3,
        R.drawable.image4
    )

    private var imageIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        imageView = findViewById(R.id.imageView)
        val previousButton = findViewById<Button>(R.id.prevButton)
        val nextButton = findViewById<Button>(R.id.nextButton)

        // Exercise B: restore persistent index after app kill
        val prefs = getSharedPreferences("imagePrefs", MODE_PRIVATE)
        imageIndex = prefs.getInt("imageIndex", 0)

        // Exercise A: restore transient index after configuration change (rotation)
        if (savedInstanceState != null) {
            imageIndex = savedInstanceState.getInt("imageIndex", imageIndex)
        }

        imageIndex = imageIndex.coerceIn(0, images.lastIndex)
        updateImage()

        nextButton.setOnClickListener {
            imageIndex++
            if (imageIndex >= images.size) {
                imageIndex = 0
            }
            saveIndexToPrefs()
            updateImage()
        }

        previousButton.setOnClickListener {
            imageIndex--
            if (imageIndex < 0) {
                imageIndex = images.size - 1
            }
            saveIndexToPrefs()
            updateImage()
        }
    }

    private fun saveIndexToPrefs() {
        val prefs = getSharedPreferences("imagePrefs", MODE_PRIVATE)
        prefs.edit().putInt("imageIndex", imageIndex).apply()
    }

    private fun updateImage() {
        imageView.setImageResource(images[imageIndex])
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("imageIndex", imageIndex)
    }
}