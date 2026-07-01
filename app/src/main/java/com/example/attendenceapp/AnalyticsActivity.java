package com.example.attendenceapp;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class AnalyticsActivity extends AppCompatActivity {

    private TextView tvTotalPresent, tvTotalAbsent;
    private RecyclerView rvPresentStudents;
    private AttendanceAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_analytics);

        tvTotalPresent = findViewById(R.id.tvTotalPresent);
        tvTotalAbsent = findViewById(R.id.tvTotalAbsent);
        rvPresentStudents = findViewById(R.id.rvPresentStudents);

        updateAnalytics();

        adapter = new AttendanceAdapter(DataManager.attendanceList);
        rvPresentStudents.setLayoutManager(new LinearLayoutManager(this));
        rvPresentStudents.setAdapter(adapter);
    }

    private void updateAnalytics() {
        int presentCount = DataManager.attendanceList.size();
        int totalStudents = DataManager.studentList.size();
        int absentCount = totalStudents - presentCount;
        if (absentCount < 0) absentCount = 0; // Simple logic safeguard

        tvTotalPresent.setText(String.valueOf(presentCount));
        tvTotalAbsent.setText(String.valueOf(absentCount));
    }
}
