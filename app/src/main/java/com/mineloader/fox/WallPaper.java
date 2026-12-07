package com.mineloader.fox;

import com.sega.sonic4episode2.R;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaScannerConnection;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.amazon.a.a.o.b.f;
import cz.msebera.android.httpclient.cookie.ClientCookie;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: loaded from: classes.dex */
public class WallPaper {
    private static String PORTAL_APP_SERVER = "http://20th.sonicteam.com/management/wallpaper/sonic4ep2/android_1080x960/";
    private static final String PORTAL_APP_XML = "sonicapp.xml";
    private static String SAVE_FILENAME = "WallPaper.sav";
    private static String SAVE_FOLDER = "";
    private static String TAG = "foxWP";
    private static String TMP_IMG_FILENAME = null;
    public static final int WPSTATE_IMG = 2;
    public static final int WPSTATE_INIT = 0;
    public static final int WPSTATE_LIST = 1;
    public static final int WPUIMSG_ChangetoItemView = 4;
    public static final int WPUIMSG_ChangetoListView = 5;
    public static final int WPUIMSG_CreateBaseView = 1;
    public static final int WPUIMSG_CreateListView = 2;
    public static final int WPUIMSG_DestroyViews = 99;
    public static final int WPUIMSG_SavingEnd = 8;
    public static final int WPUIMSG_SavingStart = 7;
    public static final int WPUIMSG_UpdateImgView = 6;
    public static final int WPUIMSG_UpdateListView = 3;
    public static final int WPUIMSG_foxKEYEvent = 10;
    private static FoxActivity_Core context = null;
    public static final int wpImgSize = 85;
    public static final int wpNewHeight = 36;
    public static final int wpNewWidth = 120;
    private GridView mGrid;
    private Bitmap m_curItemBmp;
    private int m_curItemBmpId;
    private FrameLayout m_itemView;
    private HorizontalScrollView m_listView;
    private RelativeLayout m_rootFrame;
    private Handler ui_handler;
    private static int[] m_pNewFlag = new int[4];
    static WallPaper _Inst = new WallPaper();
    public static int WPListPos_Hight = 450;
    public static int WPListPos_GridRowNum = 0;
    public static int WPListPos_GridColNum = 0;
    public static int WPhpListGridHSpacing = 10;
    public static int WPhpListGridVSpacing = 10;
    public static int wpListGridWidth = 200;
    public static int wpListGridHeight = 140;
    private static int m_state = 0;
    private ArrayList<WPItemInfo> m_itemlist = new ArrayList<>();
    private Thread m_itemDLThread = null;
    private Thread m_listDLThread = null;
    private foxJniLib.foxEventHandler m_foxEvtHandler = null;
    final String ViewTagMark_BtnSave = "SaveBtn";
    final String ViewTagMark_BtnBack = "BackBtn";
    int m_curGridSelId = 0;
    private boolean m_isSaving = false;

    public WallPaper() {
        context = FoxActivity_Core.GetInstance();
        SAVE_FOLDER = context.getFilesDir().getAbsolutePath() + "/";
        TMP_IMG_FILENAME = context.getCacheDir().getAbsolutePath() + "/tmpWP.png";
        if (foxJniLib.IsTegra3Version()) {
            PORTAL_APP_SERVER = "http://20th.sonicteam.com/management/wallpaper/sonic4ep2/android_hd/";
            return;
        }
        float width = context.display.getWidth();
        float height = context.display.getHeight();
        if ((width > height ? width / height : height / width) < 1.7d) {
            PORTAL_APP_SERVER = "http://20th.sonicteam.com/management/wallpaper/sonic4ep2/android_960x800/";
        }
    }

    public void SaveFile() {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(SAVE_FOLDER + SAVE_FILENAME));
            for (int r0 = 0; r0 < 4; r0++) {
                dataOutputStream.writeInt(m_pNewFlag[r0]);
            }
            dataOutputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public boolean LoadFile() {
        try {
            DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(new FileInputStream(SAVE_FOLDER + SAVE_FILENAME)));
            for (int r0 = 0; r0 < 4; r0++) {
                m_pNewFlag[r0] = dataInputStream.readInt();
            }
            dataInputStream.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean GetNewFlag(int r3) {
        return ((1 << (r3 % 32)) & m_pNewFlag[r3 / 32]) == 0;
    }

    public void SetNewFlag(int r5) {
        int r0 = r5 / 32;
        int[] r1 = m_pNewFlag;
        r1[r0] = (1 << (r5 % 32)) | r1[r0];
    }

    public static WallPaper Inst() {
        return _Inst;
    }

    private class WPItemInfo {
        public String commet;
        public boolean expired;
        public Bitmap iconBmp;
        public String iconName;
        public int id;
        public boolean isNew;
        public LinearLayout m_view;
        public String name;

        private WPItemInfo() {
            this.isNew = false;
        }
    }

    public class WPItemAdapter extends BaseAdapter {
        @Override // android.widget.Adapter
        public final long getItemId(int r3) {
            return r3;
        }

        public WPItemAdapter() {
        }

        @Override // android.widget.Adapter
        public View getView(int r3, View view, ViewGroup viewGroup) {
            LinearLayout linearLayout = ((WPItemInfo) WallPaper.this.m_itemlist.get(r3)).m_view;
            if (linearLayout != null) {
                linearLayout.setLayoutParams(new AbsListView.LayoutParams(WallPaper.wpListGridWidth, WallPaper.wpListGridHeight, 17));
            }
            return linearLayout;
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            return WallPaper.this.m_itemlist.size();
        }

        @Override // android.widget.Adapter
        public final Object getItem(int r2) {
            return WallPaper.this.m_itemlist.get(r2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getLocaleDirName() {
        String string = Locale.getDefault().toString();
        if (string.contains("ja")) {
            return "jpn.lproj";
        }
        if (string.contains("en")) {
            return "eng.lproj";
        }
        if (string.contains("fr")) {
            return "fra.lproj";
        }
        if (string.contains("it")) {
            return "ita.lproj";
        }
        if (string.contains("de")) {
            return "deu.lproj";
        }
        if (string.contains("es")) {
            return "spa.lproj";
        }
        if (string.contains("ko")) {
            return "kor.lproj";
        }
        if (!string.contains("zh")) {
            return "eng.lproj";
        }
        if (string.contains("zh_CN")) {
            return "zh_CN.lproj";
        }
        return "zh_TW.lproj";
    }

    public void Release() {
        foxJniLib.foxEventHandler foxeventhandler = this.m_foxEvtHandler;
        if (foxeventhandler != null) {
            foxJniLib.RemovefoxEventHandler(foxeventhandler);
            this.m_foxEvtHandler = null;
        }
        boolean z = false;
        for (int r2 = 0; r2 < 4; r2++) {
            m_pNewFlag[r2] = 0;
        }
        for (WPItemInfo wPItemInfo : this.m_itemlist) {
            if (wPItemInfo.isNew) {
                z = true;
            } else {
                SetNewFlag(wPItemInfo.id);
            }
        }
        if (!z) {
            SetNewFlag(127);
        }
        SaveFile();
        Thread thread = this.m_listDLThread;
        if (thread != null && thread.isAlive()) {
            this.m_listDLThread.interrupt();
        }
        this.m_listDLThread = null;
        Thread thread2 = this.m_itemDLThread;
        if (thread2 != null && thread2.isAlive()) {
            this.m_itemDLThread.interrupt();
        }
        this.m_itemDLThread = null;
        Handler handler = this.ui_handler;
        if (handler != null) {
            handler.sendEmptyMessage(99);
            if (this.m_itemlist != null) {
                synchronized (_Inst) {
                    while (this.ui_handler.hasMessages(99)) {
                        try {
                            _Inst.wait();
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }
        ArrayList<WPItemInfo> arrayList = this.m_itemlist;
        if (arrayList != null) {
            arrayList.clear();
        }
        Bitmap bitmap = this.m_curItemBmp;
        if (bitmap != null) {
            bitmap.recycle();
            this.m_curItemBmp = null;
        }
        this.m_curItemBmpId = -1;
    }

    public void ClickBack() {
        this.ui_handler.sendEmptyMessage(5);
    }

    public boolean IsSaving() {
        return this.m_isSaving;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View CreateItemViewBackButton(WPItemInfo wPItemInfo) {
        ImageView imageView = new ImageView(context);
        float f = FoxActivity_Core.ScreenHeight / 720.0f;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (336.0f * f), (int) (80.0f * f), 85);
        layoutParams.setMargins(0, 0, 0, (int) (20.0f * f));
        imageView.setLayoutParams(layoutParams);
        imageView.setImageDrawable(context.getResources().getDrawable(R.drawable.d_menu_tab_rig));
        imageView.setTag("BackBtn");
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.mineloader.fox.WallPaper.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (WallPaper.this.m_isSaving) {
                    return;
                }
                foxJniLib.PlaySE("Cancel");
                WallPaper.this.ui_handler.sendEmptyMessage(5);
            }
        });
        this.m_itemView.addView(imageView);
        if (foxJniLib.IsShieldDevice()) {
            ImageView imageView2 = new ImageView(context);
            int r5 = (int) (54.0f * f);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(r5, r5, 85);
            layoutParams2.setMargins(0, 0, (int) (260.0f * f), (int) (f * 33.0f));
            imageView2.setLayoutParams(layoutParams2);
            imageView2.setImageDrawable(context.getResources().getDrawable(R.drawable.btni_cancel));
            this.m_itemView.addView(imageView2);
        }
        return imageView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View CreateItemViewSaveButton(final WPItemInfo wPItemInfo) {
        float f = FoxActivity_Core.ScreenHeight / 720.0f;
        ImageView imageView = new ImageView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (336.0f * f), (int) (80.0f * f), 83);
        layoutParams.setMargins(0, 0, 0, (int) (20.0f * f));
        imageView.setLayoutParams(layoutParams);
        imageView.setImageDrawable(context.getResources().getDrawable(R.drawable.d_menu_tab_save));
        imageView.setTag("SaveBtn");
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.mineloader.fox.WallPaper.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (WallPaper.this.m_isSaving) {
                    return;
                }
                foxJniLib.PlaySE("OK");
                new Thread(new Runnable() { // from class: com.mineloader.fox.WallPaper.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        WallPaper.this.ui_handler.sendEmptyMessage(7);
                        if (WallPaper.this.m_curItemBmp != null) {
                            File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + "/DCIM/Camera");
                            String str = wPItemInfo.name;
                            if (str.contains("/")) {
                                String[] strArrSplit = str.split("/");
                                str = strArrSplit[strArrSplit.length - 1];
                            }
                            File file2 = new File(file, str);
                            try {
                                file.mkdirs();
                                byte[] bArr = new byte[8192];
                                FileOutputStream fileOutputStream = new FileOutputStream(file2, false);
                                FileInputStream fileInputStream = new FileInputStream(WallPaper.TMP_IMG_FILENAME);
                                while (true) {
                                    int r5 = fileInputStream.read(bArr);
                                    if (r5 < 0) {
                                        break;
                                    } else {
                                        fileOutputStream.write(bArr, 0, r5);
                                    }
                                }
                                fileInputStream.close();
                                fileOutputStream.close();
                                MediaScannerConnection.scanFile(WallPaper.context, new String[]{file2.toString()}, null, null);
                            } catch (IOException e) {
                                Log.w("ExternalStorage", "Error writing " + file2, e);
                            }
                        }
                        WallPaper.this.ui_handler.sendEmptyMessage(8);
                    }
                }).start();
            }
        });
        this.m_itemView.addView(imageView);
        if (foxJniLib.IsShieldDevice()) {
            ImageView imageView2 = new ImageView(context);
            int r3 = (int) (54.0f * f);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(r3, r3, 83);
            layoutParams2.setMargins((int) (10.0f * f), 0, 0, (int) (f * 33.0f));
            imageView2.setLayoutParams(layoutParams2);
            imageView2.setImageDrawable(context.getResources().getDrawable(R.drawable.btni_comfirm));
            this.m_itemView.addView(imageView2);
        }
        return imageView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public LinearLayout CreateListItemView(final WPItemInfo wPItemInfo) {
        if (wPItemInfo.m_view == null) {
            LinearLayout linearLayout = new LinearLayout(context);
            ProgressBar progressBar = new ProgressBar(context);
            progressBar.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 17.0f));
            linearLayout.setOrientation(1);
            linearLayout.addView(progressBar);
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.mineloader.fox.WallPaper.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 3;
                    messageObtain.arg1 = wPItemInfo.id;
                    wPItemInfo.isNew = false;
                    WallPaper.this.ui_handler.sendMessage(messageObtain);
                    Message messageObtain2 = Message.obtain();
                    messageObtain2.what = 4;
                    messageObtain2.arg1 = wPItemInfo.id;
                    WallPaper.this.ui_handler.sendMessage(messageObtain2);
                    if (WallPaper.this.m_curItemBmp == null || WallPaper.this.m_curItemBmpId != wPItemInfo.id) {
                        WallPaper.this.m_curItemBmpId = -1;
                        if (WallPaper.this.m_itemDLThread != null && WallPaper.this.m_itemDLThread.isAlive()) {
                            WallPaper.this.m_itemDLThread.interrupt();
                        }
                        WallPaper.this.m_itemDLThread = new Thread(new Runnable() { // from class: com.mineloader.fox.WallPaper.3.1
                            @Override // java.lang.Runnable
                            public void run() {
                                Bitmap bitmapDecodeFile;
                                try {
                                    byte[] bArr = new byte[4096];
                                    FileOutputStream fileOutputStream = new FileOutputStream(new File(WallPaper.TMP_IMG_FILENAME), false);
                                    InputStream inputStream = ((HttpURLConnection) new URL(WallPaper.PORTAL_APP_SERVER + WallPaper.getLocaleDirName() + "/" + wPItemInfo.name).openConnection()).getInputStream();
                                    while (true) {
                                        int r5 = inputStream.read(bArr);
                                        if (r5 < 0) {
                                            break;
                                        } else {
                                            fileOutputStream.write(bArr, 0, r5);
                                        }
                                    }
                                    inputStream.close();
                                    fileOutputStream.close();
                                    BitmapFactory.Options options = new BitmapFactory.Options();
                                    options.inPreferredConfig = Bitmap.Config.RGB_565;
                                    bitmapDecodeFile = BitmapFactory.decodeFile(WallPaper.TMP_IMG_FILENAME, options);
                                } catch (Exception unused) {
                                    Log.w(WallPaper.TAG, "failed downloading img" + wPItemInfo.name);
                                    bitmapDecodeFile = null;
                                }
                                if (Thread.interrupted() || Thread.interrupted()) {
                                    return;
                                }
                                if (WallPaper.this.m_curItemBmp != null) {
                                    WallPaper.this.m_curItemBmp.recycle();
                                }
                                WallPaper.this.m_curItemBmp = bitmapDecodeFile;
                                WallPaper.this.m_curItemBmpId = wPItemInfo.id;
                                Message messageObtain3 = Message.obtain();
                                messageObtain3.what = 6;
                                messageObtain3.arg1 = wPItemInfo.id;
                                WallPaper.this.ui_handler.sendMessage(messageObtain3);
                                WallPaper.this.m_itemDLThread = null;
                            }
                        }, "WPIMGDL");
                        WallPaper.this.m_itemDLThread.start();
                    }
                }
            });
            wPItemInfo.m_view = linearLayout;
        }
        return wPItemInfo.m_view;
    }

    public boolean CheakPeriod(String str) throws ParseException {
        if (str.isEmpty()) {
            return true;
        }
        String[] strArrSplit = str.split(f.f110a);
        Date date = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd");
        return date.before(simpleDateFormat.parse(strArrSplit[1])) && date.after(simpleDateFormat.parse(strArrSplit[0]));
    }

    public void Init() {
        if (!LoadFile()) {
            SaveFile();
        }
        this.m_rootFrame = context.getMainLayout();
        context.runOnUiThread(new Runnable() { // from class: com.mineloader.fox.WallPaper.4
            @Override // java.lang.Runnable
            public void run() {
                if (WallPaper.this.ui_handler == null) {
                    WallPaper.this.ui_handler = new Handler() { // from class: com.mineloader.fox.WallPaper.4.1
                        int kGridSelColor = -2002081110;

                        /* JADX WARN: Code duplicated, block: B:121:0x05e3 A[PHI: r0
  0x05e3: PHI (r0v22 int) = (r0v17 int), (r0v17 int), (r0v17 int), (r0v23 int) binds: [B:130:0x0607, B:132:0x060d, B:128:0x0600, B:120:0x05e1] A[DONT_GENERATE, DONT_INLINE]] */
                        @Override // android.os.Handler
                        public void handleMessage(Message message) {
                            View viewFindViewWithTag;
                            WPItemInfo wPItemInfo;
                            LinearLayout linearLayout;
                            int r0 = message.what;
                            int size = 0;
                            if (r0 == 10) {
                                int r1 = message.arg1;
                                int r11 = message.arg2;
                                if (r1 == 1 && WallPaper.this.mGrid != null) {
                                    if (WallPaper.m_state == 2 && WallPaper.this.m_itemView != null) {
                                        if (r11 == 6) {
                                            View viewFindViewWithTag2 = WallPaper.this.m_itemView.findViewWithTag("SaveBtn");
                                            if (viewFindViewWithTag2 != null) {
                                                viewFindViewWithTag2.performClick();
                                                return;
                                            }
                                            return;
                                        }
                                        if ((r11 == 14 || r11 == 7) && (viewFindViewWithTag = WallPaper.this.m_itemView.findViewWithTag("BackBtn")) != null) {
                                            viewFindViewWithTag.performClick();
                                            return;
                                        }
                                        return;
                                    }
                                    if (WallPaper.this.m_curGridSelId >= WallPaper.this.m_itemlist.size()) {
                                        WallPaper.this.m_curGridSelId = 0;
                                    }
                                    LinearLayout linearLayout2 = ((WPItemInfo) WallPaper.this.m_itemlist.get(WallPaper.this.m_curGridSelId)).m_view;
                                    if (r11 == 5) {
                                        if (linearLayout2 != null) {
                                            linearLayout2.setBackgroundColor(this.kGridSelColor);
                                            linearLayout2.performClick();
                                            return;
                                        }
                                        return;
                                    }
                                    int r2 = WallPaper.this.m_curGridSelId;
                                    int count = WallPaper.this.mGrid.getCount();
                                    if (r2 >= 0) {
                                        ((WPItemInfo) WallPaper.this.m_itemlist.get(r2)).m_view.setBackgroundColor(0);
                                        if (r11 == 3) {
                                            r2++;
                                            if (r2 < count) {
                                                size = r2;
                                            }
                                        } else if (r11 == 2) {
                                            size = r2 > 0 ? r2 - 1 : WallPaper.this.m_itemlist.size() - 1;
                                        } else if (r11 == 1) {
                                            if (WallPaper.WPListPos_GridColNum + r2 < count) {
                                                size = r2 + WallPaper.WPListPos_GridColNum;
                                            } else {
                                                size = r2;
                                            }
                                        } else if (r11 != 0 || r2 - WallPaper.WPListPos_GridColNum < 0) {
                                            size = r2;
                                        } else {
                                            size = r2 - WallPaper.WPListPos_GridColNum;
                                        }
                                    }
                                    WallPaper.this.m_curGridSelId = size;
                                    ((WPItemInfo) WallPaper.this.m_itemlist.get(WallPaper.this.m_curGridSelId)).m_view.setBackgroundColor(this.kGridSelColor);
                                    return;
                                }
                                return;
                            }
                            if (r0 != 99) {
                                switch (r0) {
                                    case 1:
                                        WallPaper.this.m_listView = new HorizontalScrollView(WallPaper.context);
                                        WallPaper.WPListPos_Hight = (int) ((FoxActivity_Core.ScreenHeight / 720.0f) * 450.0f);
                                        WallPaper.this.m_listView.setLayoutParams(new FrameLayout.LayoutParams(FoxActivity_Core.ScreenWidth, WallPaper.WPListPos_Hight, 17));
                                        ProgressBar progressBar = new ProgressBar(WallPaper.context);
                                        progressBar.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
                                        WallPaper.this.m_listView.addView(progressBar);
                                        WallPaper.this.m_itemView = new FrameLayout(WallPaper.context);
                                        WallPaper.this.m_itemView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                                        WallPaper.this.m_itemView.setVisibility(8);
                                        WallPaper.this.m_itemView.setBackgroundColor(-12303292);
                                        WallPaper.this.m_rootFrame.addView(WallPaper.this.m_listView);
                                        WallPaper.this.m_rootFrame.addView(WallPaper.this.m_itemView);
                                        return;
                                    case 2:
                                        WallPaper.this.m_listView.removeAllViews();
                                        WallPaper.WPListPos_GridRowNum = WallPaper.WPListPos_Hight / (WallPaper.wpListGridHeight + WallPaper.WPhpListGridVSpacing);
                                        WallPaper.WPListPos_GridColNum = FoxActivity_Core.ScreenWidth / (WallPaper.wpListGridWidth + WallPaper.WPhpListGridHSpacing);
                                        int r12 = WallPaper.WPListPos_GridRowNum * WallPaper.WPListPos_GridColNum;
                                        if (WallPaper.this.m_itemlist.size() > 0) {
                                            Iterator it = WallPaper.this.m_itemlist.iterator();
                                            while (it.hasNext()) {
                                                WallPaper.this.CreateListItemView((WPItemInfo) it.next());
                                            }
                                            FrameLayout frameLayout = new FrameLayout(WallPaper.context);
                                            WallPaper.this.mGrid = new GridView(WallPaper.context);
                                            WallPaper.this.mGrid.setVerticalSpacing(WallPaper.WPhpListGridVSpacing);
                                            WallPaper.this.mGrid.setHorizontalSpacing(WallPaper.WPhpListGridHSpacing);
                                            WallPaper.this.mGrid.setAdapter((ListAdapter) WallPaper.this.new WPItemAdapter());
                                            if (WallPaper.this.m_itemlist.size() > r12) {
                                                WallPaper.WPListPos_GridColNum = ((WallPaper.this.m_itemlist.size() + WallPaper.WPListPos_GridRowNum) - 1) / WallPaper.WPListPos_GridRowNum;
                                            }
                                            WallPaper.this.mGrid.setNumColumns(WallPaper.WPListPos_GridColNum);
                                            WallPaper.this.mGrid.setLayoutParams(new FrameLayout.LayoutParams((WallPaper.wpListGridWidth + WallPaper.WPhpListGridHSpacing) * WallPaper.WPListPos_GridColNum, WallPaper.WPListPos_Hight));
                                            frameLayout.addView(WallPaper.this.mGrid);
                                            WallPaper.this.m_listView.addView(frameLayout);
                                            WallPaper.this.m_curGridSelId = 0;
                                            return;
                                        }
                                        return;
                                    case 3:
                                        int r13 = message.arg1;
                                        if (r13 < WallPaper.this.m_itemlist.size() && (linearLayout = (wPItemInfo = (WPItemInfo) WallPaper.this.m_itemlist.get(r13)).m_view) != null) {
                                            linearLayout.removeAllViews();
                                            ImageView imageView = new ImageView(WallPaper.context);
                                            if (wPItemInfo.iconBmp == null) {
                                                imageView.setImageDrawable(WallPaper.context.getResources().getDrawable(android.R.drawable.stat_notify_error));
                                            } else {
                                                imageView.setImageBitmap(wPItemInfo.iconBmp);
                                            }
                                            if (wPItemInfo.isNew) {
                                                FrameLayout frameLayout2 = new FrameLayout(WallPaper.context);
                                                frameLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, 85, 17.0f));
                                                frameLayout2.addView(imageView);
                                                ImageView imageView2 = new ImageView(WallPaper.context);
                                                imageView2.setLayoutParams(new FrameLayout.LayoutParams(WallPaper.wpNewWidth, 36, 51));
                                                imageView2.setImageDrawable(WallPaper.context.getResources().getDrawable(R.drawable.d_mult_new));
                                                frameLayout2.addView(imageView2);
                                                linearLayout.addView(frameLayout2);
                                            } else {
                                                imageView.setLayoutParams(new LinearLayout.LayoutParams(-1, 85, 17.0f));
                                                linearLayout.addView(imageView);
                                            }
                                            TextView textView = new TextView(WallPaper.context);
                                            textView.setText(wPItemInfo.commet);
                                            textView.setTextColor(-1);
                                            textView.setGravity(81);
                                            linearLayout.addView(textView);
                                            WallPaper.this.m_listView.requestLayout();
                                            return;
                                        }
                                        return;
                                    case 4:
                                        int r14 = message.arg1;
                                        if (r14 >= WallPaper.this.m_itemlist.size()) {
                                            return;
                                        }
                                        WPItemInfo wPItemInfo2 = (WPItemInfo) WallPaper.this.m_itemlist.get(r14);
                                        if (wPItemInfo2.m_view != null) {
                                            WallPaper.this.m_listView.setVisibility(8);
                                            WallPaper.this.m_itemView.setVisibility(0);
                                            WallPaper.this.m_itemView.removeAllViews();
                                            ImageView imageView3 = new ImageView(WallPaper.context);
                                            imageView3.setScaleType(ImageView.ScaleType.FIT_CENTER);
                                            imageView3.setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 17));
                                            WallPaper.this.m_itemView.addView(imageView3);
                                            if (WallPaper.this.m_curItemBmp != null && WallPaper.this.m_curItemBmpId == wPItemInfo2.id) {
                                                imageView3.setImageBitmap(WallPaper.this.m_curItemBmp);
                                                WallPaper.this.CreateItemViewSaveButton(wPItemInfo2);
                                            } else {
                                                ProgressBar progressBar2 = new ProgressBar(WallPaper.context);
                                                progressBar2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
                                                WallPaper.this.m_itemView.addView(progressBar2);
                                            }
                                            WallPaper.this.CreateItemViewBackButton(wPItemInfo2);
                                        }
                                        int unused = WallPaper.m_state = 2;
                                        return;
                                    case 5:
                                        WallPaper.this.m_listView.setVisibility(0);
                                        WallPaper.this.m_itemView.setVisibility(8);
                                        int unused2 = WallPaper.m_state = 1;
                                        return;
                                    case 6:
                                        int r15 = message.arg1;
                                        if (r15 >= WallPaper.this.m_itemlist.size()) {
                                            return;
                                        }
                                        WPItemInfo wPItemInfo3 = (WPItemInfo) WallPaper.this.m_itemlist.get(r15);
                                        if (wPItemInfo3.m_view != null) {
                                            WallPaper.this.m_itemView.removeAllViews();
                                            if (WallPaper.this.m_curItemBmp != null && WallPaper.this.m_curItemBmpId == wPItemInfo3.id) {
                                                ImageView imageView4 = new ImageView(WallPaper.context);
                                                imageView4.setScaleType(ImageView.ScaleType.FIT_CENTER);
                                                imageView4.setImageBitmap(WallPaper.this.m_curItemBmp);
                                                imageView4.setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 17));
                                                WallPaper.this.m_itemView.addView(imageView4);
                                                WallPaper.this.CreateItemViewSaveButton(wPItemInfo3);
                                            } else {
                                                ImageView imageView5 = new ImageView(WallPaper.context);
                                                imageView5.setScaleType(ImageView.ScaleType.FIT_CENTER);
                                                imageView5.setImageDrawable(WallPaper.context.getResources().getDrawable(android.R.drawable.stat_notify_error));
                                                imageView5.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
                                                WallPaper.this.m_itemView.addView(imageView5);
                                            }
                                            WallPaper.this.CreateItemViewBackButton(wPItemInfo3);
                                            return;
                                        }
                                        return;
                                    case 7:
                                        WallPaper.this.m_isSaving = true;
                                        ProgressBar progressBar3 = new ProgressBar(WallPaper.context);
                                        progressBar3.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
                                        WallPaper.this.m_itemView.addView(progressBar3);
                                        return;
                                    case 8:
                                        AlertDialog.Builder builder = new AlertDialog.Builder(WallPaper.context);
                                        builder.setMessage(android.R.string.ok).setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() { // from class: com.mineloader.fox.WallPaper.4.1.2
                                            @Override // android.content.DialogInterface.OnClickListener
                                            public void onClick(DialogInterface dialogInterface, int r3) {
                                                dialogInterface.cancel();
                                            }
                                        }).setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.mineloader.fox.WallPaper.4.1.1
                                            @Override // android.content.DialogInterface.OnKeyListener
                                            public boolean onKey(DialogInterface dialogInterface, int r3, KeyEvent keyEvent) {
                                                boolean z = foxJniLib.isPadConfirmButton(r3) || foxJniLib.isPadCancelButton(r3);
                                                if (z) {
                                                    dialogInterface.cancel();
                                                }
                                                return z;
                                            }
                                        });
                                        builder.setMessage(R.string.wall_complete_capture);
                                        builder.create().show();
                                        WallPaper.this.m_isSaving = false;
                                        WallPaper.this.ui_handler.sendEmptyMessage(5);
                                        return;
                                    default:
                                        return;
                                }
                            }
                            if (WallPaper.this.m_listView != null) {
                                WallPaper.this.m_rootFrame.removeView(WallPaper.this.m_listView);
                                WallPaper.this.m_listView.removeAllViews();
                                WallPaper.this.m_listView = null;
                            }
                            if (WallPaper.this.m_itemView != null) {
                                WallPaper.this.m_rootFrame.removeView(WallPaper.this.m_itemView);
                                WallPaper.this.m_itemView.removeAllViews();
                                WallPaper.this.m_itemView = null;
                            }
                            if (WallPaper.this.mGrid != null) {
                                WallPaper.this.mGrid = null;
                            }
                            for (WPItemInfo wPItemInfo4 : WallPaper.this.m_itemlist) {
                                if (wPItemInfo4.m_view != null) {
                                    wPItemInfo4.m_view.removeAllViews();
                                    wPItemInfo4.m_view = null;
                                }
                            }
                            synchronized (WallPaper._Inst) {
                                WallPaper._Inst.notify();
                            }
                        }
                    };
                }
                if (WallPaper.this.m_foxEvtHandler == null) {
                    WallPaper.this.m_foxEvtHandler = new foxJniLib.foxEventHandler() { // from class: com.mineloader.fox.WallPaper.4.2
                        @Override // com.mineloader.fox.foxJniLib.foxEventHandler
                        public boolean OnKeyEvent(int r3, int r4) {
                            if (WallPaper.this.ui_handler == null) {
                                return false;
                            }
                            Message messageObtain = Message.obtain();
                            messageObtain.what = 10;
                            messageObtain.arg1 = r3;
                            messageObtain.arg2 = r4;
                            WallPaper.this.ui_handler.sendMessage(messageObtain);
                            return WallPaper.m_state == 2;
                        }
                    };
                    foxJniLib.RegistfoxEventHandler(WallPaper.this.m_foxEvtHandler);
                }
                WallPaper.this.m_listDLThread = new Thread(new Runnable() { // from class: com.mineloader.fox.WallPaper.4.3
                    @Override // java.lang.Runnable
                    public void run() {
                        WallPaper.this.ui_handler.sendEmptyMessage(1);
                        try {
                            DocumentBuilder documentBuilderNewDocumentBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
                            InputStream inputStream = ((HttpURLConnection) new URL(WallPaper.PORTAL_APP_SERVER + WallPaper.getLocaleDirName() + "/sonicapp.xml").openConnection()).getInputStream();
                            Document document = documentBuilderNewDocumentBuilder.parse(inputStream);
                            inputStream.close();
                            NodeList elementsByTagName = document.getElementsByTagName("wallpaper");
                            int length = elementsByTagName.getLength();
                            for (int r4 = 0; r4 < length; r4++) {
                                Element element = (Element) elementsByTagName.item(r4);
                                WPItemInfo wPItemInfo = new WPItemInfo();
                                for (Node firstChild = element.getFirstChild(); firstChild != null; firstChild = firstChild.getNextSibling()) {
                                    String nodeName = firstChild.getNodeName();
                                    if (nodeName.equals("period")) {
                                        wPItemInfo.expired = WallPaper.this.CheakPeriod(firstChild.getTextContent());
                                    } else if (nodeName.equals("image")) {
                                        wPItemInfo.name = firstChild.getTextContent();
                                    } else if (nodeName.equals("icon")) {
                                        wPItemInfo.iconName = firstChild.getTextContent();
                                    } else if (nodeName.equals(ClientCookie.COMMENT_ATTR)) {
                                        wPItemInfo.commet = firstChild.getTextContent();
                                    }
                                }
                                if (wPItemInfo.name != null) {
                                    wPItemInfo.id = WallPaper.this.m_itemlist.size();
                                    WallPaper.this.m_itemlist.add(wPItemInfo);
                                }
                            }
                            inputStream.close();
                        } catch (Exception e) {
                            Log.e(WallPaper.TAG, "fail to download xml file" + e.getMessage());
                            WallPaper.this.m_itemlist.clear();
                        }
                        if (Thread.interrupted()) {
                            return;
                        }
                        WallPaper.this.ui_handler.sendEmptyMessage(2);
                        for (WPItemInfo wPItemInfo2 : WallPaper.this.m_itemlist) {
                            try {
                                InputStream inputStream2 = ((HttpURLConnection) new URL(WallPaper.PORTAL_APP_SERVER + WallPaper.getLocaleDirName() + "/" + wPItemInfo2.iconName).openConnection()).getInputStream();
                                wPItemInfo2.iconBmp = BitmapFactory.decodeStream(inputStream2);
                                inputStream2.close();
                            } catch (Exception unused) {
                                Log.w(WallPaper.TAG, "failed downloading icon" + wPItemInfo2.iconName);
                            }
                            if (Thread.interrupted()) {
                                return;
                            }
                            if (WallPaper.this.GetNewFlag(wPItemInfo2.id)) {
                                wPItemInfo2.isNew = true;
                            }
                            if (wPItemInfo2.iconBmp != null) {
                                Message messageObtain = Message.obtain();
                                messageObtain.what = 3;
                                messageObtain.arg1 = wPItemInfo2.id;
                                WallPaper.this.ui_handler.sendMessage(messageObtain);
                            }
                        }
                        int unused2 = WallPaper.m_state = 1;
                    }
                }, "WPListDown");
                WallPaper.this.m_listDLThread.start();
            }
        });
    }

    public int GetState() {
        return m_state;
    }
}
