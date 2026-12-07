package com.sega.f2fextension;

import com.sega.sonic4episode2.R;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import androidx.core.net.MailTo;

/* JADX INFO: loaded from: classes.dex */
public class Android_WebView extends Activity {
    private Button buttonBack;
    private Button buttonClose;
    private Button buttonForward;
    private WebView webView;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
        setSystemUiVisibilityImmersive(this);
        setContentView(R.layout.webview);
        String stringExtra = getIntent().getStringExtra("URL");
        WebView webView = (WebView) findViewById(R.id.webView1);
        this.webView = webView;
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setBuiltInZoomControls(true);
        this.webView.setWebViewClient(new WebViewClient() { // from class: com.sega.f2fextension.Android_WebView.1
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                if (str.startsWith(MailTo.MAILTO_SCHEME)) {
                    Android_WebView.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                    return true;
                }
                return super.shouldOverrideUrlLoading(webView2, str);
            }
        });
        this.webView.loadUrl(stringExtra);
        this.buttonClose = (Button) findViewById(R.id.button_close);
        this.buttonBack = (Button) findViewById(R.id.button_back);
        this.buttonForward = (Button) findViewById(R.id.button_forward);
        this.buttonClose.setOnClickListener(new View.OnClickListener() { // from class: com.sega.f2fextension.Android_WebView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Android_WebView.this.finish();
            }
        });
        this.buttonBack.setOnClickListener(new View.OnClickListener() { // from class: com.sega.f2fextension.Android_WebView.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (Android_WebView.this.webView.canGoBack()) {
                    Android_WebView.this.webView.goBack();
                }
            }
        });
        this.buttonForward.setOnClickListener(new View.OnClickListener() { // from class: com.sega.f2fextension.Android_WebView.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (Android_WebView.this.webView.canGoForward()) {
                    Android_WebView.this.webView.goForward();
                }
            }
        });
    }

    public static void setSystemUiVisibilityImmersive(Activity activity) {
        if (Integer.valueOf(Build.VERSION.SDK).intValue() >= 19) {
            activity.getWindow().getDecorView().setSystemUiVisibility(activity.getWindow().getDecorView().getSystemUiVisibility() | 4102);
            final int systemUiVisibility = activity.getWindow().getDecorView().getSystemUiVisibility() | 4102;
            final View decorView = activity.getWindow().getDecorView();
            decorView.setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.sega.f2fextension.Android_WebView.5
                @Override // android.view.View.OnSystemUiVisibilityChangeListener
                public void onSystemUiVisibilityChange(int r2) {
                    if ((r2 & 4) == 0) {
                        Log.d("CTT", "Visibility 0");
                        decorView.setSystemUiVisibility(systemUiVisibility);
                    } else {
                        Log.d("CTT", "Visibility 1");
                    }
                }
            });
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int r4, KeyEvent keyEvent) {
        if (r4 == 19) {
            WebView webView = this.webView;
            webView.scrollTo(webView.getScrollX(), this.webView.getScrollY() - 20);
            return true;
        }
        if (r4 == 20) {
            WebView webView2 = this.webView;
            webView2.scrollTo(webView2.getScrollX(), this.webView.getScrollY() + 20);
            return true;
        }
        return super.onKeyDown(r4, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int r2, KeyEvent keyEvent) {
        if (r2 == 4 || r2 == 9 || r2 == 39 || r2 == 97) {
            finish();
            return true;
        }
        return super.onKeyUp(r2, keyEvent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.webView.canGoBack()) {
            this.webView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
