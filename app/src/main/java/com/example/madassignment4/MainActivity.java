package com.example.madassignment4;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private EditText etStudentName, etSection;
    private Button btnSaveStudent, btnViewStudents;
    private TextView tvStatus;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        db = FirebaseFirestore.getInstance();

        etStudentName = findViewById(R.id.etStudentName);
        etSection = findViewById(R.id.etSection);
        btnSaveStudent = findViewById(R.id.btnSaveStudent);
        btnViewStudents = findViewById(R.id.btnViewStudents);
        tvStatus = findViewById(R.id.tvStatus);

        btnSaveStudent.setOnClickListener(v -> saveStudent());

        btnViewStudents.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, StudentListActivity.class);
            startActivity(intent);
        });
    }

    private void saveStudent() {
        String name = etStudentName.getText().toString().trim();
        String section = etSection.getText().toString().trim();

        if (TextUtils.isEmpty(name)) {
            etStudentName.setError("Student Name is required");
            etStudentName.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(section)) {
            etSection.setError("Section is required");
            etSection.requestFocus();
            return;
        }

        // Disable Save while a save is running
        btnSaveStudent.setEnabled(false);
        tvStatus.setText("Saving student...");

        DocumentReference counterRef = db.collection("counters").document("students");

        db.runTransaction(transaction -> {
            DocumentSnapshot snapshot = transaction.get(counterRef);
            long lastNumber = 0;
            if (snapshot.exists() && snapshot.contains("lastNumber")) {
                Long val = snapshot.getLong("lastNumber");
                if (val != null) {
                    lastNumber = val;
                }
            }
            long newNumber = lastNumber + 1;

            String docId = String.format(Locale.getDefault(), "Student-%02d", newNumber);
            DocumentReference studentRef = db.collection("students").document(docId);

            Map<String, Object> studentData = new HashMap<>();
            studentData.put("name", name);
            studentData.put("section", section);
            studentData.put("number", newNumber);

            transaction.set(studentRef, studentData);

            if (!snapshot.exists()) {
                transaction.set(counterRef, Collections.singletonMap("lastNumber", newNumber));
            } else {
                transaction.update(counterRef, "lastNumber", newNumber);
            }

            return docId;
        }).addOnSuccessListener(docId -> {
            btnSaveStudent.setEnabled(true);
            tvStatus.setText("Saved successfully! ID: " + docId);
            etStudentName.setText("");
            etSection.setText("");
            Toast.makeText(MainActivity.this, "Saved " + docId, Toast.LENGTH_SHORT).show();
        }).addOnFailureListener(e -> {
            btnSaveStudent.setEnabled(true);
            tvStatus.setText("Save failed: " + e.getMessage());
            Toast.makeText(MainActivity.this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
        });
    }
}
