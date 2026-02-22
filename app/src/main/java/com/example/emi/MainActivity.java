package com.example.emi;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize UI elements
        final EditText etPrincipal = findViewById(R.id.etPrincipal);
        final EditText etInterest  = findViewById(R.id.etInterest);
        final EditText etTenure    = findViewById(R.id.etTenure);
        final Button   btnCalculate = findViewById(R.id.btnCalculate);
        final TextView tvResult    = findViewById(R.id.tvResult);
        final CardView resultCard  = findViewById(R.id.resultCard);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Validate inputs
                String strP = etPrincipal.getText().toString().trim();
                String strR = etInterest.getText().toString().trim();
                String strN = etTenure.getText().toString().trim();

                if (strP.isEmpty() || strR.isEmpty() || strN.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            "Please fill in all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                double p = Double.parseDouble(strP);
                double annualRate = Double.parseDouble(strR);
                double n = Double.parseDouble(strN);

                if (p <= 0 || annualRate <= 0 || n <= 0) {
                    Toast.makeText(MainActivity.this,
                            "Values must be greater than zero", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Monthly interest rate
                double r = annualRate / 12 / 100;

                // EMI Formula: E = [P × R × (1+R)^N] / [(1+R)^N - 1]
                double emi = (p * r * Math.pow(1 + r, n)) / (Math.pow(1 + r, n) - 1);

                // Show result
                tvResult.setText("₹ " + String.format("%.2f", emi));
                resultCard.setVisibility(View.VISIBLE);
            }
        });
    }
}