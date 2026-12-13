package com.example.petbesti.ui.mascotas;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.provider.MediaStore;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.bumptech.glide.Glide;
import com.example.petbesti.R;
import com.example.petbesti.databinding.FragmentActualizarMascotaBinding;
import com.example.petbesti.model.Mascota;
import com.example.petbesti.request.ApiClient;

public class ActualizarMascotaFragment extends Fragment {

    private ActualizarMascotaViewModel mViewModel;
    private FragmentActualizarMascotaBinding binding;
    private ActivityResultLauncher<Intent> arl;
    private Intent intent;

    public static ActualizarMascotaFragment newInstance() {
        return new ActualizarMascotaFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        mViewModel = new ViewModelProvider(this).get(ActualizarMascotaViewModel.class);
        binding = FragmentActualizarMascotaBinding.inflate(inflater, container, false);
        abrirGaleria();

        binding.btnAgregarFoto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                arl.launch(intent);
            }
        });

        mViewModel.getMMascota().observe(getViewLifecycleOwner(), new Observer<Mascota>() {
            @Override
            public void onChanged(Mascota mascota) {
                if (mascota != null) {
                    binding.etActualizarNombreMascota.setText(mascota.getNombre());
                    binding.etActualizarTipoMascota.setText(mascota.getEspecie());
                    binding.etActualizarRazaMascota.setText(mascota.getRaza());
                    binding.etActualizarEdadMascota.setText(String.valueOf(mascota.getEdad()));
                    binding.etActualizarTamanioMascota.setText(mascota.getTamanio());
                    binding.etActualizarDescripcionMascota.setText(mascota.getDescripcion());

                    if ("Meses".equalsIgnoreCase(mascota.getUnidadEdad())) {
                        binding.spUnidadEdadMascota.setSelection(1);
                    } else {
                        binding.spUnidadEdadMascota.setSelection(0);
                    }

                    Glide.with(ActualizarMascotaFragment.this)
                        .load(ApiClient.URLBASE + "cargadas/" + mascota.getFoto())
                        .placeholder(R.drawable.ic_launcher_foreground)
                        .into(binding.iMascota);
                }
            }
        });

        mViewModel.getMUri().observe(getViewLifecycleOwner(), uri -> {
            if (uri != null) {
                Glide.with(ActualizarMascotaFragment.this)
                        .load(uri)
                        .into(binding.iMascota);
            }
        });

        mViewModel.getMMensaje().observe(getViewLifecycleOwner(), s -> {
            if (s != null && !s.isBlank()) {
                binding.tvMensaje.setText(s);
                Boolean exito = mViewModel.getMExito().getValue();
                if (Boolean.TRUE.equals(exito)) {
                    binding.tvMensaje.setTextColor(ContextCompat.getColor(requireContext(), R.color.primary));
                } else {
                    binding.tvMensaje.setTextColor(Color.parseColor("#D32F2F"));
                }
                binding.tvMensaje.setVisibility(View.VISIBLE);
            } else {
                binding.tvMensaje.setText("");
                binding.tvMensaje.setVisibility(View.GONE);
            }
        });

        mViewModel.getMExito().observe(getViewLifecycleOwner(), aBoolean -> {
            if (Boolean.TRUE.equals(aBoolean)) {
                binding.tvMensaje.setTextColor(ContextCompat.getColor(requireContext(), R.color.primary));
                setFormularioHabilitado(false);
                binding.btnActualizarMascota.setVisibility(View.GONE);
                binding.btnVolverListado.setVisibility(View.VISIBLE);
            }
        });

        binding.btnActualizarMascota.setOnClickListener(v -> {
            mViewModel.actualizarMascota(
                    binding.etActualizarNombreMascota.getText().toString(),
                    binding.etActualizarTipoMascota.getText().toString(),
                    binding.etActualizarRazaMascota.getText().toString(),
                    binding.etActualizarEdadMascota.getText().toString(),
                    binding.etActualizarTamanioMascota.getText().toString(),
                    binding.etActualizarDescripcionMascota.getText().toString(),
                    binding.spUnidadEdadMascota.getSelectedItem().toString()
            );
        });

        binding.btnVolverListado.setOnClickListener(v ->
                requireActivity().getOnBackPressedDispatcher().onBackPressed()
        );


        View.OnClickListener volverListener = v -> {
            if (!Navigation.findNavController(v).navigateUp()) {
                requireActivity().getOnBackPressedDispatcher().onBackPressed();
            }
        };
        binding.btnVolver.setOnClickListener(volverListener);
        binding.cardVolver.setOnClickListener(volverListener);

        mViewModel.recibirMascota(getArguments());


        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    private void abrirGaleria() {
        intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);//es para abrir la galeria
        arl = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
            @Override
            public void onActivityResult(ActivityResult o) {
                Log.d("agregar mascota", "resultado");
                mViewModel.recibirFoto(o);
            }
        });

    }

    private void setFormularioHabilitado(boolean habilitado) {
        float alpha = habilitado ? 1.0f : 0.5f;

        binding.etActualizarNombreMascota.setEnabled(habilitado);
        binding.etActualizarNombreMascota.setAlpha(alpha);

        binding.etActualizarTipoMascota.setEnabled(habilitado);
        binding.etActualizarTipoMascota.setAlpha(alpha);

        binding.etActualizarRazaMascota.setEnabled(habilitado);
        binding.etActualizarRazaMascota.setAlpha(alpha);

        binding.etActualizarEdadMascota.setEnabled(habilitado);
        binding.etActualizarEdadMascota.setAlpha(alpha);
        binding.llEdadContainer.setAlpha(alpha);

        binding.etActualizarTamanioMascota.setEnabled(habilitado);
        binding.etActualizarTamanioMascota.setAlpha(alpha);

        binding.etActualizarDescripcionMascota.setEnabled(habilitado);
        binding.etActualizarDescripcionMascota.setAlpha(alpha);

        binding.cardAgregarFoto.setEnabled(habilitado);
        binding.cardAgregarFoto.setAlpha(alpha);
    }
}