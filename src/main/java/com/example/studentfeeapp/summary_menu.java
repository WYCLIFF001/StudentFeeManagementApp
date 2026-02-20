package com.example.studentfeeapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;;

public class summary_menu extends AppCompatActivity {
    Button st_details,all_details;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.summary_menu);

        // Initialize buttons
        st_details = findViewById(R.id.btnSt_details);
        all_details = findViewById(R.id.btn_all_details);

        st_details.setOnClickListener(v -> {
                    Intent intent = new Intent(summary_menu.this, single_details.class );
                    startActivity(intent);
                }
                );
        all_details.setOnClickListener(v -> {
                    Intent intent = new Intent(summary_menu.this, summary_details.class);
                    startActivity(intent);
                }
        );
    }
}
