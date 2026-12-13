package com.example.petbesti.ui.mascotas;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.petbesti.R;
import com.example.petbesti.databinding.FragmentMascotasBinding;
import com.example.petbesti.model.Mascota;

import java.util.List;

public class MascotasFragment extends Fragment {

    private FragmentMascotasBinding binding;
    private MascotasViewModel mViewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        mViewModel = new ViewModelProvider(this).get(MascotasViewModel.class);
        binding = FragmentMascotasBinding.inflate(inflater, container, false);

        mViewModel.getMMascotas().observe(getViewLifecycleOwner(), new Observer<List<Mascota>>() {
            @Override
            public void onChanged(List<Mascota> mascotas) {
                if (mascotas != null) {
                    boolean esMisPublicaciones = binding.chipMisPublicaciones.isChecked();
                    MascotaAdapter adapter = new MascotaAdapter(mascotas, getContext(), esMisPublicaciones, mascota -> {
                        new AlertDialog.Builder(requireContext())
                                .setTitle("Confirmar eliminación")
                                .setMessage("¿Estás seguro de que deseas eliminar la mascota " + mascota.getNombre() + "?")
                                .setPositiveButton("Sí", (dialog, which) -> {
                                    mViewModel.eliminarMascota(mascota);
                                })
                                .setNegativeButton("Cancelar", null)
                                .show();
                    });
                    GridLayoutManager glm = new GridLayoutManager(getContext(), 2);
                    RecyclerView rv = binding.rvMascotas;
                    rv.setLayoutManager(glm);
                    rv.setAdapter(adapter);
                }
            }
        });

        binding.chipMisPublicaciones.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                mViewModel.leerMascotasPublicadas();
            } else {
                mViewModel.leerMascotas();
            }
        });

        if (binding.chipMisPublicaciones.isChecked()) {
            mViewModel.leerMascotasPublicadas();
        } else {
            mViewModel.leerMascotas();
        }



        binding.btnAgregarMascota.setOnClickListener(v ->
                NavHostFragment.findNavController(this)
                        .navigate(R.id.action_nav_mascotas_to_cargarMascotaFragment));

        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
