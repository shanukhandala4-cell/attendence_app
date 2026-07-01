package com.example.attendenceapp;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import java.util.Random;

public class GenerateCodeActivity extends AppCompatActivity {

    private TextView tvGeneratedCode;
    private MaterialButton btnGenerate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_generate_code);

        tvGeneratedCode = findViewById(R.id.tvGeneratedCode);
        btnGenerate = findViewById(R.id.btnGenerate);

        // Display current code if it exists
        if (!DataManager.currentAttendanceCode.isEmpty()) {
            tvGeneratedCode.setText(DataManager.currentAttendanceCode);
        }

        btnGenerate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                generateCode();
            }
        });
    }

    private void generateCode() {
        Random random = new Random();
        int code = 1000 + random.nextInt(9000); // Generates a 4-digit number
        DataManager.currentAttendanceCode = String.valueOf(code);
        tvGeneratedCode.setText(DataManager.currentAttendanceCode);
    }
}
