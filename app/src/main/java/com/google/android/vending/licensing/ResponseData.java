package com.google.android.vending.licensing;

import android.text.TextUtils;
import com.amazon.a.a.o.b.f;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class ResponseData {
    public String extra;
    public int nonce;
    public String packageName;
    public int responseCode;
    public long timestamp;
    public String userId;
    public String versionCode;

    public static ResponseData parse(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Wrong number of fields.");
        }
        int r1 = str.indexOf(58);
        String strSubstring = "";
        if (-1 != r1) {
            String strSubstring2 = str.substring(0, r1);
            strSubstring = r1 < str.length() ? str.substring(r1 + 1) : "";
            str = strSubstring2;
        }
        String[] strArrSplit = TextUtils.split(str, Pattern.quote(f.c));
        if (strArrSplit.length < 6) {
            throw new IllegalArgumentException("Wrong number of fields.");
        }
        ResponseData responseData = new ResponseData();
        responseData.extra = strSubstring;
        responseData.responseCode = Integer.parseInt(strArrSplit[0]);
        responseData.nonce = Integer.parseInt(strArrSplit[1]);
        responseData.packageName = strArrSplit[2];
        responseData.versionCode = strArrSplit[3];
        responseData.userId = strArrSplit[4];
        responseData.timestamp = Long.parseLong(strArrSplit[5]);
        return responseData;
    }

    public String toString() {
        return TextUtils.join(f.c, new Object[]{Integer.valueOf(this.responseCode), Integer.valueOf(this.nonce), this.packageName, this.versionCode, this.userId, Long.valueOf(this.timestamp)});
    }
}
