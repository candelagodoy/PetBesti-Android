package com.example.petbesti.ui.perfil;

import android.app.Application;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.petbesti.model.Usuario;
import com.example.petbesti.request.ApiClient;

import okhttp3.ResponseBody;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PerfilViewModel extends AndroidViewModel {
    private final MutableLiveData<Usuario> mUsuario = new MutableLiveData<>();
    private final MutableLiveData<String> mMensaje = new MutableLiveData<>();
    private final MutableLiveData<Boolean> mEstado = new MutableLiveData<>();
    private final MutableLiveData<String> mBoton = new MutableLiveData<>();
    private String mensajeError = "";

    public PerfilViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<Usuario> getMUsuario() {
        return mUsuario;
    }

    public LiveData<String> getMMensaje() {
        return mMensaje;
    }

    public LiveData<Boolean> getMEstado() {
        return mEstado;
    }

    public LiveData<String> getMBoton() {
        return mBoton;
    }

    public void guardarUsuario(String boton, String nombre, String apellido, String direccion, String telefono, String email, String sobreMi) {
        Log.d("PETBESTI", "guardarUsuario llamado. Boton actual: " + boton);

        if (boton.equalsIgnoreCase("Editar Perfil")) {
            mEstado.setValue(true);
            mBoton.setValue("Guardar Cambios");
            mMensaje.setValue("");
        } else {
            mensajeError = "";
            boolean esValido = true;

            if (!validarCampoVacio(nombre, "El nombre no puede estar vacío")) esValido = false;
            if (!validarCampoVacio(apellido, "El apellido no puede estar vacío")) esValido = false;
            if (!validarCampoVacio(email, "El email no puede estar vacío")) esValido = false;
            if(telefono != null && !validarTelefono(telefono)) esValido = false;

            if (!esValido) {
                Log.d("PETBESTI", "Validación fallida:\n" + mensajeError);
                mMensaje.setValue(mensajeError.trim());
                return;
            }

            Usuario usuarioActual = getMUsuario().getValue();
            Usuario usuario = new Usuario();
            if (usuarioActual != null) {
                usuario.setIdUsuario(usuarioActual.getIdUsuario());
            }
            usuario.setNombre(nombre);
            usuario.setApellido(apellido);
            usuario.setDireccion(direccion);
            usuario.setTelefono(telefono);
            usuario.setEmail(email);
            usuario.setSobreMi(sobreMi);

            mBoton.setValue("Editar Perfil");
            mEstado.setValue(false);

            String token = ApiClient.leerToken(getApplication());
            Log.d("PETBESTI", "Enviando actualización de usuario...");

            Call<Usuario> llamada = ApiClient.getApiPetBesti().actualizarUsuario("Bearer " + token, usuario);
            llamada.enqueue(new Callback<Usuario>() {
                @Override
                public void onResponse(Call<Usuario> call, Response<Usuario> response) {
                   if(response.isSuccessful()){
                       mUsuario.postValue(response.body());
                       mMensaje.postValue("Usuario actualizado exitosamente");
                   }else{
                       try {
                           String errorMsg = response.errorBody() != null ? response.errorBody().string() : null;

                           if (errorMsg != null && !errorMsg.trim().isEmpty()) {
                               mMensaje.postValue(errorMsg);
                           } else {
                               mMensaje.postValue("Ocurrió un error inesperado.");
                           }
                       } catch (Exception e) {
                           mMensaje.postValue("Ocurrió un error al procesar la respuesta.");
                       }
                   }

                }

                @Override
                public void onFailure(@NonNull Call<Usuario> call, @NonNull Throwable t) {
                    Log.e("PETBESTI", "Error en llamada actualizarUsuario", t);
                    mMensaje.postValue("Error de servidor");
                }
            });
        }
    }

    public void leerUsuario() {
        String token = ApiClient.leerToken(getApplication());
        Log.d("PETBESTI", "Token leído: " + token);

        Call<Usuario> llamada = ApiClient.getApiPetBesti().perfil("Bearer " + token);
        llamada.enqueue(new Callback<Usuario>() {

            @Override
            public void onResponse(retrofit2.Call<Usuario> call, Response<Usuario> response) {
                Log.d("PETBESTI", "Respuesta recibida. Código HTTP: " + response.code());
                if (response.isSuccessful() && response.body() != null){
                    mUsuario.postValue(response.body());
                    Log.d("PETBESTI", "Usuario cargado exitosamente: " + response.body().getNombre() + " " + response.body().getApellido());
                } else {
                    Log.d("PETBESTI", "Error HTTP: " + response.code() + " - " + response.message());
                    mMensaje.postValue("Error al cargar el usuario");
                }
            }

            @Override
            public void onFailure(retrofit2.Call<Usuario> call, Throwable t) {
                Log.e("PETBESTI", "onFailure ejecutado! Excepción: " + t.getClass().getName() + " - " + t.getMessage(), t);
                mMensaje.postValue("Error en el servidor");
            }
        });
    }

    private boolean validarCampoVacio(String campo, String mensaje) {
        if (campo == null || campo.isBlank()) {
            mensajeError += mensaje + "\n";
            return false;
        }
        return true;
    }

    private boolean validarTelefono(String telefono) {

        if (!telefono.matches("\\d+")) {
            mensajeError += "El teléfono solo debe contener números\n";
            return false;
        }
        return true;
    }
}
