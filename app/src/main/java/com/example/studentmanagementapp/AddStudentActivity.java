package com.example.studentmanagementapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class AddStudentActivity extends AppCompatActivity {

    EditText etName, etCourse, etPhone;
    Button btnSave;

    DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_student);

        etName = findViewById(R.id.etName);
        etCourse = findViewById(R.id.etCourse);
        etPhone = findViewById(R.id.etPhone);
        btnSave = findViewById(R.id.btnSave);

        databaseReference = FirebaseDatabase.getInstance().getReference("Students");

        btnSave.setOnClickListener(v -> saveStudent());
    }

    private void saveStudent(){

        String name = etName.getText().toString();
        String course = etCourse.getText().toString();
        String phone = etPhone.getText().toString();

        String id = databaseReference.push().getKey();

        Student student = new Student(id,name,course,phone);

        databaseReference.child(id).setValue(student);

        Toast.makeText(this,"Student Added",Toast.LENGTH_SHORT).show();

        // Redirect to MainActivity
        Intent intent = new Intent(AddStudentActivity.this, MainActivity.class);
        startActivity(intent);
        finish(); // close this page
    }
}
