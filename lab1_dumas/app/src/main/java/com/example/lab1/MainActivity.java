package com.example.lab1;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private TextView label;
    private Button actionBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        label = findViewById(R.id.helloTextView);
        actionBtn = findViewById(R.id.myButton);
        actionBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                updateLabel();
                showToastMessage();
            }
        });
    }

    private void updateLabel() {
        label.setText("Готово, все функціонує!");
    }

    private void showToastMessage() {
        Toast.makeText(
                MainActivity.this,
                "Привіт! Схоже, твоя кнопка працює 🙂",
                Toast.LENGTH_SHORT
        ).show();
    }
}
