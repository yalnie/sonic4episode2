package com.sega.f2fextension;

import com.sega.sonic4episode2.R;

import android.app.Activity;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.VideoView;

/* JADX INFO: loaded from: classes.dex */
public class Android_IntroVideo extends Activity {
    static final String TAG = "Android_IntroVideo";
    private static int mCurrentTimePause = -1;
    private static VideoView mVideoView;
    private static boolean mbIsVideoFinish;
    public static boolean sb_isFocus;
    private String mIntroVideo = "android.resource://com.sega.vtc/raw/sega_720";
    private boolean mIsPausing;

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyLongPress(int r1, KeyEvent keyEvent) {
        return (r1 == 82 || r1 == 27) ? false : true;
    }

    void DBG(String str) {
        Log.v(TAG, str);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        DBG("****************onCreate()");
        super.onCreate(bundle);
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
        setSystemUiVisibilityImmersive(this);
        setContentView(R.layout.videoview);
        initializeVideo();
        sb_isFocus = true;
    }

    public static void setSystemUiVisibilityImmersive(Activity activity) {
        if (Integer.valueOf(Build.VERSION.SDK).intValue() >= 19) {
            activity.getWindow().getDecorView().setSystemUiVisibility(activity.getWindow().getDecorView().getSystemUiVisibility() | 4102);
            final int systemUiVisibility = activity.getWindow().getDecorView().getSystemUiVisibility() | 4102;
            final View decorView = activity.getWindow().getDecorView();
            decorView.setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.sega.f2fextension.Android_IntroVideo.1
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
    public boolean onKeyUp(int r2, KeyEvent keyEvent) {
        if (r2 == 84) {
            return true;
        }
        if (r2 == 24 || r2 == 25 || r2 == 27) {
            return false;
        }
        return super.onKeyUp(r2, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int r3, KeyEvent keyEvent) {
        if (r3 == 82 || r3 == 84) {
            return true;
        }
        if (r3 == 24 || r3 == 25 || r3 == 27) {
            return false;
        }
        if (r3 == 4) {
            startActivity(new Intent("android.intent.action.MAIN").addCategory("android.intent.category.HOME"));
            return true;
        }
        return super.onKeyDown(r3, keyEvent);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        DBG("****************onDestroy()");
        super.onDestroy();
        if (!mbIsVideoFinish) {
            startActivity(new Intent(this, (Class<?>) Android_IntroVideo.class));
        } else {
            StartGame();
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        DBG("****************onPause()");
        pauseVideo();
        super.onPause();
    }

    @Override // android.app.Activity
    protected void onResume() {
        DBG("****************onResume()");
        super.onResume();
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        playVideo();
        F2FAndroidJNI.jni_callback_SEGA_State(0);
    }

    @Override // android.app.Activity
    protected void onStop() {
        DBG("****************onStop()");
        super.onStop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void StartGame() {
        DBG("**************** StartGame()");
        mbIsVideoFinish = true;
        finishVideo();
        F2FAndroidJNI.jni_callback_SEGA_State(1);
    }

    private void finishVideo() {
        stopVideo();
        finish();
    }

    private void playVideo() {
        mbIsVideoFinish = false;
        if (mVideoView == null) {
            initializeVideo();
        }
        if (this.mIsPausing) {
            mVideoView.start();
            int r1 = mCurrentTimePause;
            if (r1 >= 0) {
                mVideoView.seekTo(r1);
                mCurrentTimePause = -1;
            }
            mVideoView.requestFocus();
            this.mIsPausing = false;
        }
    }

    private void stopVideo() {
        VideoView videoView = mVideoView;
        if (videoView != null) {
            videoView.stopPlayback();
            mVideoView = null;
        }
    }

    private void pauseVideo() {
        VideoView videoView;
        if (this.mIsPausing || (videoView = mVideoView) == null) {
            return;
        }
        try {
            mCurrentTimePause = videoView.getCurrentPosition();
            if (mVideoView.canPause()) {
                mVideoView.pause();
            } else {
                mVideoView.stopPlayback();
                mVideoView = null;
            }
        } catch (Exception unused) {
        }
        this.mIsPausing = true;
    }

    private void initializeVideo() {
        if (isVideoCompleted() == 1) {
            StartGame();
            return;
        }
        mbIsVideoFinish = false;
        this.mIsPausing = true;
        try {
            VideoView videoView = (VideoView) findViewById(R.id.surface_view);
            mVideoView = videoView;
            videoView.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.sega.f2fextension.Android_IntroVideo.2
                @Override // android.media.MediaPlayer.OnCompletionListener
                public void onCompletion(MediaPlayer mediaPlayer) {
                    Android_IntroVideo.this.DBG("****************onCompletion()");
                    Android_IntroVideo.this.StartGame();
                }
            });
            mVideoView.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.sega.f2fextension.Android_IntroVideo.3
                @Override // android.media.MediaPlayer.OnErrorListener
                public boolean onError(MediaPlayer mediaPlayer, int r4, int r5) {
                    Android_IntroVideo.this.DBG("****************setOnErrorListener() what = " + r4 + " extra = " + r5);
                    Android_IntroVideo.this.StartGame();
                    return true;
                }
            });
            mVideoView.setVideoURI(Uri.parse("android.resource://" + getPackageName() + "/raw/sega_720"));
        } catch (Exception e) {
            DBG("error: " + e.getMessage());
            VideoView videoView2 = mVideoView;
            if (videoView2 != null) {
                videoView2.stopPlayback();
                mVideoView = null;
                StartGame();
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        if (z) {
            if (!mbIsVideoFinish) {
                playVideo();
            }
        } else {
            pauseVideo();
        }
        sb_isFocus = z;
    }

    public static int isVideoCompleted() {
        return mbIsVideoFinish ? 1 : 0;
    }
}
