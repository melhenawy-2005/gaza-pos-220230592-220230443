package com.example.gazapos.dialogs;

import android.app.Dialog;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.gazapos.R;
import com.example.gazapos.databinding.DialogCategoryBinding;
import com.example.gazapos.entities.Category;
import com.example.gazapos.utils.Inputs;
import com.example.gazapos.viewmodels.MyViewModel;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

public class CategoryDialog extends DialogFragment {

    private static final String ARG_ID = "id";
    private static final String ARG_NAME = "name";

    private DialogCategoryBinding binding;
    private MyViewModel viewModel;

    public static CategoryDialog newInstance(int id, String name) {
        Bundle args = new Bundle();
        args.putInt(ARG_ID, id);
        args.putString(ARG_NAME, name);
        CategoryDialog dialog = new CategoryDialog();
        dialog.setArguments(args);
        return dialog;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        binding = DialogCategoryBinding.inflate(getLayoutInflater());
        viewModel = new ViewModelProvider(this).get(MyViewModel.class);
        int id = requireArguments().getInt(ARG_ID);
        if (savedInstanceState == null) {
            binding.nameEt.setText(requireArguments().getString(ARG_NAME));
        }

        AlertDialog dialog = new MaterialAlertDialogBuilder(requireContext())
                .setTitle(id == 0 ? R.string.add_category : R.string.rename_category)
                .setView(binding.getRoot())
                .setPositiveButton(R.string.save, null)
                .setNegativeButton(R.string.cancel, null)
                .create();

        dialog.setOnShowListener(d -> dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                .setOnClickListener(v -> {
                    String name = Inputs.required(binding.nameEt);
                    if (name != null) {
                        save(id, name);
                    }
                }));
        return dialog;
    }

    private void save(int id, String name) {
        Category category = new Category(name);
        category.setId(id);
        viewModel.saveCategory(category).observe(this, saved -> {
            if (saved) {
                dismiss();
            } else {
                Inputs.showError(binding.nameEt, R.string.category_exists);
            }
        });
    }
}
