package com.example.agendate_am_sp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MainActivity2 extends AppCompatActivity {

    Tareas tareas;
    List<Estado> listaEstados;
    TareaAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        tareas = new Tareas(this, "agenda.db", 1);
        List<Tarea> listaTareas = tareas.ReadAll();
        Log.d("DEBUG_DATA", "Tareas leídas de la DB: " + listaTareas.size());
        listaEstados = tareas.ReadAllEstado();
        RecyclerView recyclerView = findViewById(R.id.recycler_tareas);
        recyclerView.setHasFixedSize(true);
        adapter = new TareaAdapter(this, listaTareas, listaEstados, tareas);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    private int obtenerIdEstadoPorNombre(String nombre) {
        if (listaEstados == null) return -1;
        for (Estado estado : listaEstados) {
            if (estado.getNombre().equalsIgnoreCase(nombre)) {
                return estado.getId_estado();
            }
        }
        return -1;
    }

    private void actualizarRecyclerView(List<Tarea> nuevaLista) {
        if (adapter != null) {
            adapter.setData(nuevaLista);
            adapter.notifyDataSetChanged();
        }
    }

    public void cmdReadPendiente_onClick(View v) {
        int idPendiente = obtenerIdEstadoPorNombre("Pendiente");
        List<Tarea> tareasFiltradas = tareas.ReadByEstado(idPendiente);
        actualizarRecyclerView(tareasFiltradas);
    }

    public void cmdReadEjecucion_onClick(View v) {
        int idEjecucion = obtenerIdEstadoPorNombre("En_ejecucion");
        List<Tarea> tareasFiltradas = tareas.ReadByEstado(idEjecucion);
        actualizarRecyclerView(tareasFiltradas);
    }

    public void cmdReadRealizado_onClick(View v) {
        int idRealizado = obtenerIdEstadoPorNombre("Realizado");
        List<Tarea> tareasFiltradas = tareas.ReadByEstado(idRealizado);
        actualizarRecyclerView(tareasFiltradas);
    }

    public void cmdVolver_onClick(View v) {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
    }
}