package com.example.gazapos.utils;

import android.content.Context;

import com.example.gazapos.R;
import com.example.gazapos.entities.Product;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class Formats {

    public static String number(double value) {
        return new DecimalFormat("0.###", new DecimalFormatSymbols(Locale.US)).format(value);
    }

    public static String money(Context context, double value) {
        return context.getString(R.string.money, amount(value, "#,##0.##"));
    }

    private static String amount(double value, String pattern) {
        return new DecimalFormat(pattern, new DecimalFormatSymbols(Locale.US)).format(value);
    }

    public static String quantity(Context context, Product product) {
        return context.getString(R.string.quantity_with_unit,
                number(product.getQuantity()), unit(context, product.getUnit()));
    }

    public static String unit(Context context, String unit) {
        if (Product.KG.equals(unit)) {
            return context.getString(R.string.unit_kg);
        }
        if (Product.BOX.equals(unit)) {
            return context.getString(R.string.unit_box);
        }
        return context.getString(R.string.unit_piece);
    }

    public static String now() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US).format(new Date());
    }
}
