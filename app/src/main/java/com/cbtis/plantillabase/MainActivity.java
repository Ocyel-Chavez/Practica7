package com.cbtis.plantillabase;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText inputNombre;
    Button btnSaludar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputNombre = findViewById(R.id.inputNombre);
        btnSaludar = findViewById(R.id.btnSaludar);

        btnSaludar.setOnClickListener(v -> {
            String nombre = inputNombre.getText().toString();

            if(nombre.isEmpty()){
                inputNombre.setError("Escribe tu nombre");
            } else {
                Toast.makeText(this, "Hola " + nombre, Toast.LENGTH_SHORT).show();
            }
        });
    }
}