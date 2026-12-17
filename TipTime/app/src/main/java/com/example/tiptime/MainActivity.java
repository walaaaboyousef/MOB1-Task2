package com.example.tiptime;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText billAmount;
    private EditText tipPercentage;
    private Switch roundUpSwitch;
    private TextView tipResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        billAmount = findViewById(R.id.billAmount);
        tipPercentage = findViewById(R.id.tipPercentage);
        roundUpSwitch = findViewById(R.id.roundUpSwitch);
        tipResult = findViewById(R.id.tipResult);

        TextWatcher watcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateTip();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        };

        billAmount.addTextChangedListener(watcher);
        tipPercentage.addTextChangedListener(watcher);

        roundUpSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            calculateTip();
        });

        calculateTip();
    }

    private void calculateTip() {

        String billText = billAmount.getText().toString().trim();
        String percentageText = tipPercentage.getText().toString().trim();

        double bill = 0;
        double percentage = 0;

        try {
            if (!billText.isEmpty()) {
                bill = Double.parseDouble(billText);
            }

            if (!percentageText.isEmpty()) {
                percentage = Double.parseDouble(percentageText);
            }

        } catch (NumberFormatException e) {
            tipResult.setText("Tip Amount: $0.00");
            return;
        }

        double tip = bill * percentage / 100;

        if (roundUpSwitch.isChecked()) {
            tip = Math.ceil(tip);
        }

        tipResult.setText(
                String.format(Locale.US, "Tip Amount: $%.2f", tip)
        );
    }
}