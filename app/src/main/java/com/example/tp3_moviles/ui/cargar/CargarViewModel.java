package com.example.tp3_moviles.ui.cargar;

import android.app.Application;
import static com.example.tp3_moviles.MainActivity.*;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.tp3_moviles.MainActivity;
import com.example.tp3_moviles.databinding.FragmentCargarBinding;
import com.example.tp3_moviles.model.Producto;

public class CargarViewModel extends AndroidViewModel {
    private FragmentCargarBinding binding;
    private MutableLiveData<String> mMensaje;
    public CargarViewModel(@NonNull Application application) {
        super(application);
    }


    public LiveData<String> getMMensaje(){
        if (mMensaje==null){
            mMensaje =new MutableLiveData<>();
        }
        return mMensaje;
    }

    public void cargarProducto(String codigo, String descripcion, String precio){
        boolean valido =validar(codigo, descripcion, precio);

    if (valido){
        listaProducto.add(new Producto(codigo, descripcion, Double.parseDouble(precio)));
        mMensaje.setValue("Producto Creado Correctamente");
    }

    }


    private boolean validar (String codigo, String descripcion, String precio){
        boolean duplicado = false;
        boolean valido=true;
        StringBuilder mensaje=new StringBuilder();
        /*for (Producto producto: MainActivity.listaProductos){
            if(producto.getCodigo().equals(codigo))
                duplicado=true;
        }*/

        try{
            double pre= Double.parseDouble(precio);
            duplicado= listaProducto.contains(new Producto(codigo, descripcion, pre));
        } catch (NumberFormatException e){
            mMensaje.setValue("El Precio debe ser un numero \n");
            valido=false;
        }
        if(duplicado){
            mensaje.append("Ya existe un mismo producto \n");
            valido=false;
        }
        if (descripcion.isBlank()){
            mensaje.append("Debe llenar el campo descripcion \n");
            valido=false;
        }
        if (precio.isBlank()){
            mensaje.append("Debe llenar el campo precio \n");
            valido=false;
        }
        if (codigo.isBlank()){
            mensaje.append("Debe llenar el campo Codigo \n");
            valido=false;
        }
        mMensaje.setValue(mensaje.toString());
        return valido;
    }

}