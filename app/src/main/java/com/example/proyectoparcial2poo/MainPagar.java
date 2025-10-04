package com.example.proyectoparcial2poo;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectOutputStream;

import Modelo.DatosIncompletosException;
import Modelo.Funcion;
import Modelo.Pago;
import Modelo.Pelicula;

public class MainPagar extends AppCompatActivity {
    private Button btnPagar;

    private Button btnCancelar;

    private EditText nombreInput;

    private EditText TarjetaInput;

    private EditText CVVinput;

    private RadioButton Mastercard;

    private RadioButton Visa;

    private CheckBox aceptoTer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_pagar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btnPagar = findViewById(R.id.btnPagar);
        btnPagar.setBackgroundColor(Color.parseColor("#c30813"));
        btnPagar.setTextColor(Color.WHITE);

        btnCancelar = findViewById(R.id.btnCancelar);
        btnCancelar.setBackgroundColor(Color.parseColor("#c30813"));
        btnCancelar.setTextColor(Color.WHITE);

        nombreInput = findViewById(R.id.NombreInput);

        TarjetaInput = findViewById(R.id.TarjetaInput);

        CVVinput = findViewById(R.id.CVVinput);

        Mastercard = findViewById(R.id.Mastercard);
        Mastercard.setButtonTintList(ColorStateList.valueOf(Color.BLACK));

        Visa = findViewById(R.id.Visa);
        Visa.setButtonTintList(ColorStateList.valueOf(Color.BLACK));

        aceptoTer = findViewById(R.id.aceptoTer);

        getWindow().getDecorView().setBackgroundColor(Color.parseColor("#ffffff"));


        Intent intentObtenido = getIntent();
        Funcion funcionElegida = (Funcion) intentObtenido.getSerializableExtra("funcionelegida");
        Pelicula peliculaElegida = (Pelicula) intentObtenido.getSerializableExtra("peliculaelegida");
        int cantidadEntradas = (Integer) intentObtenido.getSerializableExtra("cantidadentradas");
        int idFuncion = funcionElegida.getIdfuncion();
        String nombretxt = peliculaElegida.getTitulo();
        String duraciontxt = peliculaElegida.getDuracion();
        String fechatxt = funcionElegida.getFecha();
        String funciontxt = funcionElegida.getHora() + " - " + salaBonita(funcionElegida.getSala());
        double TotalAPagar = cantidadEntradas * 5.00;

        btnPagar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                boolean tarjeta = Mastercard.isChecked()||Visa.isChecked();
                if (nombreInput.getText().toString().isEmpty() || TarjetaInput.getText().toString().isEmpty() || CVVinput.getText().toString().isEmpty() || !aceptoTer.isChecked()||!tarjeta) {
                    DatosIncompletosException e = new DatosIncompletosException();
                    Toast.makeText(MainPagar.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                } else {
                    String tipoTarjeta = "";
                    if (Mastercard.isChecked()) {
                        tipoTarjeta = "Mastercard";
                    } else if (Visa.isChecked()) {
                        tipoTarjeta = "Visa";
                    }
                    File filePagos = new File(getFilesDir(), "/pagos.txt");
                    File fileSer = new File(getFilesDir(), "/funcion" + idFuncion + ".bin");
                    try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePagos, true)); ObjectOutputStream ser = new ObjectOutputStream(new FileOutputStream(fileSer, true))) {
                        int cvv = Integer.parseInt(CVVinput.getText().toString());
                        Pago p = new Pago(funcionElegida.getIdfuncion(), nombreInput.getText().toString(), Long.parseLong(TarjetaInput.getText().toString()), tipoTarjeta, cantidadEntradas, TotalAPagar);
                        bw.write(p.toString());
                        bw.newLine();
                        ser.writeObject(p);
                        Toast.makeText(MainPagar.this, "Su pago esta siendo registrado...", Toast.LENGTH_SHORT).show();
                        Thread.sleep(3000);
                        Toast.makeText(MainPagar.this, "Pago registrado correcamente...", Toast.LENGTH_SHORT).show();
                        Thread.sleep(3000);
                        Toast.makeText(MainPagar.this, "Regresando al menu principal...", Toast.LENGTH_SHORT).show();
                        Thread.sleep(3000);
                        Intent intent = new Intent(MainPagar.this, MainInicio.class);
                        startActivity(intent);
                    } catch(NumberFormatException e) {
                        Toast.makeText(MainPagar.this, "Numero de Tarjeta/CVV deben ser enteros", Toast.LENGTH_SHORT).show();
                    }catch(IOException e) {
                        Toast.makeText(MainPagar.this, "Ha ocurrido un error durante la escritura", Toast.LENGTH_SHORT).show();
                    } catch (InterruptedException e) {
                    }
                }
            }

            ;
        });

        LinearLayout contenidoDinamico = findViewById(R.id.contenidoDinamico);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        params.setMargins(0, 0, 0, 16);

        TextView pelicula = new TextView(this);
        pelicula.setText("Pelicula: " + nombretxt);
        pelicula.setLayoutParams(params);
        pelicula.setTextColor(Color.BLACK);
        pelicula.setTextSize(20);
        contenidoDinamico.addView(pelicula);

        TextView duracion = new TextView(this);
        duracion.setText("Duracion: " + duraciontxt + " min");
        duracion.setLayoutParams(params);
        duracion.setTextColor(Color.BLACK);
        duracion.setTextSize(20);
        contenidoDinamico.addView(duracion);

        TextView fecha = new TextView(this);
        fecha.setText("Fecha: " + fechatxt);
        fecha.setLayoutParams(params);
        fecha.setTextColor(Color.BLACK);
        fecha.setTextSize(20);
        contenidoDinamico.addView(fecha);

        TextView funcion = new TextView(this);
        funcion.setText("Funcion: " + funciontxt);
        funcion.setLayoutParams(params);
        funcion.setTextColor(Color.BLACK);
        funcion.setTextSize(20);
        contenidoDinamico.addView(funcion);

        TextView entradas = new TextView(this);
        entradas.setText("Entradas: " + cantidadEntradas);
        entradas.setLayoutParams(params);
        entradas.setTextColor(Color.BLACK);
        entradas.setTextSize(20);
        contenidoDinamico.addView(entradas);

        TextView precio = new TextView(this);
        precio.setText("Total a pagar: " + TotalAPagar);
        precio.setLayoutParams(params);
        precio.setTextColor(Color.BLACK);
        precio.setTextSize(20);
        contenidoDinamico.addView(precio);
    }
    public void cancelar(View view) {
        Intent intent = new Intent(this, MainElegirPelicula.class);
        startActivity(intent);
    }

    public String salaBonita(String sala){
        sala = sala.substring(0, 1).toUpperCase() + sala.substring(1);
        sala = sala.replaceAll("(\\d)", " $1");
        return sala;
    }

}


