package com.example.attendenceapp;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class AddStudentActivity extends AppCompatActivity {

    private TextInputEditText etStudentName, etRollNumber, etClassName;
    private MaterialButton btnSave, btnClear;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_student);

        etStudentName = findViewById(R.id.etStudentName);
        etRollNumber = findViewById(R.id.etRollNumber);
        etClassName = findViewById(R.id.etClassName);
        btnSave = findViewById(R.id.btnSave);
        btnClear = findViewById(R.id.btnClear);

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveStudent();
            }
        });

        btnClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFields();
            }
        });
    }

    private void saveStudent() {
        String name = etStudentName.getText().toString().trim();
        String roll = etRollNumber.getText().toString().trim();
        String className = etClassName.getText().toString().trim();

        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(roll) || TextUtils.isEmpty(className)) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        Student student = new Student(name, roll, className);
        DataManager.studentList.add(student);

        Toast.makeText(this, "Student added successfully!", Toast.LENGTH_SHORT).show();
        clearFields();
    }

    private void clearFields() {
        etStudentName.setText("");
        etRollNumber.setText("");
        etClassName.setText("");
    }
}
