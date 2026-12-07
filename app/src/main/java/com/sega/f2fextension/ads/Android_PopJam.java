package com.sega.f2fextension.ads;

import android.app.Activity;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.sega.RESULT;
import com.sega.f2fextension.Android_Age;
import com.sega.f2fextension.Android_IAB;
import com.sega.f2fextension.Android_Utils;
import com.sega.f2fextension.F2FAndroidJNI;
import com.sega.sonic4episode2.R;
import com.sega.f2fextension.utils.F2F_Func;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Android_PopJam {
    public static final int POPJAM_BUTTON_APPEAR = 10;
    public static final int POPJAM_BUTTON_CLICK = 9;
    public static final int POPJAM_BUTTON_DISAPPEAR = 11;
    public static final int POPJAM_FULLY_HIDE = 3;
    public static final int POPJAM_FULLY_SHOW = 2;
    public static final int POPJAM_HIDE = 0;
    public static final int POPJAM_INIT = 5;
    public static final int POPJAM_INIT_VIEW = 4;
    public static final int POPJAM_RULE_SHOW_BANNER_IAP = 1;
    public static final int POPJAM_RULE_SHOW_BANNER_NO_IAP = 0;
    public static final int POPJAM_SHOW = 1;
    public static final int POPJAM_VIDEO_FEED_ENTER_FULLSCREEN = 7;
    public static final int POPJAM_VIDEO_FEED_EXIT_FULLSCREEN = 8;
    public static final int POPJAM_WEBVIEW_LOADED = 6;
    public static final int POSITION_BOTTOM_LEFT = 2;
    public static final int POSITION_BOTTOM_RIGHT = 3;
    public static final int POSITION_DONT_USE = -2;
    public static final int POSITION_TOP_LEFT = 0;
    public static final int POSITION_TOP_RIGHT = 1;
    public static final int POSITION_UNKNOWN = -1;
    private static int mButtonPosition = -2;
    private static int mRuleBannerPopJam = 1;
    private static int mTypeBannerPopJam = -1;
    private static String mVideoFeedUrl = "";
    private Activity mActivity;
    private ViewGroup mButtonPopJam;
    private ViewGroup mLayoutPopJam;
    private RelativeLayout mMainLayout;

    public static RESULT setPosition(int r0) {
        mButtonPosition = r0;
        return RESULT.S_OK;
    }

    public static int getPosition() {
        return mButtonPosition;
    }

    public static int getTypeBannerPopJam() {
        return mTypeBannerPopJam;
    }

    public static void setTypeBannerPopJam(int r0) {
        mTypeBannerPopJam = r0;
    }

    public static void setRuleBannerPopJam(int r0) {
        mRuleBannerPopJam = r0;
    }

    public static boolean canShowPopJamBanner(int r2) {
        if (r2 != mTypeBannerPopJam || Android_Age.isEnoughAge()) {
            return false;
        }
        int r3 = mRuleBannerPopJam;
        return (r3 != 1 && r3 == 0 && Android_IAB.stateUserRemoveAds() == 1) ? false : true;
    }

    protected static String getVideoFeedUrl() {
        if (mVideoFeedUrl.isEmpty()) {
            mVideoFeedUrl = F2FAndroidJNI.getPopJamVideoFeedUrl();
        }
        return mVideoFeedUrl;
    }

    private int getPositionID() {
        int r0 = mButtonPosition;
        if (r0 == 0) {
            return R.id.top_left_position;
        }
        if (r0 == 1) {
            return R.id.top_right_position;
        }
        if (r0 == 2) {
            return R.id.bottom_left_position;
        }
        return R.id.bottom_right_position;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00bb  */
    public Android_PopJam(Activity activity, RelativeLayout relativeLayout) {
        int r9;
        int r4;
        this.mLayoutPopJam = null;
        this.mButtonPopJam = null;
        this.mActivity = activity;
        this.mMainLayout = relativeLayout;
        int popJamMainLayout = Android_Utils.getActivity().getPopJamMainLayout();
        int popJamButtonLayout = Android_Utils.getActivity().getPopJamButtonLayout();
        LayoutInflater layoutInflater = (LayoutInflater) Android_Utils.getActivity().getSystemService("layout_inflater");
        if (popJamMainLayout >= 0 && popJamButtonLayout >= 0) {
            ViewGroup viewGroup = (ViewGroup) this.mActivity.getLayoutInflater().inflate(popJamMainLayout, (ViewGroup) this.mMainLayout, false);
            this.mLayoutPopJam = viewGroup;
            this.mButtonPopJam = (ViewGroup) viewGroup.findViewById(popJamButtonLayout);
        } else if (mButtonPosition > -1) {
            ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(R.layout.popjam_button_default_layout, (ViewGroup) null);
            this.mLayoutPopJam = viewGroup2;
            this.mButtonPopJam = (ViewGroup) viewGroup2.findViewById(getPositionID());
        }
        ViewGroup viewGroup3 = this.mLayoutPopJam;
        if (viewGroup3 != null) {
            viewGroup3.setDescendantFocusability(393216);
        }
        ViewGroup viewGroup4 = this.mButtonPopJam;
        if (viewGroup4 != null) {
            viewGroup4.setDescendantFocusability(393216);
            View viewInflate = layoutInflater.inflate(R.layout.button_popjam, (ViewGroup) null);
            if (Build.VERSION.SDK_INT <= 23) {
                int r10 = Android_Utils.convertDpToPixel(20.0f);
                int r0 = mButtonPosition;
                r4 = -40;
                if (r0 == 0 || r0 == 1) {
                    ((RelativeLayout) this.mButtonPopJam).setGravity(48);
                    if (Build.VERSION.SDK_INT <= 22) {
                        r4 = (int) ((-r10) * 2.5f);
                        r9 = -40;
                    } else {
                        r9 = 10;
                        r4 = 10;
                    }
                } else {
                    ((RelativeLayout) this.mButtonPopJam).setGravity(80);
                    if (Build.VERSION.SDK_INT <= 22) {
                        r9 = (int) ((-r10) * 2.5f);
                    } else {
                        r9 = 10;
                        r4 = 10;
                    }
                }
            } else {
                r9 = 10;
                r4 = 10;
            }
            viewInflate.setPadding(((int) Android_Utils.convertPixelsToDp(Android_Utils.getDisplayCutout(Android_Utils.SAFE_AREA_LEFT))) + 10, r4, 10, r9);
            this.mButtonPopJam.setClipChildren(false);
            this.mButtonPopJam.addView(viewInflate);
            viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.sega.f2fextension.ads.Android_PopJam.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Android_PopJam.this.onOpenPopJam();
                }
            });
            if (Build.VERSION.SDK_INT <= 22) {
                viewInflate.setScaleX(0.6f);
                viewInflate.setScaleY(0.6f);
            }
        }
        F2FAndroidJNI.callbackPopJam(5);
    }

    public RESULT setVisiblePopJam(boolean z) {
        if (!z) {
            return onClosePopJam();
        }
        return RESULT.S_OK;
    }

    public RESULT setVisibleButton(boolean z) {
        if (mButtonPosition <= -1) {
            return RESULT.S_NOT_EXIST;
        }
        if (this.mLayoutPopJam == null) {
            return RESULT.S_NULL_POINTER;
        }
        if (Android_Age.isEnoughAge()) {
            return RESULT.S_FAILED;
        }
        HashMap map = new HashMap();
        map.put("IS_VISIBLE", Boolean.valueOf(z));
        Android_Utils.runOnUiThread(map, new F2F_Func<Map<String, Object>, Void>() { // from class: com.sega.f2fextension.ads.Android_PopJam.2
            @Override // com.sega.f2fextension.utils.F2F_Func
            public Void call(Map<String, Object> map2) {
                try {
                    boolean zBooleanValue = ((Boolean) map2.get("IS_VISIBLE")).booleanValue();
                    if ((Android_PopJam.this.mLayoutPopJam.getParent() == null && !Android_Utils.addToMainView(Android_PopJam.this.mMainLayout, Android_PopJam.this.mLayoutPopJam, 8)) || Android_PopJam.this.mLayoutPopJam == null) {
                        return null;
                    }
                    if (zBooleanValue) {
                        F2FAndroidJNI.callbackPopJam(10);
                        Android_PopJam.this.mLayoutPopJam.setVisibility(0);
                    } else {
                        F2FAndroidJNI.callbackPopJam(11);
                        Android_PopJam.this.mLayoutPopJam.setVisibility(8);
                    }
                    return null;
                } catch (NullPointerException unused) {
                    return null;
                }
            }
        });
        return RESULT.S_OK;
    }

    public RESULT isButtonVisible() {
        ViewGroup viewGroup = this.mLayoutPopJam;
        if (viewGroup == null) {
            return RESULT.S_FAILED;
        }
        if (viewGroup.getVisibility() == 0) {
            return RESULT.S_OK;
        }
        return RESULT.S_FAILED;
    }

    public RESULT onOpenPopJam() {
        F2FAndroidJNI.callbackPopJam(9);
        Android_PopJam_Activity.openPopJamActivity(this.mActivity);
        return RESULT.S_OK;
    }

    public RESULT onClosePopJam() {
        if (Android_PopJam_Activity.isPopJamViewFullyVisible() && Android_PopJam_Activity.getPopJamActivity() != null) {
            Android_PopJam_Activity.getPopJamActivity().onBackPressed();
        }
        return RESULT.S_OK;
    }
}
