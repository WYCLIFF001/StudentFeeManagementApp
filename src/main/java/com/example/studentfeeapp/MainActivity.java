// MainActivity.java
package com.example.studentfeeapp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class MainActivity extends AppCompatActivity {

    Button feesBtn, summaryBtn,RegisterBtn;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        feesBtn = findViewById(R.id.feesBtn);
        summaryBtn = findViewById(R.id.summaryBtn);
        RegisterBtn = findViewById(R.id.RegisterBtn);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        feesBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Activity_fee_entry.class);
            startActivity(intent);
        });

        summaryBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, summary_menu.class);
            startActivity(intent);
        });
        RegisterBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Register_student.class);
            startActivity(intent);
        });
    }
}
