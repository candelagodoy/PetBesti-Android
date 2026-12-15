package com.example.petbesti.ui.adopciones;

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
import com.example.petbesti.request.ApiClient;

import java.util.List;

public class MascotaAdapterAdopcion extends RecyclerView.Adapter<MascotaAdapterAdopcion.MascotaAdopcionViewHolder> {

    private List<Mascota> mascotas;
    private Context context;

    public MascotaAdapterAdopcion(List<Mascota> mascotas, Context context) {
        this.mascotas = mascotas;
        this.context = context;
    }

    @NonNull
    @Override
    public MascotaAdopcionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_adopcion, parent, false);
        return new MascotaAdopcionViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull MascotaAdopcionViewHolder holder, int position) {
        Mascota mascota = mascotas.get(position);
        holder.tvNombreAdopcion.setText(mascota.getNombre());

        // Construir detalles: Raza • Edad • Fecha
        StringBuilder detallesBuilder = new StringBuilder();
        if (mascota.getRaza() != null && !mascota.getRaza().trim().isEmpty()) {
            detallesBuilder.append(mascota.getRaza().trim());
        }

        if (mascota.getEdad() > 0) {
            String unidad = (mascota.getUnidadEdad() != null && !mascota.getUnidadEdad().trim().isEmpty())
                    ? mascota.getUnidadEdad().trim()
                    : "años";
            if (detallesBuilder.length() > 0) detallesBuilder.append(" • ");
            detallesBuilder.append(mascota.getEdad()).append(" ").append(unidad);
        }

        String fecha = ApiClient.formatearFecha(mascota.getFechaPublicacion());
        if (fecha != null && !fecha.trim().isEmpty()) {
            if (detallesBuilder.length() > 0) detallesBuilder.append(" • ");
            detallesBuilder.append("Publicado el ").append(fecha.trim());
        }
        holder.tvDetallesAdopcion.setText(detallesBuilder.toString());

        if (mascota.getDescripcion() != null && !mascota.getDescripcion().trim().isEmpty()) {
            holder.tvDescripcionAdopcion.setText(mascota.getDescripcion().trim());
            holder.tvDescripcionAdopcion.setVisibility(View.VISIBLE);
        } else {
            holder.tvDescripcionAdopcion.setVisibility(View.GONE);
        }

        if (mascota.getEstado() != null && mascota.getEstado().getNombreEstado() != null && !mascota.getEstado().getNombreEstado().isEmpty()) {
            holder.tvEstadoAdopcion.setText(mascota.getEstado().getNombreEstado());
            holder.tvEstadoAdopcion.setVisibility(View.VISIBLE);
        } else if (mascota.getEstadoMascota() != null && !mascota.getEstadoMascota().isEmpty()) {
            holder.tvEstadoAdopcion.setText(mascota.getEstadoMascota());
            holder.tvEstadoAdopcion.setVisibility(View.VISIBLE);
        } else {
            holder.tvEstadoAdopcion.setVisibility(View.GONE);
        }

        Glide.with(context)
                .load(ApiClient.URLBASE + "cargadas/" + mascota.getFoto())
                .placeholder(R.drawable.ic_launcher_background)
                .error(R.drawable.ic_launcher_background)
                .into(holder.ivMascotaAdopcion);
    }

    @Override
    public int getItemCount() {
        return mascotas != null ? mascotas.size() : 0;
    }

    public class MascotaAdopcionViewHolder extends RecyclerView.ViewHolder {

        ImageView ivMascotaAdopcion;
        TextView tvNombreAdopcion, tvDetallesAdopcion, tvDescripcionAdopcion, tvEstadoAdopcion;
        View cardAdopcion;

        public MascotaAdopcionViewHolder(@NonNull View itemView) {
            super(itemView);
            ivMascotaAdopcion = itemView.findViewById(R.id.ivMascotaAdopcion);
            tvNombreAdopcion = itemView.findViewById(R.id.tvNombreAdopcion);
            tvDetallesAdopcion = itemView.findViewById(R.id.tvDetallesAdopcion);
            tvDescripcionAdopcion = itemView.findViewById(R.id.tvDescripcionAdopcion);
            tvEstadoAdopcion = itemView.findViewById(R.id.tvEstadoAdopcion);
            cardAdopcion = itemView.findViewById(R.id.cardAdopcion);
        }
    }
}
