package com.example.liwanag;

import static java.lang.Double.parseDouble;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Calculator extends AppCompatActivity {

    private EditText number1EditText, number2EditText;
    private TextView resultTExtView;
    private Button addButton, subtractButton, multiplyButton, divideButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculator);

        setupUIComponent();

        setupButtonListeners();
}

    private void  setupUIComponent() {
        number1EditText = findViewById(R.id.number1_edit_text);
        number2EditText = findViewById(R.id.number2_edit_text);
        resultTExtView = findViewById(R.id.result_text_view);
        addButton = findViewById(R.id.add_button);
        subtractButton = findViewById(R.id.subtract_button);
        multiplyButton = findViewById(R.id.multiply_button);
        divideButton = findViewById(R.id.divide_button);
    }

    private void setupButtonListeners() {
       addButton.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               calculate('+');
           }
       });

       subtractButton.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
                calculate('-');
           }
       });
    }

    private void calculate(char operation) {
        double num1 = parseDouble(number1EditText.getText().toString());
        double num2 = parseDouble(number2EditText.getText().toString());
        double result = 0;

        switch (operation) {
            case '+':
                result = num1 + num2;
                break;
            case '-':
                result = num1 + num2;
                break;
            case '*':
                result = num1 + num2;
                break;
            case '/':
                result = num1 + num2;
                break;
        }
        resultTExtView.setText("Result: " + result);

    }
}