package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private TextView tvExpression;
    private TextView tvResult;

    private String currentInput = "";
    private String operator = "";
    private double firstOperand = 0;
    private boolean isOperatorClicked = false;
    private boolean isResultDisplayed = false;

    private static final DecimalFormat df = new DecimalFormat("#.##########");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvExpression = findViewById(R.id.tvExpression);
        tvResult = findViewById(R.id.tvResult);

        int[] numericIds = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3,
                R.id.btn4, R.id.btn5, R.id.btn6, R.id.btn7,
                R.id.btn8, R.id.btn9
        };

        for (int id : numericIds) {
            findViewById(id).setOnClickListener(v -> onNumberClick((Button) v));
        }

        findViewById(R.id.btnDot).setOnClickListener(v -> onDotClick());
        findViewById(R.id.btnAdd).setOnClickListener(v -> onOperatorClick("+"));
        findViewById(R.id.btnSubtract).setOnClickListener(v -> onOperatorClick("−"));
        findViewById(R.id.btnMultiply).setOnClickListener(v -> onOperatorClick("×"));
        findViewById(R.id.btnDivide).setOnClickListener(v -> onOperatorClick("÷"));
        findViewById(R.id.btnEquals).setOnClickListener(v -> onEqualsClick());
        findViewById(R.id.btnClear).setOnClickListener(v -> onClearClick());
        findViewById(R.id.btnBackspace).setOnClickListener(v -> onBackspaceClick());
        findViewById(R.id.btnToggleSign).setOnClickListener(v -> onToggleSignClick());
        findViewById(R.id.btnPercent).setOnClickListener(v -> onPercentClick());
    }

    private void onNumberClick(Button btn) {
        String digit = btn.getText().toString();

        if (isResultDisplayed) {
            currentInput = digit;
            isResultDisplayed = false;
            tvExpression.setText("");
        } else {
            if (currentInput.equals("0")) {
                currentInput = digit;
            } else {
                if (currentInput.length() < 12) {
                    currentInput += digit;
                }
            }
        }

        isOperatorClicked = false;
        tvResult.setText(currentInput);
    }

    private void onDotClick() {
        if (isResultDisplayed) {
            currentInput = "0.";
            isResultDisplayed = false;
            tvExpression.setText("");
        } else if (currentInput.isEmpty() || isOperatorClicked) {
            currentInput = "0.";
            isOperatorClicked = false;
        } else if (!currentInput.contains(".")) {
            currentInput += ".";
        }
        tvResult.setText(currentInput);
    }

    private void onOperatorClick(String op) {
        if (!currentInput.isEmpty() && !isOperatorClicked) {
            if (!operator.isEmpty()) {
                double result = compute(firstOperand, parseInput(currentInput), operator);
                if (Double.isInfinite(result)) {
                    showError("Can't divide by zero");
                    return;
                }
                firstOperand = result;
                tvExpression.setText(formatNumber(firstOperand) + " " + op);
            } else {
                firstOperand = parseInput(currentInput);
                tvExpression.setText(formatNumber(firstOperand) + " " + op);
            }
        } else if (isOperatorClicked) {
            // Update operator without computing
            String expr = tvExpression.getText().toString();
            if (!expr.isEmpty()) {
                String updated = expr.substring(0, expr.lastIndexOf(" ") + 1) + op;
                tvExpression.setText(updated);
            }
        } else if (isResultDisplayed) {
            tvExpression.setText(formatNumber(firstOperand) + " " + op);
        }

        operator = op;
        currentInput = "";
        isOperatorClicked = true;
        isResultDisplayed = false;
    }

    private void onEqualsClick() {
        if (operator.isEmpty() || currentInput.isEmpty()) return;

        double secondOperand = parseInput(currentInput);
        String expression = tvExpression.getText().toString() + " " + formatNumber(secondOperand) + " =";
        double result = compute(firstOperand, secondOperand, operator);

        if (Double.isInfinite(result) || Double.isNaN(result)) {
            showError("Can't divide by zero");
            return;
        }

        tvExpression.setText(expression);
        String resultStr = formatNumber(result);
        tvResult.setText(resultStr);

        firstOperand = result;
        currentInput = resultStr;
        operator = "";
        isResultDisplayed = true;
        isOperatorClicked = false;
    }

    private void onClearClick() {
        currentInput = "";
        operator = "";
        firstOperand = 0;
        isOperatorClicked = false;
        isResultDisplayed = false;
        tvExpression.setText("");
        tvResult.setText("0");
    }

    private void onBackspaceClick() {
        if (isResultDisplayed || currentInput.isEmpty()) return;
        currentInput = currentInput.substring(0, currentInput.length() - 1);
        tvResult.setText(currentInput.isEmpty() ? "0" : currentInput);
    }

    private void onToggleSignClick() {
        if (currentInput.isEmpty() || currentInput.equals("0")) return;
        if (currentInput.startsWith("-")) {
            currentInput = currentInput.substring(1);
        } else {
            currentInput = "-" + currentInput;
        }
        tvResult.setText(currentInput);
    }

    private void onPercentClick() {
        if (currentInput.isEmpty()) return;
        double val = parseInput(currentInput) / 100.0;
        currentInput = formatNumber(val);
        tvResult.setText(currentInput);
    }

    private double compute(double a, double b, String op) {
        switch (op) {
            case "+": return a + b;
            case "−": return a - b;
            case "×": return a * b;
            case "÷": return b == 0 ? Double.POSITIVE_INFINITY : a / b;
            default: return b;
        }
    }

    private double parseInput(String input) {
        try {
            return Double.parseDouble(input);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private String formatNumber(double value) {
        if (value == (long) value) {
            return String.valueOf((long) value);
        }
        return df.format(value);
    }

    private void showError(String message) {
        tvResult.setText(message);
        currentInput = "";
        operator = "";
        firstOperand = 0;
        isOperatorClicked = false;
        isResultDisplayed = false;
    }
}