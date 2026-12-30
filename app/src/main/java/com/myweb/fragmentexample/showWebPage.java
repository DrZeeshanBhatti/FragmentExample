package com.myweb.fragmentexample;

import android.os.Bundle;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class showWebPage extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_show_web_page);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //create the WebView object
        WebView storypage = findViewById(R.id.myWebView);

        // create the settings page and read the default web settings on Android
        WebSettings webSetting = storypage.getSettings();

        //  use settings to set the browser layout to mobile view.
        webSetting.setUseWideViewPort(false);
        // Enable JavaScript (optional, but often needed)
        webSetting.setJavaScriptEnabled(true);

        //Enable default scroll bars
        storypage.setScrollBarStyle(View.SCROLLBARS_INSIDE_OVERLAY);

        //Load the html file in the WebView. The .html file must be in ‘assets folder’, under res directory
        // Note these is 3 backslahss ‘///’
        storypage.loadUrl("file:///android_asset/hello.html");

    }
}