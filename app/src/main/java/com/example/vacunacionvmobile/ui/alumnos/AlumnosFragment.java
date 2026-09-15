package com.example.vacunacionvmobile.ui.alumnos;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.vacunacionvmobile.R;
import com.example.vacunacionvmobile.databinding.FragmentAlumnosBinding;
import com.example.vacunacionvmobile.modelo.Alumno;
import com.example.vacunacionvmobile.modelo.Escuela;

import java.util.ArrayList;

public class AlumnosFragment extends Fragment {

    private FragmentAlumnosBinding binding;
    private AlumnosViewModel viewModel;
    private AlumnoAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentAlumnosBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this).get(AlumnosViewModel.class);

        if (getArguments() != null && getArguments().containsKey("escuela")) {
            Escuela escuela = (Escuela) getArguments().getSerializable("escuela");
            if (escuela != null) {
                binding.tvEscuelaSeleccionada.setText(escuela.getNombre());
                binding.tvSubtituloAlumnos.setText("Padrón matriculado en " + escuela.toString());
                viewModel.setEscuelaFiltro(escuela);
            }
        }

        configurarSpinnersFiltro();

        adapter = new AlumnoAdapter(new ArrayList<>(), getLayoutInflater(), new AlumnoAdapter.OnAlumnoActionListener() {
            @Override
            public void onRegistrarVacunaClick(Alumno alumno) {
                Bundle bundle = new Bundle();
                bundle.putSerializable("alumno", alumno);
                Navigation.findNavController(requireView()).navigate(R.id.action_nav_alumnos_to_nav_registrar_vacuna, bundle);
            }

            @Override
            public void onVerHistorialClick(Alumno alumno) {
                Bundle bundle = new Bundle();
                bundle.putSerializable("alumno", alumno);
                Navigation.findNavController(requireView()).navigate(R.id.action_nav_alumnos_to_nav_historial, bundle);
            }
        });

        binding.rvAlumnos.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvAlumnos.setAdapter(adapter);

        viewModel.getListaAlumnos().observe(getViewLifecycleOwner(), alumnos -> {
            if (alumnos != null) {
                adapter.setAlumnos(alumnos);
            }
        });

        viewModel.getCargando().observe(getViewLifecycleOwner(), cargando -> {
            binding.pbAlumnos.setVisibility(cargando ? View.VISIBLE : View.GONE);
        });

        viewModel.getPaginaActual().observe(getViewLifecycleOwner(), pag -> {
            int total = viewModel.getTotalPaginas().getValue() != null ? viewModel.getTotalPaginas().getValue() : 1;
            binding.tvPaginaInfo.setText("Pág " + pag + " de " + total);
        });

        viewModel.getTotalPaginas().observe(getViewLifecycleOwner(), total -> {
            int pag = viewModel.getPaginaActual().getValue() != null ? viewModel.getPaginaActual().getValue() : 1;
            binding.tvPaginaInfo.setText("Pág " + pag + " de " + total);
        });

        binding.btnPaginaAnterior.setOnClickListener(v -> viewModel.paginaAnterior());
        binding.btnPaginaSiguiente.setOnClickListener(v -> viewModel.paginaSiguiente());

        binding.etBuscarAlumno.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                viewModel.buscarAlumnos(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        viewModel.obtenerAlumnos(1);
    }

    private void configurarSpinnersFiltro() {
        String[] opcionesTurno = new String[]{"Todos", "Mañana", "Tarde"};
        ArrayAdapter<String> adapterTurno = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, opcionesTurno);
        adapterTurno.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spTurno.setAdapter(adapterTurno);

        binding.spTurno.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                viewModel.setTurnoFiltro(opcionesTurno[position]);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        String[] opcionesGrado = new String[]{"Todos", "1er Grado", "2do Grado", "3er Grado", "4to Grado", "5to Grado", "6to Grado"};
        ArrayAdapter<String> adapterGrado = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, opcionesGrado);
        adapterGrado.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spGrado.setAdapter(adapterGrado);

        binding.spGrado.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                viewModel.setGradoFiltro(opcionesGrado[position]);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
