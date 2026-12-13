package com.example.petbesti.ui.inicio;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.petbesti.R;
import com.example.petbesti.model.Mascota;
import com.example.petbesti.model.SolicitudAdopcion;
import com.example.petbesti.request.ApiClient;

import java.util.List;

public class SolicitudAdopcionAdapter extends RecyclerView.Adapter<SolicitudAdopcionAdapter.SolicitudAdopcionViewHolder> {
    private List<SolicitudAdopcion> lista;
    private Context context;

    public SolicitudAdopcionAdapter(List<SolicitudAdopcion> lista, Context context) {
        this.lista = lista;
        this.context = context;
    }

    @NonNull
    @Override
    public SolicitudAdopcionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_solicitud, parent, false);
        return new SolicitudAdopcionViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull SolicitudAdopcionViewHolder holder, int position) {
        SolicitudAdopcion solicitud = lista.get(position);

        if (solicitud.getMascota() != null) {
            Mascota mascota = solicitud.getMascota();
            holder.tvNombreMascota.setText(mascota.getNombre());
            holder.tvRazaMascota.setText(mascota.getRaza());

            Glide.with(context)
                    .load(ApiClient.URLBASE + "cargadas/" + mascota.getFoto())
                    .placeholder(R.drawable.ic_launcher_background)
                    .error(R.drawable.ic_launcher_background)
                    .into(holder.ivMascotaSolicitud);
        }

        if (solicitud.getFechaSolicitud() != null && !solicitud.getFechaSolicitud().isEmpty()) {
            holder.tvFechaSolicitud.setText("Enviada el " + ApiClient.formatearFecha(solicitud.getFechaSolicitud()));
        } else {
            holder.tvFechaSolicitud.setText("");
        }

        if (solicitud.getEstadoAdopcion() != null) {
            holder.tvEstadoSolicitud.setText(solicitud.getEstadoAdopcion().getNombreEstado());
        }
    }

    @Override
    public int getItemCount() {
        return lista != null ? lista.size() : 0;
    }

    public class SolicitudAdopcionViewHolder extends RecyclerView.ViewHolder {
        ImageView ivMascotaSolicitud;
        TextView tvNombreMascota, tvRazaMascota, tvFechaSolicitud, tvEstadoSolicitud;
        View cardSolicitud;

        public SolicitudAdopcionViewHolder(@NonNull View itemView) {
            super(itemView);
            ivMascotaSolicitud = itemView.findViewById(R.id.ivMascotaSolicitud);
            tvNombreMascota = itemView.findViewById(R.id.tvNombreMascota);
            tvRazaMascota = itemView.findViewById(R.id.tvRazaMascota);
            tvFechaSolicitud = itemView.findViewById(R.id.tvFechaSolicitud);
            tvEstadoSolicitud = itemView.findViewById(R.id.tvEstadoSolicitud);
            cardSolicitud = itemView.findViewById(R.id.cardSolicitud);
        }
    }
}
