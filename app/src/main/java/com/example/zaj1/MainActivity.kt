package com.example.zaj1

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContract
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.zaj1.question.Question

class MainActivity : AppCompatActivity() {
    private lateinit var  questionTextView: TextView
    private lateinit var trueButton: Button
    private lateinit var falseButton: Button
    private lateinit var nextButton: Button
    private lateinit var suggestButton: Button
    private val questions: Array<Question> = arrayOf(
        Question(R.string.q1,true),
        Question(R.string.q2,false),
        Question(R.string.q3,false),
        Question(R.string.q4,true),
        Question(R.string.q5,true)
    )
    private var userAnswers: Array<Boolean> = Array(questions.size){ false }
    private var currentQuestionIndex = 0
    private val string = "MainActivity"
    private val KEY_CURRENT_INDEX = "currentIndex"
    companion object {
        const val KEY_EXTRA_ANSWER = "pl.edu.pb.wi.quiz.correctAnswer"
    }

    private val promptActivityLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ){ result ->
        if(result.resultCode == RESULT_OK){
            val data = result.data
            val answerShown = data?.getBooleanExtra("EXTRA_ANSWER",false)
            Log.d("MainActivity","$answerShown")
            if(answerShown == true){
                Toast.makeText(this,R.string.answer_shown,Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(KEY_CURRENT_INDEX,currentQuestionIndex)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        this.questionTextView = findViewById(R.id.question_text_view)
        this.trueButton = findViewById(R.id.true_button)
        this.falseButton = findViewById(R.id.false_button)
        this.nextButton = findViewById(R.id.next_button)
        this.suggestButton = findViewById(R.id.suggest_button)
        if(savedInstanceState != null){
            currentQuestionIndex = savedInstanceState.getInt(KEY_CURRENT_INDEX)
        }
        suggestButton.setOnClickListener {
            val intent = Intent(this, PromptActivity::class.java)
            val correctAnswer = questions[currentQuestionIndex].trueAnswer
            intent.putExtra(KEY_EXTRA_ANSWER,correctAnswer)
            promptActivityLauncher.launch(intent)
        }
        trueButton.setOnClickListener { view: View? ->
            checkAnswerCorrectness(
                true
            )
        }
        falseButton.setOnClickListener { view: View? ->
            checkAnswerCorrectness(false)
        }

        nextButton.setOnClickListener { view: View? ->
            currentQuestionIndex = (currentQuestionIndex + 1) % questions.size
            if(currentQuestionIndex == 0){
                val count: Int = countCorrectAnswer();
                val message: String = getString(R.string.answer_count,count,questions.size)
                Toast.makeText(this,message, Toast.LENGTH_SHORT).show()
                this.userAnswers = Array(questions.size){false}
            }
            setQuestionOnTextField()
        }
        setQuestionOnTextField()


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }



    override fun onStart() {
        super.onStart()
        Log.d(string,"onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(string,"onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(string,"onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(string,"onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(string,"onDestroy")
    }

    private fun countCorrectAnswer(): Int{
        var count: Int = 0
        this.userAnswers.forEach { value ->
            if(value){
                count++;
            }
        }
        return count;
    }

    private fun checkAnswerCorrectness(userAnswer: Boolean){
        val currentQuestion: Boolean = this.questions[this.currentQuestionIndex].trueAnswer
        var messageId: Int = 0
        if(userAnswer == currentQuestion){
            messageId = R.string.correct_answer
            this.userAnswers[currentQuestionIndex] = true;
        }else{
            messageId = R.string.incorrect_answer
            this.userAnswers[currentQuestionIndex] = false;
        }
        Toast.makeText(this,messageId, Toast.LENGTH_SHORT).show()
    }

    private fun setQuestionOnTextField(){
        questionTextView.setText(this.questions[this.currentQuestionIndex].questionId)
    }
}