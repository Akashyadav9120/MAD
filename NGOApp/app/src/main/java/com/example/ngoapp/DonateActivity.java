package com.example.ngoapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DonateActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_donate);

        EditText etName = findViewById(R.id.etName);
        EditText etAmount = findViewById(R.id.etAmount);
        Button btnSubmit = findViewById(R.id.btnSubmitDonation);

        btnSubmit.setOnClickListener(v -> {
            String name = etName.getText().toString();
            String amount = etAmount.getText().toString();

            if (!name.isEmpty() && !amount.isEmpty()) {
                Toast.makeText(this, "Thank you, " + name + ", for donating $" + amount + "!", Toast.LENGTH_LONG).show();
                finish();
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
