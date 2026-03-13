package com.example.library.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.example.library.R;
import com.example.library.databinding.ItemPrestamoBinding;
import com.example.library.model.Prestamo;
import com.example.library.ui.PrestamoActivity;

import java.util.List;

public class PrestamoAdapter extends RecyclerView.Adapter<PrestamoAdapter.ViewHolder> {

    private List<Prestamo> loans;

    public PrestamoAdapter(List<Prestamo> loans) {
        this.loans = loans;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemPrestamoBinding binding = ItemPrestamoBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Prestamo loan = loans.get(position);
        
        holder.binding.txtEstudiante.setText("ID Estudiante: " + loan.getIdEstudiante());
        holder.binding.txtLibro.setText("ID Libro: " + loan.getIdLibro());
        holder.binding.txtFecha.setText(loan.getFechaPrestamo());
        holder.binding.txtEstado.setText(loan.getEstado());

        // Color según estado
        if ("Devuelto".equalsIgnoreCase(loan.getEstado())) {
            holder.binding.statusIndicator.setBackgroundResource(android.R.color.holo_green_light);
            holder.binding.txtEstado.setTextColor(holder.itemView.getContext().getResources().getColor(android.R.color.holo_green_dark));
        } else {
            holder.binding.statusIndicator.setBackgroundResource(android.R.color.holo_orange_light);
            holder.binding.txtEstado.setTextColor(holder.itemView.getContext().getResources().getColor(android.R.color.holo_orange_dark));
        }


        holder.itemView.setOnLongClickListener(v -> {
            new AlertDialog.Builder(v.getContext())
                    .setTitle("Eliminar Préstamo")
                    .setMessage("¿Deseas eliminar este registro de préstamo?")
                    .setPositiveButton("Sí", (dialog, which) -> {
                        PrestamoActivity.listaPrestamos.remove(loan);
                        loans.remove(position);
                        notifyItemRemoved(position);
                    })
                    .setNegativeButton("No", null)
                    .show();
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return loans != null ? loans.size() : 0;
    }

    public void updateList(List<Prestamo> newList) {
        this.loans = newList;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public ItemPrestamoBinding binding;

        public ViewHolder(ItemPrestamoBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
