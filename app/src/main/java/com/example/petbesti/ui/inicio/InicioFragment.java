package com.example.petbesti.ui.inicio;

import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.navigation.Navigation;

import com.example.petbesti.R;
import com.example.petbesti.databinding.FragmentInicioBinding;
import com.example.petbesti.model.Mascota;
import com.example.petbesti.model.Resumen;

import java.util.List;

public class InicioFragment extends Fragment {

    private InicioViewModel mViewModel;
    private FragmentInicioBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        mViewModel = new ViewModelProvider(this).get(InicioViewModel.class);
        binding = FragmentInicioBinding.inflate(inflater, container, false);

        binding.rvMascotasRecientes.setLayoutManager(new LinearLayoutManager(getContext()));

        binding.cardMisSolicitudes.setOnClickListener(v ->
            Navigation.findNavController(v).navigate(R.id.action_nav_inicio_to_misSolicitudesFragment)
        );

        binding.btnPublicar.setOnClickListener(v ->
            Navigation.findNavController(v).navigate(R.id.action_nav_inicio_to_cargarMascotaFragment)
        );

        mViewModel.getMResumen().observe(getViewLifecycleOwner(), new Observer<Resumen>() {
            @Override
            public void onChanged(Resumen resumen) {
                if (resumen != null) {
                    String nombre = resumen.getNombre();

                    // Nombre completo en el saludo
                    binding.tvNombreUsuario.setText("HOLA, " + (nombre != null ? nombre.toUpperCase() : ""));

                    // Inicial del nombre para el círculo
                    if (nombre != null && !nombre.isEmpty()) {
                        String inicial = nombre.substring(0, 1).toUpperCase();
                        binding.tvInicialUsuario.setText(inicial);
                    }

                    // Convertir los números a String
                    binding.tvAdopciones.setText(String.valueOf(resumen.getAdopciones()));
                    binding.tvTransitos.setText(String.valueOf(resumen.getTransitos()));
                }
            }
        });

        mViewModel.getMMascotasRecientes().observe(getViewLifecycleOwner(), new Observer<List<Mascota>>() {
            @Override
            public void onChanged(List<Mascota> mascotas) {
                if (mascotas != null) {
                    MascotaAdapterInicio adapter = new MascotaAdapterInicio(mascotas, getContext());
                    binding.rvMascotasRecientes.setAdapter(adapter);
                }
            }
        });

        mViewModel.resumen();
        mViewModel.obtenerMascotasRecientes();

        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
