package com.example.gazapos.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gazapos.R;
import com.example.gazapos.databinding.ItemStockMovementBinding;
import com.example.gazapos.entities.StockMovement;
import com.example.gazapos.utils.Formats;

import java.util.ArrayList;
import java.util.List;

public class StockMovementAdapter extends RecyclerView.Adapter<StockMovementAdapter.StockMovementViewHolder> {

    private List<StockMovement> items = new ArrayList<>();

    public void setItems(List<StockMovement> items) {
        this.items = items;
        notifyDataSetChanged();
    }

    static class StockMovementViewHolder extends RecyclerView.ViewHolder {
        final ItemStockMovementBinding binding;

        StockMovementViewHolder(ItemStockMovementBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }

    @NonNull
    @Override
    public StockMovementViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new StockMovementViewHolder(ItemStockMovementBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull StockMovementViewHolder holder, int position) {
        StockMovement movement = items.get(position);
        Context context = holder.itemView.getContext();

        boolean restock = StockMovement.RESTOCK.equals(movement.getReason());

        String title = context.getString(restock ? R.string.restock : R.string.reason_adjust);
        if (movement.getNote() != null) {
            title = context.getString(R.string.reason_with_note, title, movement.getNote());
        }
        String change = Formats.number(movement.getChange());
        if (movement.getChange() > 0) {
            change = context.getString(R.string.change_added, change);
        }

        holder.binding.movementIcon.setImageResource(
                restock ? R.drawable.ic_products : R.drawable.ic_invoices);
        holder.binding.movementReasonTv.setText(title);
        holder.binding.movementDateTv.setText(movement.getDateTime());
        holder.binding.movementChangeTv.setText(change);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }
}
