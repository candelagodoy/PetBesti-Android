package com.example.petbesti.ui.mascotas;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import com.bumptech.glide.Glide;
import com.example.petbesti.R;
import com.example.petbesti.databinding.FragmentDetalleMascotaBinding;
import com.example.petbesti.model.Mascota;
import com.example.petbesti.request.ApiClient;

public class DetalleMascotaFragment extends Fragment {

    private DetalleMascotaViewModel mViewModel;
    private FragmentDetalleMascotaBinding binding;

    public static DetalleMascotaFragment newInstance() { return new DetalleMascotaFragment(); }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        mViewModel = new ViewModelProvider(this).get(DetalleMascotaViewModel.class);
        binding = FragmentDetalleMascotaBinding.inflate(inflater, container, false);

        mViewModel.getMMascota().observe(getViewLifecycleOwner(), new Observer<Mascota>() {
            @Override
            public void onChanged(Mascota mascota) {
                if (mascota != null) {
                    binding.tvNombreDetalle.setText(mascota.getNombre());
                    binding.tvEstadoDetalle.setText(mascota.getEstadoMascota());
                    binding.tvSubtituloDetalle.setText(mascota.getRaza() + " • " + mascota.getEdad() + " " + mascota.getUnidadEdad() );
                    binding.tvDescripcionDetalle.setText(mascota.getDescripcion());
                    binding.tvTipo.setText(mascota.getEspecie());
                    binding.tvTamanio.setText(mascota.getTamanio());
                    binding.tvFechaIngreso.setText(mascota.getFechaPublicacion());
                    Glide.with(DetalleMascotaFragment.this)
                            .load(ApiClient.URLBASE + mascota.getFoto())
                            .placeholder(R.drawable.ic_launcher_foreground)//foto defecto
                            .error("null")
                            .into(binding.ivFotoDetalle);
                }
            }

        });

        mViewModel.recibirMascota(getArguments());

        binding.btnVolver.setOnClickListener(v -> Navigation.findNavController(v).navigateUp());

        return binding.getRoot();
    }


    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        mViewModel = new ViewModelProvider(this).get(DetalleMascotaViewModel.class);
        // TODO: Use the ViewModel
    }
}
