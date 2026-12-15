package com.example.petbesti.ui.mascotas;

import android.app.Application;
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

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MascotasViewModel extends AndroidViewModel{
    private MutableLiveData<List<Mascota>> mMascotas = new MutableLiveData<>();
    public MascotasViewModel(@NonNull Application application) {
        super(application);
        leerMascotas();
    }

    public LiveData<List<Mascota>> getMMascotas() {

        return mMascotas;
    }

    public void leerMascotas(){
        String token = ApiClient.leerToken(getApplication());
        Call<List<Mascota>> llamada = ApiClient.getApiPetBesti().explorar("Bearer " + token);
        llamada.enqueue(new Callback<List<Mascota>>() {
            @Override
            public void onResponse(Call<List<Mascota>> call, Response<List<Mascota>> response) {
                if (response.isSuccessful()){
                    mMascotas.postValue(response.body());
                }
                else{
                    Toast.makeText(getApplication(), "No se pudo obtener las mascotas", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Mascota>> call, Throwable t) {
                Toast.makeText(getApplication(), "Error de servidor", Toast.LENGTH_SHORT).show();
            }
        });

    }

    public void leerMascotasPublicadas(){
        String token = ApiClient.leerToken(getApplication());
        Call<List<Mascota>> llamada = ApiClient.getApiPetBesti().mascotasPublicadas("Bearer " + token);
        llamada.enqueue(new Callback<List<Mascota>>() {
            @Override
            public void onResponse(Call<List<Mascota>> call, Response<List<Mascota>> response) {
                if (response.isSuccessful()){
                    mMascotas.postValue(response.body());
                    }
                else{
                    Toast.makeText(getApplication(), "No se pudo obtener las mascotas", Toast.LENGTH_SHORT).show();
                }
            }
            @Override
            public void onFailure(Call<List<Mascota>> call, Throwable t) {
                Toast.makeText(getApplication(), "Error de servidor", Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void eliminarMascota(Mascota mascota){
        String token = ApiClient.leerToken(getApplication());
        Call<ResponseBody> llamada = ApiClient.getApiPetBesti().eliminarMascota("Bearer " + token , mascota);
        llamada.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(getApplication(), "Mascota eliminada", Toast.LENGTH_SHORT).show();
                    leerMascotasPublicadas();
                } else {
                    try {
                        String errorMsg = response.errorBody() != null ? response.errorBody().string() : null;

                        if (errorMsg != null && !errorMsg.trim().isEmpty()) {
                            Toast.makeText(getApplication(), errorMsg, Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(getApplication(), "Ocurrió un error inesperado.", Toast.LENGTH_SHORT).show();
                        }
                    } catch (Exception e) {
                        Toast.makeText(getApplication(), "Ocurrió un error al procesar la respuesta.", Toast.LENGTH_SHORT).show();                    }
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                Toast.makeText(getApplication(), "Error de red", Toast.LENGTH_SHORT).show();
            }
        });



    }



}