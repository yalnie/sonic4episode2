package net.gogame;

import android.app.Activity;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mineloader.fox.FoxActivity_Core;
import com.sega.f2fextension.Android_Utils;
import com.sega.sonic4episode2.R;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes2.dex */
public class SegaLegalsPopup extends Activity {
    public static final int CaliforniaPrivacyPolicy = 25;
    private static final String LOG_TAG = "SegaAboutPopup";
    public static final int PrivacyPolicy = 22;
    public static final int TermOfUse = 23;
    public static final int YourPrivacyPolicy = 24;
    static Button btn_californiaprivacy;
    static Button btn_privacy;
    static Button btn_termofuse;
    static Button btn_yourprivacy;
    static RelativeLayout foreverView;
    static RelativeLayout mMainActivityLayout;
    private static FoxActivity_Core m_foxact;
    static int post;
    Button btn_back;
    boolean isGamepad;
    String termURL = "";
    String privacyURL = "";
    String yourPrivacyURL = "";
    String californiaPrivacyURL = "";
    int layoutID = 0;

    public static int getPost() {
        return post;
    }

    public static void setPost(int r0) {
        post = r0;
    }

    public boolean getUseGamepad() {
        return this.isGamepad;
    }

    public void setUseGamepad(boolean z) {
        this.isGamepad = z;
    }

    public SegaLegalsPopup(FoxActivity_Core foxActivity_Core) {
        m_foxact = foxActivity_Core;
    }

    public void initializeUI() {
        if (FoxActivity_Core.isTablet()) {
            this.layoutID = R.layout.sega_legals_popup_tablet;
        } else {
            this.layoutID = R.layout.sega_legals_popup;
        }
        mMainActivityLayout = FoxActivity_Core.GetInstance().getMainLayout();
        RelativeLayout relativeLayout = (RelativeLayout) FoxActivity_Core.GetInstance().getLayoutInflater().inflate(this.layoutID, (ViewGroup) mMainActivityLayout, false);
        foreverView = relativeLayout;
        mMainActivityLayout.addView(relativeLayout);
        this.termURL = m_foxact.FOX_GetSegaWebsite(23);
        this.privacyURL = m_foxact.FOX_GetSegaWebsite(22);
        this.yourPrivacyURL = m_foxact.FOX_GetSegaWebsite(24);
        this.californiaPrivacyURL = m_foxact.FOX_GetSegaWebsite(25);
        btn_termofuse = (Button) m_foxact.findViewById(R.id.btn_term_of_use);
        btn_privacy = (Button) m_foxact.findViewById(R.id.btn_privacy_policy);
        btn_yourprivacy = (Button) m_foxact.findViewById(R.id.btn_your_privacy);
        btn_californiaprivacy = (Button) m_foxact.findViewById(R.id.btn_california_privacy);
        this.btn_back = (Button) m_foxact.findViewById(R.id.btn_legal_back);
        btn_termofuse.setText(m_foxact.GET_STR(666));
        btn_privacy.setText(m_foxact.GET_STR(667));
        btn_yourprivacy.setText(m_foxact.GET_STR(101039).replace(IOUtils.LINE_SEPARATOR_UNIX, ""));
        btn_californiaprivacy.setText(m_foxact.GET_STR(101040).replace(IOUtils.LINE_SEPARATOR_UNIX, ""));
        this.btn_back.setText(m_foxact.GET_STR(149));
        float f = (Android_Utils.getLanguageCode().equals("fr") || Android_Utils.getLanguageCode().equals("es") || Android_Utils.getLanguageCode().equals("it")) ? 17 : 22;
        btn_termofuse.setTextSize(2, f);
        btn_privacy.setTextSize(2, f);
        btn_yourprivacy.setTextSize(2, f);
        btn_californiaprivacy.setTextSize(2, f);
        ((TextView) foreverView.findViewById(R.id.tv_title_legal)).setText(m_foxact.GET_STR(672));
        btn_termofuse.setOnClickListener(new View.OnClickListener() { // from class: net.gogame.SegaLegalsPopup.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SegaLegalsPopup.this.OpenURL(23);
            }
        });
        btn_privacy.setOnClickListener(new View.OnClickListener() { // from class: net.gogame.SegaLegalsPopup.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SegaLegalsPopup.this.OpenURL(22);
            }
        });
        btn_yourprivacy.setOnClickListener(new View.OnClickListener() { // from class: net.gogame.SegaLegalsPopup.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SegaLegalsPopup.this.OpenURL(24);
            }
        });
        btn_californiaprivacy.setOnClickListener(new View.OnClickListener() { // from class: net.gogame.SegaLegalsPopup.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SegaLegalsPopup.this.OpenURL(25);
            }
        });
        this.btn_back.setOnClickListener(new View.OnClickListener() { // from class: net.gogame.SegaLegalsPopup.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SegaLegalsPopup.this.ClosePopup();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OpenURL(int r3) {
        switch (r3) {
            case 22:
                Log.d(LOG_TAG, "open url : " + this.privacyURL);
                FoxActivity_Core.GetInstance().ShowWebView(1);
                break;
            case 23:
                Log.d(LOG_TAG, "open url : " + this.termURL);
                FoxActivity_Core.GetInstance().ShowWebView(0);
                break;
            case 24:
                Log.d(LOG_TAG, "open url : " + this.yourPrivacyURL);
                FoxActivity_Core.GetInstance().ShowWebView(2);
                break;
            case 25:
                Log.d(LOG_TAG, "open url : " + this.californiaPrivacyURL);
                FoxActivity_Core.GetInstance().ShowWebView(3);
                break;
        }
    }

    public static void OpenURLWebView(int r1) {
        if (r1 == 22) {
            FoxActivity_Core.GetInstance().ShowWebView(1);
        } else {
            if (r1 != 23) {
                return;
            }
            FoxActivity_Core.GetInstance().ShowWebView(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ClosePopup() {
        runOnUiThread(new Runnable() { // from class: net.gogame.SegaLegalsPopup.6
            @Override // java.lang.Runnable
            public void run() {
                SegaLegalsPopup.mMainActivityLayout.removeView(SegaLegalsPopup.foreverView);
            }
        });
        m_foxact.setStateMenuAbout();
    }

    public void OnBackKeyPressed() {
        ClosePopup();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        mMainActivityLayout.removeView(foreverView);
    }

    public static void ShowImageButton(int r0, boolean z) {
        switch (r0) {
            case 22:
                if (z) {
                    btn_privacy.setBackgroundResource(R.drawable.iap_base);
                } else {
                    btn_privacy.setBackgroundResource(R.drawable.iap_base_mod);
                }
                break;
            case 23:
                if (z) {
                    btn_termofuse.setBackgroundResource(R.drawable.iap_base);
                } else {
                    btn_termofuse.setBackgroundResource(R.drawable.iap_base_mod);
                }
                break;
            case 24:
                if (z) {
                    btn_yourprivacy.setBackgroundResource(R.drawable.iap_base);
                } else {
                    btn_yourprivacy.setBackgroundResource(R.drawable.iap_base_mod);
                }
                break;
            case 25:
                if (z) {
                    btn_californiaprivacy.setBackgroundResource(R.drawable.iap_base);
                } else {
                    btn_californiaprivacy.setBackgroundResource(R.drawable.iap_base_mod);
                }
                break;
        }
    }
}
