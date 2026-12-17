package com.example.madassignment4;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class StudentListActivity extends AppCompatActivity {

    private RecyclerView recyclerViewStudents;
    private TextView tvMessage;
    private FirebaseFirestore db;
    private List<Student> studentList;
    private StudentAdapter studentAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_list);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Student List");
        }

        recyclerViewStudents = findViewById(R.id.recyclerViewStudents);
        tvMessage = findViewById(R.id.tvMessage);

        recyclerViewStudents.setLayoutManager(new LinearLayoutManager(this));
        studentList = new ArrayList<>();
        studentAdapter = new StudentAdapter(studentList);
        recyclerViewStudents.setAdapter(studentAdapter);

        db = FirebaseFirestore.getInstance();

        loadStudents();
    }

    private void loadStudents() {
        tvMessage.setVisibility(View.VISIBLE);
        tvMessage.setText("Loading students...");
        recyclerViewStudents.setVisibility(View.GONE);

        db.collection("students")
                .orderBy("number", Query.Direction.ASCENDING)
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    studentList.clear();
                    for (QueryDocumentSnapshot doc : queryDocumentSnapshots) {
                        Student student = doc.toObject(Student.class);
                        student.setId(doc.getId());
                        studentList.add(student);
                    }

                    if (studentList.isEmpty()) {
                        tvMessage.setVisibility(View.VISIBLE);
                        tvMessage.setText("No students found.");
                        recyclerViewStudents.setVisibility(View.GONE);
                    } else {
                        tvMessage.setVisibility(View.GONE);
                        recyclerViewStudents.setVisibility(View.VISIBLE);
                        studentAdapter.notifyDataSetChanged();
                    }
                })
                .addOnFailureListener(e -> {
                    tvMessage.setVisibility(View.VISIBLE);
                    tvMessage.setText("Failed to load students: " + e.getMessage());
                    recyclerViewStudents.setVisibility(View.GONE);
                    Toast.makeText(StudentListActivity.this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
                });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
