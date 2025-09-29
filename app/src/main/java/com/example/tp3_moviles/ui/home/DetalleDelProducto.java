package com.example.tp3_moviles.ui.home;

import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.tp3_moviles.R;
import com.example.tp3_moviles.databinding.FragmentDetalleDelProductoBinding;
import com.example.tp3_moviles.model.Producto;

public class DetalleDelProducto extends Fragment {

    private FragmentDetalleDelProductoBinding binding;
    private DetalleDelProductoViewModel vm;


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        vm=new ViewModelProvider(this).get(DetalleDelProductoViewModel.class);
        binding=FragmentDetalleDelProductoBinding.inflate(inflater,container,false);
        View root=binding.getRoot();

        Bundle bundle = getArguments();
        String codigo = bundle != null ? bundle.getString("codigo") : "";
        vm.cargarProducto(codigo);

        vm.getProductoActual().observe(getViewLifecycleOwner(), new Observer<Producto>() {
            @Override
            public void onChanged(Producto producto) {
                binding.tvCod.setText("Codigo: " + producto.getCodigo());
                binding.etDesc.setText(producto.getDescripcion());
                binding.etPrec.setText(String.valueOf(producto.getPrecio()));
            }
        });

        vm.getMensaje().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String mensaje) {
                binding.tvMensa.setText(mensaje);
            }
        });

        binding.btGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nuevaDescripcion = binding.etDesc.getText().toString();
                String nuevoPrecio = binding.etPrec.getText().toString();
                vm.actualizarProducto(nuevaDescripcion, nuevoPrecio);
                Navigation.findNavController(v).navigate(R.id.homeFragment);
            }
        });

        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}