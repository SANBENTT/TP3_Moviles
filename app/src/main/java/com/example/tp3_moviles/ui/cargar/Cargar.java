package com.example.tp3_moviles.ui.cargar;

import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.example.tp3_moviles.R;
import com.example.tp3_moviles.databinding.FragmentCargarBinding;

public class Cargar extends Fragment {

    private FragmentCargarBinding binding;
    private CargarViewModel vm;


    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        vm = ViewModelProvider.AndroidViewModelFactory.getInstance(getActivity().getApplication()).create(CargarViewModel.class);
        binding = FragmentCargarBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        vm.getMMensaje().observe(getViewLifecycleOwner(), new Observer<String>(){
            @Override
            public void onChanged(String s){
                binding.tvMensaje.setText(s);
                binding.etDescripcion.setText("");
                binding.etCodigo.setText("");
                binding.etPrecio.setText("");
            }
        });

        binding.btAgregar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String codigo=binding.etCodigo.getText().toString();
                String descripcion=binding.etDescripcion.getText().toString();
                String precio=binding.etPrecio.getText().toString();
                vm.cargarProducto(codigo,descripcion,precio);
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