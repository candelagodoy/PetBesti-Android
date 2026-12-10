package com.example.petbesti.ui.mascotas;

import android.app.Application;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.petbesti.model.Mascota;
import com.example.petbesti.model.SolicitudAdopcion;
import com.example.petbesti.model.SolicitudTransito;
import com.example.petbesti.request.ApiClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DetalleMascotaViewModel extends AndroidViewModel {

    private final MutableLiveData<Mascota> mMascota = new MutableLiveData<>();
    private final MutableLiveData<Boolean> mMostrarBotonAdopcion = new MutableLiveData<>(false);
    private final MutableLiveData<Boolean> mMostrarBotonTransito = new MutableLiveData<>(false);

    private final MutableLiveData<String> mMensaje = new MutableLiveData<>();


    public DetalleMascotaViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<Mascota> getMMascota() {
        return mMascota;
    }
    public LiveData<Boolean> getMostrarBotonAdopcion() { return mMostrarBotonAdopcion; }
    public LiveData<Boolean> getMostrarBotonTransito() { return mMostrarBotonTransito; }

    public LiveData<String> getMensaje() { return mMensaje; }


    public void recibirMascota(Bundle mascotaB) {
        if (mascotaB != null) {
            if (mascotaB.containsKey("idMascota")) {
                int id = mascotaB.getInt("idMascota");
                cargarMascotaPorId(id);
            } else if (mascotaB.containsKey("mascota")) {
                Mascota mascota = (Mascota) mascotaB.getSerializable("mascota");
                if (mascota != null) {
                    this.mMascota.setValue(mascota);
                    calcularVisibilidadBotones(mascota.getIdEstado());
                }
            }
        }
    }
    private void calcularVisibilidadBotones(int idEstado) {
        switch (idEstado) {
            case 1: // Disponible -> Ambos verdaderos
                mMostrarBotonAdopcion.postValue(true);
                mMostrarBotonTransito.postValue(true);
                break;
            case 2: // En adopción -> Solo adopción verdadero
                mMostrarBotonAdopcion.postValue(true);
                mMostrarBotonTransito.postValue(false);
                break;
            case 3: // En tránsito -> Solo tránsito verdadero
                mMostrarBotonAdopcion.postValue(false);
                mMostrarBotonTransito.postValue(true);
                break;
            default: // Cualquier otro estado -> Ambos falsos
                mMostrarBotonAdopcion.postValue(false);
                mMostrarBotonTransito.postValue(false);
                break;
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
                    calcularVisibilidadBotones(response.body().getIdEstado());
                } else {
                    Log.d("PETBESTI", "Error en buscarPorId: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<Mascota> call, Throwable t) {
                Log.e("PETBESTI", "Error al buscar mascota por id: " + t.getMessage());
                Toast.makeText(getApplication(), "Error al buscar mascota por id ", Toast.LENGTH_LONG).show();
            }
        });
    }

    public void enviarSolicitudAdopcion(){
        Mascota mascotaActual = mMascota.getValue();
        if (mascotaActual == null) {
            mMensaje.postValue("No se pudo obtener la informacion de la mascota");
            return;
        }

        String token = ApiClient.leerToken(getApplication());
        SolicitudAdopcion solicitudAdopcion = new SolicitudAdopcion();
        solicitudAdopcion.setIdMascota(mascotaActual.getIdMascota());

        Call<SolicitudAdopcion> llamada = ApiClient.getApiPetBesti().solicitarAdopcion("Bearer " + token, solicitudAdopcion);
        llamada.enqueue(new Callback<SolicitudAdopcion>() {
            @Override
            public void onResponse(Call<SolicitudAdopcion> call, Response<SolicitudAdopcion> response) {
                if(response.isSuccessful()){
                    mMensaje.postValue("¡Solicitud de adopción enviada con éxito!");
                }else{
                    try {
                        String errorMsg = response.errorBody() != null ? response.errorBody().string() : "Error en la solicitud";
                        mMensaje.postValue(errorMsg);
                    } catch (Exception e) {
                        mMensaje.postValue("Ocurrió un error al procesar la solicitud.");
                    }
                }
            }

            @Override
            public void onFailure(Call<SolicitudAdopcion> call, Throwable t) {
                mMensaje.postValue("Error en el servidor ");
            }
        });

    }

    public void enviarSolicitudTransito(String fechaInicio, String fechaFin){
        Mascota mascotaActual = mMascota.getValue();
        if (mascotaActual == null) {
            mMensaje.postValue("No se pudo obtener la informacion de la mascota");
            return;
        }

        String token = ApiClient.leerToken(getApplication());
        SolicitudTransito solicitudTransito = new SolicitudTransito();
        solicitudTransito.setIdMascota(mascotaActual.getIdMascota());
        solicitudTransito.setFechaInicio(fechaInicio);
        solicitudTransito.setFechaFin(fechaFin);

        Call<SolicitudTransito> llamada = ApiClient.getApiPetBesti().solicitarTransito("Bearer " + token, solicitudTransito);
        llamada.enqueue(new Callback<SolicitudTransito>() {

            @Override
            public void onResponse(Call<SolicitudTransito> call, Response<SolicitudTransito> response) {
                if(response.isSuccessful()){
                    mMensaje.postValue("¡Solicitud de tránsito enviada con éxito!");
                }else{
                    try {
                        String errorMsg = response.errorBody() != null ? response.errorBody().string() : "Error en la solicitud";
                        mMensaje.postValue(errorMsg);
                    } catch (Exception e) {
                        mMensaje.postValue("Ocurrió un error al procesar la solicitud.");
                    }
                }
            }

            @Override
            public void onFailure(Call<SolicitudTransito> call, Throwable t) {
                mMensaje.postValue("Error en el servidor ");
            }
        });
    }

}

