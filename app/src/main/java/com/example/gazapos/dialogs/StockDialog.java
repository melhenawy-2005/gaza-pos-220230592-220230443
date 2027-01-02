package com.example.gazapos.dialogs;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.gazapos.R;
import com.example.gazapos.databinding.DialogStockBinding;
import com.example.gazapos.entities.Product;
import com.example.gazapos.utils.Formats;
import com.example.gazapos.utils.Inputs;
import com.example.gazapos.viewmodels.MyViewModel;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

public class StockDialog extends DialogFragment {

    private static final String ARG_ID = "id";
    private static final String ARG_UNIT = "unit";
    private static final String ARG_QUANTITY = "quantity";
    private static final String ARG_BUY_PRICE = "buyPrice";
    private static final String ARG_RESTOCK = "restock";

    private DialogStockBinding binding;
    private MyViewModel viewModel;
    private boolean restock;

    public static StockDialog newInstance(Product product, boolean restock) {
        Bundle args = new Bundle();
        args.putInt(ARG_ID, product.getId());
        args.putString(ARG_UNIT, product.getUnit());
        args.putDouble(ARG_QUANTITY, product.getQuantity());
        args.putDouble(ARG_BUY_PRICE, product.getBuyPrice());
        args.putBoolean(ARG_RESTOCK, restock);
        StockDialog dialog = new StockDialog();
        dialog.setArguments(args);
        return dialog;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        binding = DialogStockBinding.inflate(getLayoutInflater());
        viewModel = new ViewModelProvider(this).get(MyViewModel.class);
        Bundle args = requireArguments();
        restock = args.getBoolean(ARG_RESTOCK);

        binding.currentTv.setText(getString(R.string.current_quantity,
                Formats.number(args.getDouble(ARG_QUANTITY)),
                Formats.unit(requireContext(), args.getString(ARG_UNIT))));
        binding.quantityLabelTv.setText(restock ? R.string.added_quantity : R.string.counted_quantity);
        binding.priceGroup.setVisibility(restock ? View.VISIBLE : View.GONE);
        binding.reasonGroup.setVisibility(restock ? View.GONE : View.VISIBLE);
        if (savedInstanceState == null) {
            binding.buyPriceEt.setText(Formats.number(args.getDouble(ARG_BUY_PRICE)));
        }

        AlertDialog dialog = new MaterialAlertDialogBuilder(requireContext())
                .setTitle(restock ? R.string.restock : R.string.adjust_quantity)
                .setView(binding.getRoot())
                .setPositiveButton(R.string.save, null)
                .setNegativeButton(R.string.cancel, null)
                .create();
        dialog.setOnShowListener(d -> dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                .setOnClickListener(this::save));
        return dialog;
    }

    private void save(View button) {
        int id = requireArguments().getInt(ARG_ID);
        Double quantity = Inputs.quantity(binding.quantityEt, requireArguments().getString(ARG_UNIT));
        if (quantity == null) {
            return;
        }

        if (restock) {
            Double buyPrice = Inputs.number(binding.buyPriceEt);
            if (buyPrice == null) {
                return;
            }
            if (quantity == 0) {
                Inputs.showError(binding.quantityEt, R.string.more_than_zero);
                return;
            }
            viewModel.restock(id, quantity, buyPrice, Formats.now());
            dismiss();
            return;
        }

        String reason = Inputs.required(binding.reasonEt);
        if (reason == null) {
            return;
        }
        button.setEnabled(false);
        viewModel.adjustStock(id, quantity, reason, Formats.now()).observe(this, changed -> {
            if (changed) {
                dismiss();
            } else {
                button.setEnabled(true);
                Inputs.showError(binding.quantityEt, R.string.same_quantity);
            }
        });
    }
}
