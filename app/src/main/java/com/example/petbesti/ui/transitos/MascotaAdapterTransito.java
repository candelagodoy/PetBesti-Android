package com.example.petbesti.ui.transitos;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.petbesti.R;
import com.example.petbesti.model.Mascota;
import com.example.petbesti.model.MascotaTransitada;
import com.example.petbesti.request.ApiClient;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

public class MascotaAdapterTransito extends RecyclerView.Adapter<MascotaAdapterTransito.MascotaTransitoViewHolder> {
    private List<MascotaTransitada> mascotasTransitadas;
    private Context context;

    public MascotaAdapterTransito(List<MascotaTransitada> mascotasTransitadas, Context context) {
        this.mascotasTransitadas = mascotasTransitadas;
        this.context = context;
    }


    @NonNull
    @Override
    public MascotaTransitoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_transito, parent, false);
        return new MascotaTransitoViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull MascotaTransitoViewHolder holder, int position) {
        MascotaTransitada mascotaTransitada = mascotasTransitadas.get(position);
        holder.tvNombreTransito.setText(mascotaTransitada.getNombre());

        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
        String inicio = mascotaTransitada.getFechaInicio() != null ? sdf.format(mascotaTransitada.getFechaInicio()) : "";
        String fin = mascotaTransitada.getFechaFin() != null ? sdf.format(mascotaTransitada.getFechaFin()) : "";
        holder.tvFechasTransito.setText(inicio + " → " + fin);

        holder.tvDetallesTransito.setText(mascotaTransitada.getRaza() + " • " + mascotaTransitada.getEdad() + mascotaTransitada.getUnidadEdad());

        if (mascotaTransitada.isEnCurso()) {
            // Si enCurso es true -> "EN CURSO" (o "ACTIVO") con el badge verde
            holder.tvEstadoTransito.setText("EN CURSO");
            holder.tvEstadoTransito.setBackgroundResource(R.drawable.bg_status_confirmada);
            holder.tvEstadoTransito.setTextColor(android.graphics.Color.parseColor("#3D7D5D"));
        } else {
            // Si enCurso es false -> "FINALIZADO" con el badge gris
            holder.tvEstadoTransito.setText("FINALIZADO");
            holder.tvEstadoTransito.setBackgroundResource(R.drawable.bg_status_finalizado);
            holder.tvEstadoTransito.setTextColor(android.graphics.Color.parseColor("#66706B"));
        }

        Glide.with(context)
                .load(ApiClient.URLBASE + "cargadas/"+ mascotaTransitada.getFoto())
                .placeholder(R.drawable.ic_launcher_background)//imagen por defecto
                .error(R.drawable.ic_launcher_background)//texto en caso de no encontrar imagen
                .into(holder.ivMascotaTransito);
    }

    @Override
    public int getItemCount() {
        return mascotasTransitadas.size();
    }

    public class MascotaTransitoViewHolder extends RecyclerView.ViewHolder {
         ImageView ivMascotaTransito;
         TextView tvNombreTransito, tvFechasTransito, tvDetallesTransito, tvEstadoTransito;

         CardView cardTransito;

        public MascotaTransitoViewHolder(@NonNull View itemView) {
            super(itemView);
            ivMascotaTransito = itemView.findViewById(R.id.ivMascotaTransito);
            tvNombreTransito = itemView.findViewById(R.id.tvNombreTransito);
            tvFechasTransito = itemView.findViewById(R.id.tvFechasTransito);
            tvDetallesTransito = itemView.findViewById(R.id.tvDetallesTransito);
            tvEstadoTransito = itemView.findViewById(R.id.tvEstadoTransito);
            cardTransito = itemView.findViewById(R.id.cardTransito);

        }
    }
}
