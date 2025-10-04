package com.example.proyectoparcial2poo;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.DrawableRes;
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
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

import Modelo.DatosIncompletosException;
import Modelo.Funcion;
import Modelo.Pelicula;
import Modelo.SinFuncionException;

public class MainElegirFuncion extends AppCompatActivity {
    private ArrayList<Pelicula> peliculas;
    private ArrayList<Funcion> funciones;
    private ArrayList<Funcion> posibles = new ArrayList<>();
    private Pelicula peliculaelegida;
    private TextView titulopelicula;
    private TextView duracionpelicula;
    private EditText fechaelegida;
    private EditText cantidadentradas;
    private Spinner spfunciones;
    private Button btncontinuar;
    private Button btncancelar;
    private ImageView imagenpelicula;
    private String fechaSeleccionada;
    private Funcion funcionelegida;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_elegir_funcion);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        getWindow().getDecorView().setBackgroundColor(Color.parseColor("#ffffff"));

        titulopelicula= findViewById(R.id.titulopelicula);
        duracionpelicula= findViewById(R.id.duracionpelicula);
        fechaelegida= findViewById(R.id.fechacalendar);
        cantidadentradas= findViewById(R.id.cantidadentradas);

        btncontinuar= findViewById(R.id.btncontinuar);
        btncontinuar.setBackgroundColor(Color.parseColor("#c30813"));
        btncontinuar.setTextColor(Color.WHITE);

        btncancelar= findViewById(R.id.brncancelar);
        btncancelar.setBackgroundColor(Color.parseColor("#c30813"));
        btncancelar.setTextColor(Color.WHITE);

        imagenpelicula= findViewById(R.id.imagenpelicula);
        spfunciones= findViewById(R.id.spfunciones);

        Intent intentObtenido= getIntent();
        peliculaelegida= (Pelicula) intentObtenido.getSerializableExtra("pelicula");
        int idDrawable = getResources().getIdentifier(peliculaelegida.getNombreArchivoImagen(), "drawable", getPackageName());

        titulopelicula.setText(peliculaelegida.getTitulo());
        duracionpelicula.setText(peliculaelegida.getDuracion());
        imagenpelicula.setImageResource(idDrawable);

        cargarpeliculas();
        cargarfunciones();

        fechaelegida.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Calendar calendar = Calendar.getInstance();
                int year = calendar.get(Calendar.YEAR);
                int month = calendar.get(Calendar.MONTH);
                int day = calendar.get(Calendar.DAY_OF_MONTH);

                DatePickerDialog datePicker = new DatePickerDialog(MainElegirFuncion.this, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker datePicker, int aniosel, int messel, int diasel) {
                        String mes = String.valueOf(messel + 1);
                        String dia = String.valueOf(diasel);
                        if(messel < 10){
                            mes = 0 + mes;
                        }
                        if(diasel<10){
                            dia = 0+ dia;
                        }
                        fechaSeleccionada =  dia + "/" + mes + "/" + aniosel;
                        fechaelegida.setText(fechaSeleccionada);
                        ArrayAdapter<String> adaptador;
                        try{
                            adaptador = new ArrayAdapter<>(MainElegirFuncion.this, android.R.layout.simple_spinner_item, mostrarfuncionessegunfecha(peliculaelegida));
                            adaptador.setDropDownViewResource(R.layout.spinner_design);
                            spfunciones.setAdapter(adaptador);
                        }catch (SinFuncionException e){
                            Toast.makeText(MainElegirFuncion.this,e.getMessage(), Toast.LENGTH_LONG).show();
                        }
                    }
                }, year, month, day);
                datePicker.show();
            }
        });
spfunciones.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int pos, long id) {
        ((TextView) parent.getChildAt(0)).setTextColor(Color.BLACK);
        ((TextView) parent.getChildAt(0)).setTextSize(20);
    }

    public void onNothingSelected(AdapterView<?> parent) {

    }
});


        btncontinuar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                try{
                    if(cantidadentradas.getText().toString().isEmpty()||spfunciones.getSelectedItemPosition() <= 0||fechaelegida.getText().toString().isEmpty()) {
                        throw new DatosIncompletosException();
                    } else{
                        Intent intent= new Intent(MainElegirFuncion.this, MainPagar.class);
                        intent.putExtra("cantidadentradas", Integer.parseInt(cantidadentradas.getText().toString()));
                        intent.putExtra("peliculaelegida", peliculaelegida);
                        intent.putExtra("funcionelegida", posibles.get((spfunciones.getSelectedItemPosition()-1)));
                        startActivity(intent);
                    }
                }catch (DatosIncompletosException e){
                    Toast.makeText(MainElegirFuncion.this,e.getMessage(), Toast.LENGTH_LONG).show();
                }catch(NumberFormatException e) {
                    Toast.makeText(MainElegirFuncion.this,"La cantidad de entradas debe ser un entero", Toast.LENGTH_LONG).show();
                }
            }
        });

        btncancelar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(MainElegirFuncion.this, MainElegirPelicula.class);
                startActivity(intent);
            }
        });

    }

    private ArrayList<String> mostrarfuncionessegunfecha(Pelicula peliculaelegida) throws SinFuncionException{
        ArrayList<String> funcionesxfecha= new ArrayList<>();
        funcionesxfecha.add("Seleccione su funcion");
        for (Funcion fun : funciones) {
            if (fechaelegida.getText().toString().equals(fun.getFecha()) && peliculaelegida.getIdPelicula()==fun.getIdpelicula()) {
                funcionesxfecha.add(fun.toString());
                posibles.add(fun);
            }
        }
        if(funcionesxfecha.isEmpty()) {
            throw new SinFuncionException();
        }
        return funcionesxfecha;
    }

    private void cargarpeliculas(){
        peliculas= new ArrayList<>();
        File arch= new File(getFilesDir(), "/peliculas.txt");
        try(BufferedReader bf= new BufferedReader(new FileReader(arch))){
            String linea;
            while((linea= bf.readLine())!=null){
                String[] datos= linea.split(",");
                int id= Integer.parseInt(datos[0]);
                String titulo= datos[1];
                String duracion= datos[2];
                String imagen= datos[3];

                Pelicula peli= new Pelicula(id,titulo,duracion,imagen);
                peliculas.add(peli);
            }
        } catch (FileNotFoundException e) {
            Toast.makeText(this, "El archivo no fue encontrado", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void cargarfunciones(){
        funciones= new ArrayList<>();
        File arch1= new File(getFilesDir(),"/funciones.txt");
        try(BufferedReader bf1= new BufferedReader(new FileReader(arch1))){
            String linea;
            while((linea=bf1.readLine())!=null){
                String[] datosf= linea.split(",");
                int idfun= Integer.parseInt(datosf[0]);
                int idpel= Integer.parseInt(datosf[1]);
                String fecha= datosf[2];
                String hora= datosf[3];
                String sala= datosf[4];

                Funcion funcion= new Funcion(idfun, idpel, fecha, hora, sala);
                funciones.add(funcion);
            }
        } catch (FileNotFoundException e) {
            Toast.makeText(this, "El archivo no fue encontrado", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

}