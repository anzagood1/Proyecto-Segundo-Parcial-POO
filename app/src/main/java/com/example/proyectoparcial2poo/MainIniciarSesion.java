package com.example.proyectoparcial2poo;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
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

import Modelo.CredencialesInvalidadasException;
import Modelo.Usuario;

public class MainIniciarSesion extends AppCompatActivity {

    private EditText editusuario;
    private EditText editcontrasenia;
    private Button btniniciar;
    private static ArrayList<Usuario> usuarios;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_iniciar_sesion);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        editusuario= findViewById(R.id.editusuario);
        editusuario.setTextColor(Color.BLACK);

        editcontrasenia= findViewById(R.id.editcontrasenia);
        editcontrasenia.setTextColor(Color.BLACK);

        btniniciar= findViewById(R.id.btniniciar);
        btniniciar.setBackgroundColor(Color.parseColor("#c30813"));
        btniniciar.setTextColor(Color.WHITE);

        getWindow().getDecorView().setBackgroundColor(Color.parseColor("#ffffff"));

        cargarUsuarios();
    }

    private void cargarUsuarios(){
        usuarios = new ArrayList<>();
        File file = new File(getFilesDir(), "/usuarios.txt");
        try (BufferedReader br = new BufferedReader(new FileReader(file))){
            String linea;
            while ((linea=br.readLine())!=null){
                String[] datos= linea.split(",");
                int codigo= Integer.parseInt(datos[0]);
                String nombre= datos[1];
                String apellido= datos[2];
                String user= datos[3];
                String pass= datos[4];

                Usuario usu= new Usuario(codigo,nombre,apellido,user,pass);
                usuarios.add(usu);

            }
        } catch (FileNotFoundException e) {
            e.getMessage();
        } catch (IOException e1) {
            e1.getMessage();
        }
    }

    private void verificarcredenciales(String usuario, String contrasenia) throws CredencialesInvalidadasException {
        for (Usuario user:usuarios){
            if(user.getUsuario().equals(usuario) && user.getContrasenia().equals(contrasenia)) {
                Intent intent = new Intent(this, MainElegirPelicula.class);
                startActivity(intent);
                return ;
            }
        }
        throw new CredencialesInvalidadasException();

    }

    public void iniciarsesion(View view){
        try{
            String usuario= editusuario.getText().toString();
            String contrasenia= editcontrasenia.getText().toString();
            verificarcredenciales(usuario,contrasenia);
        }catch(CredencialesInvalidadasException e3){
            Toast.makeText(this,e3.getMessage(),Toast.LENGTH_LONG).show();
        }
    }
}