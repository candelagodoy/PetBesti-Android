package com.example.petbesti.ui.adopciones;

import android.app.Application;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.petbesti.model.Mascota;
import com.example.petbesti.request.ApiClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AdopcionesViewModel extends AndroidViewModel {

    private MutableLiveData<List<Mascota>> mMascotas = new MutableLiveData<>();
    private MutableLiveData<String> mMensaje = new MutableLiveData<>();
    public AdopcionesViewModel(@NonNull Application application) {
        super(application);
        leerMascotasAdoptadas();
    }

    public MutableLiveData<List<Mascota>> getMMascotas() {
        return mMascotas;
    }

    public MutableLiveData<String> getMensaje() {
        return mMensaje;
    }


    public void leerMascotasAdoptadas(){
        String token = ApiClient.leerToken(getApplication());
        ApiClient.PetBestiService api = ApiClient.getApiPetBesti();
        Call<List<Mascota>> llamada = api.mascotasAdoptadas("Bearer " + token);
        llamada.enqueue(new Callback<List<Mascota>>(){

            @Override
            public void onResponse(Call<List<Mascota>> call, Response<List<Mascota>> response) {
                if(response.isSuccessful()) {
                    List<Mascota> lista = response.body();
                    if (lista == null || lista.isEmpty()) {
                        mMensaje.postValue("No posee mascotas adoptadas");
                    } else {
                        mMascotas.postValue(lista);
                    }
                } else {
                    Log.d("PETBESTI", "Código HTTP mascotas adoptadas: " + response.code());
                    mMensaje.postValue("No se pudo obtener las mascotas adoptadas");
                }
            }

            @Override
            public void onFailure(Call<List<Mascota>> call, Throwable t) {
                Log.e("PETBESTI", "Error recuperando mascotas adoptadas: " + t.getMessage());
                mMensaje.postValue("Error de servidor");

            }
        });


    }




}