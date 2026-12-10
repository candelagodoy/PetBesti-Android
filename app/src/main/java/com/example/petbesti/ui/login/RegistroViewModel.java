package com.example.petbesti.ui.login;

import android.app.Application;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.petbesti.model.Usuario;
import com.example.petbesti.request.ApiClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegistroViewModel extends AndroidViewModel {

    private MutableLiveData<String> mMensaje= new MutableLiveData<>();
    private MutableLiveData<Boolean> mRegistro= new MutableLiveData<>();
    public RegistroViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<String> getMensaje() {
        return mMensaje;
    }

    public LiveData<Boolean> getMRegistro() {
        return mRegistro;
    }

    public void registrar(String nombre, String apellido, String direccion, String telefono, String email, String clave, String sobreMi) {
        if (nombre == null || nombre.isBlank()) {
            mMensaje.setValue("Debe ingresar el nombre");
            return;
        }
        if (apellido == null || apellido.isBlank()) {
            mMensaje.setValue("Debe ingresar el apellido");
            return;
        }
        if (email == null || email.isBlank()) {
            mMensaje.setValue("Debe ingresar un email");
            return;
        }
        if (clave == null || clave.isBlank()) {
            mMensaje.setValue("Debe ingresar la contraseña");
            return;
        }

        // 2. Instanciamos el modelo Usuario con los datos del formulario
        Usuario u = new Usuario();
        u.setNombre(nombre.trim());
        u.setApellido(apellido.trim());
        u.setDireccion(direccion != null ? direccion.trim() : "");
        u.setTelefono(telefono != null ? telefono.trim() : "");
        u.setEmail(email.trim());
        u.setClave(clave.trim());
        u.setSobreMi(sobreMi != null ? sobreMi.trim() : "");

        ApiClient.PetBestiService api = ApiClient.getApiPetBesti();
        Call<String> llamada = api.registrar(u);
        llamada.enqueue(new Callback<String>() {
            @Override
            public void onResponse(Call<String> call, Response<String> response) {
                if (response.isSuccessful()) {
                    Log.d("PETBESTI", "Usuario registrado exitosamente");
                    mMensaje.postValue("¡Registro exitoso! Ya puedes iniciar sesión.");
                    mRegistro.postValue(true);
                } else {
                    Log.d("PETBESTI", "Error HTTP al registrar: " + response.code());
                    mMensaje.postValue("Error al registrar usuario (" + response.code() + ")");
                }
            }

            @Override
            public void onFailure(Call<String> call, Throwable t) {
                Log.e("PETBESTI", "Falló llamada de registro: " + t.getMessage(), t);
                mMensaje.postValue("Error de conexión con el servidor");
            }
        });
    }

}