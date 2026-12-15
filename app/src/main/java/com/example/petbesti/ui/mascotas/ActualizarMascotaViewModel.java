package com.example.petbesti.ui.mascotas;

import static android.app.Activity.RESULT_OK;

import android.app.Application;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;

import androidx.activity.result.ActivityResult;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.petbesti.model.Mascota;
import com.example.petbesti.request.ApiClient;

import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ActualizarMascotaViewModel extends AndroidViewModel {

    private final MutableLiveData<Mascota> mMascota = new MutableLiveData<>();
    private final MutableLiveData<String> mMensaje = new MutableLiveData<>();
    private final MutableLiveData<Uri> mUri = new MutableLiveData<>();
    private final MutableLiveData<Boolean> mExito = new MutableLiveData<>();

    public ActualizarMascotaViewModel(@NonNull Application application) {
        super(application);
    }


    public LiveData<Mascota> getMMascota() {
        return mMascota;
    }

    public LiveData<String> getMMensaje() {
        return mMensaje;
    }

    public LiveData<Uri> getMUri() {
        return mUri;
    }

    public LiveData<Boolean> getMExito() {
        return mExito;
    }


    public void recibirMascota(Bundle bundle) {
        if (bundle != null && bundle.containsKey("mascota")) {
            Mascota mascota = (Mascota) bundle.getSerializable("mascota");
            mMascota.setValue(mascota);
        }
    }

    public void recibirFoto(ActivityResult result) {
        if (result.getResultCode() == RESULT_OK && result.getData() != null) {
            Intent data = result.getData();
            Uri uri = data.getData();
            mUri.setValue(uri);
        }
    }

    private byte [] transformarImagen (){
        try {
            Uri uri = mUri.getValue();
            if (uri == null) return new byte[]{};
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

    public void actualizarMascota(String nombre, String especie, String raza, String edad,
                                 String tamanio, String descripcion, String unidadEdad) {

        int edadPars;
        mMensaje.setValue("");
        mExito.setValue(false);

        Mascota mascota = mMascota.getValue();
        if (mascota == null) {
            mMensaje.setValue("No se pudo identificar la mascota a actualizar");
            return;
        }

        try {
            edadPars = Integer.parseInt(edad);
            if(nombre.isBlank() || especie.isBlank() || raza.isBlank() || edad.isBlank() || tamanio.isBlank() || descripcion.isBlank() || unidadEdad.isBlank()){
                mMensaje.postValue("Debes llenar todos los campos");
                return;
            }

            MultipartBody.Part fotoFile = null;
            if (mUri.getValue() != null) {
                byte[] fotoBytes = transformarImagen();
                if (fotoBytes.length > 0) {
                    RequestBody requestFile = RequestBody.create(MediaType.parse("image/jpeg"), fotoBytes);
                    fotoFile = MultipartBody.Part.createFormData("FotoFile", "foto.jpg", requestFile);
                }
            }

            MediaType textType = MediaType.parse("text/plain");
            RequestBody nombrePart = RequestBody.create(textType, nombre);
            RequestBody especiePart = RequestBody.create(textType, especie);
            RequestBody razaPart = RequestBody.create(textType, raza);
            RequestBody edadPart = RequestBody.create(textType, String.valueOf(edadPars));
            RequestBody tamanioPart = RequestBody.create(textType, tamanio);
            RequestBody descripcionPart = RequestBody.create(textType, descripcion);
            RequestBody unidadEdadPart = RequestBody.create(textType, unidadEdad);

            String token = ApiClient.leerToken(getApplication());
            ApiClient.PetBestiService petBestiService = ApiClient.getApiPetBesti();
            Call<ResponseBody> llamada = petBestiService.editarMascota(
                    "Bearer " + token,
                    mascota.getIdMascota(),
                    fotoFile,
                    nombrePart,
                    especiePart,
                    razaPart,
                    edadPart,
                    tamanioPart,
                    descripcionPart,
                    unidadEdadPart
            );

            llamada.enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    if (response.isSuccessful()) {
                        mMensaje.postValue("Mascota actualizada correctamente.Si modificó la foto,espere a ser aprobada nuevamente");
                        mExito.postValue(true);
                    } else {
                        mExito.postValue(false);
                        try {
                            String errorMsg = response.errorBody() != null ? response.errorBody().string() : null;

                            if (errorMsg != null && !errorMsg.trim().isEmpty()) {
                                mMensaje.postValue(errorMsg);
                            } else {
                                mMensaje.postValue("Ocurrió un error inesperado."); // Mensaje general si viene vacío
                            }
                        } catch (Exception e) {
                            mMensaje.postValue("Ocurrió un error al procesar la respuesta."); // Mensaje general si falla la lectura
                        }

                    }
                }

                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    mMensaje.postValue("Error en el servidor");
                    mExito.postValue(false);
                }
            });

        } catch (NumberFormatException e) {
            mMensaje.setValue("La edad debe ser un número válido");
        }
    }
}
