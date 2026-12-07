package com.google.android.vending.licensing;

import android.text.TextUtils;
import android.util.Log;
import java.security.PublicKey;

/* JADX INFO: loaded from: classes.dex */
class LicenseValidator {
    private static final int ERROR_CONTACTING_SERVER = 257;
    private static final int ERROR_INVALID_PACKAGE_NAME = 258;
    private static final int ERROR_NON_MATCHING_UID = 259;
    private static final int ERROR_NOT_MARKET_MANAGED = 3;
    private static final int ERROR_OVER_QUOTA = 5;
    private static final int ERROR_SERVER_FAILURE = 4;
    private static final int LICENSED = 0;
    private static final int LICENSED_OLD_KEY = 2;
    private static final int NOT_LICENSED = 1;
    private static final String SIGNATURE_ALGORITHM = "SHA1withRSA";
    private static final String TAG = "LicenseValidator";
    private final LicenseCheckerCallback mCallback;
    private final DeviceLimiter mDeviceLimiter;
    private final int mNonce;
    private final String mPackageName;
    private final Policy mPolicy;
    private final String mVersionCode;

    LicenseValidator(Policy policy, DeviceLimiter deviceLimiter, LicenseCheckerCallback licenseCheckerCallback, int r4, String str, String str2) {
        this.mPolicy = policy;
        this.mDeviceLimiter = deviceLimiter;
        this.mCallback = licenseCheckerCallback;
        this.mNonce = r4;
        this.mPackageName = str;
        this.mVersionCode = str2;
    }

    public LicenseCheckerCallback getCallback() {
        return this.mCallback;
    }

    public int getNonce() {
        return this.mNonce;
    }

    public String getPackageName() {
        return this.mPackageName;
    }

    public void verify(PublicKey publicKey, int r6, String str, String str2) {
        ResponseData responseData;
        String str3;
        if (r6 == 0 || r6 == 1 || r6 == 2) {
            try {
                ResponseData responseData2 = ResponseData.parse(str);
                if (responseData2.responseCode != r6) {
                    Log.e(TAG, "Response codes don't match.");
                    handleInvalidResponse();
                    return;
                }
                if (responseData2.nonce != this.mNonce) {
                    Log.e(TAG, "Nonce doesn't match.");
                    handleInvalidResponse();
                    return;
                }
                if (!responseData2.packageName.equals(this.mPackageName)) {
                    Log.e(TAG, "Package name doesn't match.");
                    handleInvalidResponse();
                    return;
                } else {
                    if (!responseData2.versionCode.equals(this.mVersionCode)) {
                        Log.e(TAG, "Version codes don't match.");
                        handleInvalidResponse();
                        return;
                    }
                    String str4 = responseData2.userId;
                    if (TextUtils.isEmpty(str4)) {
                        Log.e(TAG, "User identifier is empty.");
                        handleInvalidResponse();
                        return;
                    } else {
                        responseData = responseData2;
                        str3 = str4;
                    }
                }
            } catch (IllegalArgumentException unused) {
                Log.e(TAG, "Could not parse response.");
                handleInvalidResponse();
                return;
            }
        } else {
            str3 = null;
            responseData = null;
        }
        if (r6 != 0) {
            if (r6 == 1) {
                handleResponse(Policy.NOT_LICENSED, responseData);
                return;
            }
            if (r6 != 2) {
                if (r6 == 3) {
                    handleApplicationError(3);
                    return;
                }
                if (r6 == 4) {
                    Log.w(TAG, "An error has occurred on the licensing server.");
                    handleResponse(Policy.RETRY, responseData);
                    return;
                }
                if (r6 != 5) {
                    switch (r6) {
                        case 257:
                            Log.w(TAG, "Error contacting licensing server.");
                            handleResponse(Policy.RETRY, responseData);
                            break;
                        case ERROR_INVALID_PACKAGE_NAME /* 258 */:
                            handleApplicationError(1);
                            break;
                        case ERROR_NON_MATCHING_UID /* 259 */:
                            handleApplicationError(2);
                            break;
                        default:
                            Log.e(TAG, "Unknown response code for license check.");
                            handleInvalidResponse();
                            break;
                    }
                }
                Log.w(TAG, "Licensing server is refusing to talk to this device, over quota.");
                handleResponse(Policy.RETRY, responseData);
                return;
            }
        }
        handleResponse(this.mDeviceLimiter.isDeviceAllowed(str3), responseData);
    }

    private void handleResponse(int r2, ResponseData responseData) {
        this.mPolicy.processServerResponse(r2, responseData);
        if (this.mPolicy.allowAccess()) {
            this.mCallback.allow(r2);
        } else {
            this.mCallback.dontAllow(r2);
        }
    }

    private void handleApplicationError(int r2) {
        this.mCallback.applicationError(r2);
    }

    private void handleInvalidResponse() {
        this.mCallback.dontAllow(Policy.NOT_LICENSED);
    }
}
