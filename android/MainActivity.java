package com.x2v0.nsvcago;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import java.io.File;

public class MainActivity extends Activity {
    private static final String TAG = "nsvca-go";
    private static final String ADDR = "127.0.0.1:7789";
    private WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        startGoServer();

        webView = new WebView(this);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.setWebViewClient(new WebViewClient());
        setContentView(webView);

        webView.loadUrl("http://" + ADDR + "/");
    }

    private void startGoServer() {
        try {
            String libDir = getApplicationInfo().nativeLibraryDir;
            File bin = new File(libDir, "libnsvca-server.so");
            if (!bin.exists()) {
                Log.e(TAG, "server binary not found: " + bin);
                return;
            }
            Process p = Runtime.getRuntime().exec(new String[]{
                    bin.getAbsolutePath(),
                    "-addr", ADDR
            });
            Log.i(TAG, "started go server: " + bin.getAbsolutePath());
        } catch (Exception e) {
            Log.e(TAG, "failed to start go server", e);
        }
    }
}
