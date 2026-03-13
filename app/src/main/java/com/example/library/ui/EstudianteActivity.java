package com.example.library.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.library.R;
import com.example.library.adapter.EstudianteAdapter;
import com.example.library.databinding.ActivityEstudianteBinding;
import com.example.library.model.Estudiante;

import java.util.ArrayList;
import java.util.List;

public class EstudianteActivity extends AppCompatActivity {

    private ActivityEstudianteBinding binding;
    private EstudianteAdapter adapter;

    public static List<Estudiante> listaEstudiantes = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityEstudianteBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Datos de prueba
        if (listaEstudiantes.isEmpty()) {
            listaEstudiantes.add(new Estudiante(1, "Juan Pérez", "5to A"));
            listaEstudiantes.add(new Estudiante(2, "María García", "3ro B"));
        }

        setupRecyclerView();

        setSupportActionBar(binding.toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        binding.toolbar.setNavigationOnClickListener(v -> onBackPressed());

        binding.fabAddEstudiante.setOnClickListener(v -> showAddEstudianteDialog());
        
        actualizarLista();
    }

    private void setupRecyclerView() {
        adapter = new EstudianteAdapter(listaEstudiantes);
        binding.rvEstudiantes.setLayoutManager(new LinearLayoutManager(this));
        binding.rvEstudiantes.setAdapter(adapter);
    }

    private void actualizarLista() {
        adapter.updateList(new ArrayList<>(listaEstudiantes));
    }

    private void showAddEstudianteDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_estudiante, null);
        
        EditText edtNombre = view.findViewById(R.id.edtNombre);
        EditText edtGrado = view.findViewById(R.id.edtGrado);

        builder.setView(view)
               .setTitle("Agregar Nuevo Estudiante")
               .setPositiveButton("Guardar", (dialog, which) -> {
                   String nombre = edtNombre.getText().toString().trim();
                   String grado = edtGrado.getText().toString().trim();

                   if (!nombre.isEmpty() && !grado.isEmpty()) {
                       int nuevoId = listaEstudiantes.size() + 1;
                       Estudiante est = new Estudiante(nuevoId, nombre, grado);
                       listaEstudiantes.add(est);
                       actualizarLista();
                       Toast.makeText(this, "Estudiante agregado", Toast.LENGTH_SHORT).show();
                   } else {
                       Toast.makeText(this, "Completa los campos", Toast.LENGTH_SHORT).show();
                   }
               })
               .setNegativeButton("Cancelar", null)
               .show();
    }
}