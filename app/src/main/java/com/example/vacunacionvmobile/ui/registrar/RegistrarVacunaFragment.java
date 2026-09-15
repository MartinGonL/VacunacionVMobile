package com.example.vacunacionvmobile.ui.registrar;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import com.example.vacunacionvmobile.R;
import com.example.vacunacionvmobile.databinding.FragmentRegistrarVacunaBinding;
import com.example.vacunacionvmobile.modelo.Alumno;
import com.example.vacunacionvmobile.modelo.Vacuna;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class RegistrarVacunaFragment extends Fragment {

    private FragmentRegistrarVacunaBinding binding;
    private RegistrarVacunaViewModel viewModel;
    private Alumno alumnoSeleccionado;
    private List<Vacuna> vacunasDisponibles;
    private ArrayAdapter<Alumno> adapterPredictivo;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentRegistrarVacunaBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this).get(RegistrarVacunaViewModel.class);

        if (getArguments() != null && getArguments().containsKey("alumno")) {
            alumnoSeleccionado = (Alumno) getArguments().getSerializable("alumno");
        }

        if (alumnoSeleccionado != null) {
            // Acceso directo desde la tarjeta de un Alumnos (ya pre-seleccionado)
            binding.layoutBuscadorPredictivo.setVisibility(View.GONE);
            binding.cardPacienteSeleccionado.setVisibility(View.VISIBLE);
            actualizarInfoPaciente(alumnoSeleccionado);
        } else {
            // Acceso desde el menú lateral (Búsqueda predictiva)
            binding.layoutBuscadorPredictivo.setVisibility(View.VISIBLE);
            binding.cardPacienteSeleccionado.setVisibility(View.GONE);

            adapterPredictivo = new ArrayAdapter<>(requireContext(),
                    android.R.layout.simple_dropdown_item_1line, new ArrayList<>());
            binding.actvBuscarAlumno.setAdapter(adapterPredictivo);

            binding.actvBuscarAlumno.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    if (s.length() > 0) {
                        viewModel.buscarAlumnosPredictivo(s.toString());
                    }
                }

                @Override
                public void afterTextChanged(Editable s) {}
            });

            viewModel.getListaAlumnos().observe(getViewLifecycleOwner(), alumnos -> {
                if (alumnos != null) {
                    adapterPredictivo.clear();
                    adapterPredictivo.addAll(alumnos);
                    adapterPredictivo.notifyDataSetChanged();
                }
            });

            binding.actvBuscarAlumno.setOnItemClickListener((parent, v, position, id) -> {
                alumnoSeleccionado = adapterPredictivo.getItem(position);
                if (alumnoSeleccionado != null) {
                    actualizarInfoPaciente(alumnoSeleccionado);
                    binding.cardPacienteSeleccionado.setVisibility(View.VISIBLE);
                }
            });
        }

        // Default current date
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        binding.etFechaAplicacion.setText(sdf.format(new Date()));

        binding.etFechaAplicacion.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            DatePickerDialog dpd = new DatePickerDialog(requireContext(), (view1, year, month, dayOfMonth) -> {
                Calendar sel = Calendar.getInstance();
                sel.set(year, month, dayOfMonth);
                binding.etFechaAplicacion.setText(sdf.format(sel.getTime()));
            }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH));
            dpd.show();
        });

        viewModel.getListaVacunas().observe(getViewLifecycleOwner(), vacunas -> {
            if (vacunas != null) {
                vacunasDisponibles = vacunas;
                ArrayAdapter<Vacuna> adapter = new ArrayAdapter<>(requireContext(),
                        android.R.layout.simple_spinner_dropdown_item, vacunas);
                binding.spVacunas.setAdapter(adapter);
            }
        });

        viewModel.getCargando().observe(getViewLifecycleOwner(), cargando -> {
            binding.pbGuardando.setVisibility(cargando ? View.VISIBLE : View.GONE);
            binding.btnGuardarRegistro.setEnabled(!cargando);
        });

        viewModel.getMensaje().observe(getViewLifecycleOwner(), msg -> {
            if (msg != null && !msg.isEmpty()) {
                Toast.makeText(getContext(), msg, Toast.LENGTH_LONG).show();
            }
        });

        viewModel.getRegistroExitoso().observe(getViewLifecycleOwner(), exitoso -> {
            if (exitoso) {
                Navigation.findNavController(requireView()).navigateUp();
            }
        });

        binding.btnGuardarRegistro.setOnClickListener(v -> {
            if (alumnoSeleccionado == null) {
                Toast.makeText(getContext(), "Por favor busque y seleccione un alumno.", Toast.LENGTH_SHORT).show();
                return;
            }

            Vacuna vacuna = (Vacuna) binding.spVacunas.getSelectedItem();
            int dosis = 1;
            int selectedId = binding.rgDosis.getCheckedRadioButtonId();
            if (selectedId == R.id.rb2daDosis) {
                dosis = 2;
            } else if (selectedId == R.id.rbRefuerzo) {
                dosis = 3;
            }

            String fecha = binding.etFechaAplicacion.getText() != null ? binding.etFechaAplicacion.getText().toString() : "";
            String obs = binding.etObservaciones.getText() != null ? binding.etObservaciones.getText().toString() : "";

            viewModel.guardarRegistro(alumnoSeleccionado, vacuna, dosis, fecha, obs);
        });

        viewModel.obtenerVacunas();
    }

    private void actualizarInfoPaciente(Alumno a) {
        if (a != null) {
            binding.tvPacienteNombre.setText(a.getNombreCompleto() + " (DNI: " + (a.getDni() != null ? a.getDni() : "S/D") + ")");
            String escuelaInfo = (a.getEscuela() != null ? a.getEscuela().getNombre() : "Escuela N° " + a.getEscuelaID())
                    + " - " + (a.getGrado() != null ? a.getGrado() : "Padrón") + " (" + (a.getTurno() != null ? a.getTurno() : "Turno general") + ")";
            binding.tvPacienteEscuelaGrado.setText(escuelaInfo);
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
