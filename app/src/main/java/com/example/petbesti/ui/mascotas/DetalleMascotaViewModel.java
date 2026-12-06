package com.example.petbesti.ui.mascotas;

import android.app.Application;
import android.os.Bundle;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.petbesti.model.Mascota;
import com.example.petbesti.request.ApiClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DetalleMascotaViewModel extends AndroidViewModel {

    private final MutableLiveData<Mascota> mMascota = new MutableLiveData<>();

    public DetalleMascotaViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<Mascota> getMMascota() {
        return mMascota;
    }

    public void recibirMascota(Bundle mascotaB) {
        if (mascotaB != null) {
            if (mascotaB.containsKey("idMascota")) {
                int id = mascotaB.getInt("idMascota");
                cargarMascotaPorId(id);
            } else if (mascotaB.containsKey("mascota")) {
                Mascota mascota = (Mascota) mascotaB.getSerializable("mascota");
                if (mascota != null) {
                    this.mMascota.setValue(mascota);
                }
            }
        }
    }

    public void cargarMascotaPorId(int idMascota) {
        String token = ApiClient.leerToken(getApplication());
        Call<Mascota> llamada = ApiClient.getApiPetBesti().buscarPorId("Bearer " + token, idMascota);
        llamada.enqueue(new Callback<Mascota>() {
            @Override
            public void onResponse(Call<Mascota> call, Response<Mascota> response) {
                if (response.isSuccessful() && response.body() != null) {
                    mMascota.postValue(response.body());
                } else {
                    Log.d("PETBESTI", "Error en buscarPorId: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<Mascota> call, Throwable t) {
                Log.e("PETBESTI", "Error al buscar mascota por id: " + t.getMessage());
            }
        });
    }
}
