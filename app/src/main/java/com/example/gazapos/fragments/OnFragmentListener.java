package com.example.gazapos.fragments;

import androidx.fragment.app.Fragment;

public interface OnFragmentListener {
    void onOpenFragment(Fragment fragment);

    void onOpenTab(int itemId);
}
