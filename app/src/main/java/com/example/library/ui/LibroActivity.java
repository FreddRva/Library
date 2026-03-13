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
import com.example.library.adapter.LibroAdapter;
import com.example.library.databinding.ActivityLibroBinding;
import com.example.library.model.Libro;

import java.util.ArrayList;
import java.util.List;

public class LibroActivity extends AppCompatActivity {

    private ActivityLibroBinding binding;
    private LibroAdapter adapter;
    

    public static List<Libro> listaLibros = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityLibroBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Datos de prueba iniciales (opcional)
        if (listaLibros.isEmpty()) {
            listaLibros.add(new Libro(1, "El Quijote", "Miguel de Cervantes", "Clásico", 1));
            listaLibros.add(new Libro(2, "Cien Años de Soledad", "Gabriel García Márquez", "Novela", 1));
        }

        setupRecyclerView();

        setSupportActionBar(binding.toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        binding.toolbar.setNavigationOnClickListener(v -> onBackPressed());

        binding.fabAddLibro.setOnClickListener(v -> showAddLibroDialog());
        
        actualizarLista();
    }

    private void setupRecyclerView() {
        adapter = new LibroAdapter(listaLibros);
        binding.rvLibros.setLayoutManager(new LinearLayoutManager(this));
        binding.rvLibros.setAdapter(adapter);
    }

    private void actualizarLista() {
        adapter.updateList(new ArrayList<>(listaLibros));
    }

    private void showAddLibroDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_libro, null);
        
        EditText edtTitulo = view.findViewById(R.id.edtTitulo);
        EditText edtAutor = view.findViewById(R.id.edtAutor);
        EditText edtCategoria = view.findViewById(R.id.edtCategoria);

        builder.setView(view)
               .setTitle("Agregar Nuevo Libro")
               .setPositiveButton("Guardar", (dialog, which) -> {
                   String titulo = edtTitulo.getText().toString().trim();
                   String autor = edtAutor.getText().toString().trim();
                   String categoria = edtCategoria.getText().toString().trim();

                   if (!titulo.isEmpty() && !autor.isEmpty()) {
                       int nuevoId = listaLibros.size() + 1;
                       Libro nuevoLibro = new Libro(nuevoId, titulo, autor, categoria, 1);
                       listaLibros.add(nuevoLibro);
                       actualizarLista();
                       Toast.makeText(this, "Libro agregado", Toast.LENGTH_SHORT).show();
                   } else {
                       Toast.makeText(this, "Completa los campos", Toast.LENGTH_SHORT).show();
                   }
               })
               .setNegativeButton("Cancelar", null)
               .show();
    }
}