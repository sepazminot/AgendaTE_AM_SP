package com.example.agendate_am_sp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class MainActivity extends AppCompatActivity {

    EditText txtfecha, txttitulo, txtdescripcion, txtlugar;
    RadioGroup rgestado;
    Tareas tareas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tareas = new Tareas(this, "agenda.db", 1);
        txtfecha = findViewById(R.id.txtfecha);
        txttitulo = findViewById(R.id.txttitulo);
        txtdescripcion = findViewById(R.id.txtdescripcion);
        txtlugar = findViewById(R.id.txtlugar);
        //
        rgestado = findViewById(R.id.rg_estado);
        List<Estado> listaEstados = tareas.ReadAllEstado();
        rgestado.removeAllViews();
        if (listaEstados != null && listaEstados.size() > 0) {
            for (Estado estado : listaEstados) {
                RadioButton rb = new RadioButton(this);
                rb.setText(estado.getNombre());
                rb.setTag(estado.getId_estado());
                rb.setId(View.generateViewId());
                rgestado.addView(rb);
            }
            if (rgestado.getChildCount() > 0) {
                ((RadioButton) rgestado.getChildAt(0)).setChecked(true);
            }
        } else {
            // Opcional: Informar al usuario que no hay datos
            Toast.makeText(this, "No se encontraron estados para mostrar", Toast.LENGTH_LONG).show();
        }
    }

    public void cmdCreate_onclick(View v) {
        String fechaStr = txtfecha.getText().toString();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date fecha = sdf.parse(fechaStr);
            int selectedViewrbId = rgestado.getCheckedRadioButtonId();
            if (selectedViewrbId == -1) {
                Toast.makeText(this, "Por favor, selecciona un estado", Toast.LENGTH_SHORT).show();
                return; // Detiene la ejecución
            }
            RadioButton selectedrb = findViewById(selectedViewrbId);
            int estadoIdParaGuardar = (int) selectedrb.getTag();
            tareas.Create(
                    fecha,
                    txttitulo.getText().toString(),
                    txtdescripcion.getText().toString(),
                    txtlugar.getText().toString(),
                    estadoIdParaGuardar
            );
            Toast.makeText(this, "Tarea Creada", Toast.LENGTH_SHORT).show();
        } catch (ParseException e) {
            e.printStackTrace();
            Toast.makeText(this, "Fecha inválida", Toast.LENGTH_SHORT).show();
        }
    }

    public void cmdVerT_onClick(View v) {
        Intent intent = new Intent(this, MainActivity2.class);
        startActivity(intent);
    }

}