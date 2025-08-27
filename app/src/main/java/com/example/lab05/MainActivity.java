package com.example.lab05;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button addButton, aboutButton, browseButton;
    ImageView logo;
    ProgressBar progressBar;



    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // แก้ไขการเชื่อมต่อปุ่มให้ใช้ ID ที่ถูกต้องตามไฟล์ XML:
        // - R.id.addButton สำหรับปุ่ม Add
        // - R.id.browseButton สำหรับปุ่ม Browse
        // - R.id.aboutButton สำหรับปุ่ม About
        // assuming your XML has these IDs now.
        addButton = findViewById(R.id.addButton);
//        aboutButton = findViewById(R.id.aboutButton);
        browseButton = findViewById(R.id.browseButton);

        progressBar = findViewById(R.id.progressBar);
        logo = findViewById(R.id.imageView);

        progressBar.setVisibility(View.GONE);
        logo.setImageResource(R.drawable.note);

        addButton.setOnClickListener(view -> {
            Intent addNote = new Intent(MainActivity.this, AddNoteActivity.class);
            startActivity(addNote);
        });

        /*aboutButton.setOnClickListener(view -> {
            Intent aboutMe = new Intent(MainActivity.this, AboutmeActivity.class);
            startActivity(aboutMe);
        });*/

        browseButton.setOnClickListener(v -> {
            progressBar.setVisibility(View.VISIBLE);
            new Thread(() -> {
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    Intent browseNote = new Intent(MainActivity.this, BrowseNoteActivity.class);
                    startActivity(browseNote);
                });
            }).start();
        });
    }
}
