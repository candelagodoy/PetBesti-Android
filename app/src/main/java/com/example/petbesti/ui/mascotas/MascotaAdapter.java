package com.example.petbesti.ui.mascotas;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.petbesti.R;
import com.example.petbesti.model.Mascota;
import com.example.petbesti.request.ApiClient;

import java.util.List;

public class MascotaAdapter extends RecyclerView.Adapter<MascotaAdapter.MascotaViewHolder> {

    public interface OnMascotaListener {
        void onEliminar(Mascota mascota);
    }

    private List<Mascota> lista;
    private Context context;
    private boolean esMisPublicaciones;
    private OnMascotaListener listener;

    public MascotaAdapter(List<Mascota> lista, Context context) {
        this(lista, context, false, null);
    }

    public MascotaAdapter(List<Mascota> lista, Context context, boolean esMisPublicaciones) {
        this(lista, context, esMisPublicaciones, null);
    }

    public MascotaAdapter(List<Mascota> lista, Context context, boolean esMisPublicaciones, OnMascotaListener listener) {
        this.lista = lista;
        this.context = context;
        this.esMisPublicaciones = esMisPublicaciones;
        this.listener = listener;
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

        if (esMisPublicaciones) {
            holder.cbEstadoCard.setVisibility(View.VISIBLE);
            holder.btnEditarCard.setVisibility(View.VISIBLE);
            holder.btnEditarCard.setOnClickListener(v -> {
                Bundle bundle = new Bundle();
                bundle.putInt("idMascota", mActual.getIdMascota());
                bundle.putSerializable("mascota", mActual);
                Navigation.findNavController(v).navigate(R.id.action_nav_mascotas_to_actualizarMascotaFragment, bundle);
            });
        } else {
            holder.cbEstadoCard.setVisibility(View.GONE);
            holder.btnEditarCard.setVisibility(View.GONE);
        }

        holder.cbEstadoCard.setOnClickListener(v -> {
            boolean estaChequeado = holder.cbEstadoCard.isChecked();
            // Revertimos temporalmente para que la confirmación en el Fragment lo controle
            holder.cbEstadoCard.setChecked(!estaChequeado);

            if (listener != null) {
                listener.onEliminar(mActual);
            }
        });

        holder.itemView.setOnClickListener(v -> {
            Bundle bundle = new Bundle();
            bundle.putInt("idMascota", mActual.getIdMascota());
            bundle.putSerializable("mascota", mActual);
            Navigation.findNavController(v).navigate(R.id.detalleMascotaFragment, bundle);
        });
    }

    @Override
    public int getItemCount() {
        return lista != null ? lista.size() : 0;
    }

    public class MascotaViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombreCard, tvSubtituloCard, tvEstadoCard;
        ImageView iMascotaCard;
        CheckBox cbEstadoCard;
        Button btnEditarCard;

        public MascotaViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombreCard = itemView.findViewById(R.id.tvNombreCard);
            tvSubtituloCard = itemView.findViewById(R.id.tvSubtituloCard);
            tvEstadoCard = itemView.findViewById(R.id.tvEstadoCard);
            iMascotaCard = itemView.findViewById(R.id.iMascotaCard);
            cbEstadoCard = itemView.findViewById(R.id.cbEstadoCard);
            btnEditarCard = itemView.findViewById(R.id.btnEditarCard);
        }
    }
}
