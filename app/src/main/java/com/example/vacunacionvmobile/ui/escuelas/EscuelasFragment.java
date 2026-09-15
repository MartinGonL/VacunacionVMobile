package com.example.vacunacionvmobile.ui.escuelas;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.vacunacionvmobile.R;
import com.example.vacunacionvmobile.databinding.FragmentEscuelasBinding;
import com.example.vacunacionvmobile.modelo.Escuela;

import java.util.ArrayList;

public class EscuelasFragment extends Fragment {

    private FragmentEscuelasBinding binding;
    private EscuelasViewModel viewModel;
    private EscuelaAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentEscuelasBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this).get(EscuelasViewModel.class);

        adapter = new EscuelaAdapter(new ArrayList<>(), getLayoutInflater(), escuela -> {
            Bundle bundle = new Bundle();
            bundle.putSerializable("escuela", escuela);
            Navigation.findNavController(requireView()).navigate(R.id.action_nav_escuelas_to_nav_alumnos, bundle);
        });

        binding.rvEscuelas.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvEscuelas.setAdapter(adapter);

        viewModel.getListaEscuelas().observe(getViewLifecycleOwner(), escuelas -> {
            if (escuelas != null) {
                adapter.setEscuelas(escuelas);
            }
        });

        viewModel.getCargando().observe(getViewLifecycleOwner(), cargando -> {
            binding.pbEscuelas.setVisibility(cargando ? View.VISIBLE : View.GONE);
        });

        binding.etBuscarEscuela.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                viewModel.buscarEscuelas(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        viewModel.obtenerEscuelas();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
