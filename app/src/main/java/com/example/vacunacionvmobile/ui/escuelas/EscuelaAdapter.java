package com.example.vacunacionvmobile.ui.escuelas;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vacunacionvmobile.databinding.ItemEscuelaBinding;
import com.example.vacunacionvmobile.modelo.Escuela;

import java.util.List;

public class EscuelaAdapter extends RecyclerView.Adapter<EscuelaAdapter.ViewHolder> {

    public interface OnEscuelaClickListener {
        void onVerAlumnosClick(Escuela escuela);
    }

    private List<Escuela> lista;
    private final LayoutInflater inflater;
    private final OnEscuelaClickListener listener;

    public EscuelaAdapter(List<Escuela> lista, LayoutInflater inflater, OnEscuelaClickListener listener) {
        this.lista = lista;
        this.inflater = inflater;
        this.listener = listener;
    }

    public void setEscuelas(List<Escuela> escuelas) {
        this.lista = escuelas;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemEscuelaBinding binding = ItemEscuelaBinding.inflate(inflater, parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Escuela escuela = lista.get(position);
        holder.binding.tvNombreEscuela.setText(escuela.toString());
        holder.binding.tvDireccionEscuela.setText(escuela.getDireccion() != null ? escuela.getDireccion() : "Dirección no especificada");

        View.OnClickListener clickListener = v -> {
            if (listener != null) {
                listener.onVerAlumnosClick(escuela);
            }
        };

        holder.itemView.setOnClickListener(clickListener);
        holder.binding.btnVerAlumnos.setOnClickListener(clickListener);
    }

    @Override
    public int getItemCount() {
        return lista != null ? lista.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        final ItemEscuelaBinding binding;

        public ViewHolder(@NonNull ItemEscuelaBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
