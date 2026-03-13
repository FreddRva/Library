package com.example.library.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.example.library.databinding.ItemLibroBinding;
import com.example.library.model.Libro;
import com.example.library.ui.LibroActivity;

import java.util.List;

public class LibroAdapter extends RecyclerView.Adapter<LibroAdapter.ViewHolder> {

    private List<Libro> books;

    public LibroAdapter(List<Libro> books) {
        this.books = books;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemLibroBinding binding = ItemLibroBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Libro book = books.get(position);
        holder.binding.txtTitulo.setText(book.getTitulo());
        holder.binding.txtAutor.setText(book.getAutor());
        holder.binding.txtCategoria.setText(book.getCategoria());
        
        if (book.getDisponible() == 1) {
            holder.binding.imgLibro.setAlpha(1.0f);
        } else {
            holder.binding.imgLibro.setAlpha(0.5f);
        }

        holder.itemView.setOnLongClickListener(v -> {
            new AlertDialog.Builder(v.getContext())
                    .setTitle("Eliminar Libro")
                    .setMessage("¿Deseas eliminar este libro?")
                    .setPositiveButton("Sí", (dialog, which) -> {
                        LibroActivity.listaLibros.remove(book);
                        books.remove(position);
                        notifyItemRemoved(position);
                    })
                    .setNegativeButton("No", null)
                    .show();
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return books != null ? books.size() : 0;
    }

    public void updateList(List<Libro> newList) {
        this.books = newList;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public ItemLibroBinding binding;

        public ViewHolder(ItemLibroBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
