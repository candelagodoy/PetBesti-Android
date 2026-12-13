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
import com.example.petbesti.model.SolicitudTransito;
import com.example.petbesti.request.ApiClient;

import java.util.List;

public class SolicitudTransitoAdapter extends RecyclerView.Adapter<SolicitudTransitoAdapter.SolicitudTransitoViewHolder> {
    private List<SolicitudTransito> lista;
    private Context context;

    public SolicitudTransitoAdapter(List<SolicitudTransito> lista, Context context) {
        this.lista = lista;
        this.context = context;
    }

    @NonNull
    @Override
    public SolicitudTransitoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_solicitud, parent, false);
        return new SolicitudTransitoViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull SolicitudTransitoViewHolder holder, int position) {
        SolicitudTransito solicitud = lista.get(position);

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

        String inicio = ApiClient.formatearFecha(solicitud.getFechaInicio());
        String fin = ApiClient.formatearFecha(solicitud.getFechaFin());

        if (fin != null && !fin.isEmpty()) {
            holder.tvFechaSolicitud.setText(inicio + " ➔ " + fin);
        } else if (inicio != null && !inicio.isEmpty()) {
            holder.tvFechaSolicitud.setText("Enviada el " + inicio);
        } else {
            holder.tvFechaSolicitud.setText("");
        }
        if (solicitud.getEstadoTransito() != null) {
            holder.tvEstadoSolicitud.setText(solicitud.getEstadoTransito().getNombreEstado());
        }
    }

    @Override
    public int getItemCount() {
        return lista != null ? lista.size() : 0;
    }

    public class SolicitudTransitoViewHolder extends RecyclerView.ViewHolder {
        ImageView ivMascotaSolicitud;
        TextView tvNombreMascota, tvRazaMascota, tvFechaSolicitud, tvEstadoSolicitud;
        View cardSolicitud;

        public SolicitudTransitoViewHolder(@NonNull View itemView) {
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
