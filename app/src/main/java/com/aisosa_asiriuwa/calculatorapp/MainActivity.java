package com.aisosa_asiriuwa.calculatorapp;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView tvDisplay;
    String currentInput = "";
    double firstNumber = 0;
    String currentOperator = "";
    boolean operatorPressed = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvDisplay = findViewById(R.id.tvDisplay);

        findViewById(R.id.btn0).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { appendNumber("0"); }});
        findViewById(R.id.btn1).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { appendNumber("1"); }});
        findViewById(R.id.btn2).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { appendNumber("2"); }});
        findViewById(R.id.btn3).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { appendNumber("3"); }});
        findViewById(R.id.btn4).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { appendNumber("4"); }});
        findViewById(R.id.btn5).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { appendNumber("5"); }});
        findViewById(R.id.btn6).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { appendNumber("6"); }});
        findViewById(R.id.btn7).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { appendNumber("7"); }});
        findViewById(R.id.btn8).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { appendNumber("8"); }});
        findViewById(R.id.btn9).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { appendNumber("9"); }});
        findViewById(R.id.btnDot).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { appendDot(); }});

        findViewById(R.id.btnAdd).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { setOperator("+"); }});
        findViewById(R.id.btnSubtract).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { setOperator("-"); }});
        findViewById(R.id.btnMultiply).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { setOperator("*"); }});
        findViewById(R.id.btnDivide).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { setOperator("/"); }});
        findViewById(R.id.btnPower).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { setOperator("^"); }});
        findViewById(R.id.btnNPR).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { setOperator("nPr"); }});
        findViewById(R.id.btnNCR).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { setOperator("nCr"); }});

        findViewById(R.id.btnEquals).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { calculate(); }});
        findViewById(R.id.btnClear).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { clear(); }});
        findViewById(R.id.btnDel).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { delete(); }});
        findViewById(R.id.btnSign).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { toggleSign(); }});
        findViewById(R.id.btnPercent).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { setOperator("%"); }});

        findViewById(R.id.btnSin).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { scientificCalc("sin"); }});
        findViewById(R.id.btnCos).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { scientificCalc("cos"); }});
        findViewById(R.id.btnTan).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { scientificCalc("tan"); }});
        findViewById(R.id.btnAsin).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { scientificCalc("asin"); }});
        findViewById(R.id.btnAcos).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { scientificCalc("acos"); }});
        findViewById(R.id.btnAtan).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { scientificCalc("atan"); }});
        findViewById(R.id.btnSinh).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { scientificCalc("sinh"); }});
        findViewById(R.id.btnCosh).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { scientificCalc("cosh"); }});
        findViewById(R.id.btnTanh).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { scientificCalc("tanh"); }});
        findViewById(R.id.btnLog).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { scientificCalc("log"); }});
        findViewById(R.id.btnLn).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { scientificCalc("ln"); }});
        findViewById(R.id.btnSqrt).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { scientificCalc("sqrt"); }});
        findViewById(R.id.btnSquare).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { scientificCalc("square"); }});
        findViewById(R.id.btnAbs).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { scientificCalc("abs"); }});
        findViewById(R.id.btnFactorial).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { scientificCalc("factorial"); }});
    }

    private void appendNumber(String num) {
        if (operatorPressed) {
            currentInput = "";
            operatorPressed = false;
        }
        currentInput += num;
        tvDisplay.setText(currentInput);
    }

    private void appendDot() {
        if (!currentInput.contains(".")) {
            if (currentInput.isEmpty()) currentInput = "0";
            currentInput += ".";
            tvDisplay.setText(currentInput);
        }
    }

    private void setOperator(String operator) {
        if (!currentInput.isEmpty()) {
            firstNumber = Double.parseDouble(currentInput);
            currentOperator = operator;
            operatorPressed = true;
            tvDisplay.setText(currentInput + "" + operator);
        }
    }

    private void calculate() {
        if (currentOperator.isEmpty() || currentInput.isEmpty()) return;
        double secondNumber = Double.parseDouble(currentInput);
        double result = 0;
        switch (currentOperator) {
            case "+": result = firstNumber + secondNumber; break;
            case "-": result = firstNumber - secondNumber; break;
            case "*": result = firstNumber * secondNumber; break;
            case "/":
                if (secondNumber == 0) { tvDisplay.setText("Error"); return; }
                result = firstNumber / secondNumber; break;
            case "^": result = Math.pow(firstNumber, secondNumber); break;
            case "%": result = firstNumber % secondNumber; break;
            case "nPr": result = permutation ((int)firstNumber, (int) secondNumber); break;
            case "nCr": result = combination ((int)firstNumber, (int) secondNumber); break;
        }
        displayResult(result);
        currentOperator = "";
        operatorPressed = false;
    }

    private void scientificCalc(String operation) {
        if (currentInput.isEmpty()) return;
        double num = Double.parseDouble(currentInput);
        double result = 0;
        switch (operation) {

            case "sin": result = Math.sin(Math.toRadians(num)); break;
            case "cos": result = Math.cos(Math.toRadians(num)); break;
            case "tan": result = Math.tan(Math.toRadians(num)); break;
            case "asin": result = Math.toDegrees(Math.asin(num)); break;
            case "acos": result = Math.toDegrees(Math.acos(num)); break;
            case "atan": result = Math.toDegrees(Math.atan(num)); break;
            case "sinh": result = Math.sinh(num); break;
            case "cosh": result = Math.cosh(num); break;
            case "tanh": result = Math.tanh(num); break;
            case "log":
                if (num <= 0) { tvDisplay.setText("Error"); return; }
                result = Math.log10(num); break;
            case "ln":
                if (num <= 0) { tvDisplay.setText("Error"); return; }
                result = Math.log(num); break;
            case "sqrt":
                if (num < 0) { tvDisplay.setText("Error"); return; }
                result = Math.sqrt(num); break;
            case "square": result = Math.pow(num, 2); break;
            case "abs": result = Math.abs(num); break;
            case "factorial":
                if (num < 0 || num!=(int)num) { tvDisplay.setText("Error"); return; }
                result = factorial((int)num); break;
        }
        displayResult(result);
        currentOperator = "";
        operatorPressed = false;
        }

        private void displayResult(double result) {
        if (result == (long) result) {
            tvDisplay.setText(String.valueOf((long) result));
            currentInput = String.valueOf((long) result);
        } else {
            tvDisplay.setText(String.valueOf(result));
            currentInput = String.valueOf(result);
        }
    }

    private long factorial(int n){
        if(n == 0||n==1) return 1;
       long result=1;
       for(int i=2; i<= n; i++) result *= i;
       return result;
    }
    private double permutation(int n, int r){
        if(r>n) return 0;
        return factorial(n)/ factorial(n-r);
    }

    private double combination(int n, int r) {
        if (r > n) return 0;
        return factorial(n) / (factorial(r) * factorial(n - r));
    }

    private void clear() {
        currentInput = "";
        firstNumber = 0;
        currentOperator = "";
        operatorPressed = false;
        tvDisplay.setText("0");
    }

    private void delete() {
        if (!currentInput.isEmpty()) {
            currentInput = currentInput.substring(0, currentInput.length() - 1);
            tvDisplay.setText(currentInput.isEmpty() ? "0" : currentInput);
        }
    }

    private void toggleSign() {
        if (!currentInput.isEmpty() && !currentInput.equals("0")) {
            if (currentInput.startsWith("-")) {
                currentInput = currentInput.substring(1);
            } else {
                currentInput = "-" + currentInput;
            }
            tvDisplay.setText(currentInput);
        }
    }
}