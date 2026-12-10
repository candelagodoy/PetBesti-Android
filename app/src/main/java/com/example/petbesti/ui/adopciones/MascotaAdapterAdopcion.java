package com.example.petbesti.ui.adopciones;

import static retrofit2.Response.error;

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
        holder.tvDetallesAdopcion.setText(mascota.getRaza() + " • Publicado el " + ApiClient.formatearFecha(mascota.getFechaPublicacion()));
        Glide.with(context)
                .load(ApiClient.URLBASE + "cargadas/"+ mascota.getFoto())
                .placeholder(R.drawable.ic_launcher_background)//imagen por defecto
                .error(R.drawable.ic_launcher_background)//texto en caso de no encontrar imagen
                .into(holder.ivMascotaAdopcion);
    }

    @Override
    public int getItemCount() {
        return mascotas.size();
    }

    public class MascotaAdopcionViewHolder extends RecyclerView.ViewHolder {

        ImageView ivMascotaAdopcion;
        TextView tvNombreAdopcion, tvDetallesAdopcion;
        CardView cardAdopcion;
        public MascotaAdopcionViewHolder(@NonNull View itemView) {
            super(itemView);
            ivMascotaAdopcion = itemView.findViewById(R.id.ivMascotaAdopcion);
            tvNombreAdopcion = itemView.findViewById(R.id.tvNombreAdopcion);
            tvDetallesAdopcion = itemView.findViewById(R.id.tvDetallesAdopcion);
            cardAdopcion = itemView.findViewById(R.id.cardAdopcion);
        }
    }
}
