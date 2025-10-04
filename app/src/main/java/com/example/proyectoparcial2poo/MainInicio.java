package com.example.proyectoparcial2poo;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainInicio extends AppCompatActivity {

    private Button btnIniciarSesion;
    private Button btnEstrenosProx;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_inicio);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnIniciarSesion =findViewById(R.id.iniciarsesion);
        btnIniciarSesion.setBackgroundColor(Color.parseColor("#c30813"));
        btnIniciarSesion.setTextColor(Color.WHITE);

        btnEstrenosProx = findViewById(R.id.estrenosprox);
        btnEstrenosProx.setBackgroundColor(Color.parseColor("#c30813"));
        btnEstrenosProx.setTextColor(Color.WHITE);

        getWindow().getDecorView().setBackgroundColor(Color.parseColor("#ffffff"));

    }

    public void proxEstrenos(View view){
        Intent intent = new Intent(this, MainProximosEstrenos.class);
        startActivity(intent);
    }

    public void iniciarSesion(View v) {
        Intent intent = new Intent(this, MainIniciarSesion.class);
        startActivity(intent);
    }

}