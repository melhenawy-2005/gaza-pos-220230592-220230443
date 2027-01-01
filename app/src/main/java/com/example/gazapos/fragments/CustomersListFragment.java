package com.example.gazapos.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.gazapos.R;
import com.example.gazapos.adapters.CustomerListener;
import com.example.gazapos.adapters.CustomersAdapter;
import com.example.gazapos.databinding.FragmentCustomersListBinding;
import com.example.gazapos.entities.Customer;
import com.example.gazapos.viewmodels.MyViewModel;
import java.util.ArrayList;
import java.util.List;

public class CustomersListFragment extends Fragment implements CustomerListener {

    private static final String ARG_DEBTORS = "debtors";
    private boolean debtors;
    private OnFragmentListener listener;

    public CustomersListFragment() {
    }

    public static CustomersListFragment newInstance(boolean debtors) {
        Bundle args = new Bundle();
        args.putBoolean(ARG_DEBTORS, debtors);
        CustomersListFragment fragment = new CustomersListFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        listener = (OnFragmentListener) context;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            debtors = getArguments().getBoolean(ARG_DEBTORS);
        }
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        FragmentCustomersListBinding binding =
                FragmentCustomersListBinding.inflate(inflater, container, false);

        CustomersAdapter adapter = new CustomersAdapter(new ArrayList<>(), this);
        binding.customersRv.setAdapter(adapter);
        binding.customersRv.setLayoutManager(new LinearLayoutManager(requireContext()));

        MyViewModel viewModel = new ViewModelProvider(this).get(MyViewModel.class);
        LiveData<List<Customer>> customers;
        if (debtors) {
            customers = viewModel.getCustomersWithDebt();
            binding.emptyTv.setText(R.string.no_debtors);
        } else {
            customers = viewModel.getAllCustomers();
            binding.emptyTv.setText(R.string.no_customers);
        }

        customers.observe(getViewLifecycleOwner(), list -> {
            adapter.setCustomers(list);
            binding.emptyTv.setVisibility(list.isEmpty() ? View.VISIBLE : View.GONE);
        });
        return binding.getRoot();
    }
    @Override
    public void onEdit(Customer customer) {
        listener.onOpenFragment(CustomerFormFragment.newInstance(customer.getId()));
    }
}
