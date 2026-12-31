package com.example.gazapos.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.gazapos.databinding.FragmentPlaceholderBinding;

public class PlaceholderFragment extends Fragment {

    private static final String ARG_TITLE = "title";

    private int title;

    public PlaceholderFragment() {
    }

    public static PlaceholderFragment newInstance(int title) {
        Bundle args = new Bundle();
        args.putInt(ARG_TITLE, title);
        PlaceholderFragment fragment = new PlaceholderFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            title = getArguments().getInt(ARG_TITLE);
        }
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        FragmentPlaceholderBinding binding = FragmentPlaceholderBinding.inflate(inflater, container, false);
        requireActivity().setTitle(title);
        return binding.getRoot();
    }
}
