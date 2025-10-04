package com.example.proyectoparcial2poo;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

import Modelo.Pelicula;

public class MainElegirPelicula extends AppCompatActivity {
    private LinearLayout lytPelis;
    private ArrayList<Pelicula> listaPeliculas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_elegir_pelicula);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        lytPelis = findViewById(R.id.linearPeliculas);
        getWindow().getDecorView().setBackgroundColor(Color.parseColor("#ffffff"));

        cargarPeliculas();
        for(Pelicula pelicula: listaPeliculas){
            ImageButton poster = new ImageButton(this);
            poster.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT,1400));
            poster.setScaleType(ImageView.ScaleType.CENTER_CROP);
            String imagen = pelicula.getNombreArchivoImagen();
            int imagenId = this.getResources().getIdentifier(imagen, "drawable", this.getPackageName());
            try {
                poster.setImageResource(imagenId);
                poster.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(MainElegirPelicula.this, MainElegirFuncion.class);
                        intent.putExtra("pelicula", pelicula);
                        startActivity(intent);
                    }
                });
                lytPelis.addView(poster);
            }catch (Exception e){
                Toast.makeText(this, "Imagen no encontrada", Toast.LENGTH_SHORT).show();
            }

        }
    }

    private void cargarPeliculas() {
        listaPeliculas = new ArrayList<Pelicula>();
        File file = new File(getFilesDir(), "/peliculas.txt");
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String [] datos = line.split(",");
                Pelicula peli = new Pelicula(Integer.parseInt(datos[0]), datos[1], datos[2], datos[3]);
                listaPeliculas.add(peli);
            }
        } catch (FileNotFoundException e) {
            Toast.makeText(this, "El archivo no fue encontrado", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

}