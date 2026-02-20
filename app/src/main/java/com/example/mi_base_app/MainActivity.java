package com.example.mi_base_app;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button botonGuardar;
    EditText textNombre;

    ListView listaPersonitas;

    DataManager dataManager;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dataManager = new DataManager(getApplicationContext());
        botonGuardar = (Button) findViewById(R.id.boton_aceptar);
        textNombre = (EditText) findViewById(R.id.edit_nombre);
        listaPersonitas = (ListView) findViewById(R.id.lista_personitas);

        botonGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre = textNombre.getText().toString();
                if (!nombre.isEmpty()){
                    Personita cosito = new Personita();
                    cosito.setNombre(nombre);
                    dataManager.guardarPersonita(cosito);
                    Toast.makeText(getApplicationContext(), "Registro guardado!", Toast.LENGTH_SHORT).show();
                    textNombre.setText("");

                } else {
                    Toast.makeText(getApplicationContext(), "Debes ingresar nombre!", Toast.LENGTH_SHORT).show();

                }
            }
        });
    }
}