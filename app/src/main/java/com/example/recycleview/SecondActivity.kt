package com.example.recycleview
import android.widget.*
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.recycleview.utils.Constants

class SecondActivity : AppCompatActivity() {
        private lateinit var titleText : TextView
        private lateinit var descriptionText : TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_second)
        titleText = findViewById(R.id.title)
        descriptionText = findViewById(R.id.description)

        val data = intent.extras
        data?.let {
            titleText.text = it.getString(Constants.Key_title)
            descriptionText.text = it.getString(Constants.Key_description)

        }



    }
}