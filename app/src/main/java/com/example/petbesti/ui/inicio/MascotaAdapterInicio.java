package com.example.petbesti.ui.inicio;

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

public class MascotaAdapterInicio extends RecyclerView.Adapter<MascotaAdapterInicio.MascotaViewHolder> {
    private List<Mascota> lista;
    private Context context;

    public MascotaAdapterInicio(List<Mascota> lista, Context context) {
        this.lista = lista;
        this.context = context;
    }

    @NonNull
    @Override
    public MascotaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_mascota, parent, false);
        return new MascotaViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull MascotaViewHolder holder, int position) {
        Mascota mActual = lista.get(position);
        holder.tvNombreEdad.setText(mActual.getNombre() + ", " + mActual.getEdad() + " " + mActual.getUnidadEdad());
        holder.tvRaza.setText(String.valueOf(mActual.getRaza()));
        holder.tvAtributos.setText(mActual.getEspecie() + " • " + mActual.getTamanio());

        Glide.with(context)
                .load(ApiClient.URLBASE + "cargadas/"+ mActual.getFoto())
                //.placeholder(R.drawable.inmuebles)//puedo dejar una imagen por defecto
                //.error("null");//puedo colocar lo que quiero que aparezca cuando no se encontro la imagen
                .into(holder.ivMascota);

        holder.cardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Bundle bundle = new Bundle();
                bundle.putInt("idMascota", mActual.getIdMascota());
                bundle.putSerializable("mascota", mActual);
                Navigation.findNavController(v).navigate(R.id.detalleMascotaFragment, bundle);
            }
        });
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public class MascotaViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombreEdad;
        TextView tvRaza;
        TextView tvAtributos;
        ImageView ivMascota;
        CardView cardView;

        public MascotaViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombreEdad = itemView.findViewById(R.id.tvNombreEdad);
            tvRaza = itemView.findViewById(R.id.tvRaza);
            tvAtributos = itemView.findViewById(R.id.tvAtributos);
            ivMascota = itemView.findViewById(R.id.ivMascota);
            cardView = (CardView) itemView;
        }
    }

}
