package com.example.petbesti.ui.transitos;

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

import com.example.petbesti.databinding.FragmentTransitosBinding;
import com.example.petbesti.model.MascotaTransitada;

import java.util.List;

public class TransitosFragment extends Fragment {

    private TransitosViewModel mViewModel;
    private FragmentTransitosBinding binding;

    public static TransitosFragment newInstance() {
        return new TransitosFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        mViewModel = new ViewModelProvider(this).get(TransitosViewModel.class);
        binding = FragmentTransitosBinding.inflate(inflater, container, false);

        mViewModel.getMMascotasTransitadas().observe(getViewLifecycleOwner(), new Observer<List<MascotaTransitada>>() {
            @Override
            public void onChanged(List<MascotaTransitada> mascotas) {
                MascotaAdapterTransito adapter = new MascotaAdapterTransito(mascotas, getContext());
                GridLayoutManager glm = new GridLayoutManager(getContext(), 1);
                RecyclerView rv = binding.rvTransitos;
                rv.setLayoutManager(glm);
                rv.setAdapter(adapter);
            }
        });

        mViewModel.getMensaje().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String mensaje) {
                binding.tvMensajeTransitos.setText(mensaje);
                binding.tvMensajeTransitos.setVisibility(View.VISIBLE);
            }
        });

        mViewModel.leerMascotasTransitadas();

        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}