package com.example.tp3_moviles.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import com.example.tp3_moviles.R;
import com.example.tp3_moviles.databinding.FragmentHomeBinding;
import com.example.tp3_moviles.model.Producto;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;
    private HomeViewModel vm;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        HomeViewModel homeViewModel =
                new ViewModelProvider(this).get(HomeViewModel.class);
        vm=new ViewModelProvider(this).get(HomeViewModel.class);

        binding = FragmentHomeBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        vm.getProductoEncontrado().observe(getViewLifecycleOwner(), new Observer<Producto>() {
            @Override
            public void onChanged(Producto producto) {
                        Bundle bundle=new Bundle();
                        bundle.putString("codigo",producto.getCodigo());
                        Navigation.findNavController(getActivity(), R.id.nav_host_fragment_content_main).navigate(R.id.detalleDelProducto,bundle);
                    }
                });


        vm.getError().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String mensajeError) {
                binding.etMensajeError.setText(mensajeError);
            }
        });

        binding.btBuscar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String codBuscado = binding.etCodigoBuscar.getText().toString();
                vm.buscarProducto(codBuscado);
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