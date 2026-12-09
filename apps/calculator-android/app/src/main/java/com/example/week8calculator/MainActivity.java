package com.example.week8calculator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText inputFirstNumber;
    private EditText inputSecondNumber;
    private TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputFirstNumber = findViewById(R.id.inputFirstNumber);
        inputSecondNumber = findViewById(R.id.inputSecondNumber);
        textResult = findViewById(R.id.textResult);

        Button buttonPlus = findViewById(R.id.buttonPlus);
        Button buttonMinus = findViewById(R.id.buttonMinus);
        Button buttonMultiply = findViewById(R.id.buttonMultiply);
        Button buttonDivide = findViewById(R.id.buttonDivide);

        buttonPlus.setOnClickListener(view -> calculate('+'));
        buttonMinus.setOnClickListener(view -> calculate('-'));
        buttonMultiply.setOnClickListener(view -> calculate('*'));
        buttonDivide.setOnClickListener(view -> calculate('/'));
    }

    private void calculate(char operation) {
        String firstText = inputFirstNumber.getText().toString().trim();
        String secondText = inputSecondNumber.getText().toString().trim();

        if (firstText.isEmpty() || secondText.isEmpty()) {
            textResult.setText(getString(R.string.error_empty_fields));
            return;
        }

        try {
            int firstNumber = Integer.parseInt(firstText);
            int secondNumber = Integer.parseInt(secondText);
            String resultMessage;

            switch (operation) {
                case '+':
                    resultMessage = getString(R.string.result_prefix) + (firstNumber + secondNumber);
                    break;
                case '-':
                    resultMessage = getString(R.string.result_prefix) + (firstNumber - secondNumber);
                    break;
                case '*':
                    resultMessage = getString(R.string.result_prefix) + (firstNumber * secondNumber);
                    break;
                case '/':
                    if (secondNumber == 0) {
                        resultMessage = getString(R.string.error_division_by_zero);
                    } else {
                        double divisionResult = (double) firstNumber / secondNumber;
                        resultMessage = getString(R.string.result_prefix) + divisionResult;
                    }
                    break;
                default:
                    resultMessage = getString(R.string.error_unknown_operation);
                    break;
            }

            textResult.setText(resultMessage);
        } catch (NumberFormatException exception) {
            textResult.setText(getString(R.string.error_invalid_number));
        }
    }
}
