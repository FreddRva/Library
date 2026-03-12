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
import com.example.library.network.ApiService;
import com.example.library.network.RetrofitClient;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LibroActivity extends AppCompatActivity {

    private ActivityLibroBinding binding;
    private LibroAdapter adapter;
    private ApiService apiService;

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

        // Inicializar API
        apiService = RetrofitClient.getClient().create(ApiService.class);
        
        setupRecyclerView();

        setSupportActionBar(binding.toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        binding.toolbar.setNavigationOnClickListener(v -> onBackPressed());

        binding.fabAddLibro.setOnClickListener(v -> showAddLibroDialog());
        
        cargarLibros();
    }

    private void setupRecyclerView() {
        adapter = new LibroAdapter(new ArrayList<>());
        binding.rvLibros.setLayoutManager(new LinearLayoutManager(this));
        binding.rvLibros.setAdapter(adapter);
    }

    private void cargarLibros() {
        apiService.getAllLibros().enqueue(new Callback<List<Libro>>() {
            @Override
            public void onResponse(Call<List<Libro>> call, Response<List<Libro>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    adapter.updateList(response.body());
                }
            }

            @Override
            public void onFailure(Call<List<Libro>> call, Throwable t) {
                Toast.makeText(LibroActivity.this, "Error al conectar: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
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
                       Libro nuevoLibro = new Libro(0, titulo, autor, categoria, 1);
                       enviarLibroAServidor(nuevoLibro);
                   }
               })
               .setNegativeButton("Cancelar", null)
               .show();
    }

    private void enviarLibroAServidor(Libro libro) {
        apiService.saveLibro(libro).enqueue(new Callback<Libro>() {
            @Override
            public void onResponse(Call<Libro> call, Response<Libro> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(LibroActivity.this, "Guardado en servidor", Toast.LENGTH_SHORT).show();
                    cargarLibros(); // Recargar lista
                }
            }

            @Override
            public void onFailure(Call<Libro> call, Throwable t) {
                Toast.makeText(LibroActivity.this, "Error al guardar", Toast.LENGTH_SHORT).show();
            }
        });
    }
}