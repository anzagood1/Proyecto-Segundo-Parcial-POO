package com.example.proyectoparcial2poo;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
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
import java.util.Collections;

import Modelo.Estreno;

public class MainProximosEstrenos extends AppCompatActivity {

    private Button btnOrdenar;
    private Button btnSalir;
    private TableLayout tblEstrenos;
    private ArrayList<Estreno> listaEstrenos;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_proximos_estrenos);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btnOrdenar = findViewById(R.id.btnOrdenar);
        btnOrdenar.setBackgroundColor(Color.parseColor("#c30813"));
        btnOrdenar.setTextColor(Color.WHITE);

        btnSalir = findViewById(R.id.btnSalir);
        btnSalir.setBackgroundColor(Color.parseColor("#c30813"));
        btnSalir.setTextColor(Color.WHITE);

        tblEstrenos = findViewById(R.id.tblEstrenos);

        getWindow().getDecorView().setBackgroundColor(Color.parseColor("#ffffff"));
        cargarEstrenos();
        mostrarDatosEstrenos();
    }

    private void cargarEstrenos() {
        listaEstrenos = new ArrayList<Estreno>();
        File file = new File(getFilesDir(), "/estrenos.txt");
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String [] datos = line.split(",");
                Estreno est = new Estreno(Integer.parseInt(datos[0]), datos[1], datos[2]);
                listaEstrenos.add(est);
            }
        } catch (FileNotFoundException e) {
            Toast.makeText(this, "El archivo no fue encontrado", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void mostrarDatosEstrenos(){

        TableRow trHeader=new TableRow(this);
        TableRow.LayoutParams params=new TableRow.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT,1);

        GradientDrawable borderT = new GradientDrawable();
        borderT.setStroke(4, 0xFF000000); // Grosor de 4px, color negro
        borderT.setCornerRadius(10);
        tblEstrenos.setBackground(borderT);

        TextView titCodigo=new TextView(this);
        titCodigo.setText(" Codigo Estreno");
        titCodigo.setTextColor(Color.BLACK);
        titCodigo.setLayoutParams(params);

        TextView titNombre=new TextView(this);
        titNombre.setText(" Nombre Estreno");
        titNombre.setTextColor(Color.BLACK);
        titNombre.setLayoutParams(params);

        TextView titFecha=new TextView(this);
        titFecha.setText("Fecha Estreno");
        titFecha.setTextColor(Color.BLACK);
        titFecha.setLayoutParams(params);

        trHeader.addView(titCodigo);
        trHeader.addView(titNombre);
        trHeader.addView(titFecha);

        tblEstrenos.addView(trHeader);


        for(Estreno estreno:listaEstrenos){

            TableRow tr=new TableRow(this);
            tr.setPadding(20, 20, 20, 20);
            GradientDrawable border = new GradientDrawable();
            border.setStroke(3, 0xFF000000); // Grosor 3px, color negro
            tr.setBackground(border);

            TextView t1=new TextView(this);
            t1.setText(String.valueOf(estreno.getIdPelicula()));
            t1.setTextColor(Color.BLACK);
            t1.setLayoutParams(params);

            TextView t2=new TextView(this);
            t2.setText(String.valueOf(estreno.getTitulo()));
            t2.setTextColor(Color.BLACK);
            t2.setLayoutParams(params);

            TextView t3=new TextView(this);
            t3.setText(String.valueOf(estreno.getFecha()));
            t3.setTextColor(Color.BLACK);
            t3.setLayoutParams(params);

            tr.addView(t1);
            tr.addView(t2);
            tr.addView(t3);

            tblEstrenos.addView(tr);
        }

    }

    public void Ordenar(View view){
        tblEstrenos.removeAllViews();
        Collections.sort(listaEstrenos);
        mostrarDatosEstrenos();
    }

    public void Salir(View view){
        Intent intent=new Intent(this, MainInicio.class);
        startActivity(intent);

    }

}