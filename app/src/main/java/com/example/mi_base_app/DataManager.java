package com.example.mi_base_app;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DataManager {
    private Context miContexto;
    private SQLiteOpenHelper dbHelper;
    private SQLiteDatabase miBase;

    public DataManager(Context miContexto) { // Recibe el contexto de la app
        this.miContexto = miContexto;
        dbHelper = new DBHelper(miContexto); // Crea un db helper
        miBase = dbHelper.getWritableDatabase();
    }
    public void abrir() {
        miBase = dbHelper.getWritableDatabase();
    }
    public void cerrar() {
        miBase.close();
    }
    public void borrarBase() {
        dbHelper.onUpgrade(miBase, 1, 1);
    }

    public void guardarPersonita(Personita cosito){
        ContentValues valores = new ContentValues();
        valores.put("nombre", cosito.getNombre());
        miBase.insert("Personitas", null, valores);
    }
    ArrayList<Personita> leerPersonita(){
        ArrayList<Personita> personitas = new ArrayList<>();
        String[] columnas = {"nombre"};

        Cursor miCursor = miBase.query("Personitas", columnas, null, null, null, null, null);

        while (miCursor.moveToNext()) {
            Personita cosito = new Personita();
            cosito.setNombre(miCursor.getString(0));
            personitas.add(cosito);
        }
        miCursor.close();

        return personitas;
    }


}
