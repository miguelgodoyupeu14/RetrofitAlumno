package com.cavanosa.crudretrofitapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        Button btnProductos = findViewById(R.id.btnProductos);
        Button btnAlumnos = findViewById(R.id.btnAlumnos);

        btnProductos.setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity.class));
        });

        btnAlumnos.setOnClickListener(v -> {
            startActivity(new Intent(this, AlumnoActivity.class));
        });
    }
}

