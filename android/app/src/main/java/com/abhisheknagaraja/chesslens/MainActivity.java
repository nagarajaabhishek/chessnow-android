package com.abhisheknagaraja.chesslens;

import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.webkit.WebView;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatDelegate;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {

    static {
        // ChessNow is always dark: light status bar icons, dark system dialogs
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // The manifest keeps phones upright; tablets can be turned
        if (getResources().getConfiguration().smallestScreenWidthDp >= 600)
            setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_FULL_USER);
        // Back button and gesture: static/js/android-back.js answers true when it
        // closed a sheet or changed screen. Pages without that script (such as Compare) go
        // back in the web view. Otherwise leave the app, still running.
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                WebView page = getBridge().getWebView();
                page.evaluateJavascript(
                    "window.handleAndroidBack ? !!window.handleAndroidBack() : null",
                    handled -> {
                        if ("true".equals(handled)) return;
                        if ("null".equals(handled) && page.canGoBack()) page.goBack();
                        else moveTaskToBack(true);
                    }
                );
            }
        });
    }
}
