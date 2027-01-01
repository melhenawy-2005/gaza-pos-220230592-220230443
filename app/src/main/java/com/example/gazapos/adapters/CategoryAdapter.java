package com.example.gazapos.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gazapos.R;
import com.example.gazapos.databinding.ItemCategoryBinding;
import com.example.gazapos.entities.Category;
import com.example.gazapos.entities.CategoryWithCount;

import java.util.ArrayList;
import java.util.List;
public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder> {

    private final CategoryListener listener;
    private List<CategoryWithCount> items = new ArrayList<>();

    public CategoryAdapter(CategoryListener listener) {
        this.listener = listener;
    }

    public void setItems(List<CategoryWithCount> items) {
        this.items = items;
        notifyDataSetChanged();
    }

    static class CategoryViewHolder extends RecyclerView.ViewHolder {
        final ItemCategoryBinding binding;

        CategoryViewHolder(ItemCategoryBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }

    @NonNull
    @Override
    public CategoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new CategoryViewHolder(ItemCategoryBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull CategoryViewHolder holder, int position) {
        CategoryWithCount item = items.get(position);
        Category category = item.category;
        holder.binding.categoryNameTv.setText(category.getName());
        holder.binding.categoryCountTv.setText(holder.itemView.getResources().getQuantityString(
                R.plurals.product_count, item.productCount, item.productCount));
        holder.binding.editIcon.setOnClickListener(v -> listener.onEdit(category));
        holder.binding.deleteIcon.setOnClickListener(v -> listener.onDelete(category));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }
}