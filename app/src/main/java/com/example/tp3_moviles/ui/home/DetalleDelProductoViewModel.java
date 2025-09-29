package com.example.tp3_moviles.ui.home;

import static com.example.tp3_moviles.MainActivity.listaProducto;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.example.tp3_moviles.model.Producto;
public class DetalleDelProductoViewModel extends AndroidViewModel{

    private MutableLiveData<Producto> productoActual=new MutableLiveData<>();
    private MutableLiveData<String> mensaje= new MutableLiveData<>();
    private Producto productoOriginal;


    public DetalleDelProductoViewModel(@NonNull Application application){
        super(application);
    }
    public MutableLiveData<Producto> getProductoActual() {
        return productoActual;
    }

    public MutableLiveData<String> getMensaje() {
        return mensaje;
    }

    public void cargarProducto(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            mensaje.setValue("Error: Codigo no valido");
            return;
        }

        for (Producto p : listaProducto) {
            if (p.getCodigo().equals(codigo)) {
                productoOriginal = p;
                productoActual.setValue(p);
                mensaje.setValue("Producto cargado correctamente");
                return;
            }
        }
        mensaje.setValue("Error: Producto no encontrado");
    }

    public void actualizarProducto(String nuevaDescripcion, String nuevoPrecio) {
        if (productoOriginal == null) {
            mensaje.setValue("Error: No hay producto cargado");
            return;
        }

        if (nuevaDescripcion == null || nuevaDescripcion.trim().isEmpty()) {
            mensaje.setValue("La descripcion no puede estar vacia");
            return;
        }

        double precio;
        try {
            precio = Double.parseDouble(nuevoPrecio);
            if (precio <= 0) {
                mensaje.setValue("El precio debe ser mayor a 0");
                return;
            }
        } catch (NumberFormatException e) {
            mensaje.setValue("El precio debe ser un numero valido");
            return;
        }
        productoOriginal.setDescripcion(nuevaDescripcion.trim());
        productoOriginal.setPrecio(precio);

        mensaje.setValue("Producto actualizado correctamente");
        productoActual.setValue(productoOriginal);
    }
}