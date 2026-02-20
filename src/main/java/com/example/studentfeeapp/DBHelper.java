package com.example.studentfeeapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.text.SimpleDateFormat;
import java.util.Calendar;

public class DBHelper extends SQLiteOpenHelper {

    public DBHelper(Context context) {
        super(context, "Students.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase DB) {
        DB.execSQL("PRAGMA foreign_keys=ON");

        DB.execSQL("CREATE TABLE Studentsdetails (" +
                "regno TEXT PRIMARY KEY, " +
                "name TEXT, " +
                "school TEXT, " +
                "course TEXT, " +
                "gender TEXT, " +
                "YoS TEXT, " +
                "total_fee TEXT)");

        DB.execSQL("CREATE TABLE Feedetails (" +
                "regno TEXT PRIMARY KEY, " +
                "fee_paid TEXT, " +
                "fee_balance TEXT, " +
                "completion_date TEXT, " +
                "date_of_payment TEXT," +
                "total_fee, " +
                "FOREIGN KEY(regno) REFERENCES Studentsdetails(regno) ON DELETE CASCADE)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase DB, int oldVersion, int newVersion) {
        DB.execSQL("DROP TABLE IF EXISTS Feedetails");
        DB.execSQL("DROP TABLE IF EXISTS Studentsdetails");
        onCreate(DB);
    }

    // === STUDENT METHODS ===

    public Boolean insertStudent(String regno, String name, String school, String course, String gender, String YoS, String total_fee) {
        SQLiteDatabase DB = this.getWritableDatabase();

        DB.beginTransaction();
        try {
            // Insert into Studentsdetails
            ContentValues studentValues = new ContentValues();
            studentValues.put("regno", regno);
            studentValues.put("name", name);
            studentValues.put("school", school);
            studentValues.put("course", course);
            studentValues.put("gender", gender);
            studentValues.put("YoS", YoS);
            studentValues.put("total_fee", total_fee);

            long studentResult = DB.insert("Studentsdetails", null, studentValues);
            if (studentResult == -1) {
                return false;
            }

            // Insert into Feedetails
            ContentValues feeValues = new ContentValues();
            String today = new SimpleDateFormat("dd/MM/yyyy").format(Calendar.getInstance().getTime());
            feeValues.put("regno", regno);
            feeValues.put("fee_paid", "0");
            feeValues.put("fee_balance", total_fee);
            feeValues.put("total_fee", total_fee);
            feeValues.put("completion_date", "");
            feeValues.put("date_of_payment", today);

            long feeResult = DB.insert("Feedetails", null, feeValues);
            if (feeResult == -1) {
                return false;
            }

            DB.setTransactionSuccessful();
            return true;
        } finally {
            DB.endTransaction();
        }
    }
    
    // === FEE METHODS ===

    public Boolean updateFeeDetails(String regno, String fee_paid, String fee_balance, String completion_date, String date_of_payment) {
        SQLiteDatabase DB = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("fee_paid", fee_paid);
        values.put("fee_balance", fee_balance);
        values.put("completion_date", completion_date);
        values.put("date_of_payment", date_of_payment);

        Cursor cursor = DB.rawQuery("SELECT * FROM Feedetails WHERE regno = ?", new String[]{regno});
        if (cursor.getCount() > 0) {
            long result = DB.update("Feedetails", values, "regno=?", new String[]{regno});
            return result != -1;
        }
        return false;
    }


    // COMBINED (JOINED) QUERYING

    public Cursor getBalance (String regno)
    {
        SQLiteDatabase DB = this.getWritableDatabase();
        Cursor cursor = DB.rawQuery("Select fee_balance from Feedetails where regno = ?", new String[]{regno});
        if (cursor.getCount() > 0) {
            return cursor;
        } else {
            return null;
        }
    }

    public Cursor getFullStudentInfo(String regno) {
        SQLiteDatabase DB = this.getWritableDatabase();
        return DB.rawQuery(
                "SELECT s.*, f.fee_paid, f.fee_balance, f.completion_date, f.date_of_payment " +
                        "FROM Studentsdetails s " +
                        "LEFT JOIN Feedetails f ON s.regno = f.regno " +
                        "WHERE s.regno = ?",
                new String[]{regno});
    }

    public Cursor getAllWithFeeDetails() {
        SQLiteDatabase DB = this.getWritableDatabase();
        return DB.rawQuery(
                "SELECT s.*, f.fee_paid, f.fee_balance, f.completion_date, f.date_of_payment " +
                        "FROM Studentsdetails s " +
                        "LEFT JOIN Feedetails f ON s.regno = f.regno",
                null);
    }


}
