package com.example.petbesti.ui.mascotas;

import static android.app.Activity.RESULT_OK;

import android.app.Application;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Log;

import androidx.activity.result.ActivityResult;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.petbesti.model.Mascota;
import com.example.petbesti.request.ApiClient;
import com.google.gson.Gson;

import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CargarMascotaViewModel extends AndroidViewModel {
    private MutableLiveData<Uri> mUri = new MutableLiveData<>();
    private MutableLiveData<String> mMensaje = new MutableLiveData<>();
    private MutableLiveData<Boolean> mExito = new MutableLiveData<>();
    public CargarMascotaViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<Uri> getMUri() {
        return mUri;
    }

    public LiveData<String> getMensaje() {
        return mMensaje;
    }

    public LiveData<Boolean> getMExito(){ return mExito;}

    public void recibirFoto(ActivityResult result){
        if(result.getResultCode() == RESULT_OK){//Si se seleccionó una imagen
            Intent data = result.getData();
            Uri uri = data.getData();
            Log.d("URI", uri.toString());
            mUri.setValue(uri);
        }
    }
    public void resetExito() {
        mExito.setValue(false);
        mUri.setValue(null);
    }

    private byte [] transformarImagen (){//para convertir la imagen en array de bytes
        try {
            Uri uri = mUri.getValue();
            InputStream inputStream = getApplication().getContentResolver().openInputStream(uri);
            Bitmap bitmap = BitmapFactory.decodeStream(inputStream);
            ByteArrayOutputStream byteArratInputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArratInputStream);
            return byteArratInputStream.toByteArray();
        }catch (FileNotFoundException e){
            mMensaje.postValue("No ha seleccionado una foto");
            return new byte[]{};
        }
    }


    public void cargarMacota(String nombre, String especie, String raza, String edad,
                             String tamanio, String descripcion, String unidadEdad){
        int edadPars;
        mMensaje.setValue("");
        mExito.postValue(false);
        try{
            edadPars = Integer.parseInt(edad);
            if(nombre.isBlank() || especie.isBlank() || raza.isBlank() || edad.isBlank() || tamanio.isBlank() || descripcion.isBlank() || unidadEdad.isBlank()){
                mMensaje.postValue("Debes llenar todos los campos");
                return;
            }
            if (mUri.getValue() == null){
                mMensaje.postValue("Debes seleccionar una foto");
                return;
            }

            Mascota mascota = new Mascota();
            mascota.setNombre(nombre);
            mascota.setEspecie(especie);
            mascota.setRaza(raza);
            mascota.setEdad(edadPars);
            mascota.setTamanio(tamanio);
            mascota.setDescripcion(descripcion);
            mascota.setUnidadEdad(unidadEdad);
            mascota.setIdUsuario(ApiClient.obtenerIdUsuario(getApplication()));

            byte [] foto = transformarImagen();
            RequestBody requestFile = RequestBody.create(MediaType.parse("image/jpeg"),
                    foto);

            //armando multipart
            MultipartBody.Part imagenPart = MultipartBody.Part.createFormData("FotoFile",
                    "foto.jpg", requestFile);

            //String mascotaJson = new Gson().toJson(mascota);
            //RequestBody mascotaBody = RequestBody.create(MediaType.parse(
                    //"application/json; charset=utf-8"), mascotaJson);

            MediaType textType = MediaType.parse("text/plain");
            RequestBody nombrePart = RequestBody.create(textType, nombre);
            RequestBody especiePart = RequestBody.create(textType, especie);
            RequestBody razaPart = RequestBody.create(textType, raza);
            RequestBody edadPart = RequestBody.create(textType, edad);
            RequestBody tamanioPart = RequestBody.create(textType, tamanio);
            RequestBody descripcionPart = RequestBody.create(textType, descripcion);
            RequestBody unidadEdadPart = RequestBody.create(textType, unidadEdad);

            ApiClient.PetBestiService petBestiService = ApiClient.getApiPetBesti();
            String token = ApiClient.leerToken(getApplication());
            Call<Mascota> call = petBestiService.cargarMascota("Bearer " + token, imagenPart,
                    nombrePart, especiePart, razaPart, edadPart, tamanioPart, descripcionPart, unidadEdadPart);
            call.enqueue(new Callback<Mascota>(){

                @Override
                public void onResponse(Call<Mascota> call, Response<Mascota> response) {
                    if (response.isSuccessful()){
                        mMensaje.postValue("Mascota cargada correctamente, espere a que se apruebe");
                        mExito.postValue(true);
                    }else{
                        mExito.postValue(false);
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
                public void onFailure(Call<Mascota> call, Throwable t) {
                    mMensaje.postValue("Error en el servidor");
                    mExito.postValue(false);

                }
            });

        }catch (NumberFormatException nfe){
            mMensaje.setValue("Debes ingresar una edad válida");
        }



    }




}