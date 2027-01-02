package com.example.gazapos.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.gazapos.R;
import com.example.gazapos.adapters.ProductAdapter;
import com.example.gazapos.adapters.ProductListener;
import com.example.gazapos.databinding.FragmentProductsBinding;
import com.example.gazapos.entities.Product;
import com.example.gazapos.viewmodels.MyViewModel;

public class ProductsFragment extends Fragment implements ProductListener {

    private FragmentProductsBinding binding;
    private MyViewModel viewModel;
    private OnFragmentListener listener;
    private ProductAdapter adapter;

    public ProductsFragment() {
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        listener = (OnFragmentListener) context;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentProductsBinding.inflate(inflater, container, false);
        viewModel = new ViewModelProvider(this).get(MyViewModel.class);
        requireActivity().setTitle(R.string.products);

        adapter = new ProductAdapter(this);
        binding.productsRv.setAdapter(adapter);
        binding.productsRv.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.addProductBt.setOnClickListener(v ->
                listener.onOpenFragment(ProductFormFragment.newInstance(0)));

        viewModel.getAllProducts().observe(getViewLifecycleOwner(), list -> {
            adapter.setItems(list);
            binding.emptyTv.setVisibility(list.isEmpty() ? View.VISIBLE : View.GONE);
        });
        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    @Override
    public void onClick(Product product) {
        listener.onOpenFragment(ProductDetailsFragment.newInstance(product.getId()));
    }
}
