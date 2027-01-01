package com.example.gazapos.adapters;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.example.gazapos.R;
import com.example.gazapos.databinding.ItemCustomerBinding;
import com.example.gazapos.entities.Customer;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.List;
import java.util.Locale;

public class CustomersAdapter extends RecyclerView.Adapter<CustomersAdapter.CustomerViewHolder> {

    private static final int[] AVATAR_COLORS = {
            R.color.avatar_green, R.color.avatar_gold, R.color.avatar_orange, R.color.primary_navy};

    private List<Customer> customers;
    private DecimalFormat moneyFormat =
            new DecimalFormat("#,##0.##", DecimalFormatSymbols.getInstance(Locale.US));

    public CustomersAdapter(List<Customer> customers) {
        this.customers = customers;
    }

    public void setCustomers(List<Customer> customers) {
        this.customers = customers;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CustomerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemCustomerBinding binding = ItemCustomerBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new CustomerViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull CustomerViewHolder holder, int position) {
        Customer customer = customers.get(position);
        ItemCustomerBinding binding = holder.binding;
        Context context = binding.getRoot().getContext();

        String name = customer.getName();
        binding.nameTv.setText(name);
        binding.phoneTv.setText(customer.getPhone());

        binding.avatarTv.setText(name.substring(0, Math.min(1, name.length())));
        int color = AVATAR_COLORS[customer.getId() % AVATAR_COLORS.length];
        binding.avatarTv.setBackgroundTintList(
                ColorStateList.valueOf(ContextCompat.getColor(context, color)));

        double debt = customer.getDebtBalance();
        binding.debtTv.setText(context.getString(R.string.mongit add .ey, moneyFormat.format(debt)));
        if (debt > 0) {
            binding.debtTv.setTextColor(ContextCompat.getColor(context, R.color.status_danger));
        } else {
            binding.debtTv.setTextColor(ContextCompat.getColor(context, R.color.text_secondary));
        }
    }

    @Override
    public int getItemCount() {
        return customers.size();
    }

    static class CustomerViewHolder extends RecyclerView.ViewHolder {
        ItemCustomerBinding binding;

        public CustomerViewHolder(ItemCustomerBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
