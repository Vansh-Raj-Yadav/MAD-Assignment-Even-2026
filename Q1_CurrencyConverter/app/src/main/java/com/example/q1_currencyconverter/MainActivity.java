package com.example.q1_currencyconverter;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etAmount;
    Spinner spinnerFrom, spinnerTo;
    Button btnConvert, btnSettings;
    TextView tvResult;

    // The currencies we need for the assignment
    String[] currencies = {"INR", "USD", "JPY", "EUR"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etAmount = findViewById(R.id.etAmount);
        spinnerFrom = findViewById(R.id.spinnerFrom);
        spinnerTo = findViewById(R.id.spinnerTo);
        btnConvert = findViewById(R.id.btnConvert);
        btnSettings = findViewById(R.id.btnSettings);
        tvResult = findViewById(R.id.tvResult);

        // Put the currencies into the dropdown menus
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, currencies);
        spinnerFrom.setAdapter(adapter);
        spinnerTo.setAdapter(adapter);

        // Open the Settings Page when button is clicked
        btnSettings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, SettingsActivity.class);
                startActivity(intent);
            }
        });

        // Do the math when Convert is clicked
        btnConvert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (etAmount.getText().toString().isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter an amount", Toast.LENGTH_SHORT).show();
                    return;
                }

                double amount = Double.parseDouble(etAmount.getText().toString());
                String from = spinnerFrom.getSelectedItem().toString();
                String to = spinnerTo.getSelectedItem().toString();

                double result = convertCurrency(amount, from, to);
                tvResult.setText(String.format("%.2f %s", result, to));
            }
        });
    }

    // The math brain of the app
    private double convertCurrency(double amount, String from, String to) {
        // First, convert everything to USD as a baseline
        double amountInUSD = amount;
        switch (from) {
            case "INR": amountInUSD = amount / 83.0; break;
            case "JPY": amountInUSD = amount / 150.0; break;
            case "EUR": amountInUSD = amount / 0.92; break;
        }

        // Then, convert that USD into the target currency
        switch (to) {
            case "INR": return amountInUSD * 83.0;
            case "USD": return amountInUSD;
            case "JPY": return amountInUSD * 150.0;
            case "EUR": return amountInUSD * 0.92;
        }
        return amount;
    }
}