package com.example.komunikacjaaktywno;


import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText editTextMessage;
    Button btnSend;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextMessage = findViewById(R.id.editTextMessage);
        btnSend = findViewById(R.id.btnSend);


        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, new FirstFragment())
                .commit();

        btnSend.setOnClickListener(v -> {
            String text = editTextMessage.getText().toString();

            FirstFragment fragment = (FirstFragment)
                    getSupportFragmentManager()
                            .findFragmentById(R.id.fragment_container);

            if (fragment != null) {
                fragment.updateText(text);
            }
        });
    }
}