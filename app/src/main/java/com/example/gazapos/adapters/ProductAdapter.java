package com.example.gazapos.adapters;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gazapos.R;
import com.example.gazapos.databinding.ItemProductBinding;
import com.example.gazapos.entities.Product;
import com.example.gazapos.utils.Formats;

import java.util.ArrayList;
import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

    private final ProductListener listener;
    private List<Product> items = new ArrayList<>();

    public ProductAdapter(ProductListener listener) {
        this.listener = listener;
    }

    public void setItems(List<Product> items) {
        this.items = items;
        notifyDataSetChanged();
    }

    static class ProductViewHolder extends RecyclerView.ViewHolder {
        final ItemProductBinding binding;

        ProductViewHolder(ItemProductBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ProductViewHolder(ItemProductBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        Product product = items.get(position);
        Context context = holder.itemView.getContext();
        boolean low = product.getQuantity() <= product.getMinStock();

        holder.binding.productNameTv.setText(product.getName());
        holder.binding.productInfoTv.setText(context.getString(R.string.product_info,
                Formats.money(context, product.getSellPrice()), Formats.quantity(context, product)));

        holder.binding.productBadgeTv.setVisibility(low || !product.isActive() ? View.VISIBLE : View.GONE);
        holder.binding.productBadgeTv.setText(product.isActive() ? R.string.low : R.string.stopped);
        holder.binding.productBadgeTv.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(
                context, product.isActive() ? R.color.status_danger : R.color.text_secondary)));

        holder.itemView.setOnClickListener(v -> listener.onClick(product));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }
}
