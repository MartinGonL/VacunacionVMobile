package com.example.vacunacionvmobile.ui.alumnos;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vacunacionvmobile.databinding.ItemAlumnoBinding;
import com.example.vacunacionvmobile.modelo.Alumno;

import java.util.List;

public class AlumnoAdapter extends RecyclerView.Adapter<AlumnoAdapter.ViewHolder> {

    public interface OnAlumnoActionListener {
        void onRegistrarVacunaClick(Alumno alumno);
        void onVerHistorialClick(Alumno alumno);
    }

    private List<Alumno> lista;
    private final LayoutInflater inflater;
    private final OnAlumnoActionListener listener;

    public AlumnoAdapter(List<Alumno> lista, LayoutInflater inflater, OnAlumnoActionListener listener) {
        this.lista = lista;
        this.inflater = inflater;
        this.listener = listener;
    }

    public void setAlumnos(List<Alumno> alumnos) {
        this.lista = alumnos;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemAlumnoBinding binding = ItemAlumnoBinding.inflate(inflater, parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Alumno alumno = lista.get(position);
        holder.binding.tvNombreAlumno.setText(alumno.getNombreCompleto());
        holder.binding.tvDniAlumno.setText("DNI: " + (alumno.getDni() != null ? alumno.getDni() : "---"));
        
        String infoGrado = "Grado: " + (alumno.getGrado() != null ? alumno.getGrado() : "---");
        if (alumno.getTurno() != null && !alumno.getTurno().isEmpty()) {
            infoGrado += " - Turno " + alumno.getTurno();
        }
        holder.binding.tvGradoTurno.setText(infoGrado);

        holder.binding.btnRegistrarVacuna.setOnClickListener(v -> {
            if (listener != null) {
                listener.onRegistrarVacunaClick(alumno);
            }
        });

        holder.binding.btnVerHistorial.setOnClickListener(v -> {
            if (listener != null) {
                listener.onVerHistorialClick(alumno);
            }
        });
    }

    @Override
    public int getItemCount() {
        return lista != null ? lista.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        final ItemAlumnoBinding binding;

        public ViewHolder(@NonNull ItemAlumnoBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
