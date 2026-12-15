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
import androidx.navigation.Navigation;

import com.bumptech.glide.Glide;
import com.example.petbesti.R;
import com.example.petbesti.databinding.FragmentDetalleMascotaBinding;
import com.example.petbesti.model.EstadoMascota;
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

        View.OnClickListener volverListener = v -> {
            if (!Navigation.findNavController(v).navigateUp()) {
                requireActivity().getOnBackPressedDispatcher().onBackPressed();
            }
        };
        binding.btnVolver.setOnClickListener(volverListener);
        binding.cardVolver.setOnClickListener(volverListener);

        mViewModel.getMostrarBotonAdopcion().observe(getViewLifecycleOwner(), visible -> {
            binding.btnSolicitarAdopcion.setVisibility(visible ? View.VISIBLE : View.GONE);
        });
        mViewModel.getMostrarBotonTransito().observe(getViewLifecycleOwner(), visible -> {
            binding.btnSolicitarTransito.setVisibility(visible ? View.VISIBLE : View.GONE);
        });

        mViewModel.getMensaje().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String s) {
                if (s != null && !s.isEmpty()) {
                    binding.tvMensajeDetalle.setText(s);
                    binding.tvMensajeDetalle.setVisibility(View.VISIBLE);
                } else {
                    binding.tvMensajeDetalle.setVisibility(View.GONE);
                }
            }
        });
        binding.btnSolicitarAdopcion.setOnClickListener(v -> {
            new AlertDialog.Builder(requireContext())
                    .setTitle("Solicitud de Adopcion")
                    .setMessage("¿Estás seguro de que deseas enviar una solicitud de adopción?")
                    .setPositiveButton("Enviar", (dialog, which) -> {mViewModel.enviarSolicitudAdopcion();})
                    .setNegativeButton("Cancelar", null)
                    .show();
        });

        binding.btnSolicitarTransito.setOnClickListener(v -> {
            com.google.android.material.datepicker.CalendarConstraints constraints =
                    new com.google.android.material.datepicker.CalendarConstraints.Builder()
                            .setValidator(com.google.android.material.datepicker.DateValidatorPointForward.now())
                            .build();

            com.google.android.material.datepicker.MaterialDatePicker<androidx.core.util.Pair<Long, Long>> dateRangePicker =
                    com.google.android.material.datepicker.MaterialDatePicker.Builder.dateRangePicker()
                            .setTheme(R.style.CustomMaterialCalendar)//flotante
                            .setTitleText("Selecciona el rango de tránsito")
                            .setCalendarConstraints(constraints)//restricciones
                            .build();

            dateRangePicker.addOnPositiveButtonClickListener(selection -> {
                Long inicioMillis = selection.first;
                Long finMillis = selection.second;

                java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault());
                String fechaInicio = sdf.format(new java.util.Date(inicioMillis));
                String fechaFin = sdf.format(new java.util.Date(finMillis));

                // Diálogo de confirmación
                new AlertDialog.Builder(requireContext())
                        .setTitle("Confirmar Solicitud de Tránsito")
                        .setMessage("¿Deseas enviar la solicitud de tránsito desde el " + fechaInicio + " hasta el " + fechaFin + "?")
                        .setPositiveButton("Enviar", (dialog, which) -> {
                            mViewModel.enviarSolicitudTransito(fechaInicio, fechaFin);
                        })
                        .setNegativeButton("Cancelar", null)
                        .show();
            });

            dateRangePicker.show(getParentFragmentManager(), "DATE_RANGE_PICKER");
        });


        mViewModel.getMMascota().observe(getViewLifecycleOwner(), new Observer<Mascota>() {
            @Override
            public void onChanged(Mascota mascota) {
                if (mascota != null) {
                    binding.tvNombreDetalle.setText(mascota.getNombre());

                    String raza = (mascota.getRaza() != null) ? mascota.getRaza() : "";
                    int edad = mascota.getEdad();
                    String unidad = (mascota.getUnidadEdad() != null && !mascota.getUnidadEdad().trim().isEmpty())
                            ? mascota.getUnidadEdad()
                            : "años";

                    String subtitulo = raza + " • " + edad + " " + unidad;
                    binding.tvSubtituloDetalle.setText(subtitulo);

                    String estadoTexto = "";//depende de que endpoint venga el nombreEstado.
                    if (mascota.getEstado() != null && mascota.getEstado().getNombreEstado() != null) {
                        estadoTexto = mascota.getEstado().getNombreEstado();
                    } else if (mascota.getEstadoMascota() != null) {
                        estadoTexto = mascota.getEstadoMascota();
                    }
                    binding.tvEstadoDetalle.setText(estadoTexto);
                    binding.tvDescripcionDetalle.setText(mascota.getDescripcion());
                    binding.tvTipo.setText(mascota.getEspecie());
                    binding.tvTamanio.setText(mascota.getTamanio());
                    binding.tvFechaIngreso.setText(ApiClient.formatearFecha(mascota.getFechaPublicacion()));
                    Glide.with(DetalleMascotaFragment.this)
                            .load(ApiClient.URLBASE + "cargadas/" + mascota.getFoto())
                            .placeholder(R.drawable.ic_launcher_foreground)//foto defecto
                            .error("null")
                            .into(binding.ivFotoDetalle);
                }
            }

        });

        mViewModel.recibirMascota(getArguments());

        return binding.getRoot();
    }


    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        mViewModel = new ViewModelProvider(this).get(DetalleMascotaViewModel.class);
        // TODO: Use the ViewModel
    }

}
