package com.example.attendenceapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
       super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        MaterialButton btnAddStudent = findViewById(R.id.btnAddStudent);
        MaterialButton btnViewStudents = findViewById(R.id.btnViewStudents);
        MaterialButton btnGenerateCode = findViewById(R.id.btnGenerateCode);
        MaterialButton btnMarkAttendance = findViewById(R.id.btnMarkAttendance);
        MaterialButton btnAnalytics = findViewById(R.id.btnAnalytics);

        btnAddStudent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, AddStudentActivity.class));
            }
        });

        btnViewStudents.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, ViewStudentsActivity.class));
            }
        });

        btnGenerateCode.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, GenerateCodeActivity.class));
            }
        });

        btnMarkAttendance.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, MarkAttendanceActivity.class));
            }
        });

        btnAnalytics.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, AnalyticsActivity.class));
            }
        });
    }
}
