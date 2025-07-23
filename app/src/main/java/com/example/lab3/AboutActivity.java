package com.example.lab3;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AboutActivity extends AppCompatActivity {

    Button Backtohome;
    TextView aboutInfo;
    AlertDialog.Builder alertBox;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_about);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Backtohome = findViewById(R.id.button3); //Event source
        Backtohome.setOnClickListener(new View.OnClickListener() {//Event Listener
            @Override
            public void onClick(View v) {
                //do something
                Intent back = new Intent(getApplicationContext(), MainActivity.class);
                startActivity(back);


            }
        });
        alertBox = new AlertDialog.Builder(this);
        aboutInfo = findViewById(R.id.textView2);
        aboutInfo.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                //System.out.printint("Touch");
                //code here
                alertBox.setTitle("CPE DEW LAB");
                alertBox.setMessage("Contact me; Robotic and Automation Building,Computer Engineering");
                alertBox.setCancelable(true);
                alertBox.show();
                return false;
            }
        });
    }

}