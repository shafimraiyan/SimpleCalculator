package com.example.simplecalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText inputFirstNumber, inputSecondNumber;
    private TextView textResult;
    private Button buttonPlus, buttonMinus, buttonMultiply, buttonDivide;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputFirstNumber = findViewById(R.id.inputFirstNumber);
        inputSecondNumber = findViewById(R.id.inputSecondNumber);
        textResult = findViewById(R.id.textResult);
        buttonPlus = findViewById(R.id.buttonPlus);
        buttonMinus = findViewById(R.id.buttonMinus);
        buttonMultiply = findViewById(R.id.buttonMultiply);
        buttonDivide = findViewById(R.id.buttonDivide);

        buttonPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { calculate('+'); }
        });
        buttonMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { calculate('-'); }
        });
        buttonMultiply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { calculate('*'); }
        });
        buttonDivide.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { calculate('/'); }
        });
    }

    private void calculate(char operator) {
        String firstStr = inputFirstNumber.getText().toString();
        String secondStr = inputSecondNumber.getText().toString();

        if (firstStr.isEmpty() || secondStr.isEmpty()) {
            textResult.setText("Enter both numbers");
            return;
        }

        try {
            double num1 = Double.parseDouble(firstStr);
            double num2 = Double.parseDouble(secondStr);
            double result = 0;

            switch (operator) {
                case '+': result = num1 + num2; break;
                case '-': result = num1 - num2; break;
                case '*': result = num1 * num2; break;
                case '/':
                    if (num2 == 0) {
                        textResult.setText("Cannot divide by 0");
                        return;
                    }
                    result = num1 / num2;
                    break;
            }
            if (result == (long) result) {
                textResult.setText(String.format("%d", (long) result));
            } else {
                textResult.setText(String.valueOf(result));
            }
        } catch (NumberFormatException e) {
            textResult.setText("Invalid input");
        }
    }
}