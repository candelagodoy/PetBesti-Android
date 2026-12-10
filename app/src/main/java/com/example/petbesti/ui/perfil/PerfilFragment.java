package com.example.petbesti.ui.perfil;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import com.example.petbesti.R;
import com.example.petbesti.databinding.FragmentPerfilBinding;
import com.example.petbesti.model.Usuario;

public class PerfilFragment extends Fragment {

    private PerfilViewModel mViewModel;
    private FragmentPerfilBinding binding;

    public static PerfilFragment newInstance() {
        return new PerfilFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        mViewModel = new ViewModelProvider(this).get(PerfilViewModel.class);
        binding = FragmentPerfilBinding.inflate(inflater, container, false);

        mViewModel.getMUsuario().observe(getViewLifecycleOwner(), usuario -> {
            if (usuario != null) {
                binding.tvNombrePerfil.setText((usuario.getNombre() + " " + usuario.getApellido()).trim());

                if (usuario.getNombre() != null && !usuario.getNombre().trim().isEmpty()) {
                    binding.tvInicialPerfil.setText(String.valueOf(usuario.getNombre().trim().charAt(0)).toUpperCase());
                } else {
                    binding.tvInicialPerfil.setText("");
                }

                binding.etNombre.setText(usuario.getNombre());
                binding.etApellido.setText(usuario.getApellido());
                binding.etCorreoElectronico.setText(usuario.getEmail());
                binding.etTelefono.setText(usuario.getTelefono());
                binding.etDireccion.setText(usuario.getDireccion());
                binding.etSobreMi.setText(usuario.getSobreMi());
            }
        });

        mViewModel.getMBoton().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String s) {
                binding.tvEditarPerfil.setText(s);
            }
        });


        mViewModel.getMMensaje().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String s) {
                binding.tvMensaje.setText(s);
                binding.tvMensaje.setVisibility(View.VISIBLE);
            }
        });

        mViewModel.getMEstado().observe(getViewLifecycleOwner(), aBoolean -> {
            boolean enabled = Boolean.TRUE.equals(aBoolean);
            binding.tvMensaje.setVisibility(View.GONE);
            binding.etNombre.setEnabled(enabled);
            binding.etApellido.setEnabled(enabled);
            binding.etCorreoElectronico.setEnabled(enabled);
            binding.etTelefono.setEnabled(enabled);
            binding.etDireccion.setEnabled(enabled);
            binding.etSobreMi.setEnabled(enabled);

            if (enabled) {
                int colorVerde = ContextCompat.getColor(requireContext(), R.color.sage_green);
                binding.tvEditarPerfil.setTextColor(colorVerde);
                binding.ivEditarPerfilIcon.setImageTintList(ColorStateList.valueOf(colorVerde));
            } else {
                int colorNormal = ContextCompat.getColor(requireContext(), R.color.app_foreground);
                binding.tvEditarPerfil.setTextColor(colorNormal);
                binding.ivEditarPerfilIcon.setImageTintList(ColorStateList.valueOf(Color.parseColor("#1F382E")));
            }
        });

        mViewModel.leerUsuario();

        binding.optionEditarPerfil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre = binding.etNombre.getText().toString();
                String apellido = binding.etApellido.getText().toString();
                String direccion = binding.etDireccion.getText().toString();
                String telefono = binding.etTelefono.getText().toString();
                String email = binding.etCorreoElectronico.getText().toString();
                String sobreMi = binding.etSobreMi.getText().toString();

                mViewModel.guardarUsuario(binding.tvEditarPerfil.getText().toString(), nombre, apellido, direccion, telefono, email, sobreMi);
            }
        });

        binding.optionCambiarPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Navigation.findNavController(getActivity(), R.id.nav_host_fragment_content_main)
                        .navigate(R.id.action_nav_perfil_to_actualizarClaveFragment);
            }
        });

        binding.optionCerrarSesion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Navigation.findNavController(getActivity(), R.id.nav_host_fragment_content_main).navigate(R.id.action_nav_perfil_to_logoutFragment);
            }
        });


        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
