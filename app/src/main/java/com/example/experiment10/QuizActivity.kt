package com.example.experiment10
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class QuizActivity : AppCompatActivity() {

    private lateinit var questions: List<Question>
    private var currentIndex = 0
    private var score = 0

    private var startTime: Long = 0
    private var endTime: Long = 0

    private lateinit var questionText: TextView
    private lateinit var timerText: TextView
    private lateinit var radioGroup: RadioGroup
    private lateinit var nextBtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        questionText = findViewById(R.id.questionText)
        timerText = findViewById(R.id.timerText)
        radioGroup = findViewById(R.id.radioGroup)
        nextBtn = findViewById(R.id.nextBtn)

        questions = listOf(
                Question("Capital of India?", listOf("Delhi","Mumbai","Chennai","Kolkata"), 0),
                Question("2 + 2 = ?", listOf("3","4","5","6"), 1),
                Question("Android language?", listOf("Swift","Kotlin","Ruby","Go"), 1),

                Question("What is the capital of France?", listOf("Paris", "Berlin", "Madrid", "Rome"), 0),
                Question("What is 5 + 3?", listOf("5", "8", "10", "15"), 1),
                Question("Which planet is known as the Red Planet?", listOf("Earth", "Mars", "Jupiter", "Venus"), 1)
            )

        startTime = System.currentTimeMillis()
        startTimer()
        loadQuestion()

        nextBtn.setOnClickListener {
            checkAnswer()
        }
    }

    private fun loadQuestion() {
        val q = questions[currentIndex]
        questionText.text = q.question

        radioGroup.removeAllViews()

        q.options.forEachIndexed { index, option ->
            val rb = RadioButton(this)
            rb.text = option
            rb.id = index
            radioGroup.addView(rb)
        }
    }

    private fun checkAnswer() {
        val selectedId = radioGroup.checkedRadioButtonId

        if (selectedId == -1) {
            Toast.makeText(this, "Select answer", Toast.LENGTH_SHORT).show()
            return
        }

        if (selectedId == questions[currentIndex].correctAnswer) {
            score++
        }

        currentIndex++

        if (currentIndex < questions.size) {
            loadQuestion()
        } else {
            finishQuiz()
        }
    }

    private fun finishQuiz() {
        endTime = System.currentTimeMillis()

        val intent = Intent(this, ResultActivity::class.java)
        intent.putExtra("SCORE", score)
        intent.putExtra("TOTAL", questions.size)
        intent.putExtra("TIME", getTimeTaken())

        startActivity(intent)
        finish()
    }

    private fun getTimeTaken(): String {
        val millis = endTime - startTime
        val sec = (millis / 1000) % 60
        val min = (millis / (1000 * 60)) % 60
        return "$min min $sec sec"
    }

    private fun startTimer() {
        val handler = Handler(Looper.getMainLooper())

        handler.post(object : Runnable {
            override fun run() {
                val elapsed = System.currentTimeMillis() - startTime
                timerText.text = "Time: ${elapsed / 1000}s"
                handler.postDelayed(this, 1000)
            }
        })
    }
}
