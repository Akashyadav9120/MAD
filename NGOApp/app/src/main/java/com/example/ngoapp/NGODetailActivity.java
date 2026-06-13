package com.example.ngoapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class NGODetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ngo_detail);

        ImageView imageView = findViewById(R.id.detailImage);
        TextView nameTextView = findViewById(R.id.detailName);
        TextView descriptionTextView = findViewById(R.id.detailDescription);
        Button donateButton = findViewById(R.id.btnDonate);

        String name = getIntent().getStringExtra("name");
        String description = getIntent().getStringExtra("description");
        int imageId = getIntent().getIntExtra("image", R.mipmap.ic_launcher);

        nameTextView.setText(name);
        descriptionTextView.setText(description);
        imageView.setImageResource(imageId);

        donateButton.setOnClickListener(v -> {
            Toast.makeText(this, "Redirecting to Donation page...", Toast.LENGTH_SHORT).show();
            // TODO: Start DonateActivity
        });
    }
}
