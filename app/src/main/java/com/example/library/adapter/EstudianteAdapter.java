package com.example.library.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.library.databinding.ItemEstudianteBinding;
import com.example.library.model.Estudiante;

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
