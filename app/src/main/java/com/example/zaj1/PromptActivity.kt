package com.example.zaj1

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.properties.Delegates

class PromptActivity : AppCompatActivity() {

    private lateinit var helpButton: Button
    private lateinit var answerField: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_prompt)
        val correctAnswer =
            parentActivityIntent?.getBooleanExtra(MainActivity.KEY_EXTRA_ANSWER,true);

        this.helpButton = findViewById(R.id.help_button)
        this.answerField = findViewById(R.id.answer_field)
        helpButton.setOnClickListener { view: View? ->
            val message = if(correctAnswer == true) "Prawda" else "Falsz"
            this.answerField.text = message;
            val data = Intent()
            data.putExtra("EXTRA_ANSWER",true);
            setResult(RESULT_OK,data)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}