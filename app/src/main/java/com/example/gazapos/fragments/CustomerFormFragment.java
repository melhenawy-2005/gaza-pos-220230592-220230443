package com.example.gazapos.fragments;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.example.gazapos.R;
import com.example.gazapos.databinding.FragmentCustomerFormBinding;
import com.example.gazapos.entities.Customer;
import com.example.gazapos.utils.Inputs;
import com.example.gazapos.viewmodels.MyViewModel;

public class CustomerFormFragment extends Fragment {

    private static final String ARG_ID = "id";

    private int id;
    private Customer customer;
    private FragmentCustomerFormBinding binding;
    private MyViewModel viewModel;

    private ActivityResultLauncher<Intent> contactLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                        readContact(result.getData().getData());
                    }
                }
            });

    private ActivityResultLauncher<String> permissionLauncher = registerForActivityResult(
            new ActivityResultContracts.RequestPermission(),
            new ActivityResultCallback<Boolean>() {
                @Override
                public void onActivityResult(Boolean granted) {
                    if (granted) {
                        openContacts();
                    } else {
                        Toast.makeText(requireContext(), R.string.contacts_denied, Toast.LENGTH_LONG).show();
                    }
                }
            });

    public CustomerFormFragment() {
    }

    public static CustomerFormFragment newInstance(int id) {
        Bundle args = new Bundle();
        args.putInt(ARG_ID, id);
        CustomerFormFragment fragment = new CustomerFormFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            id = getArguments().getInt(ARG_ID);
        }
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentCustomerFormBinding.inflate(inflater, container, false);
        viewModel = new ViewModelProvider(this).get(MyViewModel.class);

        if (id == 0) {
            requireActivity().setTitle(R.string.add_customer);
        } else {
            requireActivity().setTitle(R.string.edit_customer);
            loadCustomer(savedInstanceState == null);
        }

        binding.importBt.setOnClickListener(v ->
                permissionLauncher.launch(Manifest.permission.READ_CONTACTS));
        binding.saveBt.setOnClickListener(v -> save());
        return binding.getRoot();
    }

    private void loadCustomer(boolean firstTime) {
        viewModel.getCustomerById(id).observe(getViewLifecycleOwner(), c -> {
            if (firstTime && customer == null) {
                binding.nameEt.setText(c.getName());
                binding.phoneEt.setText(c.getPhone());
                binding.notesEt.setText(c.getNotes());
            }
            customer = c;
        });
    }

    private void save() {
        String name = Inputs.required(binding.nameEt);
        if (name == null) {
            return;
        }
        String phone = Inputs.required(binding.phoneEt);
        if (phone == null) {
            return;
        }
        if (!phone.matches("05[69][0-9]{7}")) {
            Inputs.showError(binding.phoneEt, R.string.invalid_phone);
            return;
        }
        String notes = Inputs.text(binding.notesEt);

        if (id == 0) {
            viewModel.insertCustomer(new Customer(name, phone, notes, 0, null));
        } else if (customer != null) {
            customer.setName(name);
            customer.setPhone(phone);
            customer.setNotes(notes);
            viewModel.updateCustomer(customer);
        }
        binding.saveBt.setEnabled(false);
        getParentFragmentManager().popBackStack();
    }

    private void openContacts() {
        contactLauncher.launch(new Intent(Intent.ACTION_PICK, ContactsContract.CommonDataKinds.Phone.CONTENT_URI));
    }

    private void readContact(Uri uri) {
        String[] columns = {ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME, ContactsContract.CommonDataKinds.Phone.NUMBER};
        Cursor cursor = requireContext().getContentResolver()
                .query(uri, columns, null, null, null);
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                binding.nameEt.setText(cursor.getString(0));
                binding.phoneEt.setText(localPhone(cursor.getString(1)));
            }
            cursor.close();
        }
    }

    private String localPhone(String phone) {
        String digits = phone.replaceAll("[^0-9]", "");
        if (digits.length() > 9) {
            return "0" + digits.substring(digits.length() - 9);
        }
        return digits;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
