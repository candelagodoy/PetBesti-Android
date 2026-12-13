package com.example.petbesti.ui.perfil;

import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.petbesti.R;
import com.example.petbesti.databinding.FragmentActualizarClaveBinding;

public class ActualizarClaveFragment extends Fragment {

    private ActualizarClaveViewModel mViewModel;
    private FragmentActualizarClaveBinding binding;

    public static ActualizarClaveFragment newInstance() {
        return new ActualizarClaveFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        mViewModel = new ViewModelProvider(this).get(ActualizarClaveViewModel.class);
        binding = FragmentActualizarClaveBinding.inflate(inflater, container, false);

        View.OnClickListener volverListener = v -> {
            if (!Navigation.findNavController(v).navigateUp()) {
                requireActivity().getOnBackPressedDispatcher().onBackPressed();
            }
        };
        binding.btnVolver.setOnClickListener(volverListener);
        binding.cardVolver.setOnClickListener(volverListener);

        mViewModel.getMMensaje().observe(getViewLifecycleOwner(), mensaje -> {
            binding.tvMensajeClave.setText(mensaje);
        });

        binding.btnActualizarClave.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                String claveActual = binding.etClaveActual.getText().toString();
                String nuevaClave = binding.etNuevaClave.getText().toString();
                String confirmarClave = binding.etConfirmarClave.getText().toString();

                mViewModel.cambiarClave(claveActual, nuevaClave, confirmarClave);

            }
        });

        mViewModel.getMLimpiarCampos().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String s) {
                binding.etClaveActual.setText("");
                binding.etNuevaClave.setText("");
                binding.etConfirmarClave.setText("");
            }
        });

        return binding.getRoot();
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        mViewModel = new ViewModelProvider(this).get(ActualizarClaveViewModel.class);
        // TODO: Use the ViewModel
    }

}
