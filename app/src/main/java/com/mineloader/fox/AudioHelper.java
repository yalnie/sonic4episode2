package com.mineloader.fox;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.res.AssetFileDescriptor;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.media.SoundPool;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import com.loopj.android.http.AsyncHttpClient;
import cz.msebera.android.httpclient.client.config.CookieSpecs;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class AudioHelper {
    private static final boolean DBG_Audio = true;
    private static final int SOUND_MUSICBGM_MAX = 5;
    private static final int SOUND_MUSICSE_MAX = 1;
    private static final int SOUND_MUSIC_MAX = 6;
    private static final int SOUND_SE_MAX = 16;
    private static final String TAG = "AudioHelper";
    private static AudioHelper instance;
    private SoundPool Sounds;
    private Thread buildSpThread;
    private HashMap<String, soundCueInfo> g_bgmList;
    private HashMap<String, sndFile_ID> g_sfxFile_SndIdList;
    private HashMap<String, soundCueInfo> g_sfxList;
    foxJniLib.foxEventHandler m_exfoxEvtHandler;
    private inPlaySeInfo[] m_inPlaySeList;
    private FoxActivity_Core context = null;
    private boolean dbg_DisableSound = false;
    private String currentSp = "";
    private SoundPool.OnLoadCompleteListener seLoadCompleteListener = new SoundPool.OnLoadCompleteListener() { // from class: com.mineloader.fox.AudioHelper.1
        @Override // android.media.SoundPool.OnLoadCompleteListener
        public void onLoadComplete(SoundPool soundPool, int r4, int r5) {
            Iterator it = AudioHelper.this.g_sfxFile_SndIdList.entrySet().iterator();
            while (it.hasNext()) {
                sndFile_ID r0 = (sndFile_ID) ((Map.Entry) it.next()).getValue();
                if (r0.SoundID == r4) {
                    r0.loadStates = r5;
                }
            }
            if (r5 != 0) {
                Log.e("SE", "Load error for id" + r4);
            }
        }
    };
    public GSS_SCB_Info[] m_ScbInfoArray = new GSS_SCB_Info[6];

    private void myExitEp1Upsell() {
    }

    public void CallCloseMoreGames() {
    }

    public void CallEp1UpShell() {
    }

    public void CallMoreGames() {
    }

    public void CallSegaIdLogin(int r1) {
    }

    public void SetAdsShow(boolean z) {
    }

    public void asyncBuildBgmData(String str) {
    }

    public void buildBgmData(String str) {
    }

    private final class inPlaySeInfo {
        public int streamId0;
        public int streamId1;
        public float vol0;
        public float vol1;

        private inPlaySeInfo() {
            this.streamId0 = 0;
            this.streamId1 = 0;
        }

        public void AddNewStreamId(int r2, float f) {
            if (this.streamId0 == 0) {
                this.streamId0 = r2;
                this.vol0 = f;
            } else if (this.streamId1 == 0) {
                this.streamId1 = r2;
                this.vol1 = f;
            } else {
                Log.e(AudioHelper.TAG, "too much stream id in one se!");
            }
        }

        public void Clear() {
            this.streamId0 = 0;
            this.streamId1 = 0;
        }
    }

    private class sndFile_ID {
        public int SoundID;
        public String filename;
        public int loadStates;
        public boolean usePlayerSE;

        private sndFile_ID() {
        }
    }

    public final class soundSynthInfo {
        public int SoundId;
        public String fileName;
        public int loopEnd;
        public int loopStart;
        public boolean loopflag;
        public soundSynthInfo[] subSynthArray;
        public float volume;

        public soundSynthInfo(String str, double d, boolean z, int r6, int r7, soundSynthInfo[] r8) {
            this.fileName = str;
            this.volume = (float) d;
            this.loopflag = z;
            this.loopStart = r6;
            this.loopEnd = r7;
            this.subSynthArray = r8;
        }
    }

    public final class soundCueInfo {
        public int priority = 5;
        public soundSynthInfo[] synthTbl;
        public int synthType;

        public soundCueInfo(int r2, soundSynthInfo[] r3) {
            this.synthType = r2;
            this.synthTbl = r3;
        }
    }

    public class GSS_SCB_Info {
        public String cueName;
        public float curVolume;
        public int errRetry;
        public int loopEnd;
        public boolean loopFlag;
        public int loopStart;
        public MediaPlayer player = null;
        public boolean syslockpause = false;
        public boolean initialized = false;

        public GSS_SCB_Info() {
        }
    }

    public AudioHelper() {
        this.Sounds = null;
        int r1 = 0;
        this.Sounds = new SoundPool(16, 3, 0);
        for (int r3 = 0; r3 < 6; r3++) {
            this.m_ScbInfoArray[r3] = new GSS_SCB_Info();
        }
        this.g_sfxList = new HashMap<>();
        this.g_sfxFile_SndIdList = new HashMap<>();
        this.m_inPlaySeList = new inPlaySeInfo[32];
        while (true) {
            inPlaySeInfo[] r2 = this.m_inPlaySeList;
            if (r1 >= r2.length) {
                return;
            }
            r2[r1] = new inPlaySeInfo();
            r1++;
        }
    }

    public void Initialise() {
        this.g_bgmList = AudioDataTbl.GetCueMap_S4EP2_SND_SNG();
        asyncBuildSpData(CookieSpecs.DEFAULT);
    }

    public void finalize() {
        SoundPool soundPool = this.Sounds;
        if (soundPool != null) {
            soundPool.release();
            this.Sounds = null;
        }
        for (int r0 = 0; r0 < 6; r0++) {
            if (this.m_ScbInfoArray[r0].player != null) {
                this.m_ScbInfoArray[r0].player.release();
                this.m_ScbInfoArray[r0].player = null;
            }
        }
    }

    public void SysLockPaused() {
        for (int r0 = 0; r0 < 6; r0++) {
            GSS_SCB_Info gSS_SCB_Info = this.m_ScbInfoArray[r0];
            try {
                if (gSS_SCB_Info.initialized && gSS_SCB_Info.player != null && gSS_SCB_Info.player.isPlaying()) {
                    gSS_SCB_Info.player.pause();
                    gSS_SCB_Info.syslockpause = true;
                }
            } catch (IllegalStateException unused) {
                Log.i(TAG, "MusicSetDataSource : try catch isPlaying()");
            }
        }
        SoundPool soundPool = this.Sounds;
        if (soundPool != null) {
            soundPool.autoPause();
        }
    }

    public void SysLockResumed() {
        for (int r1 = 0; r1 < 6; r1++) {
            GSS_SCB_Info gSS_SCB_Info = this.m_ScbInfoArray[r1];
            try {
                if (gSS_SCB_Info.initialized && gSS_SCB_Info.player != null && gSS_SCB_Info.syslockpause) {
                    gSS_SCB_Info.player.start();
                }
                gSS_SCB_Info.syslockpause = false;
            } catch (IllegalStateException unused) {
                Log.w("mediaplayer", "SysLockPaused IllegalStateException");
            }
        }
        SoundPool soundPool = this.Sounds;
        if (soundPool != null) {
            soundPool.autoResume();
        }
    }

    public void SndInnerUpdate() {
        for (GSS_SCB_Info gSS_SCB_Info : this.m_ScbInfoArray) {
            try {
                if (gSS_SCB_Info.loopFlag && gSS_SCB_Info.player != null && gSS_SCB_Info.initialized) {
                    if (gSS_SCB_Info.player.isPlaying()) {
                        int currentPosition = gSS_SCB_Info.player.getCurrentPosition();
                        if (currentPosition > gSS_SCB_Info.loopEnd) {
                            gSS_SCB_Info.player.seekTo((currentPosition - (gSS_SCB_Info.loopEnd - gSS_SCB_Info.loopStart)) + 5);
                            Log.w(TAG, "seek to new pos");
                        }
                        gSS_SCB_Info.errRetry = 0;
                    } else if (gSS_SCB_Info.errRetry > 0) {
                        gSS_SCB_Info.errRetry++;
                        if (gSS_SCB_Info.errRetry == 99) {
                            gSS_SCB_Info.errRetry = 0;
                            if (this.g_bgmList.get(gSS_SCB_Info.cueName) == null) {
                                return;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
            } catch (Exception e) {
                Log.w(TAG, "fail to seek new pos" + e.getMessage());
            }
        }
    }

    private void _AddsoundSynthInfoFileInfo(HashMap<String, sndFile_ID> map, soundSynthInfo[] r8) {
        for (soundSynthInfo r3 : r8) {
            if (r3.subSynthArray == null) {
                if (!map.containsKey(r3.fileName)) {
                    sndFile_ID r4 = new sndFile_ID();
                    r4.filename = r3.fileName;
                    r4.SoundID = 0;
                    map.put(r4.filename, r4);
                }
            } else {
                _AddsoundSynthInfoFileInfo(map, r3.subSynthArray);
            }
        }
    }

    public void asyncBuildSpData(String str) {
        if (this.dbg_DisableSound || str.equals(this.currentSp)) {
            return;
        }
        while (true) {
            try {
                Thread thread = this.buildSpThread;
                if (thread == null || !thread.isAlive()) {
                    break;
                } else {
                    this.buildSpThread.wait(10L);
                }
            } catch (InterruptedException unused) {
                Log.e(TAG, "too much se build");
            }
        }
        this.currentSp = str;
        if (str.indexOf("zone1") >= 0) {
            this.g_sfxList = AudioDataTbl.GetCueMap_S4EP2_SND_SE_Z1();
        } else if (str.indexOf("zone2") >= 0) {
            this.g_sfxList = AudioDataTbl.GetCueMap_S4EP2_SND_SE_Z2();
        } else if (str.indexOf("zone3") >= 0) {
            this.g_sfxList = AudioDataTbl.GetCueMap_S4EP2_SND_SE_Z3();
        } else if (str.indexOf("zone4") >= 0) {
            this.g_sfxList = AudioDataTbl.GetCueMap_S4EP2_SND_SE_Z4();
        } else if (str.indexOf("zoneF") >= 0) {
            this.g_sfxList = AudioDataTbl.GetCueMap_S4EP2_SND_SE_ZF();
        } else if (str.indexOf("EP1_SND_FX") >= 0) {
            this.g_sfxList = AudioDataTbl.GetCueMap_S4EP1_SND_SE();
        } else {
            this.g_sfxList = AudioDataTbl.GetCueMap_S4EP2Default();
        }
        HashMap<String, sndFile_ID> map = this.g_sfxFile_SndIdList;
        this.g_sfxFile_SndIdList = new HashMap<>();
        for (Map.Entry<String, soundCueInfo> entry : this.g_sfxList.entrySet()) {
            soundCueInfo value = entry.getValue();
            _AddsoundSynthInfoFileInfo(this.g_sfxFile_SndIdList, value.synthTbl);
            if (entry.getKey().startsWith("Ring")) {
                value.priority = 3;
            }
        }
        this.Sounds.setOnLoadCompleteListener(this.seLoadCompleteListener);
        for (Map.Entry<String, sndFile_ID> entry2 : map.entrySet()) {
            String key = entry2.getKey();
            sndFile_ID value2 = entry2.getValue();
            sndFile_ID r4 = this.g_sfxFile_SndIdList.get(key);
            if (value2.loadStates == 0 && r4 != null) {
                r4.SoundID = value2.SoundID;
                r4.loadStates = value2.loadStates;
            } else {
                this.Sounds.unload(value2.SoundID);
            }
        }
        map.clear();
        boolean z = false;
        for (Map.Entry<String, sndFile_ID> entry3 : this.g_sfxFile_SndIdList.entrySet()) {
            String key2 = entry3.getKey();
            sndFile_ID value3 = entry3.getValue();
            String[] strArr = {"S4EP2FX_146a_Worldmap1_44", "S4EP2FX_276_v1_1111", "S4EP2FX_070_S1B9_44", "S4EP2FX_008_S1BF_44", "S4EP2FX_181x_S3_D5", "S4EP2FX_376_v2_1202", "S4EP2FX_205_v1_1201_coop_spin_st", "S4EP2FX_292_v1_1202", "S4EP2FX_305_v5_1211", "S4EP2FX_374L_v2_1202", "S4EP2FX_111a_S2_8271_master_3dB_44"};
            value3.usePlayerSE = false;
            for (int r7 = 0; r7 < 11; r7++) {
                if (strArr[r7].equals(key2)) {
                    value3.usePlayerSE = true;
                    break;
                }
            }
            if (!value3.usePlayerSE && value3.SoundID <= 0) {
                z = true;
            }
        }
        if (z) {
            Thread thread2 = new Thread(new Runnable() { // from class: com.mineloader.fox.AudioHelper.2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public void run() {
                    AssetFileDescriptor assetFileDescriptorOpenFd = null;
                    RandomAccessFile randomAccessFile = null;
                    try {
                        if (foxJniLib.RootFName.charAt(0) != '/') {
                            assetFileDescriptorOpenFd = AudioHelper.this.context.getAssets().openFd(foxJniLib.RootFName);
                            try {
                                assetFileDescriptorOpenFd.getFileDescriptor();
                                assetFileDescriptorOpenFd.getStartOffset();
                                assetFileDescriptorOpenFd = assetFileDescriptorOpenFd;
                            } catch (Exception unused2) {
                            }
                        } else {
                            RandomAccessFile randomAccessFile2 = new RandomAccessFile(foxJniLib.RootFName, "r");
                            try {
                                randomAccessFile2.getFD();
                            } catch (Exception unused3) {
                            }
                            assetFileDescriptorOpenFd = null;
                            randomAccessFile = randomAccessFile2;
                        }
                    } catch (Exception unused4) {
                    }
                    Iterator it = AudioHelper.this.g_sfxFile_SndIdList.entrySet().iterator();
                    while (it.hasNext()) {
                        sndFile_ID r5 = (sndFile_ID) ((Map.Entry) it.next()).getValue();
                        if (r5.filename != null && r5.SoundID <= 0 && !r5.usePlayerSE) {
                            try {
                                r5.filename = r5.filename.toUpperCase();
                                r5.SoundID = AudioHelper.this.Sounds.load(AudioHelper.this.context.getAssets().openFd(r5.filename + ".OGG"), 1);
                                Log.d(AudioHelper.TAG, "run: " + r5.SoundID + " sfi name " + r5.filename);
                            } catch (IOException e) {
                                Log.e(AudioHelper.TAG, "error run: " + r5.SoundID + " sfi name " + r5.filename + " with error : " + e.getMessage());
                            }
                            r5.loadStates = -1;
                            if (r5.SoundID <= 0) {
                                Log.w(AudioHelper.TAG, "Load sound " + r5.filename + " failed.");
                            }
                        }
                    }
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (Exception unused5) {
                            return;
                        }
                    }
                    if (assetFileDescriptorOpenFd != null) {
                        try {
                            assetFileDescriptorOpenFd.close();
                        } catch (Exception unused6) {
                        }
                    }
                }
            }, "buildSpThread");
            this.buildSpThread = thread2;
            thread2.start();
        }
    }

    public synchronized int isDoneBuildSp() {
        Thread thread;
        thread = this.buildSpThread;
        return (thread == null || !thread.isAlive()) ? 1 : 0;
    }

    public synchronized int isDoneBuildBgm() {
        return 1;
    }

    public void spReset() {
        Thread thread = this.buildSpThread;
        if (thread != null && thread.isAlive()) {
            Log.w(TAG, "Reset SE while loading");
        }
        Log.i(TAG, "spReset");
        for (inPlaySeInfo r3 : this.m_inPlaySeList) {
            if (r3.streamId0 > 0) {
                this.Sounds.stop(r3.streamId0);
            }
            if (r3.streamId1 > 0) {
                this.Sounds.stop(r3.streamId1);
            }
            r3.Clear();
        }
    }

    public void mpReset() {
        Log.i(TAG, "mpReset");
        for (int r0 = 0; r0 < 6; r0++) {
            if (this.m_ScbInfoArray[r0].player != null) {
                this.m_ScbInfoArray[r0].player.release();
                this.m_ScbInfoArray[r0].player = null;
            }
        }
    }

    public void mpResetID(int r3) {
        Log.i(TAG, "mpResetId:" + r3);
        if (this.m_ScbInfoArray[r3].player != null) {
            this.m_ScbInfoArray[r3].player.release();
            this.m_ScbInfoArray[r3].player = null;
        }
    }

    public void setContext(FoxActivity_Core foxActivity_Core) {
        this.context = foxActivity_Core;
    }

    public static AudioHelper getInstance() {
        if (instance == null) {
            instance = new AudioHelper();
        }
        return instance;
    }

    public void PauseSound(int r3) {
        inPlaySeInfo r4 = this.m_inPlaySeList[r3];
        if (r4.streamId0 > 0) {
            this.Sounds.pause(r4.streamId0);
        }
        if (r4.streamId1 > 0) {
            this.Sounds.pause(r4.streamId1);
        }
    }

    public void ResumeSound(int r3) {
        inPlaySeInfo r4 = this.m_inPlaySeList[r3];
        if (r4.streamId0 > 0) {
            this.Sounds.resume(r4.streamId0);
        }
        if (r4.streamId1 > 0) {
            this.Sounds.resume(r4.streamId1);
        }
    }

    public void StopSound(int r3) {
        inPlaySeInfo r4 = this.m_inPlaySeList[r3];
        if (r4.streamId0 > 0) {
            this.Sounds.stop(r4.streamId0);
        }
        if (r4.streamId1 > 0) {
            this.Sounds.stop(r4.streamId1);
        }
        r4.Clear();
    }

    private int playSynthInfoTbl(soundSynthInfo r10, float f, int r12, int r13) {
        sndFile_ID r0;
        if (r10.subSynthArray != null) {
            for (soundSynthInfo r1 : r10.subSynthArray) {
                r13 = playSynthInfoTbl(r1, f, r12, r13);
            }
        } else {
            if (r10.SoundId == 0 && (r0 = this.g_sfxFile_SndIdList.get(r10.fileName)) != null && r0.loadStates == 0) {
                if (r0.usePlayerSE) {
                    if (r13 >= 0) {
                        Log.e(TAG, "BGM SE can't have SE Handle:" + r10.fileName);
                    }
                    GSS_SCB_Info gSS_SCB_Info = this.m_ScbInfoArray[5];
                    if (gSS_SCB_Info != null) {
                        r0.filename = r0.filename.toUpperCase();
                        MusicSetDataSource(gSS_SCB_Info, r0.filename + ".OGG");
                        MusicVolume(5, r10.volume * f);
                        MusicStart(5);
                    }
                    if (r10.loopflag) {
                        Log.w(TAG, "can't loop music type se!");
                    }
                } else {
                    r10.SoundId = r0.SoundID;
                }
            }
            if (r10.SoundId > 0) {
                int r11 = this.Sounds.play(r10.SoundId, f * r10.volume, f * r10.volume, r12, r10.loopflag ? -1 : 0, 1.0f);
                if (r13 >= 0) {
                    this.m_inPlaySeList[r13].AddNewStreamId(r11, r10.volume);
                }
            }
        }
        return r13;
    }

    public int PlaySound(String str, float f, int r8) {
        soundCueInfo r6 = this.g_sfxList.get(str);
        if (r6 != null) {
            if (r8 >= 0) {
                StopSound(r8);
            }
            if (r6.synthType == 0) {
                for (soundSynthInfo r0 : r6.synthTbl) {
                    playSynthInfoTbl(r0, f, r6.priority, r8);
                }
            } else {
                playSynthInfoTbl(r6.synthTbl[0], f, r6.priority, r8);
            }
        }
        return r8;
    }

    public void SetVolume(int r5, float f) {
        inPlaySeInfo r6 = this.m_inPlaySeList[r5];
        if (r6.streamId0 > 0) {
            this.Sounds.setVolume(r6.streamId0, r6.vol0 * f, r6.vol0 * f);
        }
        if (r6.streamId1 > 0) {
            this.Sounds.setVolume(r6.streamId1, r6.vol1 * f, r6.vol1 * f);
        }
    }

    public void MusicSetDataSource(int r6, String str) {
        if (this.dbg_DisableSound) {
            return;
        }
        if (r6 >= 5) {
            Log.w(TAG, "musicID overflow " + r6);
            return;
        }
        GSS_SCB_Info gSS_SCB_Info = this.m_ScbInfoArray[r6];
        if (gSS_SCB_Info == null) {
            return;
        }
        try {
            if (str.equals(gSS_SCB_Info.cueName) && gSS_SCB_Info.initialized && gSS_SCB_Info.player != null && gSS_SCB_Info.player.isPlaying()) {
                return;
            }
            Log.i(TAG, "play music:" + str);
            soundCueInfo r0 = this.g_bgmList.get(str);
            if (r0 == null) {
                Log.w(TAG, "can't find music:" + str);
                return;
            }
            String upperCase = str.toUpperCase(Locale.ROOT);
            r0.synthTbl[0].fileName = r0.synthTbl[0].fileName.toUpperCase(Locale.ROOT);
            gSS_SCB_Info.cueName = upperCase;
            gSS_SCB_Info.loopFlag = r0.synthTbl[0].loopflag;
            gSS_SCB_Info.loopStart = r0.synthTbl[0].loopStart;
            gSS_SCB_Info.loopEnd = r0.synthTbl[0].loopEnd;
            gSS_SCB_Info.curVolume = 1.0f;
            gSS_SCB_Info.errRetry = 0;
            Log.d(TAG, "MusicSetDataSource: " + r0.synthTbl[0].fileName + ".MP3");
            MusicSetDataSource(gSS_SCB_Info, r0.synthTbl[0].fileName + ".MP3");
        } catch (IllegalStateException unused) {
            Log.i(TAG, "MusicSetDataSource : try catch isPlaying()");
        }
    }

    public void MusicSetDataSource(GSS_SCB_Info gSS_SCB_Info, final String str) {
        if (gSS_SCB_Info.player != null) {
            gSS_SCB_Info.player.release();
            gSS_SCB_Info.player = null;
            gSS_SCB_Info.initialized = false;
        }
        gSS_SCB_Info.player = new MediaPlayer();
        AsyncHttpClient.log.d(TAG, "MusicSetDataSource begin: " + str);
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                gSS_SCB_Info.player.setDataSource(this.context.getAssets().openFd(str));
            } else {
                AssetFileDescriptor assetFileDescriptorOpenFd = this.context.getAssets().openFd(str);
                gSS_SCB_Info.player.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
            }
            gSS_SCB_Info.player.prepare();
            gSS_SCB_Info.initialized = true;
        } catch (IOException e) {
            e.printStackTrace();
            Log.e(TAG, "MusicSetDataSource: use asset set data fail " + str);
        }
        gSS_SCB_Info.syslockpause = false;
        if (gSS_SCB_Info.player != null) {
            gSS_SCB_Info.player.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.mineloader.fox.AudioHelper.3
                @Override // android.media.MediaPlayer.OnErrorListener
                public boolean onError(MediaPlayer mediaPlayer, int r2, int r3) {
                    Log.e(AudioHelper.TAG, "MusicSetDataSource: error " + str);
                    return false;
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.mineloader.fox.AudioHelper$4, reason: invalid class name */
    class AnonymousClass4 implements MediaPlayer.OnErrorListener {
        final /* synthetic */ String val$fname;

        AnonymousClass4(String str) {
            this.val$fname = str;
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int r2, int r3) {
            Log.e(AudioHelper.TAG, "mp error " + this.val$fname);
            return false;
        }
    }

    public void MusicStart(int r4) {
        Log.i(TAG, "MusicStart:");
        GSS_SCB_Info gSS_SCB_Info = this.m_ScbInfoArray[r4];
        if (!gSS_SCB_Info.initialized || gSS_SCB_Info.player == null) {
            return;
        }
        gSS_SCB_Info.player.start();
        Log.i(TAG, "MusicStart: successful " + gSS_SCB_Info.cueName);
        gSS_SCB_Info.player.setLooping(gSS_SCB_Info.loopFlag);
        gSS_SCB_Info.errRetry = 0;
    }

    public void MusicVolume(int r5, float f) {
        GSS_SCB_Info gSS_SCB_Info = this.m_ScbInfoArray[r5];
        Log.i(TAG, "MusicVolume");
        try {
            if (!gSS_SCB_Info.initialized || gSS_SCB_Info.player == null) {
                return;
            }
            gSS_SCB_Info.curVolume = f;
            gSS_SCB_Info.player.setVolume(f, f);
            Log.i(TAG, "MusicVolume: " + r5 + " " + f);
        } catch (IllegalStateException e) {
            Log.e(TAG, "MusicVolume: " + e.getMessage());
        }
    }

    public void MusicPause(int r3) {
        Log.i(TAG, "MusicPause:" + r3);
        GSS_SCB_Info gSS_SCB_Info = this.m_ScbInfoArray[r3];
        try {
            if (gSS_SCB_Info.initialized && gSS_SCB_Info.player != null && gSS_SCB_Info.player.isPlaying()) {
                gSS_SCB_Info.player.pause();
                Log.i(TAG, "MusicPause: successful");
                gSS_SCB_Info.errRetry = -1;
            }
        } catch (IllegalStateException unused) {
            Log.i(TAG, "MusicPause : try catch isPlaying()");
        }
    }

    public void MusicStop(int r3) {
        Log.i(TAG, "MusicStop" + r3);
        GSS_SCB_Info gSS_SCB_Info = this.m_ScbInfoArray[r3];
        try {
            if (gSS_SCB_Info.initialized && gSS_SCB_Info.player != null && gSS_SCB_Info.player.isPlaying()) {
                gSS_SCB_Info.player.stop();
                Log.i(TAG, "MusicStop: successful");
                gSS_SCB_Info.errRetry = -1;
            }
        } catch (IllegalStateException unused) {
            Log.i(TAG, "MusicStop : try catch isPlaying()");
        }
    }

    public void MusicRelease(int r3) {
        Log.i(TAG, "MusicRelease" + r3);
        GSS_SCB_Info gSS_SCB_Info = this.m_ScbInfoArray[r3];
        if (gSS_SCB_Info.player != null) {
            gSS_SCB_Info.player.release();
            gSS_SCB_Info.player = null;
            gSS_SCB_Info.cueName = null;
            gSS_SCB_Info.initialized = false;
        }
    }

    public void MusicSetLoopFlag(int r2, int r3) {
        GSS_SCB_Info gSS_SCB_Info = this.m_ScbInfoArray[r2];
        gSS_SCB_Info.loopFlag = r3 != 0;
        if (!gSS_SCB_Info.initialized || gSS_SCB_Info.player == null) {
            return;
        }
        gSS_SCB_Info.player.setLooping(gSS_SCB_Info.loopFlag);
        gSS_SCB_Info.player = null;
    }

    public int GetMusicState(int r3) {
        GSS_SCB_Info gSS_SCB_Info = this.m_ScbInfoArray[r3];
        if (gSS_SCB_Info != null) {
            try {
                if (gSS_SCB_Info.player != null) {
                    if (gSS_SCB_Info.syslockpause) {
                        return 0;
                    }
                    return (gSS_SCB_Info.initialized && gSS_SCB_Info.player.isPlaying()) ? 0 : 1;
                }
            } catch (IllegalStateException unused) {
                Log.i(TAG, "MusicSetDataSource : try catch isPlaying()");
            }
        }
        return 99;
    }

    void SetMaxVolume() {
        AudioManager audioManager = (AudioManager) this.context.getSystemService("audio");
        audioManager.setStreamVolume(3, audioManager.getStreamMaxVolume(3), 0);
    }

    public int VideoSetDataSource(String str) {
        this.context.requestMovie(str);
        return 1;
    }

    public int VideoIsPlaying() {
        return FoxActivity_Core.m_foxState == 3 ? 1 : 0;
    }

    public void openUnlockWeb() {
        Uri uri;
        if (foxJniLib.IsFujisModel()) {
            uri = Uri.parse("http://sp.puyosega.com/appli/sonic4_ep2/redirect_exp.jsp");
        } else {
            if (foxJniLib.GetMarketTarget() == 1) {
                if (foxJniLib.IsJpBuild()) {
                    uri = Uri.parse("http://www.samsungapps.com/appquery/appDetail.as?appId=jp.com.sega.".concat(foxJniLib.IsTegra3Version() ? "sonic4ep2thd" : "sonic4ep2"));
                } else {
                    uri = Uri.parse("http://www.samsungapps.com/appquery/appDetail.as?appId=com.sega.".concat(foxJniLib.IsTegra3Version() ? "sonic4ep2thd" : "sonic4ep2"));
                }
            } else if (foxJniLib.GetMarketTarget() == 2) {
                if (foxJniLib.IsJpBuild()) {
                    uri = Uri.parse("amzn://apps/android?p=jp.com.sega.".concat(foxJniLib.IsTegra3Version() ? "sonic4ep2thd" : "sonic4ep2"));
                } else {
                    uri = Uri.parse("amzn://apps/android?p=com.sega.".concat(foxJniLib.IsTegra3Version() ? "sonic4ep2thd" : "sonic4ep2"));
                }
            } else if (foxJniLib.IsJpBuild()) {
                uri = Uri.parse("https://play.google.com/store/apps/details?id=jp.com.sega.".concat(foxJniLib.IsTegra3Version() ? "sonic4ep2thd" : "sonic4ep2"));
            } else {
                uri = Uri.parse("https://play.google.com/store/apps/details?id=com.sega.".concat(foxJniLib.IsTegra3Version() ? "sonic4ep2thd" : "sonic4ep2"));
            }
        }
        try {
            this.context.startActivity(new Intent("android.intent.action.VIEW", uri));
        } catch (ActivityNotFoundException unused) {
            Log.w(TAG, "fail to open market");
        }
    }

    public void openUnlockWebEp1() {
        Uri uri;
        if (foxJniLib.GetMarketTarget() == 1) {
            uri = Uri.parse("http://www.samsungapps.com/appquery/appDetail.as?appId=".concat(foxJniLib.IsJpBuild() ? "jp.com.sega.sonic4ep1" : "com.sega.sonic4epi"));
        } else if (foxJniLib.GetMarketTarget() == 2) {
            uri = Uri.parse("amzn://apps/android?p=".concat(foxJniLib.IsJpBuild() ? "jp.com.sega.sonic4ep1" : "com.sega.sonic4epi"));
        } else {
            uri = Uri.parse("https://play.google.com/store/apps/details?id=".concat(foxJniLib.IsJpBuild() ? "jp.com.sega.sonic4ep1" : "com.sega.sonic4epi"));
        }
        try {
            this.context.startActivity(new Intent("android.intent.action.VIEW", uri));
        } catch (ActivityNotFoundException unused) {
            Log.w(TAG, "fail to open market EP1");
        }
    }

    public void CallOpenURL(String str) {
        try {
            this.context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (ActivityNotFoundException unused) {
            Log.w(TAG, "fail to open url" + str);
        }
    }

    public boolean EP1HasInstalled() {
        for (PackageInfo packageInfo : this.context.getPackageManager().getInstalledPackages(0)) {
            if (packageInfo.packageName.endsWith("com.sega.sonic4epi") || packageInfo.packageName.endsWith("com.sega.sonic4ep1")) {
                return true;
            }
        }
        return false;
    }

    public boolean IsFujisModel() {
        return foxJniLib.IsFujisModel();
    }

    public void OpenContinueMsg() {
        this.context.openContinueMsg();
    }

    public boolean IsInternetEnabled() {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) this.context.getSystemService("connectivity");
        return (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || activeNetworkInfo.getState() != NetworkInfo.State.CONNECTED) ? false : true;
    }

    public boolean IsBluetoothEnabled() {
        return bluetoothservice.getInstance().isEnable();
    }

    public boolean IsUpShellShow() {
        FoxActivity_Core foxActivity_Core = this.context;
        return (foxActivity_Core == null || foxActivity_Core.m_mgView == null) ? false : true;
    }
}
