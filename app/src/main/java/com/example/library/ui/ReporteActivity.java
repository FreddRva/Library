package com.example.library.ui;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.library.databinding.ActivityReporteBinding;

public class ReporteActivity extends AppCompatActivity {

    private ActivityReporteBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityReporteBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        setSupportActionBar(binding.toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        binding.toolbar.setNavigationOnClickListener(v -> onBackPressed());

        mostrarEstadisticas();
    }

    private void mostrarEstadisticas() {
        int totalLibros = LibroActivity.listaLibros.size();
        int totalEstudiantes = EstudianteActivity.listaEstudiantes.size();
        int totalPrestamos = PrestamoActivity.listaPrestamos.size();

        binding.txtTotalPrestamos.setText(String.valueOf(totalPrestamos));

        String resumen = "Libros: " + totalLibros + "\n" +
                         "Estudiantes: " + totalEstudiantes + "\n" +
                         "Multas: S/ 0.00";
        binding.txtMultasPendientes.setText(resumen);
    }
}