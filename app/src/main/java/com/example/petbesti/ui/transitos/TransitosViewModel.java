package com.example.petbesti.ui.transitos;

import android.app.Application;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import com.example.petbesti.model.MascotaTransitada;
import com.example.petbesti.request.ApiClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TransitosViewModel extends AndroidViewModel {

    private MutableLiveData<List<MascotaTransitada>> mMascotasTransitadas = new MutableLiveData<>();
    private MutableLiveData<String> mMensaje = new MutableLiveData<>();

    public TransitosViewModel(@NonNull Application application) {
        super(application);
        leerMascotasTransitadas();
    }

    public MutableLiveData<List<MascotaTransitada>> getMMascotasTransitadas() {
        return mMascotasTransitadas;
    }

    public MutableLiveData<String> getMensaje() {
        return mMensaje;
    }

    public void leerMascotasTransitadas() {
        String token = ApiClient.leerToken(getApplication());
        ApiClient.PetBestiService api = ApiClient.getApiPetBesti();
        Call<List<MascotaTransitada>> llamada = api.mascotasTransitadas("Bearer " + token);
        llamada.enqueue(new Callback<List<MascotaTransitada>>() {

            @Override
            public void onResponse(Call<List<MascotaTransitada>> call, Response<List<MascotaTransitada>> response) {
                if (response.isSuccessful()) {
                    List<MascotaTransitada> lista = response.body();
                    if (lista == null || lista.isEmpty()) {
                        mMensaje.postValue("No posee mascotas en tránsito");
                    } else {
                        mMascotasTransitadas.postValue(lista);
                    }
                } else {
                    Log.d("PETBESTI", "Código HTTP mascotas transitadas: " + response.code());
                    mMensaje.postValue("No se pudo obtener las mascotas en tránsito");
                }
            }

            @Override
            public void onFailure(Call<List<MascotaTransitada>> call, Throwable t) {
                Log.e("PETBESTI", "Error recuperando mascotas transitadas: " + t.getMessage());
                mMensaje.postValue("Error de servidor");
            }
        });
    }
}