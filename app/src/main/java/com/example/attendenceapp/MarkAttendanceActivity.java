package com.example.attendenceapp;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class MarkAttendanceActivity extends AppCompatActivity {

    private TextInputEditText etMarkStudentName, etAttendanceCode;
    private MaterialButton btnSubmitAttendance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mark_attendance);

        etMarkStudentName = findViewById(R.id.etMarkStudentName);
        etAttendanceCode = findViewById(R.id.etAttendanceCode);
        btnSubmitAttendance = findViewById(R.id.btnSubmitAttendance);

        btnSubmitAttendance.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                markAttendance();
            }
        });
    }

    private void markAttendance() {
        String studentInfo = etMarkStudentName.getText().toString().trim();
        String enteredCode = etAttendanceCode.getText().toString().trim();

        if (TextUtils.isEmpty(studentInfo) || TextUtils.isEmpty(enteredCode)) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (DataManager.currentAttendanceCode.isEmpty()) {
            Toast.makeText(this, "No active attendance code. Teacher must generate one first.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (enteredCode.equals(DataManager.currentAttendanceCode)) {
            // Find student if possible (simplified logic)
            String roll = "N/A";
            String name = studentInfo;

            // Try to find if the input matches any roll number or name in our list
            for(Student s : DataManager.studentList) {
                if(s.getRollNumber().equalsIgnoreCase(studentInfo) || s.getName().equalsIgnoreCase(studentInfo)) {
                    name = s.getName();
                    roll = s.getRollNumber();
                    break;
                }
            }

            Attendance attendance = new Attendance(name, roll, "Present");
            DataManager.attendanceList.add(attendance);

            new AlertDialog.Builder(this)
                    .setTitle("Success")
                    .setMessage("Attendance Marked Present for " + name)
                    .setPositiveButton("OK", (dialog, which) -> finish())
                    .setCancelable(false)
                    .show();

        } else {
            new AlertDialog.Builder(this)
                    .setTitle("Incorrect Code")
                    .setMessage("The code you entered is incorrect. Attendance not marked.")
                    .setPositiveButton("Try Again", null)
                    .show();
        }
    }
}
