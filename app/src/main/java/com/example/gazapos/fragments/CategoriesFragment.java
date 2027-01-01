package com.example.gazapos.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.gazapos.R;
import com.example.gazapos.adapters.CategoryAdapter;
import com.example.gazapos.adapters.CategoryListener;
import com.example.gazapos.databinding.FragmentCategoriesBinding;
import com.example.gazapos.dialogs.CategoryDialog;
import com.example.gazapos.entities.Category;
import com.example.gazapos.entities.CategoryWithCount;
import com.example.gazapos.utils.Inputs;
import com.example.gazapos.viewmodels.MyViewModel;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.List;

public class CategoriesFragment extends Fragment implements CategoryListener {

    private FragmentCategoriesBinding binding;
    private MyViewModel viewModel;
    private CategoryAdapter adapter;
    private LiveData<List<CategoryWithCount>> categories;

    public CategoriesFragment() {
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentCategoriesBinding.inflate(inflater, container, false);
        viewModel = new ViewModelProvider(this).get(MyViewModel.class);
        requireActivity().setTitle(R.string.categories);
        adapter = new CategoryAdapter(this);
        binding.categoriesRv.setAdapter(adapter);
        binding.categoriesRv.setLayoutManager(new LinearLayoutManager(requireContext()));

        Inputs.onTextChanged(binding.searchEt, this::loadCategories);
        loadCategories();

        binding.addCategoryBt.setOnClickListener(v -> CategoryDialog.newInstance(0, "")
                .show(getChildFragmentManager(), "category"));
        return binding.getRoot();
    }

    private void loadCategories() {
        if (categories != null) {
            categories.removeObservers(getViewLifecycleOwner());
        }
        String search = Inputs.text(binding.searchEt);
        categories = viewModel.searchCategories(search);
        categories.observe(getViewLifecycleOwner(), list -> {
            adapter.setItems(list);
            binding.emptyTv.setText(search.isEmpty() ? R.string.empty_categories : R.string.no_results);
            binding.emptyTv.setVisibility(list.isEmpty() ? View.VISIBLE : View.GONE);
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    @Override
    public void onEdit(Category category) {
        CategoryDialog.newInstance(category.getId(), category.getName())
                .show(getChildFragmentManager(), "category");
    }

    @Override
    public void onDelete(Category category) {
        new MaterialAlertDialogBuilder(requireContext())
                .setMessage(getString(R.string.confirm_delete, category.getName()))
                .setPositiveButton(R.string.delete, (d, w) -> delete(category))
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    private void delete(Category category) {
        viewModel.deleteCategory(category).observe(getViewLifecycleOwner(), deleted -> {
            if (!deleted) {
                Toast.makeText(requireContext(), R.string.category_has_products, Toast.LENGTH_SHORT).show();
            }
        });
    }
}