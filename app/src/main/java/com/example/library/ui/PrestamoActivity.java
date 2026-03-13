package com.example.library.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.library.R;
import com.example.library.adapter.PrestamoAdapter;
import com.example.library.databinding.ActivityPrestamoBinding;
import com.example.library.model.Estudiante;
import com.example.library.model.Libro;
import com.example.library.model.Prestamo;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class PrestamoActivity extends AppCompatActivity {

    private ActivityPrestamoBinding binding;
    private PrestamoAdapter adapter;
    

    public static List<Prestamo> listaPrestamos = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityPrestamoBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        setupRecyclerView();

        setSupportActionBar(binding.toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        binding.toolbar.setNavigationOnClickListener(v -> onBackPressed());

        binding.fabAddPrestamo.setOnClickListener(v -> showAddPrestamoDialog());
        
        actualizarLista();
    }

    private void setupRecyclerView() {
        adapter = new PrestamoAdapter(listaPrestamos);
        binding.rvPrestamos.setLayoutManager(new LinearLayoutManager(this));
        binding.rvPrestamos.setAdapter(adapter);
    }

    private void actualizarLista() {
        adapter.updateList(new ArrayList<>(listaPrestamos));
    }

    private void showAddPrestamoDialog() {
        if (LibroActivity.listaLibros.isEmpty() || EstudianteActivity.listaEstudiantes.isEmpty()) {
            Toast.makeText(this, "Primero agrega libros y estudiantes", Toast.LENGTH_LONG).show();
            return;
        }

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_prestamo, null);
        
        Spinner spinnerEstudiantes = view.findViewById(R.id.spinnerEstudiantes);
        Spinner spinnerLibros = view.findViewById(R.id.spinnerLibros);
        Spinner spinnerEstado = view.findViewById(R.id.spinnerEstado);

        ArrayAdapter<Estudiante> adapterEst = new ArrayAdapter<>(this, 
                android.R.layout.simple_spinner_item, EstudianteActivity.listaEstudiantes);
        adapterEst.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerEstudiantes.setAdapter(adapterEst);

        ArrayAdapter<Libro> adapterLib = new ArrayAdapter<>(this, 
                android.R.layout.simple_spinner_item, LibroActivity.listaLibros);
        adapterLib.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerLibros.setAdapter(adapterLib);

        builder.setView(view)
               .setTitle("Nuevo Préstamo")
               .setPositiveButton("Crear", (dialog, which) -> {
                   Estudiante est = (Estudiante) spinnerEstudiantes.getSelectedItem();
                   Libro lib = (Libro) spinnerLibros.getSelectedItem();
                   String estado = spinnerEstado.getSelectedItem().toString();

                   String fecha = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date());
                   
                   int nuevoId = listaPrestamos.size() + 1;
                   Prestamo p = new Prestamo(nuevoId, est.getId(), lib.getId(), fecha, "", estado);
                   listaPrestamos.add(p);
                   actualizarLista();
                   Toast.makeText(this, "Préstamo registrado", Toast.LENGTH_SHORT).show();
               })
               .setNegativeButton("Cancelar", null)
               .show();
    }
}