package com.example.library.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.example.library.databinding.ItemEstudianteBinding;
import com.example.library.model.Estudiante;
import com.example.library.ui.EstudianteActivity;

import java.util.List;

public class EstudianteAdapter extends RecyclerView.Adapter<EstudianteAdapter.ViewHolder> {

    private List<Estudiante> students;

    public EstudianteAdapter(List<Estudiante> students) {
        this.students = students;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemEstudianteBinding binding = ItemEstudianteBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Estudiante student = students.get(position);
        holder.binding.txtNombre.setText(student.getNombre());
        holder.binding.txtGrado.setText(student.getGrado());


        holder.itemView.setOnLongClickListener(v -> {
            new AlertDialog.Builder(v.getContext())
                    .setTitle("Eliminar Estudiante")
                    .setMessage("¿Deseas eliminar a este estudiante?")
                    .setPositiveButton("Sí", (dialog, which) -> {
                        EstudianteActivity.listaEstudiantes.remove(student);
                        students.remove(position);
                        notifyItemRemoved(position);
                    })
                    .setNegativeButton("No", null)
                    .show();
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return students != null ? students.size() : 0;
    }

    public void updateList(List<Estudiante> newList) {
        this.students = newList;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public ItemEstudianteBinding binding;

        public ViewHolder(ItemEstudianteBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
