package com.example.lab4;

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
    Button addButton, browseButton;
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

        // เชื่อมต่อปุ่มกับ ID ที่ถูกต้องตามไฟล์ XML
        addButton = findViewById(R.id.addButton);
        browseButton = findViewById(R.id.browseButton);

        progressBar = findViewById(R.id.progressBar);
        logo = findViewById(R.id.imageView);

        progressBar.setVisibility(View.GONE);
        logo.setImageResource(R.drawable.note);

        // โค้ดสำหรับปุ่ม Add
        addButton.setOnClickListener(view -> {
            Intent addNoteIntent = new Intent(MainActivity.this, AddNoteActivity.class);
            startActivity(addNoteIntent);
        });

        // โค้ดสำหรับปุ่ม Browse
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
                    Intent browseNoteIntent = new Intent(MainActivity.this, BrowseNoteActivity.class);
                    startActivity(browseNoteIntent);
                });
            }).start();
        });
    }
}