package com.example.mi_base_app;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DBHelper extends SQLiteOpenHelper {
    static String DB_NAME = "mi_base_personita.db";
    static int DB_VERSION = 1;
    public DBHelper(@Nullable Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String comando = "CREATE TABLE Personitas(nombre VARCHAR(100))";
        db.execSQL(comando);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int OLD_VERSION, int nameVersion){
        db.execSQL("DROP TABLE Personitas");
        onCreate(db);
    }
}
