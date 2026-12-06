package com.example.petbesti.ui.perfil;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

public class PerfilViewModel extends AndroidViewModel {

    private final MutableLiveData<String> mMensaje = new MutableLiveData<>();

    public PerfilViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<String> getMMensaje() {
        return mMensaje;
    }
}
