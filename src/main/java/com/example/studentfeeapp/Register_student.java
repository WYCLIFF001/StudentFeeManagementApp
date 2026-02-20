package com.example.studentfeeapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class Register_student extends AppCompatActivity {

    Button save;
    EditText reg, name, course, school, yearofstudy, tot_fee;
    RadioGroup rgGender;
    DBHelper DB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.register_student);

        // Bind views
        save = findViewById(R.id.saveBtnb);
        reg = findViewById(R.id.studentReg);
        name = findViewById(R.id.etName);
        course = findViewById(R.id.etCourse);
        school = findViewById(R.id.etSchool);
        yearofstudy = findViewById(R.id.etYearofStudy);
        tot_fee = findViewById(R.id.totalFees);
        rgGender = findViewById(R.id.rgGender);

        DB = new DBHelper(this);

        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Get all inputs
                String regTXT = reg.getText().toString().trim();
                String nameTXT = name.getText().toString().trim();
                String courseTXT = course.getText().toString().trim();
                String schoolTXT = school.getText().toString().trim();
                String Yos = yearofstudy.getText().toString().trim();
                String t_fee = tot_fee.getText().toString().trim();

                int selectedId = rgGender.getCheckedRadioButtonId();

                // Validate all fields
                if (regTXT.isEmpty() || nameTXT.isEmpty() || courseTXT.isEmpty() ||
                        schoolTXT.isEmpty() || Yos.isEmpty() || t_fee.isEmpty() || selectedId == -1) {
                    Toast.makeText(Register_student.this, "Please fill in all fields and select gender", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Get gender text
                RadioButton selectedGender = findViewById(selectedId);
                String gender = selectedGender.getText().toString();

                // Insert to database
                boolean registered = DB.insertStudent(regTXT, nameTXT, schoolTXT, courseTXT, gender, Yos, t_fee);

                if (registered) {
                    new AlertDialog.Builder(Register_student.this)
                            .setTitle("Success")
                            .setMessage("Student registered successfully.")
                            .setPositiveButton("OK", (dialog, which) -> {
                                Intent intent = new Intent(Register_student.this, MainActivity.class);
                                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                                startActivity(intent);
                                finish();
                            })
                            .setCancelable(true)
                            .show();
                } else {
                    Toast.makeText(Register_student.this, "Error saving student to database", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
