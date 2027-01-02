package com.example.gazapos.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.gazapos.R;
import com.example.gazapos.adapters.StockMovementAdapter;
import com.example.gazapos.databinding.FragmentProductDetailsBinding;
import com.example.gazapos.dialogs.StockDialog;
import com.example.gazapos.entities.Product;
import com.example.gazapos.utils.Formats;
import com.example.gazapos.viewmodels.MyViewModel;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

public class ProductDetailsFragment extends Fragment {

    private static final String ARG_ID = "id";

    private FragmentProductDetailsBinding binding;
    private MyViewModel viewModel;
    private OnFragmentListener listener;
    private int productId;

    public ProductDetailsFragment() {
    }

    public static ProductDetailsFragment newInstance(int id) {
        Bundle args = new Bundle();
        args.putInt(ARG_ID, id);
        ProductDetailsFragment fragment = new ProductDetailsFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        listener = (OnFragmentListener) context;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            productId = getArguments().getInt(ARG_ID);
        }
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentProductDetailsBinding.inflate(inflater, container, false);
        viewModel = new ViewModelProvider(this).get(MyViewModel.class);
        requireActivity().setTitle(R.string.product_details);

        StockMovementAdapter adapter = new StockMovementAdapter();
        binding.movementsRv.setAdapter(adapter);
        binding.movementsRv.setLayoutManager(new LinearLayoutManager(requireContext()));
        viewModel.getMovementsByProductId(productId)
                .observe(getViewLifecycleOwner(), movements -> {
                    adapter.setItems(movements);
                    binding.emptyTv.setVisibility(movements.isEmpty() ? View.VISIBLE : View.GONE);
                });

        viewModel.getProductById(productId).observe(getViewLifecycleOwner(), product -> {
            if (product != null) {
                show(product);
            }
        });
        return binding.getRoot();
    }

    private void show(Product product) {
        binding.nameTv.setText(product.getName());
        binding.codeTv.setText(product.getCode() == null
                ? getString(R.string.no_code) : getString(R.string.code_value, product.getCode()));
        binding.quantityTv.setText(Formats.quantity(requireContext(), product));
        boolean low = product.getQuantity() <= product.getMinStock();
        binding.quantityTv.setTextColor(ContextCompat.getColor(requireContext(),
                low ? R.color.status_danger : R.color.text_primary));

        binding.buyPriceTv.setText(Formats.money(requireContext(), product.getBuyPrice()));
        binding.sellPriceTv.setText(Formats.money(requireContext(), product.getSellPrice()));
        binding.profitTv.setText(Formats.money(requireContext(),
                product.getSellPrice() - product.getBuyPrice()));

        binding.restockBt.setOnClickListener(v -> StockDialog.newInstance(product, true)
                .show(getChildFragmentManager(), "stock"));
        binding.adjustBt.setOnClickListener(v -> StockDialog.newInstance(product, false)
                .show(getChildFragmentManager(), "stock"));
        binding.editBt.setOnClickListener(v ->
                listener.onOpenFragment(ProductFormFragment.newInstance(product.getId())));
        binding.activeBt.setText(product.isActive() ? R.string.stop_product : R.string.activate_product);
        binding.activeBt.setOnClickListener(v -> changeActive(product));
        binding.deleteBt.setOnClickListener(v -> confirmDelete(product));
    }

    private void changeActive(Product product) {
        product.setActive(!product.isActive());
        viewModel.updateProduct(product);
    }

    private void confirmDelete(Product product) {
        new MaterialAlertDialogBuilder(requireContext())
                .setMessage(getString(R.string.confirm_delete_product, product.getName()))
                .setPositiveButton(R.string.delete, (d, w) -> delete(product))
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    private void delete(Product product) {
        viewModel.deleteProduct(product).observe(getViewLifecycleOwner(), deleted -> {
            if (deleted) {
                getParentFragmentManager().popBackStack();
            } else {
                Toast.makeText(requireContext(), R.string.product_has_invoices, Toast.LENGTH_LONG).show();
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
