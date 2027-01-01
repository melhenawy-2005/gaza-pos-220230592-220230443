package com.example.gazapos.utils;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import com.example.gazapos.R;
import com.example.gazapos.entities.Product;

public class Inputs {

    public static String text(EditText field) {
        return field.getText().toString().trim();
    }

    public static String required(EditText field) {
        String text = text(field);
        if (text.isEmpty()) {
            showError(field, R.string.required_field);
            return null;
        }
        return text;
    }

    public static Double number(EditText field) {
        String text = required(field);
        if (text == null) {
            return null;
        }
        try {
            double value = Double.parseDouble(text);
            if (value >= 0) {
                return value;
            }
        } catch (NumberFormatException ignored) {
        }
        showError(field, R.string.invalid_number);
        return null;
    }

    public static Double quantity(EditText field, String unit) {
        Double value = number(field);
        if (value != null && !Product.KG.equals(unit) && value % 1 != 0) {
            showError(field, R.string.whole_number_only);
            return null;
        }
        return value;
    }

    public static void showError(EditText field, int message) {
        field.setError(field.getContext().getString(message));
        field.requestFocus();
    }

    public static void onTextChanged(EditText field, Runnable action) {
        field.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) { }

            @Override
            public void afterTextChanged(Editable s) {
                action.run();
            }
        });
    }
}
