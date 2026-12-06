package com.example.petbesti.ui.inicio;

import android.app.Application;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.petbesti.model.Mascota;
import com.example.petbesti.model.Resumen;
import com.example.petbesti.request.ApiClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class InicioViewModel extends AndroidViewModel {

    private final MutableLiveData<Resumen> mResumen = new MutableLiveData<>();
    private final MutableLiveData<List<Mascota>> mMascotasRecientes = new MutableLiveData<>();

    public InicioViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<Resumen> getMResumen() {
        return mResumen;
    }

    public LiveData<List<Mascota>> getMMascotasRecientes() {
        return mMascotasRecientes;
    }

    public void resumen() {
        String token = ApiClient.leerToken(getApplication());
        Call<Resumen> llamada = ApiClient.getApiPetBesti().resumen("Bearer " + token);
        llamada.enqueue(new Callback<Resumen>() {
            @Override
            public void onResponse(Call<Resumen> call, Response<Resumen> response) {
                if (response.isSuccessful()) {
                    mResumen.postValue(response.body());
                } else {
                    Log.d("PETBESTI", "Código HTTP resumen: " + response.code());
                    Toast.makeText(getApplication(), "No se pudo obtener el resumen", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Resumen> call, Throwable t) {
                Toast.makeText(getApplication(), "Error de servidor", Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void obtenerMascotasRecientes() {
        String token = ApiClient.leerToken(getApplication());
        Call<List<Mascota>> llamada = ApiClient.getApiPetBesti().recienLlegados("Bearer " + token);
        llamada.enqueue(new Callback<List<Mascota>>() {
            @Override
            public void onResponse(Call<List<Mascota>> call, Response<List<Mascota>> response) {
                if (response.isSuccessful()) {
                    mMascotasRecientes.postValue(response.body());
                } else {
                    Log.d("PETBESTI", "Código HTTP recientes: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<List<Mascota>> call, Throwable t) {
                Log.e("PETBESTI", "Error recuperando mascotas recientes: " + t.getMessage());
            }
        });
    }
}
