package com.example.gazapos.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProvider;

import com.example.gazapos.R;
import com.example.gazapos.databinding.FragmentProductFormBinding;
import com.example.gazapos.dialogs.CategoryDialog;
import com.example.gazapos.entities.Category;
import com.example.gazapos.entities.Product;
import com.example.gazapos.repositories.MyRepository;
import com.example.gazapos.utils.Formats;
import com.example.gazapos.utils.Inputs;
import com.example.gazapos.viewmodels.MyViewModel;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ProductFormFragment extends Fragment {

    private static final String ARG_ID = "id";
    private static final String ARG_CATEGORY_ID = "categoryId";

    private static final String[] UNITS = {Product.PIECE, Product.KG, Product.BOX};

    private FragmentProductFormBinding binding;
    private MyViewModel viewModel;
    private List<Category> categories = new ArrayList<>();
    private int productId;
    private int categoryId;

    public ProductFormFragment() {
    }

    public static ProductFormFragment newInstance(int id) {
        Bundle args = new Bundle();
        args.putInt(ARG_ID, id);
        ProductFormFragment fragment = new ProductFormFragment();
        fragment.setArguments(args);
        return fragment;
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
        binding = FragmentProductFormBinding.inflate(inflater, container, false);
        viewModel = new ViewModelProvider(this).get(MyViewModel.class);
        boolean isNew = productId == 0;
        requireActivity().setTitle(isNew ? R.string.add_product : R.string.edit_product);

        binding.unitSp.setAdapter(spinnerAdapter(Arrays.asList(getString(R.string.unit_piece),
                getString(R.string.unit_kg), getString(R.string.unit_box))));
        binding.quantityGroup.setVisibility(isNew ? View.VISIBLE : View.GONE);

        if (savedInstanceState != null) {
            categoryId = savedInstanceState.getInt(ARG_CATEGORY_ID);
        } else if (isNew) {
            fillDefaultMinStock();
        } else {
            fillProduct();
        }

        viewModel.getAllCategories().observe(getViewLifecycleOwner(), list -> {
            rememberCategory();
            categories = list;
            showCategories();
        });
        binding.newCategoryBt.setOnClickListener(v -> CategoryDialog.newInstance(0, "")
                .show(getChildFragmentManager(), "category"));
        binding.saveBt.setOnClickListener(v -> save());
        return binding.getRoot();
    }

    private ArrayAdapter<String> spinnerAdapter(List<String> items) {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_spinner_item, items);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        return adapter;
    }

    private void fillDefaultMinStock() {
        viewModel.getMerchant().observe(getViewLifecycleOwner(), merchant -> {
            if (merchant != null && Inputs.text(binding.minStockEt).isEmpty()) {
                binding.minStockEt.setText(Formats.number(merchant.getDefaultMinStock()));
            }
        });
    }

    private void fillProduct() {
        viewModel.getProductById(productId).observe(getViewLifecycleOwner(), product -> {
            if (product == null) {
                return;
            }
            binding.nameEt.setText(product.getName());
            binding.codeEt.setText(product.getCode());
            binding.buyPriceEt.setText(Formats.number(product.getBuyPrice()));
            binding.sellPriceEt.setText(Formats.number(product.getSellPrice()));
            binding.minStockEt.setText(Formats.number(product.getMinStock()));
            binding.unitSp.setSelection(Arrays.asList(UNITS).indexOf(product.getUnit()));
            categoryId = product.getCategoryId();
            showCategories();
        });
    }

    private void showCategories() {
        List<String> names = new ArrayList<>();
        names.add(getString(R.string.choose_category));
        int selected = 0;
        for (Category category : categories) {
            names.add(category.getName());
            if (category.getId() == categoryId) {
                selected = names.size() - 1;
            }
        }
        binding.categorySp.setAdapter(spinnerAdapter(names));
        binding.categorySp.setSelection(selected);
    }

    private void rememberCategory() {
        int position = binding.categorySp.getSelectedItemPosition();
        if (position > 0 && position <= categories.size()) {
            categoryId = categories.get(position - 1).getId();
        }
    }

    private void save() {
        boolean isNew = productId == 0;
        String unit = UNITS[binding.unitSp.getSelectedItemPosition()];

        String name = Inputs.required(binding.nameEt);
        if (name == null) {
            return;
        }
        int position = binding.categorySp.getSelectedItemPosition();
        if (position <= 0) {
            Toast.makeText(requireContext(), R.string.choose_category, Toast.LENGTH_SHORT).show();
            return;
        }
        Double buyPrice = Inputs.number(binding.buyPriceEt);
        if (buyPrice == null) {
            return;
        }
        Double sellPrice = Inputs.number(binding.sellPriceEt);
        if (sellPrice == null) {
            return;
        }
        if (sellPrice == 0) {
            Inputs.showError(binding.sellPriceEt, R.string.more_than_zero);
            return;
        }
        Double quantity = isNew ? Inputs.quantity(binding.quantityEt, unit) : Double.valueOf(0);
        if (quantity == null) {
            return;
        }
        Double minStock = Inputs.quantity(binding.minStockEt, unit);
        if (minStock == null) {
            return;
        }

        String code = Inputs.text(binding.codeEt);
        Product product = new Product(name, code.isEmpty() ? null : code,
                categories.get(position - 1).getId(), buyPrice, sellPrice, quantity, unit, minStock, true);
        product.setId(productId);
        saveToDatabase(product);
    }

    private void saveToDatabase(Product product) {
        binding.saveBt.setEnabled(false);
        LiveData<Integer> result = product.getId() == 0
                ? viewModel.addProduct(product, Formats.now(), getString(R.string.opening_quantity))
                : viewModel.editProduct(product);
        result.observe(getViewLifecycleOwner(), state -> {
            if (state == MyRepository.SAVED) {
                getParentFragmentManager().popBackStack();
                return;
            }
            binding.saveBt.setEnabled(true);
            if (state == MyRepository.CODE_EXISTS) {
                Inputs.showError(binding.codeEt, R.string.code_exists);
            } else {
                Toast.makeText(requireContext(), R.string.unit_not_allowed, Toast.LENGTH_LONG).show();
            }
        });
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        if (binding != null) {
            rememberCategory();
        }
        outState.putInt(ARG_CATEGORY_ID, categoryId);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
