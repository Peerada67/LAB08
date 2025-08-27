package com.example.lab05;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

public class AddNoteActivity extends AppCompatActivity {

    EditText editUsername, editStudentId, editEmail;
    EditText editTitle, editContent;
    TextView showNote;
    // แก้ไขชื่อตัวแปรให้ตรงกับปุ่มใน XML
    Button createNoteBtn, backToMainBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_note);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize UI components โดยแก้ไขชื่อ ID ให้ตรงกับไฟล์ XML
        editUsername = findViewById(R.id.edit_text_user_name);
        editStudentId = findViewById(R.id.edit_text_student_id);
        editEmail = findViewById(R.id.edit_text_user_email);
        editTitle = findViewById(R.id.edit_text_text_note_title);
        editContent = findViewById(R.id.edit_text_text_note_content);
        showNote = findViewById(R.id.showNote);
        createNoteBtn = findViewById(R.id.button4);
        backToMainBtn = findViewById(R.id.homepage_button);

        // Event Listener สำหรับปุ่ม "เพิ่มโน้ต"
        createNoteBtn.setOnClickListener(v -> {
            String username = editUsername.getText().toString();
            String studentId = editStudentId.getText().toString();
            String email = editEmail.getText().toString();
            if (username.isEmpty() || studentId.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "โปรดกรอกข้อมูลผู้ใช้ให้ครบ", Toast.LENGTH_SHORT).show();
                return;
            }
            User user = new User(username, studentId, email);

            String title = editTitle.getText().toString();
            String content = editContent.getText().toString();
            String createdDate = new Date().toString();
            if (title.isEmpty() || content.isEmpty()) {
                Toast.makeText(this, "โปรดกรอกหัวข้อและเนื้อหาโน้ต", Toast.LENGTH_SHORT).show();
                return;
            }
            TextNote textNote = new TextNote(title, createdDate, user);
            textNote.setTextContent(content);
            showNote.setText(textNote.display());
        });

        // Event Listener สำหรับปุ่ม "กลับหน้าหลัก"
        backToMainBtn.setOnClickListener(v -> finish());
    }
}