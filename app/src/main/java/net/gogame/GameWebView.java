package net.gogame;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.sega.sonic4episode2.R;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class GameWebView extends Activity {
    private static final int PRIVACY_POLICY = 1;
    private static final int TERM_OF_USE = 0;
    boolean isloadURL = false;
    private WebView webView;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        setContentView(R.layout.gamewebview);
        Intent intent = getIntent();
        WebView webView = (WebView) findViewById(R.id.android_web_view);
        this.webView = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.webView.getSettings().setJavaScriptEnabled(true);
        this.webView.setWebViewClient(new WebViewClient() { // from class: net.gogame.GameWebView.1
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView2, String str2) {
                return str2 != null;
            }
        });
        String language = Locale.getDefault().getLanguage();
        int intExtra = intent.getIntExtra("IDURL", 0);
        if (intExtra == 0) {
            if (language.startsWith("fr")) {
                str = "file:///android_asset/Legal/Term_FR.html";
            } else {
                str = "file:///android_asset/Legal/Term_US.html";
            }
        } else if (intExtra == 1) {
            if (language.startsWith("fr")) {
                str = "file:///android_asset/Legal/Privacy_FR.html";
            } else {
                str = "file:///android_asset/Legal/Privacy_US.html";
            }
        } else {
            Log.e("GameWebview", "show weview id fail->>>>> " + intExtra);
            str = "file:///android_asset/Privacy_US.html";
        }
        ShowUrl(str);
    }

    void ShowUrl(String str) {
        this.webView.loadUrl(str);
    }

    private void loadWebView(WebView webView, String str) {
        try {
            WebViewClient webViewClient = new WebViewClient() { // from class: net.gogame.GameWebView.3
                @Override // android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView webView2, String str2) {
                    return !str2.contains("");
                }
            };
            webView.getSettings().setJavaScriptEnabled(true);
            webView.getSettings().setSupportZoom(true);
            webView.getSettings().setBuiltInZoomControls(true);
            webView.setWebViewClient(webViewClient);
            webView.loadDataWithBaseURL("", str, "text/html", "UTF-8", "");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    String getLanguageDevice() {
        return Locale.getDefault().getDisplayLanguage();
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
}
