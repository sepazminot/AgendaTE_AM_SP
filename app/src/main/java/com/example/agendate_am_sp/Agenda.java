package com.example.agendate_am_sp;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class Agenda extends SQLiteOpenHelper {
    public Agenda(@Nullable Context context, @Nullable String name, @Nullable SQLiteDatabase.CursorFactory factory, int version) {
        super(context, name, factory, version);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("Create table if not exists estados(id_estado integer primary key autoincrement," +
                "nombre text(20))");

        db.execSQL("Create table if not exists tareas( id integer primary key autoincrement," +
                "fecha text," +
                "titulo text(40)," +
                "descripcion text(100)," +
                "lugar text(40)," +
                "estado integer," +
                "foreign key(estado) references estados(id_estado));");
        db.execSQL("INSERT INTO estados (nombre) VALUES ('Pendiente');");
        db.execSQL("INSERT INTO estados (nombre) VALUES ('En_ejecucion');");
        db.execSQL("INSERT INTO estados (nombre) VALUES ('Realizado');");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }
}
