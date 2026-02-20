// File: summary_details.java
package com.example.studentfeeapp;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class summary_details extends AppCompatActivity {

    Button all_details;

    DBHelper DB;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.summary_details);


        DB = new DBHelper(this);
        setContentView(R.layout.summary_details);
        TextView summaryText = findViewById(R.id.summaryText);

        Cursor res = DB.getAllWithFeeDetails();
        if (res.getCount() == 0) {
            summaryText.setText("No Entry Exists.");
            return;
        }

        StringBuffer buffer = new StringBuffer();
        while (res.moveToNext()) {
            buffer.append("Registration Number: ").append(res.getString(0)).append("\n");
            buffer.append("Name: ").append(res.getString(1)).append("\n");
            buffer.append("School: ").append(res.getString(2)).append("\n");
            buffer.append("Course: ").append(res.getString(3)).append("\n");
            buffer.append("Gender: ").append(res.getString(4)).append("\n");
            buffer.append("Year of Study: ").append(res.getString(5)).append("\n");
            buffer.append("Total Fee: ").append(res.getString(6)).append("\n");
            buffer.append("Fee Paid: ").append(res.getString(7)).append("\n");
            buffer.append("Fee Balance: ").append(res.getString(8)).append("\n");
            buffer.append("Completion Date: ").append(res.getString(9)).append("\n");
            buffer.append("Date of Payment: ").append(res.getString(10)).append("\n\n");
        }

        summaryText.setText(buffer.toString());

    };
}

