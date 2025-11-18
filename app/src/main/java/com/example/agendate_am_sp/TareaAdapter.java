package com.example.agendate_am_sp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.AdapterView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TareaAdapter extends RecyclerView.Adapter<TareaAdapter.TareaViewHolder> {

    private List<Tarea> listaTareas;
    private List<Estado> listaEstados; // Necesitamos la lista completa de estados para el Spinner
    private Context context;
    private Tareas dbOperations; // Instancia de tu clase Tareas para actualizar la DB

    public TareaAdapter(Context context, List<Tarea> listaTareas, List<Estado> listaEstados, Tareas dbOperations) {
        this.context = context;
        this.listaTareas = listaTareas;
        this.listaEstados = listaEstados;
        this.dbOperations = dbOperations;
    }

    // --- 2.1. El ViewHolder (Contenedor de Vistas) ---
    public static class TareaViewHolder extends RecyclerView.ViewHolder {
        public TextView tvTitulo;
        public TextView tvDescripcion;
        public Spinner spinnerEstado;

        public TareaViewHolder(View itemView) {
            super(itemView);
            tvTitulo = itemView.findViewById(R.id.tv_titulo);
            tvDescripcion = itemView.findViewById(R.id.tv_descripcion);
            spinnerEstado = itemView.findViewById(R.id.spinner_estado);
        }
    }

    // --- 2.2. Inflar el Layout del Item ---
    @Override
    public TareaViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_tarea, parent, false);
        return new TareaViewHolder(v);
    }

    // --- 2.3. Llenar los Datos (Binding) ---
    @Override
    public void onBindViewHolder(TareaViewHolder holder, int position) {
        final Tarea tareaActual = listaTareas.get(position);

        // 1. Llenar los textos de la tarea
        holder.tvTitulo.setText(tareaActual.getTitulo());
        holder.tvDescripcion.setText(tareaActual.getDescripcion());

        // 2. Configurar el Spinner de Estados
        configurarSpinnerEstado(holder, tareaActual);
    }

    // --- 2.4. Obtener el Conteo de Items ---
    @Override
    public int getItemCount() {
        return listaTareas.size();
    }

    // --- 2.5. Lógica del Spinner (El Corazón de la Actualización) ---
    private void configurarSpinnerEstado(final TareaViewHolder holder, final Tarea tarea) {
        // Adaptador para el Spinner: Muestra los nombres de los estados
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(
                context,
                android.R.layout.simple_spinner_dropdown_item,
                obtenerNombresDeEstados()
        );
        holder.spinnerEstado.setAdapter(spinnerAdapter);

        // Seleccionar el estado actual de la tarea
        int posicionActual = encontrarPosicionEstado(tarea.getEstado());
        holder.spinnerEstado.setSelection(posicionActual);

        // Listener para la actualización del estado
        holder.spinnerEstado.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int newPosition, long id) {
                // Obtener el ID del nuevo estado seleccionado
                Estado nuevoEstado = listaEstados.get(newPosition);
                int nuevoEstadoId = nuevoEstado.getId_estado();

                final int currentPosition = holder.getAdapterPosition();
                // 🚨 Actualizar SOLO si el estado ha cambiado
                if (nuevoEstadoId != tarea.getEstado() && currentPosition != RecyclerView.NO_POSITION) {
                    dbOperations.UpdateEstado(tarea.getId(), nuevoEstadoId);
                    listaTareas.remove(currentPosition);
                    notifyItemRemoved(currentPosition);
                    tarea.setEstado(nuevoEstadoId);
                    Toast.makeText(context, "Estado actualizado a: " + nuevoEstado.getNombre(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // No hacer nada
            }
        });
    }

    // Métodos Auxiliares del Adapter

    private List<String> obtenerNombresDeEstados() {
        List<String> nombres = new java.util.ArrayList<>();
        for (Estado estado : listaEstados) {
            nombres.add(estado.getNombre());
        }
        return nombres;
    }

    private int encontrarPosicionEstado(int idEstadoActual) {
        for (int i = 0; i < listaEstados.size(); i++) {
            if (listaEstados.get(i).getId_estado() == idEstadoActual) {
                return i;
            }
        }
        return 0; // Por defecto, selecciona el primer estado
    }

    public void setData(List<Tarea> nuevaListaTareas) {
        this.listaTareas = nuevaListaTareas;
    }
}
