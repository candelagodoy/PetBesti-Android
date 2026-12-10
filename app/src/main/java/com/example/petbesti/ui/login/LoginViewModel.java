package com.example.petbesti.ui.login;

import android.app.Application;
import android.content.Intent;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.petbesti.request.ApiClient;
import com.example.petbesti.ui.MainActivity;

import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginViewModel extends AndroidViewModel{

    private MutableLiveData<String> mMensaje = new MutableLiveData<>();
    private MutableLiveData<Boolean> mLoginSuccess = new MutableLiveData<>();
    public LoginViewModel(@NonNull Application application) {

        super(application);
    }

    public LiveData<String> getMMensaje(){

        return mMensaje;
    }

    public LiveData<Boolean> getmLoginSuccess(){

        return mLoginSuccess;
    }



    public void login(String mail, String clave){

        Map<String, String> body = new HashMap<>();
            body.put("Email", mail);
            body.put("Clave", clave);

        ApiClient.PetBestiService api = ApiClient.getApiPetBesti();
        Call<String> llamada = api.login(body);

        if(mail.isBlank()){
            mMensaje.setValue("Debe ingresar un Email");
        }
        else if (clave.isBlank()){
            mMensaje.setValue("Debe Ingresar la contraseña");
        }
        else{
            llamada.enqueue(new Callback<String>() {
                @Override
                //se ejecuta siempre que hay una respuesta
                public void onResponse(Call<String> call, Response<String> response) {
                    Log.d("PETBESTI", "3. Respuesta: " + response.code());
                    if(response.isSuccessful()){
                        String respuesta = response.body();
                        // Cortamos el texto para quedarnos solo con el valor del token
                        String token = respuesta.split("\"token\":\"")[1].split("\"")[0];

                        ApiClient.guardarToken(getApplication(), token);
                        mMensaje.postValue("Bienvenido"); // es post value porque está en un ámbito asincrono
                        mLoginSuccess.postValue(true);
                    }
                    else{
                        mMensaje.postValue("Usuario y/o contraseña incorrectos");
                    }
                }

                @Override
                public void onFailure(Call<String> call, Throwable t) {
                    Log.e("PETBESTI", "Falló: " + t.getClass().getName() + " - " + t.getMessage());
                    mMensaje.postValue("Error de servidor");
                }
            });
        }
    }

}