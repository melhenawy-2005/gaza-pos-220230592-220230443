package com.example.gazapos.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.example.gazapos.R;
import com.example.gazapos.adapters.MyViewPagerAdapter;
import com.example.gazapos.databinding.FragmentCustomersBinding;
import com.google.android.material.tabs.TabLayoutMediator;
import java.util.ArrayList;

public class CustomersFragment extends Fragment {

    private OnFragmentListener listener;

    public CustomersFragment() {
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        listener = (OnFragmentListener) context;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        FragmentCustomersBinding binding =
                FragmentCustomersBinding.inflate(inflater, container, false);
        requireActivity().setTitle(R.string.customers);

        ArrayList<String> tabs = new ArrayList<>();
        tabs.add(getString(R.string.all));
        tabs.add(getString(R.string.debtors));

        ArrayList<Fragment> fragments = new ArrayList<>();
        fragments.add(CustomersListFragment.newInstance(false));
        fragments.add(CustomersListFragment.newInstance(true));

        binding.customersVp.setAdapter(new MyViewPagerAdapter(this, fragments));
        new TabLayoutMediator(binding.customersTl, binding.customersVp,
                (tab, position) -> tab.setText(tabs.get(position))).attach();

        binding.addCustomerBt.setOnClickListener(v ->
                listener.onOpenFragment(PlaceholderFragment.newInstance(R.string.add_customer)));
        return binding.getRoot();
    }
}
