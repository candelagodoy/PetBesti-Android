package com.example.petbesti.request;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.petbesti.model.Mascota;
import com.example.petbesti.model.MascotaTransitada;
import com.example.petbesti.model.Resumen;
import com.example.petbesti.model.SolicitudAdopcion;
import com.example.petbesti.model.SolicitudTransito;
import com.example.petbesti.model.Usuario;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.util.List;
import java.util.Map;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.converter.scalars.ScalarsConverterFactory;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Part;
import retrofit2.http.Path;

public class ApiClient {

    public static final String URLBASE= "http://10.0.2.2:5106/";

    public static void guardarToken(Context context, String token){
        SharedPreferences sp = context.getSharedPreferences("token.xml", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();
        editor.putString("token", token);
        editor.apply();
    }

    public static String leerToken(Context context){
        SharedPreferences sp = context.getSharedPreferences("token.xml", Context.MODE_PRIVATE);
        return sp.getString("token", null);
    }

    public static int obtenerIdUsuario(Context context){
        String token = leerToken(context);
        if(token == null || token.isEmpty()) return 0;
        try {
            String[] parts = token.split("\\.");
            if(parts.length >= 2){
                byte[] bytes = android.util.Base64.decode(parts[1], android.util.Base64.URL_SAFE);
                String payload = new String(bytes, java.nio.charset.StandardCharsets.UTF_8);
                org.json.JSONObject json = new org.json.JSONObject(payload);
                if(json.has("idUsuario")) return json.getInt("idUsuario");
                if(json.has("IdUsuario")) return json.getInt("IdUsuario");
                if(json.has("id")) return json.getInt("id");
                if(json.has("nameid")) return json.getInt("nameid");
                String nameIdClaim = "http://schemas.xmlsoap.org/ws/2005/05/identity/claims/nameidentifier";
                if(json.has(nameIdClaim)) return json.getInt(nameIdClaim);
            }
        } catch (Exception e){
            e.printStackTrace();
        }
        return 0;
    }

    public static String formatearFecha(String fechaIso){
        if (fechaIso == null || fechaIso.isEmpty()) return "";
        try {
            java.text.SimpleDateFormat inputFormat = new java.text.SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", java.util.Locale.getDefault());
            java.util.Date date = inputFormat.parse(fechaIso);
            java.text.SimpleDateFormat outputFormat = new java.text.SimpleDateFormat("dd MMM yyyy", new java.util.Locale("es", "ES"));
            return outputFormat.format(date);
        } catch (Exception e) {
            if (fechaIso.contains("T")) {
                return fechaIso.split("T")[0];
            }
            return fechaIso;
        }
    }

    public static PetBestiService getApiPetBesti(){
        Gson gson = new GsonBuilder()
                .setDateFormat("yyyy-MM-dd'T'HH:mm:ss")//para parsear las fechas
                .setLenient()
                .create();//converte Json a objeto Java
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(URLBASE)
                .addConverterFactory(ScalarsConverterFactory.create())
                .addConverterFactory(GsonConverterFactory.create(gson))
                .build();
        return retrofit.create(PetBestiService.class);
    }

     public interface PetBestiService {
         @POST("api/Usuarios/login")
         Call<String> login(@Body Map<String, String> body);

         @GET("api/Usuarios/resumen")
         Call<Resumen> resumen(@Header("Authorization")String token);

         @GET("api/Usuarios/perfil")
         Call<Usuario> perfil(@Header("Authorization")String token);

         @GET("api/Mascotas/recienLlegados")
         Call<List<Mascota>> recienLlegados(@Header("Authorization") String token);

         @GET("api/Mascotas/explorar")
         Call<List<Mascota>> explorar(@Header("Authorization") String token);

         @GET("api/Mascotas/buscarPorId/{id}")
         Call<Mascota> buscarPorId(@Header("Authorization") String token, @Path("id") int idMascota);

         @Multipart
         @POST("api/Mascotas/cargarMascota")
         Call<Mascota> cargarMascota(
                 @Header("Authorization") String token,
                 @Part MultipartBody.Part fotoFile,           // Clave "FotoFile"
                 @Part("Nombre") RequestBody nombre,
                 @Part("Especie") RequestBody especie,
                 @Part("Raza") RequestBody raza,
                 @Part("Edad") RequestBody edad,
                 @Part("Tamanio") RequestBody tamanio,
                 @Part("Descripcion") RequestBody descripcion,
                 @Part("UnidadEdad") RequestBody unidadEdad
         );

         @PUT("api/Usuarios/actualizar")
         Call<Usuario>actualizarUsuario(@Header("Authorization") String token,
                                                @Body Usuario u);


         @PUT("api/Usuarios/actualizarClave")
         Call<Void> actualizarClave(@Header("Authorization") String token, @Body Map<String, String> body);

         @GET("api/SolicitudesAdopcion/mascotasAdoptadas")
         Call<List<Mascota>> mascotasAdoptadas(@Header("Authorization") String token);

         @GET("api/SolicitudesTransito/mascotasTransitadas")
         Call<List<MascotaTransitada>> mascotasTransitadas(@Header("Authorization") String token);

         @POST("api/Usuarios/register")
         Call<String> registrar(@Body Usuario u);

         @POST("api/SolicitudesAdopcion/cargarSolicitud")
         Call<SolicitudAdopcion> solicitarAdopcion(@Header("Authorization") String token,
                                                   @Body SolicitudAdopcion solicitud);

         @POST("api/SolicitudesTransito/cargarSolicitud")
         Call<SolicitudTransito> solicitarTransito(@Header("Authorization") String token,
                                                   @Body SolicitudTransito solicitud);

         @GET("api/SolicitudesTransito")
         Call<List<SolicitudTransito>> solicitudesTransito(@Header("Authorization") String token);

         @GET("api/SolicitudesAdopcion")
         Call<List<SolicitudAdopcion>> solicitudesAdopcion(@Header("Authorization") String token);

         @GET("api/Mascotas")
         Call<List<Mascota>> mascotasPublicadas(@Header("Authorization") String token);

         @PUT("api/Mascotas/actualizarEstado")
         Call<ResponseBody> eliminarMascota(@Header("Authorization") String token,@Body Mascota m);

         @Multipart
         @PUT("api/Mascotas/editar/{id}")
         Call<ResponseBody> editarMascota(
                 @Header("Authorization") String token,
                 @Path("id") int idMascota,
                 @Part MultipartBody.Part fotoFile, // Puede ser null si el usuario no cambia la foto
                 @Part("Nombre") RequestBody nombre,
                 @Part("Especie") RequestBody especie,
                 @Part("Raza") RequestBody raza,
                 @Part("Edad") RequestBody edad,
                 @Part("Tamanio") RequestBody tamanio,
                 @Part("Descripcion") RequestBody descripcion,
                 @Part("UnidadEdad") RequestBody unidadEdad
         );

     }
}
