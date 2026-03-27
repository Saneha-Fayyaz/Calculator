package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView display;
    String currentInput = "";
    String operator = "";
    double firstNumber = 0;
    boolean operatorPressed = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        display = findViewById(R.id.display);
        setButtonListeners();
    }

    private void setButtonListeners() {
        View root = findViewById(android.R.id.content);
        setListenersRecursive(root);
    }

    private void setListenersRecursive(View view) {
        if (view instanceof Button) {
            ((Button) view).setOnClickListener(this::onButtonClick);
        } else if (view instanceof android.view.ViewGroup) {
            for (int i = 0; i < ((android.view.ViewGroup) view).getChildCount(); i++) {
                setListenersRecursive(((android.view.ViewGroup) view).getChildAt(i));
            }
        }
    }

    private void onButtonClick(View v) {
        String value = ((Button) v).getText().toString();

        switch (value) {
            case "C":
                clear();
                break;
            case "=":
                calculate();
                break;
            case "+": case "-": case "*": case "/":
                setOperator(value);
                break;
            case ".":
                addDecimal();
                break;
            default:
                addNumber(value);
        }
    }

    private void clear() {
        currentInput = "";
        operator = "";
        firstNumber = 0;
        operatorPressed = false;
        display.setText("0");
    }

    private void addNumber(String num) {
        if (currentInput.equals("0") && num.equals("0")) return;

        if (operatorPressed) {
            currentInput = "";
            operatorPressed = false;
        }

        currentInput += num;
        display.setText(currentInput);
    }

    private void addDecimal() {
        if (currentInput.isEmpty()) return;

        if (!currentInput.contains(".")) {
            currentInput += ".";
            display.setText(currentInput);
        }
    }

    private void setOperator(String op) {
        if (currentInput.isEmpty()) return;
        if (!operator.isEmpty()) return;

        firstNumber = Double.parseDouble(currentInput);
        operator = op;
        operatorPressed = true;
    }

    private void calculate() {
        if (operator.isEmpty() || currentInput.isEmpty()) return;

        double secondNumber = Double.parseDouble(currentInput);
        double result = 0;

        switch (operator) {
            case "+": result = firstNumber + secondNumber; break;
            case "-": result = firstNumber - secondNumber; break;
            case "*": result = firstNumber * secondNumber; break;
            case "/":
                if (secondNumber == 0) {
                    display.setText("Error");
                    return;
                }
                result = firstNumber / secondNumber;
                break;
        }

        display.setText(String.valueOf(result));
        currentInput = String.valueOf(result);
        operator = "";
    }
}