package com.GamerSLER.prueba;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputLayout;

public class Register extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button registerbutton = findViewById(R.id.ButtonRegister);
        TextInputLayout nombre = findViewById(R.id.TextoInputNombre);
        TextInputLayout correo = findViewById(R.id.TextoInputCorreo);
        TextInputLayout contrasena = findViewById(R.id.TextoInputContraseña);
        TextInputLayout confirmarcontrasena = findViewById(R.id.TextoInputConfirmarContraseña);

        registerbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombreString = nombre.getEditText().getText().toString();
                String correoString = correo.getEditText().getText().toString();
                String contrasenaString = contrasena.getEditText().getText().toString();
                String confirmarcontrasenaString = confirmarcontrasena.getEditText().getText().toString();

                nombreVacio(nombreString);
                validarCorreo(correoString);
                validarContrasenas(contrasenaString, confirmarcontrasenaString);
            }
        });

    }
// Nombre no vacio, contraseña coinciden, email valido, sacar toast = "REGISTRADO"
    public void nombreVacio(String nombre){
        if (nombre.isEmpty()){
            System.out.println("Nombre no puede estar vacio");
            String nombrevacio = "El nombre no puede ser vacio";
            Toast NombreVacio = Toast.makeText(Register.this, nombrevacio, Toast.LENGTH_SHORT);
            NombreVacio.show();
        } else {
            System.out.println("Continuar nombre.");
        }
    }

    public void validarContrasenas(String contrasena, String contrasenaConfirmar){
        if (contrasena.isEmpty() || contrasenaConfirmar.isEmpty()){
            System.out.println("Contraseña no puede estar vacia.");
            String contraseñavacia = "La contraseña no puede estar vacia";
            Toast ContraseñaVacia = Toast.makeText(Register.this, contraseñavacia, Toast.LENGTH_SHORT);
            ContraseñaVacia.show();
        } else {
            if (!contrasena.equals(contrasenaConfirmar)) {
                System.out.println("Las contraseñas no son iguales.");
                String contrasenanoigual = "Las contraseñas deben ser iguales";
                Toast ContrasenaNoIgual = Toast.makeText(Register.this, contrasenanoigual, Toast.LENGTH_SHORT);
                ContrasenaNoIgual.show();
            } else {
                System.out.println("Continuar contraseñas.");
            }
        }
    }

    public void validarCorreo(String correo){
        if (!correo.endsWith("@gmail.com") || correo.endsWith("@outlook.com") ||correo.endsWith("@hotmail.com")){
            System.out.println("Error al introducir correo");
            String arrobanoexistente = "Error al introducir el correo";
            Toast ArrobaNoExistente = Toast.makeText(Register.this, arrobanoexistente, Toast.LENGTH_SHORT);
            ArrobaNoExistente.show();


        } else {
            System.out.println("Continuar correos.");
        }
    }
}