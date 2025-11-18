package com.example.agendate_am_sp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Tareas {
    private Agenda agenda;
    private SQLiteDatabase db;
    private String nombreTabla;

    public Tareas(Context contexto, String nombreDB, int nroVersion) {
        agenda = new Agenda(contexto, nombreDB, null, nroVersion);
        nombreTabla = "tareas";
    }

    public Tarea Create(Date fecha, String titulo, String descripcion, String lugar, int estado) {
        db = agenda.getWritableDatabase();
        ContentValues data = new ContentValues();
        data.put("fecha", fecha.getTime());
        data.put("titulo", titulo);
        data.put("descripcion", descripcion);
        data.put("lugar", lugar);
        data.put("estado", estado);
        db.insert(nombreTabla, null, data);
        db.close();
        return null;
    }

    public Tarea ReadById(int id) {
        Tarea record;
        db = agenda.getReadableDatabase();
        Cursor data = db.rawQuery("Select * from " + nombreTabla + "where id=" + id, null);
        if (data.moveToFirst()) {
            record = new Tarea();
            record.id = data.getInt(0);
            record.fecha = data.getString(1);
            record.titulo = data.getString(2);
            record.descripcion = data.getString(3);
            record.lugar = data.getString(4);
            record.estado = data.getInt(5);

        } else {
            record = null;
        }
        db.close();
        return record;
    }

    public List<Tarea> ReadAll() {
        List<Tarea> data = new ArrayList<>();
        Cursor cursor = null;
        try {
            db = agenda.getReadableDatabase();
            cursor = db.rawQuery("Select * from " + nombreTabla, null);
            while (cursor.moveToNext()) {
                Tarea record = new Tarea();
                record.id = cursor.getInt(0);
                record.fecha = cursor.getString(1);
                record.titulo = cursor.getString(2);
                record.descripcion = cursor.getString(3);
                record.lugar = cursor.getString(4);
                record.estado = cursor.getInt(5);
                data.add(record);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            if (db != null && db.isOpen()) {
                db.close();
            }
        }
        return data;
    }

    public boolean Update(int id, Date fecha, String titulo, String descripcion, String lugar, int estado) {
        db = agenda.getWritableDatabase();
        ContentValues data = new ContentValues();
        data.put("fecha", fecha.getTime());
        data.put("titulo", titulo);
        data.put("descripcion", descripcion);
        data.put("lugar", lugar);
        data.put("estado", estado);
        int rowAffected = db.update(nombreTabla, data, "id=" + id, null);
        db.close();
        return rowAffected > 0;
    }

    public boolean Delete(int id) {
        db = agenda.getWritableDatabase();
        int rowsAffected = db.delete(nombreTabla, "id=" + id, null);
        db.close();
        return rowsAffected > 0;
    }

    public List<Estado> ReadAllEstado() {
        List<Estado> data = new ArrayList<>();
        Cursor cursor = null;
        try {
            db = agenda.getReadableDatabase();
            cursor = db.rawQuery("Select * from estados", null);

            while (cursor.moveToNext()) {
                Estado record = new Estado();
                record.id_estado = cursor.getInt(0);
                record.nombre = cursor.getString(1);
                data.add(record);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            if (db != null && db.isOpen()) {
                db.close();
            }
        }
        return data;
    }

    public boolean UpdateEstado(int id, int estado) {
        db = agenda.getWritableDatabase();
        ContentValues data = new ContentValues();
        data.put("estado", estado);
        int rowAffected = db.update(nombreTabla, data, "id=" + id, null);
        db.close();
        return rowAffected > 0;
    }

    public List<Tarea> ReadByEstado(int id_estado) {
        List<Tarea> data = new ArrayList<>();
        Cursor cursor = null;
        try {
            db = agenda.getReadableDatabase();
            cursor = db.rawQuery("Select * from " + nombreTabla + " where estado=" + id_estado, null);
            while (cursor.moveToNext()) {
                Tarea record = new Tarea();
                record.id = cursor.getInt(0);
                record.fecha = cursor.getString(1);
                record.titulo = cursor.getString(2);
                record.descripcion = cursor.getString(3);
                record.lugar = cursor.getString(4);
                record.estado = cursor.getInt(5);
                data.add(record);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            if (db != null && db.isOpen()) {
                db.close();
            }
        }
        return data;
    }
}
