package com.example.petbesti.ui.inicio;

import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.petbesti.R;
import com.example.petbesti.databinding.FragmentMisSolicitudesBinding;
import com.example.petbesti.model.SolicitudAdopcion;
import com.example.petbesti.model.SolicitudTransito;

import java.util.List;

public class MisSolicitudesFragment extends Fragment {

    private MisSolicitudesViewModel mViewModel;
    private FragmentMisSolicitudesBinding binding;

    public static MisSolicitudesFragment newInstance() {
        return new MisSolicitudesFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        mViewModel = new ViewModelProvider(this).get(MisSolicitudesViewModel.class);
        binding = FragmentMisSolicitudesBinding.inflate(inflater, container, false);

        View.OnClickListener volverListener = v -> {
            NavController nav = NavHostFragment.findNavController(this);
            boolean volvio = nav.popBackStack(R.id.nav_inicio, false);
            Log.d("VOLVER", "click, volvio=" + volvio);
            if (!volvio) nav.navigate(R.id.nav_inicio);
        };

        binding.btnBack.setOnClickListener(volverListener);
        binding.cardVolver.setOnClickListener(volverListener);

        mViewModel.getMSolicitudesAdopcion().observe(getViewLifecycleOwner(), new Observer<List<SolicitudAdopcion>>() {
            @Override
            public void onChanged(List<SolicitudAdopcion> solicitudAdopciones) {
                SolicitudAdopcionAdapter adapter = new SolicitudAdopcionAdapter(solicitudAdopciones, getContext());
                GridLayoutManager glm = new GridLayoutManager(getContext(), 1);
                RecyclerView rv = binding.rvSolicitudes;
                rv.setLayoutManager(glm);
                rv.setAdapter(adapter);
            }
        });

        mViewModel.getMSolicitudesTransito().observe(getViewLifecycleOwner(), new Observer<List<SolicitudTransito>>() {

            @Override
            public void onChanged(List<SolicitudTransito> solicitudTransitos) {
                SolicitudTransitoAdapter adapter = new SolicitudTransitoAdapter(solicitudTransitos, getContext());
                GridLayoutManager glm = new GridLayoutManager(getContext(), 1);
                RecyclerView rv = binding.rvSolicitudes;
                rv.setLayoutManager(glm);
                rv.setAdapter(adapter);
            }
        });

        mViewModel.getMMensajeError().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String s) {
                if (s != null && !s.isEmpty()) {
                    binding.tvMensaje.setText(s);
                    binding.tvMensaje.setVisibility(View.VISIBLE);
                } else {
                    binding.tvMensaje.setVisibility(View.GONE);
                }
            }
        });

        // Escuchar el clic para cambiar entre Adopción y Tránsito
        binding.toggleGroupSolicitudes.addOnButtonCheckedListener((group, checkedId, isChecked) -> {
            if (isChecked) {
                binding.rvSolicitudes.setAdapter(null);
                if (checkedId == R.id.btnTabAdopcion) {
                    actualizarEstilosBotones(true);
                    mViewModel.cargarSolicitudesAdopcion();
                } else if (checkedId == R.id.btnTabTransito) {
                    actualizarEstilosBotones(false);
                    mViewModel.cargarSolicitudesTransito();
                }
            }
        });

        mViewModel.cargarSolicitudesAdopcion();

        Log.d("VOLVER", "MisSolicitudesFragment creado");

        return binding.getRoot();
    }


    private void actualizarEstilosBotones(boolean esAdopcion) {
        if (getContext() == null) return;
        int colorVerde = ContextCompat.getColor(requireContext(), R.color.button_green);
        int colorTextoGris = ContextCompat.getColor(requireContext(), R.color.muted_foreground);

        if (esAdopcion) {
            binding.btnTabAdopcion.setBackgroundTintList(ColorStateList.valueOf(colorVerde));
            binding.btnTabAdopcion.setTextColor(Color.WHITE);

            binding.btnTabTransito.setBackgroundTintList(ColorStateList.valueOf(Color.TRANSPARENT));
            binding.btnTabTransito.setTextColor(colorTextoGris);
        } else {
            binding.btnTabTransito.setBackgroundTintList(ColorStateList.valueOf(colorVerde));
            binding.btnTabTransito.setTextColor(Color.WHITE);

            binding.btnTabAdopcion.setBackgroundTintList(ColorStateList.valueOf(Color.TRANSPARENT));
            binding.btnTabAdopcion.setTextColor(colorTextoGris);
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }



}