package com.example.petbesti.ui.adopciones;

import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.petbesti.R;
import com.example.petbesti.databinding.FragmentAdopcionesBinding;
import com.example.petbesti.model.Mascota;

import java.util.List;

public class AdopcionesFragment extends Fragment {

    private AdopcionesViewModel mViewModel;
    private FragmentAdopcionesBinding binding;

    public static AdopcionesFragment newInstance() {
        return new AdopcionesFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        mViewModel = new ViewModelProvider(this).get(AdopcionesViewModel.class);
        binding = FragmentAdopcionesBinding.inflate(inflater, container, false);

        mViewModel.getMMascotas().observe(getViewLifecycleOwner(), new Observer<List<Mascota>>() {
            @Override
            public void onChanged(List<Mascota> mascotas) {
                MascotaAdapterAdopcion adapter = new MascotaAdapterAdopcion(mascotas, getContext());
                GridLayoutManager glm = new GridLayoutManager(getContext(), 1);
                RecyclerView rv = binding.rvAdopciones;
                rv.setLayoutManager(glm);
                rv.setAdapter(adapter);
            }
        });

        mViewModel.getMensaje().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String mensaje) {
                binding.tvMensajeAdopciones.setText(mensaje);
                binding.tvMensajeAdopciones.setVisibility(View.VISIBLE);}
        });

        mViewModel.leerMascotasAdoptadas();

        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}