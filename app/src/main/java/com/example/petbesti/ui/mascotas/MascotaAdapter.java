package com.example.petbesti.ui.mascotas;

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

public class MascotaAdapter extends RecyclerView.Adapter<MascotaAdapter.MascotaViewHolder> {
    private List<Mascota> lista;
    private Context context;

    public MascotaAdapter(List<Mascota> lista, Context context) {
        this.lista = lista;
        this.context = context;
    }

    @NonNull
    @Override
    public MascotaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_mascota_card, parent, false);
        return new MascotaViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull MascotaAdapter.MascotaViewHolder holder, int position) {
        Mascota mActual = lista.get(position);
        holder.tvNombreCard.setText(mActual.getNombre());
        holder.tvSubtituloCard.setText(mActual.getRaza());
        holder.tvEstadoCard.setText(mActual.getEstadoMascota());

        Glide.with(context)
                .load(ApiClient.URLBASE + "cargadas/" + mActual.getFoto())
                .placeholder(R.drawable.ic_launcher_foreground)
                .into(holder.iMascotaCard);

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Bundle bundle = new Bundle();
                // Pasamos el ID para usar el endpoint de buscarPorId en el ViewModel de detalle
                bundle.putInt("idMascota", mActual.getIdMascota());
                bundle.putSerializable("mascota", mActual);
                Navigation.findNavController(v).navigate(R.id.detalleMascotaFragment, bundle);
            }
        });
    }

    @Override
    public int getItemCount() {
        return lista != null ? lista.size() : 0;
    }

    public class MascotaViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombreCard, tvSubtituloCard, tvEstadoCard;
        ImageView iMascotaCard;

        public MascotaViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombreCard = itemView.findViewById(R.id.tvNombreCard);
            tvSubtituloCard = itemView.findViewById(R.id.tvSubtituloCard);
            tvEstadoCard = itemView.findViewById(R.id.tvEstadoCard);
            iMascotaCard = itemView.findViewById(R.id.iMascotaCard);
        }
    }
}
