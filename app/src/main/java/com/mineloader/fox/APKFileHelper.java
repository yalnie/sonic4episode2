package com.mineloader.fox;

import android.content.Context;
import android.util.Log;
import com.sega.sonic4episode2.BuildConfig;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class APKFileHelper {
    private static APKFileHelper instance = new APKFileHelper();
    private Context context = null;
    private final String TAG = "APKFileHelper";

    public void setContext(Context context) {
        this.context = context;
    }

    public static APKFileHelper getInstance() {
        return instance;
    }

    public class APKFile {
        public int bufferSize;
        public byte[] data;
        public InputStream is;
        public int length;
        public int position;

        public APKFile() {
        }
    }

    public APKFile openFileAndroid(String str) {
        APKFile aPKFile = new APKFile();
        aPKFile.is = null;
        aPKFile.length = 0;
        aPKFile.position = 0;
        aPKFile.bufferSize = 0;
        try {
            aPKFile.is = this.context.getAssets().open(BuildConfig.USE_INTERNAL_DATA);
            aPKFile.length = aPKFile.is.available();
            aPKFile.is.mark(268435456);
            aPKFile.bufferSize = 4096;
            aPKFile.data = new byte[aPKFile.bufferSize];
            Log.v("APKFileHelper", "file name :" + str + ". Size : " + aPKFile.length);
            return aPKFile;
        } catch (Exception unused) {
            System.out.println("openFileAndroid \"" + str + "\" not found in assets");
            return null;
        }
    }

    static boolean cpuinfo() {
        if (System.getProperty("os.arch").equals("aarch64")) {
            Log.d("CPU info", "APKFileHelper aarch64 use OBB version 36");
            return true;
        }
        Log.d("CPU info", "APKFileHelper use OBB version 22");
        return false;
    }

    public void readFileAndroid(APKFile aPKFile, int r5) {
        if (r5 > aPKFile.bufferSize) {
            aPKFile.data = new byte[r5];
            aPKFile.bufferSize = r5;
        }
        try {
            aPKFile.is.read(aPKFile.data, 0, r5);
            aPKFile.position += r5;
        } catch (IOException e) {
            System.out.println("Fail read file in readFileAndroid() \"" + e.getMessage());
        }
    }

    public int seekFileAndroid(APKFile aPKFile, int r9) {
        int r0 = 0;
        try {
            aPKFile.is.reset();
            long jSkip = 0;
            for (int r1 = 128; r9 > 0 && r1 > 0; r1--) {
                try {
                    jSkip = aPKFile.is.skip(r9);
                } catch (IOException e) {
                    e.printStackTrace();
                }
                r0 = (int) (((long) r0) + jSkip);
                r9 = (int) (((long) r9) - jSkip);
            }
        } catch (IOException e2) {
            System.out.println("Fail seek file in seekFileAndroid() \"" + e2.getMessage());
        }
        aPKFile.position = r0;
        return r0;
    }

    public void closeFileAndroid(APKFile aPKFile) {
        try {
            aPKFile.is.close();
        } catch (IOException unused) {
        }
        aPKFile.data = new byte[0];
        aPKFile.is = null;
    }

    public String getFilesDir() {
        return this.context.getFilesDir().getPath();
    }
}
