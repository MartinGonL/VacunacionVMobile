package com.example.vacunacionvmobile.ui.historial;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.vacunacionvmobile.databinding.FragmentHistorialVacunasBinding;
import com.example.vacunacionvmobile.modelo.Alumno;

import java.util.ArrayList;

public class HistorialVacunasFragment extends Fragment {

    private FragmentHistorialVacunasBinding binding;
    private HistorialVacunasViewModel viewModel;
    private HistorialAdapter adapter;
    private Alumno alumnoSeleccionado;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentHistorialVacunasBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this).get(HistorialVacunasViewModel.class);

        if (getArguments() != null && getArguments().containsKey("alumno")) {
            alumnoSeleccionado = (Alumno) getArguments().getSerializable("alumno");
        }

        if (alumnoSeleccionado != null) {
            binding.tvHistorialAlumnoNombre.setText(alumnoSeleccionado.getNombreCompleto());
            binding.tvHistorialAlumnoDni.setText("DNI: " + (alumnoSeleccionado.getDni() != null ? alumnoSeleccionado.getDni() : "---"));
            binding.tvHistorialEscuela.setText(alumnoSeleccionado.getEscuela() != null ? alumnoSeleccionado.getEscuela().getNombre() : "Escuela N° 17 'Polo Godoy'");
        } else {
            binding.tvHistorialAlumnoNombre.setText("Pérez, Juan");
            binding.tvHistorialAlumnoDni.setText("DNI: 45.123.456");
            binding.tvHistorialEscuela.setText("Escuela N° 17 'Polo Godoy'");
        }

        adapter = new HistorialAdapter(new ArrayList<>(), getLayoutInflater());
        binding.rvHistorial.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvHistorial.setAdapter(adapter);

        viewModel.getListaRegistros().observe(getViewLifecycleOwner(), registros -> {
            if (registros != null && !registros.isEmpty()) {
                binding.tvSinRegistros.setVisibility(View.GONE);
                adapter.setRegistros(registros);
            } else {
                binding.tvSinRegistros.setVisibility(View.VISIBLE);
                adapter.setRegistros(new ArrayList<>());
            }
        });

        viewModel.getCargando().observe(getViewLifecycleOwner(), cargando -> {
            binding.pbHistorial.setVisibility(cargando ? View.VISIBLE : View.GONE);
        });

        viewModel.obtenerHistorialAlumno(alumnoSeleccionado);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
