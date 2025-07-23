package com.example.lab4;


import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AboutmeActivity extends AppCompatActivity {

    Button Aboutme;
    TextView aboutInfo;
    AlertDialog.Builder alertBox;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_aboutme);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Aboutme = findViewById(R.id.button3);
        Aboutme.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                System.out.println("Abut me");
                Intent aboutMe = new Intent(getApplicationContext(), MainActivity.class);
                startActivity(aboutMe);
            };
        });

        alertBox = new AlertDialog.Builder(this);
        aboutInfo = findViewById(R.id.textView2);
        aboutInfo.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View view, MotionEvent motionEvent) {
                //System.out.println("Touch");
                alertBox.setTitle("CPE Dev Lap");
                alertBox.setMessage("Contact mw: Robotic and Automation Building");
                alertBox.setCancelable(true);
                alertBox.show();
                return false;
            }
        });


    }
}