package com.example.gazapos;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.example.gazapos.activities.BaseActivity;
import com.example.gazapos.databinding.ActivityMainBinding;
import com.example.gazapos.fragments.CustomersFragment;
import com.example.gazapos.fragments.CategoriesFragment;
import com.example.gazapos.fragments.OnFragmentListener;
import com.example.gazapos.fragments.PlaceholderFragment;
import com.example.gazapos.fragments.ProductsFragment;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends BaseActivity
        implements NavigationView.OnNavigationItemSelectedListener, OnFragmentListener {

    private static final String CURRENT_ITEM = "currentItem";

    private ActivityMainBinding binding;
    private ActionBarDrawerToggle toggle;
    private int currentItem = R.id.homeItem;
    private boolean typing;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        WindowCompat.getInsetsController(getWindow(), binding.getRoot())
                .setAppearanceLightStatusBars(false);
        setInsets();

        setSupportActionBar(binding.toolBar);
        setToggle();
        setBackButton();

        binding.bottomNavigationView.setOnItemSelectedListener(this::openMainScreen);
        binding.saleBt.setOnClickListener(v ->
                binding.bottomNavigationView.setSelectedItemId(R.id.saleItem));
        binding.notificationsBt.setOnClickListener(v ->
                onOpenFragment(PlaceholderFragment.newInstance(R.string.notifications)));
        binding.navigationView.setNavigationItemSelectedListener(this);

        if (savedInstanceState == null) {
            binding.bottomNavigationView.setSelectedItemId(R.id.homeItem);
        }
    }

    private void setInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.mainLayout, (v, insets) -> {
            Insets bars = insets.getInsets(
                    WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.ime());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            typing = insets.isVisible(WindowInsetsCompat.Type.ime());
            updateBars();
            return WindowInsetsCompat.CONSUMED;
        });
    }

    private void setToggle() {
        toggle = new ActionBarDrawerToggle(this, binding.drawerLayout, binding.toolBar,
                R.string.drawer_open, R.string.drawer_close);
        toggle.setHomeAsUpIndicator(R.drawable.ic_back);
        toggle.setToolbarNavigationClickListener(v ->
                getOnBackPressedDispatcher().onBackPressed());
        binding.drawerLayout.addDrawerListener(toggle);
        getSupportFragmentManager().addOnBackStackChangedListener(this::updateBars);
    }

    private void updateBars() {
        boolean tab = getSupportFragmentManager().getBackStackEntryCount() == 0
                && binding.bottomNavigationView.getMenu().findItem(currentItem) != null;
        boolean home = tab && currentItem == R.id.homeItem;

        binding.bottomNavigationView.setVisibility(tab && !typing ? View.VISIBLE : View.GONE);
        binding.notificationsBt.setVisibility(home ? View.VISIBLE : View.GONE);

        int textColor = ContextCompat.getColor(this, home ? R.color.surface_white : R.color.primary_navy);
        binding.toolBar.setBackgroundResource(home ? R.color.primary_navy : R.color.background_light);
        binding.toolBar.setTitleTextColor(textColor);
        toggle.getDrawerArrowDrawable().setColor(textColor);

        toggle.setDrawerIndicatorEnabled(tab);
        toggle.syncState();
        if (!tab) {
            binding.toolBar.setNavigationContentDescription(R.string.back);
        }
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        binding.drawerLayout.closeDrawer(GravityCompat.START);
        return openMainScreen(item);
    }

    @Override
    public void onOpenTab(int itemId) {
        binding.bottomNavigationView.setSelectedItemId(itemId);
    }

    @Override
    public void onOpenFragment(Fragment fragment) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragmentsContainer, fragment)
                .addToBackStack(null)
                .commit();
    }

    private void setBackButton() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                FragmentManager manager = getSupportFragmentManager();
                if (binding.drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    binding.drawerLayout.closeDrawer(GravityCompat.START);
                } else if (manager.getBackStackEntryCount() > 0) {
                    manager.popBackStack();
                } else if (currentItem != R.id.homeItem) {
                    binding.bottomNavigationView.setSelectedItemId(R.id.homeItem);
                } else {
                    finish();
                }
            }
        });
    }

    private boolean openMainScreen(MenuItem item) {
        currentItem = item.getItemId();
        FragmentManager manager = getSupportFragmentManager();
        manager.popBackStack(null, FragmentManager.POP_BACK_STACK_INCLUSIVE);
        manager.beginTransaction()
                .replace(R.id.fragmentsContainer, createScreen(currentItem))
                .commit();
        checkCurrentItem();
        return true;
    }

    private Fragment createScreen(int id) {
        if (id == R.id.homeItem) {
            return PlaceholderFragment.newInstance(R.string.dashboard);
        }
        if (id == R.id.productsItem) {
            return new ProductsFragment();
        }
        if (id == R.id.categoriesItem) {
            return new CategoriesFragment();
        }
        if (id == R.id.saleItem) {
            return PlaceholderFragment.newInstance(R.string.new_sale);
        }
        if (id == R.id.customersItem) {
            return new CustomersFragment();
        }
        if (id == R.id.invoicesItem) {
            return PlaceholderFragment.newInstance(R.string.invoices);
        }
        if (id == R.id.reportsItem) {
            return PlaceholderFragment.newInstance(R.string.reports);
        }
        return PlaceholderFragment.newInstance(R.string.settings);
    }

    private void checkCurrentItem() {
        checkIn(binding.bottomNavigationView.getMenu());
        checkIn(binding.navigationView.getMenu());
        binding.saleBt.setSelected(currentItem == R.id.saleItem);
        updateBars();
    }

    private void checkIn(Menu menu) {
        menu.setGroupCheckable(Menu.NONE, true, false);
        for (int i = 0; i < menu.size(); i++) {
            MenuItem item = menu.getItem(i);
            item.setChecked(item.getItemId() == currentItem);
        }
        menu.setGroupCheckable(Menu.NONE, true, true);
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(CURRENT_ITEM, currentItem);
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        currentItem = savedInstanceState.getInt(CURRENT_ITEM);
        checkCurrentItem();
    }
}
