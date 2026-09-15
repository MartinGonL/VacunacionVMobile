package com.example.vacunacionvmobile.ui.perfil;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.bumptech.glide.Glide;
import com.example.vacunacionvmobile.R;
import com.example.vacunacionvmobile.databinding.FragmentPerfilBinding;
import com.example.vacunacionvmobile.modelo.Usuario;
import com.example.vacunacionvmobile.request.ApiClient;

public class PerfilFragment extends Fragment {

    private FragmentPerfilBinding binding;
    private PerfilViewModel viewModel;
    private Usuario usuarioActual;
    private Uri nuevaImagenUri = null;

    private final ActivityResultLauncher<Intent> imagePickerLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                    nuevaImagenUri = result.getData().getData();
                    if (nuevaImagenUri != null) {
                        Glide.with(requireContext())
                                .load(nuevaImagenUri)
                                .placeholder(R.drawable.ic_perfil)
                                .error(R.drawable.ic_perfil)
                                .into(binding.ivPerfilAvatar);
                    }
                }
            });

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentPerfilBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this).get(PerfilViewModel.class);

        viewModel.getUsuario().observe(getViewLifecycleOwner(), usuario -> {
            if (usuario != null) {
                usuarioActual = usuario;
                binding.tvPerfilNombreCompleto.setText(usuario.getNombreCompleto());
                binding.tvPerfilRol.setText(usuario.getRol() != null ? usuario.getRol() : "Agente Sanitario");
                binding.etNombrePerfil.setText(usuario.getNombre());
                binding.etApellidoPerfil.setText(usuario.getApellido());
                binding.etDniPerfil.setText(usuario.getDni());
                binding.etMatriculaPerfil.setText(usuario.getMatricula());
                binding.etEmailPerfil.setText(usuario.getEmail());
                binding.etTelefonoPerfil.setText(usuario.getTelefono());

                if (nuevaImagenUri != null) {
                    Glide.with(requireContext())
                            .load(nuevaImagenUri)
                            .placeholder(R.drawable.ic_perfil)
                            .error(R.drawable.ic_perfil)
                            .into(binding.ivPerfilAvatar);
                } else {
                    String avatarUrl = usuario.getAvatarURL();
                    if (avatarUrl != null && !avatarUrl.trim().isEmpty()) {
                        String fullUrl;
                        if (avatarUrl.startsWith("http://") || avatarUrl.startsWith("https://") || avatarUrl.startsWith("content://") || avatarUrl.startsWith("file://")) {
                            fullUrl = avatarUrl;
                        } else {
                            if (!avatarUrl.startsWith("/")) {
                                avatarUrl = "/" + avatarUrl;
                            }
                            fullUrl = ApiClient.BASE_URL.replaceAll("/+$", "") + avatarUrl;
                        }
                        Log.d("PerfilAvatar", "Cargando avatar URL: " + fullUrl);
                        Glide.with(requireContext())
                                .load(fullUrl)
                                .placeholder(R.drawable.ic_perfil)
                                .error(R.drawable.ic_perfil)
                                .into(binding.ivPerfilAvatar);
                    } else {
                        binding.ivPerfilAvatar.setImageResource(R.drawable.ic_perfil);
                    }
                }
            }
        });

        viewModel.getEditando().observe(getViewLifecycleOwner(), editando -> {
            binding.etNombrePerfil.setEnabled(editando);
            binding.etApellidoPerfil.setEnabled(editando);
            binding.etDniPerfil.setEnabled(editando);
            binding.etMatriculaPerfil.setEnabled(editando);
            binding.etEmailPerfil.setEnabled(editando);
            binding.etTelefonoPerfil.setEnabled(editando);
            binding.fabCambiarFoto.setVisibility(editando ? View.VISIBLE : View.GONE);
        });

        viewModel.getTextoBoton().observe(getViewLifecycleOwner(), texto -> {
            binding.btnModificarPerfil.setText(texto);
        });

        viewModel.getCargando().observe(getViewLifecycleOwner(), cargando -> {
            binding.pbPerfil.setVisibility(cargando ? View.VISIBLE : View.GONE);
            binding.btnModificarPerfil.setEnabled(!cargando);
        });

        viewModel.getMensaje().observe(getViewLifecycleOwner(), msg -> {
            if (msg != null && !msg.isEmpty()) {
                Toast.makeText(getContext(), msg, Toast.LENGTH_SHORT).show();
            }
        });

        binding.fabCambiarFoto.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
            intent.setType("image/*");
            imagePickerLauncher.launch(Intent.createChooser(intent, "Seleccionar foto de perfil"));
        });

        binding.btnModificarPerfil.setOnClickListener(v -> {
            if (usuarioActual == null) usuarioActual = new Usuario();

            usuarioActual.setNombre(binding.etNombrePerfil.getText() != null ? binding.etNombrePerfil.getText().toString() : "");
            usuarioActual.setApellido(binding.etApellidoPerfil.getText() != null ? binding.etApellidoPerfil.getText().toString() : "");
            usuarioActual.setDni(binding.etDniPerfil.getText() != null ? binding.etDniPerfil.getText().toString() : "");
            usuarioActual.setMatricula(binding.etMatriculaPerfil.getText() != null ? binding.etMatriculaPerfil.getText().toString() : "");
            usuarioActual.setEmail(binding.etEmailPerfil.getText() != null ? binding.etEmailPerfil.getText().toString() : "");
            usuarioActual.setTelefono(binding.etTelefonoPerfil.getText() != null ? binding.etTelefonoPerfil.getText().toString() : "");

            if (nuevaImagenUri != null) {
                usuarioActual.setAvatarURL(nuevaImagenUri.toString());
            }

            viewModel.toggleEditarOGuardar(usuarioActual);
        });

        viewModel.obtenerPerfil();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
