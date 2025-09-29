package com.example.tp3_moviles.ui.home;

import android.app.Application;
import static com.example.tp3_moviles.MainActivity.listaProducto;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import com.example.tp3_moviles.model.Producto;

public class HomeViewModel extends AndroidViewModel {

    private MutableLiveData<Producto> productoEncontrado = new MutableLiveData<>();
    private MutableLiveData<String> error = new MutableLiveData<>();

    public HomeViewModel(@NonNull Application application) {
        super(application);
    }

    public MutableLiveData<Producto> getProductoEncontrado() {
        return productoEncontrado;
    }

    public MutableLiveData<String> getError() {
        return error;
    }

    public void buscarProducto(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            error.setValue("Ingrese un código de producto");
            productoEncontrado.setValue(null);
            return;
        }

        boolean encontrado = false;
        Producto productoBuscado = null;

        for (Producto p : listaProducto) {
            if (p.getCodigo().equals(codigo.trim())) {
                productoBuscado = p;
                encontrado = true;
                break;
            }
        }

        if (encontrado && productoBuscado != null) {
            productoEncontrado.setValue(productoBuscado);
            error.setValue(null);
        } else {
            error.setValue("Producto no encontrado");
        }
    }
}