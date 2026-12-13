package com.example.petbesti.ui.inicio;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.petbesti.model.SolicitudAdopcion;
import com.example.petbesti.model.SolicitudTransito;
import com.example.petbesti.request.ApiClient;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MisSolicitudesViewModel extends AndroidViewModel {
    private final MutableLiveData<List<SolicitudAdopcion>> mSolicitudesAdopcion = new MutableLiveData<>();
    private final MutableLiveData<List<SolicitudTransito>> mSolicitudesTransito = new MutableLiveData<>();
    private final MutableLiveData<String> mMensajeError = new MutableLiveData<>();
    public MisSolicitudesViewModel(@NonNull Application application) {
        super(application);
    }

    public MutableLiveData<List<SolicitudAdopcion>> getMSolicitudesAdopcion() {
        return mSolicitudesAdopcion;
    }

    public MutableLiveData<List<SolicitudTransito>> getMSolicitudesTransito() {
        return mSolicitudesTransito;
    }

    public MutableLiveData<String> getMMensajeError() {
        return mMensajeError;
    }

    public void cargarSolicitudesAdopcion() {
        String token = ApiClient.leerToken(getApplication());
        ApiClient.PetBestiService api = ApiClient.getApiPetBesti();
        Call<List<SolicitudAdopcion>> llamada = api.solicitudesAdopcion("Bearer " + token);
        llamada.enqueue(new Callback<List<SolicitudAdopcion>>() {
            @Override
            public void onResponse(Call<List<SolicitudAdopcion>> call, Response<List<SolicitudAdopcion>> response) {
                if (response.isSuccessful()) {
                    List<SolicitudAdopcion> lista = response.body();
                    if (lista == null || lista.isEmpty()) {
                        mSolicitudesAdopcion.postValue(new ArrayList<>());
                        mMensajeError.postValue("No tienes solicitudes de adopción");
                    } else {
                        mMensajeError.postValue("");
                        mSolicitudesAdopcion.postValue(lista);
                    }
                } else {
                    mMensajeError.postValue("Error al cargar las solicitudes de adopción");
                }
            }
            @Override
            public void onFailure(Call<List<SolicitudAdopcion>> call, Throwable t) {
                mMensajeError.postValue("Error al cargar las solicitudes de adopción");
            }
        });
    }

    public void cargarSolicitudesTransito() {
        String token = ApiClient.leerToken(getApplication());
        ApiClient.PetBestiService api = ApiClient.getApiPetBesti();
        Call<List<SolicitudTransito>> llamada = api.solicitudesTransito("Bearer " + token);
        llamada.enqueue(new Callback<List<SolicitudTransito>>() {
            @Override
            public void onResponse(Call<List<SolicitudTransito>> call, Response<List<SolicitudTransito>> response) {
                if (response.isSuccessful()) {
                    List<SolicitudTransito> lista = response.body();
                    if (lista == null || lista.isEmpty()) {
                        mSolicitudesTransito.postValue(new ArrayList<>());
                        mMensajeError.postValue("No tienes solicitudes de tránsito");
                    } else {
                        mMensajeError.postValue("");
                        mSolicitudesTransito.postValue(lista);
                    }
                } else {
                    mMensajeError.postValue("Error al cargar las solicitudes de tránsito");
                }
            }

            @Override
            public void onFailure(Call<List<SolicitudTransito>> call, Throwable t) {
                mMensajeError.postValue("Error al cargar las solicitudes de tránsito");
            }
        });
    }


}