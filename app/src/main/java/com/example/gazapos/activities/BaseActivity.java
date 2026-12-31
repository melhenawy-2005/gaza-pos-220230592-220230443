package com.example.gazapos.activities;

import android.content.Context;
import android.content.res.Configuration;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public abstract class BaseActivity extends AppCompatActivity {

    private static final Locale APP_LOCALE = Locale.forLanguageTag("ar-u-nu-latn");

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(newBase);
        Configuration config = new Configuration();
        config.fontScale = 0;
        config.setLocale(APP_LOCALE);
        applyOverrideConfiguration(config);
    }
}
