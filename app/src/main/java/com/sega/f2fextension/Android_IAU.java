package com.sega.f2fextension;

import com.sega.sonic4episode2.R;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class Android_IAU {
    public static final int REQUEST_CODE = 10001;
    public static final int STATE_HIDE_DIALOG = 1;
    public static final int STATE_OPEN_DIALOG = 0;
    static final int STRING_UPDATE_BTN = 216;
    static final int STRING_UPDATE_BTN_SKIP = 46;
    static final int STRING_UPDATE_MSG = 215;
    static final int STRING_UPDATE_TITLE = 214;
    public static final String TAG = "Android_IAU_Google";
    private ViewGroup mView = null;
    private ViewGroup mParentView = null;
    private TextView mTxtTitle = null;
    private TextView mTxtMsg = null;
    private int m_flag_show = -1;

    protected void onDestroy() {
    }

    protected void onResume() {
    }

    public static Android_IAU create(ViewGroup viewGroup, int r2) {
        Android_IAU android_IAU = new Android_IAU();
        if (android_IAU.onInit(viewGroup, r2)) {
            return android_IAU;
        }
        return null;
    }

    private boolean onInit(ViewGroup viewGroup, int r4) {
        if (this.m_flag_show == r4) {
            return false;
        }
        this.mParentView = viewGroup;
        this.m_flag_show = r4;
        this.mView = (ViewGroup) Android_Utils.getActivity().getLayoutInflater().inflate(R.layout.layout_in_app_update, this.mParentView, false);
        Android_Utils.getActivity().runOnUiThread(new Runnable() { // from class: com.sega.f2fextension.Android_IAU.1
            @Override // java.lang.Runnable
            public void run() {
                Android_IAU.this.mView.setDescendantFocusability(393216);
                if (Android_IAU.this.m_flag_show > 0) {
                    if (Android_Utils.addToMainView(Android_IAU.this.mParentView, Android_IAU.this.mView, 6)) {
                        Android_IAU.this.mView.setVisibility(0);
                        F2FAndroidJNI.jni_callback_SEGA_State(7);
                        F2FAndroidJNI.callbackStateIAU(0);
                    }
                } else {
                    Android_IAU.this.mView.setVisibility(8);
                }
                String strGETSTR = F2FAndroidJNI.GETSTR(Android_IAU.STRING_UPDATE_TITLE);
                String strReplace = F2FAndroidJNI.GETSTR(Android_IAU.STRING_UPDATE_MSG).replace("%s", Android_Utils.getAppName());
                String strGETSTR2 = F2FAndroidJNI.GETSTR(Android_IAU.STRING_UPDATE_BTN);
                String strGETSTR3 = F2FAndroidJNI.GETSTR(46);
                Android_IAU android_IAU = Android_IAU.this;
                android_IAU.mTxtTitle = (TextView) android_IAU.mView.findViewById(R.id.update_app_title);
                Android_IAU.this.mTxtTitle.setText(strGETSTR);
                Android_IAU android_IAU2 = Android_IAU.this;
                android_IAU2.mTxtMsg = (TextView) android_IAU2.mView.findViewById(R.id.update_app_body);
                Android_IAU.this.mTxtMsg.setText(strReplace);
                Button button = (Button) Android_IAU.this.mView.findViewById(R.id.update_app_btn);
                button.setText(strGETSTR2);
                button.setOnClickListener(new View.OnClickListener() { // from class: com.sega.f2fextension.Android_IAU.1.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        Android_Utils.getActivity().getIABMgr().openStore();
                    }
                });
                Button button2 = (Button) Android_IAU.this.mView.findViewById(R.id.update_app_skip_btn);
                button2.setText(strGETSTR3);
                button2.setOnClickListener(new View.OnClickListener() { // from class: com.sega.f2fextension.Android_IAU.1.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        Android_IAU.this.mView.setVisibility(8);
                        Android_IAU.this.mParentView.removeView(Android_IAU.this.mView);
                        F2FAndroidJNI.jni_callback_SEGA_State(8);
                        F2FAndroidJNI.callbackStateIAU(1);
                    }
                });
                if (Android_IAU.this.m_flag_show == 2) {
                    button2.setVisibility(0);
                } else {
                    button2.setVisibility(8);
                }
            }
        });
        return true;
    }

    protected void onTriggerIAU(int r2) {
        if (this.mView == null || this.m_flag_show == r2) {
            return;
        }
        this.m_flag_show = r2;
        Android_Utils.getActivity().runOnUiThread(new Runnable() { // from class: com.sega.f2fextension.Android_IAU.2
            @Override // java.lang.Runnable
            public void run() {
                if (Android_IAU.this.m_flag_show != 0 || Android_IAU.this.mView.getParent() == null) {
                    if (Android_IAU.this.m_flag_show != 1 || Android_IAU.this.mView.getParent() == null) {
                        if (Android_IAU.this.m_flag_show != 1 || Android_IAU.this.mView.getParent() != null) {
                            if (Android_IAU.this.m_flag_show != 2 || Android_IAU.this.mView.getParent() == null) {
                                if (Android_IAU.this.m_flag_show == 2 && Android_IAU.this.mView.getParent() == null) {
                                    Android_IAU.this.mView.setVisibility(8);
                                    Android_IAU.this.mParentView.removeView(Android_IAU.this.mView);
                                    F2FAndroidJNI.jni_callback_SEGA_State(8);
                                    F2FAndroidJNI.callbackStateIAU(1);
                                    ((Button) Android_IAU.this.mView.findViewById(R.id.update_app_skip_btn)).setVisibility(0);
                                    return;
                                }
                                return;
                            }
                            Button button = (Button) Android_IAU.this.mView.findViewById(R.id.update_app_skip_btn);
                            if (button.getVisibility() == 8) {
                                button.setVisibility(0);
                                return;
                            }
                            return;
                        }
                        Android_IAU.this.mView.setVisibility(8);
                        Android_IAU.this.mParentView.removeView(Android_IAU.this.mView);
                        F2FAndroidJNI.jni_callback_SEGA_State(8);
                        F2FAndroidJNI.callbackStateIAU(1);
                        ((Button) Android_IAU.this.mView.findViewById(R.id.update_app_skip_btn)).setVisibility(8);
                        return;
                    }
                    Button button2 = (Button) Android_IAU.this.mView.findViewById(R.id.update_app_skip_btn);
                    if (button2.getVisibility() != 8) {
                        button2.setVisibility(8);
                        return;
                    }
                    return;
                }
                Android_IAU.this.mView.setVisibility(8);
                Android_IAU.this.mParentView.removeView(Android_IAU.this.mView);
                F2FAndroidJNI.jni_callback_SEGA_State(8);
                F2FAndroidJNI.callbackStateIAU(1);
            }
        });
    }
}
