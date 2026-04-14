package com.example.implicitintentsreceiver;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Get the Intent that started this Activity
        Intent intent = getIntent();
        Uri uri = intent.getData();

        if (uri != null) {
            WebView webView = findViewById(R.id.webview);
            webView.setWebViewClient(new WebViewClient());
            webView.loadUrl(uri.toString());
        }
    }
}