package com.example.lab;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    EditText editGuess;
    Button buttonGuess;
    TextView textViewAttempt, textViewResult;

    int randomNumber;
    int attempts = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editGuess = findViewById(R.id.editGuess);
        buttonGuess = findViewById(R.id.buttonGuess);
        textViewAttempt = findViewById(R.id.textViewAttempt);
        textViewResult = findViewById(R.id.textViewResult);

        startNewGame();

        buttonGuess.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                checkGuess();
            }
        });
    }

    void startNewGame() {
        Random r = new Random();
        randomNumber = r.nextInt(10) + 1; // 1..10
        attempts = 1;
        textViewAttempt.setText("Now attempt: " + attempts);
        editGuess.setText("");
    }
    void checkGuess() {
        String input = editGuess.getText().toString().trim();
        if (input.isEmpty()) {
            textViewResult.setText("Please enter an integer number.");
            return;
        }

        int guess;

        try {
            guess = Integer.parseInt(input);
        } catch (Exception e) {
            textViewResult.setText("Please enter an integer number.");
            return;
        }

        if (guess < 1 || guess > 10) {
            textViewResult.setText("Number must be in range 1..10");
            return;
        }

        if (guess < randomNumber) {
            textViewResult.setText("Value too small");
            attempts++;
        }
        else if (guess > randomNumber) {
            textViewResult.setText("Value too large");
            attempts++;
        }
        else {
            if (attempts == 2) {
                textViewResult.setText("Correct - achieved on the 2nd attempt");
                buttonGuess.setEnabled(false); // game over
                return;
            } else {
                textViewResult.setText("Correct, but not on the 2nd attempt. Try again.");
                startNewGame();
                return;
            }
        }

        textViewAttempt.setText("Attempt: " + attempts);
    }
}