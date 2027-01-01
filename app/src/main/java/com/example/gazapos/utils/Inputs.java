package com.example.gazapos.utils;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import com.example.gazapos.R;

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
