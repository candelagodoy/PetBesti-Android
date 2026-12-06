package com.example.petbesti.ui.mascotas;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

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


    public static CargarMascotaFragment newInstance() {
        return new CargarMascotaFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        mViewModel = new ViewModelProvider(this).get(CargarMascotaViewModel.class);
        binding = FragmentCargarMascotaBinding.inflate(inflater, container, false);

        abrirGaleria();

        binding.btnAgregarFoto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                arl.launch(intent);
            }
        });

        mViewModel.getMensaje().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String s) {
                binding.tvMensaje.setText(s);
            }
        });

        mViewModel.getMUri().observe(getViewLifecycleOwner(), new Observer<Uri>() {
            @Override
            public void onChanged(Uri uri) {
                binding.iMascota.setImageURI(uri);//al image view le paso la uri, una vez elegida la foto,
                // el vm se la envia al mutable y se ve en la vista
            }
        });

        binding.btnPublicar.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                mViewModel.cargarMacota(binding
                        .etNombreMascota.getText().toString(),
                        binding.etTipoMascota.getText().toString(),
                        binding.etRazaMascota.getText().toString(),
                        binding.etEdadMascota.getText().toString(),
                        binding.etTamanioMascota.getText().toString(),
                        binding.etDescripcionMascota.getText().toString()
                );
            }
        });

        return binding.getRoot();
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        mViewModel = new ViewModelProvider(this).get(CargarMascotaViewModel.class);
        // TODO: Use the ViewModel
    }

    private void abrirGaleria(){
        intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);//es para abrir la galeria
        arl = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
            @Override
            public void onActivityResult(ActivityResult o) {
                Log.d("agregar mascotaa", "resultado");
                mViewModel.recibirFoto(o);
            }
        });

    }

}