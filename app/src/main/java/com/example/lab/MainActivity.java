package com.example.lab;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    EditText editTextName;
    Button buttonWitaj;
    TextView textViewResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextName = findViewById(R.id.editTextName);
        buttonWitaj = findViewById(R.id.buttonWitaj);
        textViewResult = findViewById(R.id.textViewResult);

        buttonWitaj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String input = editTextName.getText().toString().trim();

                if (!input.isEmpty()) {
                    textViewResult.setText("Witaj " + input);
                } else {
                    textViewResult.setText("Przedstaw się.");
                }

            }
        });
    }
}