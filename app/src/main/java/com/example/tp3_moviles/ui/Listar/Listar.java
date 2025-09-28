package com.example.tp3_moviles.ui.Listar;

import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.tp3_moviles.R;
import com.example.tp3_moviles.databinding.FragmentGalleryBinding;
import com.example.tp3_moviles.databinding.FragmentListarBinding;
import com.example.tp3_moviles.model.Producto;
import com.example.tp3_moviles.ui.gallery.GalleryViewModel;

import java.util.ArrayList;

public class Listar extends Fragment {

    private ListarViewModel vm;

    private FragmentListarBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        vm = ViewModelProvider.AndroidViewModelFactory.getInstance(getActivity().getApplication()).create(ListarViewModel.class);
        binding = FragmentListarBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        vm.getMLista().observe(getViewLifecycleOwner(), new Observer<ArrayList<Producto>>() {
            @Override
            public void onChanged(ArrayList<Producto> productos) {
                ListaAdapter la = new ListaAdapter((ArrayList<Producto>) productos,getLayoutInflater(),getContext());
                GridLayoutManager glm = new GridLayoutManager(getContext(),1, GridLayoutManager.VERTICAL,false);
                binding.rvLista.setLayoutManager(glm);
                binding.rvLista.setAdapter(la);
            }
        });




        vm.cargarLista();
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}