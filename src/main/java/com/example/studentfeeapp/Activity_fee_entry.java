package com.example.studentfeeapp;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class Activity_fee_entry extends AppCompatActivity {
    Button save;
    EditText reg, fee_paid, completion_date;
    TextView balance;
    DBHelper DB;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fee_entry);

        reg = findViewById(R.id.studentRegfee);
        fee_paid = findViewById(R.id.feesPaid);
        completion_date = findViewById(R.id.dateText);
        save = findViewById(R.id.saveBtna);
        balance = findViewById(R.id.feesBalance);
        DB = new DBHelper(this);


        // Display balance when reg number is entered
        reg.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence regis, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence regis, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable regis) {
                String regNo = regis.toString().trim();
                if (!regNo.isEmpty()) {
                    Cursor cursor = DB.getBalance(regNo);
                    if (cursor != null && cursor.moveToFirst()) {
                        String bal = cursor.getString(0);
                        balance.setText("Balance: " + bal);
                    } else {
                        balance.setText("Balance: ");
                    }
                } else {
                    balance.setText("Balance: ");
                }
            }
        });

        // Update displayed balance when fees paid is typed
        fee_paid.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence regis1, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence regis1, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable regis1) {
                String regNo = reg.getText().toString().trim();
                String feeStr = regis1.toString().trim();

                if (!regNo.isEmpty() && !feeStr.isEmpty()) {
                    try {
                        float paid = Float.parseFloat(feeStr);
                        Cursor cursor = DB.getBalance(regNo);
                        if (cursor != null && cursor.moveToFirst()) {
                            float current = Float.parseFloat(cursor.getString(0));
                            float updated = current - paid;
                            balance.setText("Balance: " + updated);
                        }
                    } catch (NumberFormatException e) {
                        balance.setText("Balance: ");
                    }
                }
            }
        });

        // Date picker dialog
        completion_date.setOnClickListener(v -> {
            final Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    Activity_fee_entry.this,
                    (view, selectedYear, selectedMonth, selectedDay) -> {
                        String date = selectedDay + "/" + (selectedMonth + 1) + "/" + selectedYear;
                        completion_date.setText(date);
                    },
                    year, month, day);
            // Prevent past date selections
            datePickerDialog.getDatePicker().setMinDate(calendar.getTimeInMillis());
            datePickerDialog.show();
        });

        // Save button logics and operations
        save.setOnClickListener(v -> {
            String regTXT = reg.getText().toString().trim();
            String feePaidStr = fee_paid.getText().toString().trim();
            String C_date = completion_date.getText().toString().trim();

            if (regTXT.isEmpty() || feePaidStr.isEmpty() || C_date.isEmpty()) {
                Toast.makeText(Activity_fee_entry.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            float fee_paidTXT;
            try {
                fee_paidTXT = Float.parseFloat(feePaidStr);
            } catch (NumberFormatException e) {
                Toast.makeText(Activity_fee_entry.this, "Enter valid number for fees paid", Toast.LENGTH_SHORT).show();
                return;
            }

            Cursor Actualbalance = DB.getBalance(regTXT);
            if (Actualbalance != null && Actualbalance.moveToFirst()) {
                String today = new SimpleDateFormat("dd/MM/yyyy").format(Calendar.getInstance().getTime());
                float current_balance = Float.parseFloat(Actualbalance.getString(0));
                float new_balance = current_balance - fee_paidTXT;

                boolean updated = DB.updateFeeDetails(regTXT, feePaidStr, String.valueOf(new_balance), C_date,today);
                if (updated) {
                    balance.setText("Balance: " + new_balance);

                    // Show success dialog and navigate to MainActivity
                    new AlertDialog.Builder(Activity_fee_entry.this)
                            .setTitle("Success")
                            .setMessage("Student fee updated successfully.")
                            .setPositiveButton("OK", (dialog, which) -> {
                                Intent intent = new Intent(Activity_fee_entry.this, MainActivity.class);
                                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                                startActivity(intent);
                            })
                            .setCancelable(true)
                            .show();

                } else {
                    // Show failure dialog
                    new AlertDialog.Builder(Activity_fee_entry.this)
                            .setTitle("Update Failed")
                            .setMessage("Something went wrong while updating student fee.")
                            .setPositiveButton("OK", null)
                            .show();
                }
            } else {
                Toast.makeText(Activity_fee_entry.this, "Student not found", Toast.LENGTH_SHORT).show();
            }
        });
    }
}