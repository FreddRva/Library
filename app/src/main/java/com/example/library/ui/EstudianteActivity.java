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
import com.example.library.network.ApiService;
import com.example.library.network.RetrofitClient;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class EstudianteActivity extends AppCompatActivity {

    private ActivityEstudianteBinding binding;
    private EstudianteAdapter adapter;
    private ApiService apiService;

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

        // Inicializar API
        apiService = RetrofitClient.getClient().create(ApiService.class);

        setupRecyclerView();

        setSupportActionBar(binding.toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        binding.toolbar.setNavigationOnClickListener(v -> onBackPressed());

        binding.fabAddEstudiante.setOnClickListener(v -> showAddEstudianteDialog());
        
        cargarEstudiantes();
    }

    private void setupRecyclerView() {
        adapter = new EstudianteAdapter(new ArrayList<>());
        binding.rvEstudiantes.setLayoutManager(new LinearLayoutManager(this));
        binding.rvEstudiantes.setAdapter(adapter);
    }

    private void cargarEstudiantes() {
        apiService.getAllEstudiantes().enqueue(new Callback<List<Estudiante>>() {
            @Override
            public void onResponse(Call<List<Estudiante>> call, Response<List<Estudiante>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    adapter.updateList(response.body());
                }
            }

            @Override
            public void onFailure(Call<List<Estudiante>> call, Throwable t) {
                Toast.makeText(EstudianteActivity.this, "Error de red", Toast.LENGTH_SHORT).show();
            }
        });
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
                       Estudiante est = new Estudiante(0, nombre, grado);
                       enviarEstudianteAServidor(est);
                   }
               })
               .setNegativeButton("Cancelar", null)
               .show();
    }

    private void enviarEstudianteAServidor(Estudiante est) {
        apiService.saveEstudiante(est).enqueue(new Callback<Estudiante>() {
            @Override
            public void onResponse(Call<Estudiante> call, Response<Estudiante> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(EstudianteActivity.this, "Alumno guardado", Toast.LENGTH_SHORT).show();
                    cargarEstudiantes();
                }
            }

            @Override
            public void onFailure(Call<Estudiante> call, Throwable t) {
                Toast.makeText(EstudianteActivity.this, "Error al guardar", Toast.LENGTH_SHORT).show();
            }
        });
    }
}