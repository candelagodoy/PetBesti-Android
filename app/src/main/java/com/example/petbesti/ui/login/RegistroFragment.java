package com.example.petbesti.ui.login;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.example.petbesti.databinding.FragmentRegistroBinding;

public class RegistroFragment extends Fragment {

    private RegistroViewModel mViewModel;
    private FragmentRegistroBinding binding;

    public static RegistroFragment newInstance() {
        return new RegistroFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentRegistroBinding.inflate(inflater, container, false);
        mViewModel = new ViewModelProvider(this).get(RegistroViewModel.class);

        View.OnClickListener volverListener = v -> {
            if (!Navigation.findNavController(v).navigateUp()) {
                requireActivity().getOnBackPressedDispatcher().onBackPressed();
            }
        };

        binding.btnVolver.setOnClickListener(volverListener);
        binding.cardVolver.setOnClickListener(volverListener);
        binding.tvVolverLogin.setOnClickListener(volverListener);

        mViewModel.getMensaje().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String s) {
                binding.tvMensaje.setText(s);
            }
        });

        mViewModel.getMRegistro().observe(getViewLifecycleOwner(), new Observer<Boolean>() {
            @Override
            public void onChanged(Boolean aBoolean) {
                if (Boolean.TRUE.equals(aBoolean)) {//ESTO ESTA BIEN ACÁ ??
                    // El Toast permanece visible unos segundos aunque el fragmento se cierre
                    Toast.makeText(getContext(), "¡Cuenta creada con éxito! Inicia sesión", Toast.LENGTH_LONG).show();
                    requireActivity().getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });

        binding.btnRegistrar.setOnClickListener(v -> {
            String nombre = binding.etNombre.getText().toString();
            String apellido = binding.etApellido.getText().toString();
            String direccion = binding.etDireccion.getText().toString();
            String telefono = binding.etTelefono.getText().toString();
            String email = binding.etEmail.getText().toString();
            String clave = binding.etClave.getText().toString();
            String sobreMi = binding.etSobreMi.getText().toString();

            mViewModel.registrar(nombre, apellido, direccion, telefono, email, clave, sobreMi);
        });

        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
