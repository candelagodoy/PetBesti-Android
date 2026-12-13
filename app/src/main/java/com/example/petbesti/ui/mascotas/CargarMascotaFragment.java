package com.example.petbesti.ui.mascotas;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.provider.MediaStore;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.petbesti.R;
import com.example.petbesti.databinding.FragmentCargarMascotaBinding;

public class CargarMascotaFragment extends Fragment {

    private CargarMascotaViewModel mViewModel;
    private FragmentCargarMascotaBinding binding;
    private ActivityResultLauncher<Intent> arl;
    private Intent intent;
    private boolean esExito = false;


    public static CargarMascotaFragment newInstance() {
        return new CargarMascotaFragment();
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        mViewModel = new ViewModelProvider(this).get(CargarMascotaViewModel.class);
        binding = FragmentCargarMascotaBinding.inflate(inflater, container, false);

        abrirGaleria();

        View.OnClickListener volverListener = v -> {
            if (!Navigation.findNavController(v).navigateUp()) {
                requireActivity().getOnBackPressedDispatcher().onBackPressed();
            }
        };
        binding.btnVolver.setOnClickListener(volverListener);
        binding.cardVolver.setOnClickListener(volverListener);


        binding.btnAgregarFoto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                arl.launch(intent);
            }
        });

        mViewModel.getMensaje().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String s) {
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
            }
        });

        mViewModel.getMUri().observe(getViewLifecycleOwner(), new Observer<Uri>() {
            @Override
            public void onChanged(Uri uri) {
                binding.iMascota.setImageURI(uri);//al image view le paso la uri, una vez elegida la foto,
                // el vm se la envia al mutable y se ve en la vista
                binding.iMascota.setVisibility(View.VISIBLE);
            }
        });

        mViewModel.getMExito().observe(getViewLifecycleOwner(), new Observer<Boolean>() {
            @Override
            public void onChanged(Boolean aBoolean) {
                if (aBoolean != null && aBoolean) {
                    esExito = true;
                    binding.tvMensaje.setTextColor(ContextCompat.getColor(requireContext(), R.color.primary));
                    setFormularioHabilitado(false);
                    binding.btnPublicar.setText("Cargar otra");
                    binding.btnPublicar.setEnabled(true);
                    binding.btnVolverListado.setVisibility(View.VISIBLE);
                } else if (Boolean.FALSE.equals(aBoolean)) {
                    binding.tvMensaje.setTextColor(Color.parseColor("#D32F2F"));
                }
            }
        });

        binding.btnPublicar.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                if (esExito) {
                    esExito = false;
                    limpiarFormulario();
                    setFormularioHabilitado(true);
                    binding.btnVolverListado.setVisibility(View.GONE);
                    binding.btnPublicar.setText("Publicar");
                    mViewModel.resetExito();
                } else {
                    mViewModel.cargarMacota(
                            binding.etNombreMascota.getText().toString(),
                            binding.etTipoMascota.getText().toString(),
                            binding.etRazaMascota.getText().toString(),
                            binding.etEdadMascota.getText().toString(),
                            binding.etTamanioMascota.getText().toString(),
                            binding.etDescripcionMascota.getText().toString(),
                            binding.spUnidadEdadMascota.getSelectedItem().toString()
                    );
                }
            }
        });
        binding.btnVolverListado.setOnClickListener(v ->
                requireActivity().getOnBackPressedDispatcher().onBackPressed()
        );

        return binding.getRoot();
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        mViewModel = new ViewModelProvider(this).get(CargarMascotaViewModel.class);
        // TODO: Use the ViewModel
    }

    private void setFormularioHabilitado(boolean habilitado) {
        // Si está habilitado usa 1.0 (100% visible), si no usa 0.5 (semi-transparente/atenuado)
        float alpha = habilitado ? 1.0f : 0.5f;

        binding.etNombreMascota.setEnabled(habilitado);
        binding.etNombreMascota.setAlpha(alpha);

        binding.etTipoMascota.setEnabled(habilitado);
        binding.etTipoMascota.setAlpha(alpha);

        binding.etRazaMascota.setEnabled(habilitado);
        binding.etRazaMascota.setAlpha(alpha);

        binding.etEdadMascota.setEnabled(habilitado);
        binding.etEdadMascota.setAlpha(alpha);
        binding.llEdadContainer.setAlpha(alpha);

        binding.etTamanioMascota.setEnabled(habilitado);
        binding.etTamanioMascota.setAlpha(alpha);

        binding.etDescripcionMascota.setEnabled(habilitado);
        binding.etDescripcionMascota.setAlpha(alpha);

        binding.cardAgregarFoto.setEnabled(habilitado);
        binding.cardAgregarFoto.setAlpha(alpha);
    }

    private void limpiarFormulario() {
        binding.etNombreMascota.setText("");
        binding.etTipoMascota.setText("");
        binding.etRazaMascota.setText("");
        binding.etEdadMascota.setText("");
        binding.etTamanioMascota.setText("");
        binding.etDescripcionMascota.setText("");
        binding.spUnidadEdadMascota.setSelection(0);
        binding.tvMensaje.setText("");
        binding.tvMensaje.setVisibility(View.GONE);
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

}

