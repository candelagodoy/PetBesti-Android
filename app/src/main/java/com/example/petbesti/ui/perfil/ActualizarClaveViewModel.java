package com.example.petbesti.ui.perfil;

import android.app.Application;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.petbesti.request.ApiClient;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ActualizarClaveViewModel extends AndroidViewModel {
    private MutableLiveData<String> mMensaje = new MutableLiveData<>();
    private MutableLiveData<String> mLimpiarCampos = new MutableLiveData<>();
    private String mensajeError ="";
    public ActualizarClaveViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<String> getMMensaje() { return mMensaje; }

    public LiveData<String> getMLimpiarCampos() { return mLimpiarCampos; }

    public void cambiarClave(String claveActual, String nuevaClave, String confirmarClave){
        mensajeError = "";
        boolean esValido=true;

        if(!validarCampoVacio(claveActual, "La contraseña actual no puede estar vacía")) esValido = false;
        if(!validarCampoVacio(nuevaClave, "La nueva contraseña no puede estar vacía")) esValido = false;
        if(!validarCampoVacio(confirmarClave, "La confirmación de la nueva contraseña no puede estar vacía")) esValido = false;

        if(!esValido){
            mMensaje.setValue(mensajeError);
            return;
        }

        if(!nuevaClave.equals(confirmarClave)){
            mMensaje.setValue("Las contraseñas no coinciden");
            return;
        }

        String token = ApiClient.leerToken(getApplication());
        ApiClient.PetBestiService petBestiService = ApiClient.getApiPetBesti();

        Map<String, String> body = new HashMap<>();
        body.put("claveAntigua", claveActual);
        body.put("claveNueva", nuevaClave);

        Call<Void> llamada = petBestiService.actualizarClave("Bearer " + token, body);
        llamada.enqueue(new Callback<Void>() {

            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if(response.isSuccessful()){
                    mMensaje.postValue("Contraseña actualizada exitosamente");
                    mLimpiarCampos.postValue("");
                }else{
                    try {
                        String error = response.errorBody() != null ? response.errorBody().string() : "";
                        Log.d("PETBESTI", "Error al actualizar: " + error);
                        if(error.equals("La contraseña actual es incorrecta.")){
                            mMensaje.postValue("La contraseña actual es incorrecta");
                        }
                        else{
                            mMensaje.postValue("Error al actualizar");
                        }
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                mMensaje.postValue("Error de servidor");
            }
        });
    }


    private boolean validarCampoVacio(String campo, String mensaje){
        boolean esValido = true;
        if(campo.isBlank()){
            mensajeError += mensaje + "\n";
            esValido = false;
        }
        return esValido;
    }

}