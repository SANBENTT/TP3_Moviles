package com.example.tp3_moviles.ui.Listar;

import static com.example.tp3_moviles.MainActivity.listaProducto;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.tp3_moviles.model.Producto;

import java.util.ArrayList;

public class ListarViewModel extends AndroidViewModel {
    private MutableLiveData<ArrayList<Producto>> mLista;
    public ListarViewModel(@NonNull Application application) {
        super(application);
    }


        public LiveData<ArrayList<Producto>> getMLista(){
            if(mLista==null){
                mLista = new MutableLiveData<>();
            }
            return mLista;
        }

        public void cargarLista(){
            mLista.setValue(listaProducto);
        }


}