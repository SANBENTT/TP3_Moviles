package com.example.tp3_moviles.ui.Listar;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tp3_moviles.R;
import com.example.tp3_moviles.model.Producto;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Comparator;

public class ListaAdapter extends RecyclerView.Adapter<ListaAdapter.ViewHolderStock> {
    private ArrayList<Producto> lista;
    private Context context;
    private LayoutInflater li;
    private DecimalFormat formatoPrecio = new DecimalFormat("#,##0.00");

    public ListaAdapter(ArrayList<Producto> lista, LayoutInflater li, Context context) {
        lista.sort(new Comparator<Producto>() {
            @Override
            public int compare(Producto p1, Producto p2) {
                return p1.getDescripcion().compareToIgnoreCase(p2.getDescripcion());
            }
        });
        this.lista = lista;
        this.li = li;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolderStock onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = li.inflate(R.layout.activity_lista_adapter,parent,false);
        return new ViewHolderStock(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderStock holder, int position) {
        if (lista.isEmpty()) {
            holder.codigo.setText("");
            holder.descripcion.setText("No hay productos disponibles");
            holder.precio.setText("");
        } else {
            Producto prodActual = lista.get(position);
            holder.codigo.setText(prodActual.getCodigo());
            holder.descripcion.setText(prodActual.getDescripcion());
            String precioFormateado = formatoPrecio.format(prodActual.getPrecio());
            holder.precio.setText("$ "+precioFormateado);
        }
    }

    @Override
    public int getItemCount() {
        return lista.isEmpty() ? 1 : lista.size();
    }

    public class ViewHolderStock extends RecyclerView.ViewHolder{
        TextView codigo, descripcion, precio;
        public ViewHolderStock(@NonNull View itemView) {
            super(itemView);
            codigo = itemView.findViewById(R.id.tvCodigo);
            descripcion = itemView.findViewById(R.id.tvDescripcion);
            precio = itemView.findViewById(R.id.tvPrecio);
        }
    }
}