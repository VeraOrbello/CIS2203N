package com.example.hellocampus;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Set Student ID in Action Bar using string resource
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(R.string.student_id);
        }

        Button myButton = findViewById(R.id.btnChangeName);
        final TextView myText = findViewById(R.id.tvDepartment);

        // Replaced anonymous OnClickListener with lambda and used string resource
        myButton.setOnClickListener(v -> myText.setText(R.string.student_name));
    }
}
