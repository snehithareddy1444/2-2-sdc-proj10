package com.example.experiment10
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val score = intent.getIntExtra("SCORE", 0)
        val total = intent.getIntExtra("TOTAL", 0)
        val time = intent.getStringExtra("TIME")

        findViewById<TextView>(R.id.resultText).text =
            "Score: $score / $total\nTime Taken: $time"
    }
}
