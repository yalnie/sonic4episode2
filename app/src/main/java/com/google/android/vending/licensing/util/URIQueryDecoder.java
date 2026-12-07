package com.google.android.vending.licensing.util;

import android.util.Log;
import com.amazon.a.a.o.b.f;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URLDecoder;
import java.util.Map;
import java.util.Scanner;

/* JADX INFO: loaded from: classes.dex */
public class URIQueryDecoder {
    private static final String TAG = "URIQueryDecoder";

    public static void DecodeQuery(URI r5, Map<String, String> map) {
        String strDecode;
        Scanner scanner = new Scanner(r5.getRawQuery());
        scanner.useDelimiter("&");
        while (scanner.hasNext()) {
            try {
                String[] strArrSplit = scanner.next().split(f.b);
                if (strArrSplit.length == 1) {
                    strDecode = null;
                } else if (strArrSplit.length == 2) {
                    strDecode = URLDecoder.decode(strArrSplit[1], "UTF-8");
                } else {
                    throw new IllegalArgumentException("query parameter invalid");
                }
                map.put(URLDecoder.decode(strArrSplit[0], "UTF-8"), strDecode);
            } catch (UnsupportedEncodingException unused) {
                Log.e(TAG, "UTF-8 Not Recognized as a charset.  Device configuration Error.");
                return;
            }
        }
    }
}
