package com.example.vacunacionvmobile.ui.historial;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vacunacionvmobile.databinding.ItemHistorialBinding;
import com.example.vacunacionvmobile.modelo.RegistroVacunacion;

import java.util.List;

public class HistorialAdapter extends RecyclerView.Adapter<HistorialAdapter.ViewHolder> {

    private List<RegistroVacunacion> lista;
    private final LayoutInflater inflater;

    public HistorialAdapter(List<RegistroVacunacion> lista, LayoutInflater inflater) {
        this.lista = lista;
        this.inflater = inflater;
    }

    public void setRegistros(List<RegistroVacunacion> registros) {
        this.lista = registros;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemHistorialBinding binding = ItemHistorialBinding.inflate(inflater, parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        RegistroVacunacion reg = lista.get(position);
        
        String nombreVacuna = (reg.getVacuna() != null ? reg.getVacuna().getNombreVacuna() : "Vacuna N° " + reg.getVacunaID());
        holder.binding.tvNombreVacuna.setText(nombreVacuna);
        holder.binding.tvBadgeDosis.setText(reg.getNombreDosis());
        holder.binding.tvFechaAplicacion.setText("Aplicada el: " + (reg.getFechaAplicacion() != null ? reg.getFechaAplicacion() : "Fecha no especificada"));
        
        String obs = reg.getObservaciones();
        if (obs != null && !obs.trim().isEmpty()) {
            holder.binding.tvAgenteObservaciones.setText("Obs: " + obs);
        } else {
            holder.binding.tvAgenteObservaciones.setText("Obs: Sin comentarios registraros.");
        }
    }

    @Override
    public int getItemCount() {
        return lista != null ? lista.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        final ItemHistorialBinding binding;

        public ViewHolder(@NonNull ItemHistorialBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
