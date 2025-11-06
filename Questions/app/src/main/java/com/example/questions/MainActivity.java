package com.example.questions;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity
{

    private String[] questions;
    private String[] answers;
    private int[] images;
    private boolean[] answered;
    private int currQuestion = 0;
    private int countAnswered;
    private TextView questionText, counter;
    private ImageView questionImage;
    private Button trueBtn, falseBtn, nextBtn, prevBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        questions = getResources().getStringArray(R.array.questions);
        answers = getResources().getStringArray(R.array.answers);
        images = new int[]{
                R.drawable.question1,
                R.drawable.question2,
                R.drawable.question3
        };
        answered = new boolean[]{
                false,
                false,
                false
        };
        countAnswered = 0;

        counter = findViewById(R.id.counter);
        questionText = findViewById(R.id.questionTV);
        trueBtn = findViewById(R.id.trueBtn);
        falseBtn = findViewById(R.id.falseBtn);
        prevBtn = findViewById(R.id.previousBtn);
        nextBtn = findViewById(R.id.nextBtn);
        questionImage = findViewById(R.id.questionImage);

        counter.setText("Questions answered "+ countAnswered + "/" + answered.length);
        updateQuestion();
S
        trueBtn.setOnClickListener(v -> checkAnswer("True"));
        falseBtn.setOnClickListener(v -> checkAnswer("False"));

        nextBtn.setOnClickListener(v -> {
            if (currQuestion < questions.length -1)
            {
                currQuestion++;
                updateQuestion();
            }
        });

        prevBtn.setOnClickListener(v -> {
            if (currQuestion > 0)
            {
                currQuestion--;
                updateQuestion();
            } else {

            }
        });
    }

    private void updateQuestion() {
        questionText.setText(questions[currQuestion]);
        questionImage.setImageResource(images[currQuestion]);
        checkIfAnswered();
    }

    private void checkAnswer(String userAnswer) {
        String correctAnswer = answers[currQuestion];
        if (userAnswer.equalsIgnoreCase(correctAnswer)) {
            Toast.makeText(this, "Correct!", Toast.LENGTH_SHORT).show();
            answered[currQuestion] = true;
            countAnswered++;
            counter.setText("correct questions "+ countAnswered + "/" + answered.length);
            checkIfAnswered();
            
        } else {
            Toast.makeText(this, "Wrong!", Toast.LENGTH_SHORT).show();
        }
    }

    private void checkIfAnswered()
    {
        if(answered[currQuestion])
        {
            trueBtn.setEnabled(false);
            falseBtn.setEnabled(false);
        }
        else
        {
            trueBtn.setEnabled(true);
            falseBtn.setEnabled(true);
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("currentIndex", currQuestion);
    }

    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        currQuestion = savedInstanceState.getInt("currentIndex", 0);
        updateQuestion();
    }
    /*
    * Fragments
    *Cambiar oantalla en main con fragment manager con begin transaction.
    * */

}
