package com.example.studentfeeapp;

import android.annotation.SuppressLint;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class single_details extends AppCompatActivity {

    Button check;
    EditText reg;
    DBHelper DB;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.single_student_detail);
        DB = new DBHelper(this);

        setContentView(R.layout.single_student_detail); // Layout with EditText and Check button
        reg = findViewById(R.id.regsummary);
        check = findViewById(R.id.CheckD);

        check.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String regTxt = reg.getText().toString().trim();
                if (regTxt.isEmpty()) {
                    Toast.makeText(single_details.this, "Please enter a registration number", Toast.LENGTH_SHORT).show();
                    return;
                }

                Cursor res = DB.getFullStudentInfo(regTxt);
                if (res.getCount() == 0) {
                    Toast.makeText(single_details.this, "No Entry Exists", Toast.LENGTH_SHORT).show();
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
                    buffer.append("Date of Payment: ").append(res.getString(10)).append("\n");
                }

                AlertDialog.Builder builder = new AlertDialog.Builder(single_details.this);
                builder.setCancelable(true);
                builder.setTitle("Student Details");
                builder.setMessage(buffer.toString());
                builder.show();
            }

        });
    }
}
