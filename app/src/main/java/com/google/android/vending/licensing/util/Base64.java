package com.google.android.vending.licensing.util;


/* JADX INFO: loaded from: classes.dex */
public class Base64 {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final boolean DECODE = false;
    public static final boolean ENCODE = true;
    private static final byte EQUALS_SIGN = 61;
    private static final byte EQUALS_SIGN_ENC = -1;
    private static final byte[] ALPHABET = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
    private static final byte[] WEBSAFE_ALPHABET = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};
    private static final byte WHITE_SPACE_ENC = -5;
    private static final byte NEW_LINE = 10;
    private static final byte[] DECODABET = {-9, -9, -9, -9, -9, -9, -9, -9, -9, WHITE_SPACE_ENC, WHITE_SPACE_ENC, -9, -9, WHITE_SPACE_ENC, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, WHITE_SPACE_ENC, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, -9, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, NEW_LINE, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, -9, -9, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9};
    private static final byte[] WEBSAFE_DECODABET = {-9, -9, -9, -9, -9, -9, -9, -9, -9, WHITE_SPACE_ENC, WHITE_SPACE_ENC, -9, -9, WHITE_SPACE_ENC, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, WHITE_SPACE_ENC, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, NEW_LINE, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, 63, -9, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9};

    private Base64() {
    }

    private static byte[] encode3to4(byte[] bArr, int r5, int r6, byte[] bArr2, int r8, byte[] bArr3) {
        int r4 = (r6 > 0 ? (bArr[r5] << 24) >>> 8 : 0) | (r6 > 1 ? (bArr[r5 + 1] << 24) >>> 16 : 0) | (r6 > 2 ? (bArr[r5 + 2] << 24) >>> 24 : 0);
        if (r6 == 1) {
            bArr2[r8] = bArr3[r4 >>> 18];
            bArr2[r8 + 1] = bArr3[(r4 >>> 12) & 63];
            bArr2[r8 + 2] = 61;
            bArr2[r8 + 3] = 61;
            return bArr2;
        }
        if (r6 == 2) {
            bArr2[r8] = bArr3[r4 >>> 18];
            bArr2[r8 + 1] = bArr3[(r4 >>> 12) & 63];
            bArr2[r8 + 2] = bArr3[(r4 >>> 6) & 63];
            bArr2[r8 + 3] = 61;
            return bArr2;
        }
        if (r6 != 3) {
            return bArr2;
        }
        bArr2[r8] = bArr3[r4 >>> 18];
        bArr2[r8 + 1] = bArr3[(r4 >>> 12) & 63];
        bArr2[r8 + 2] = bArr3[(r4 >>> 6) & 63];
        bArr2[r8 + 3] = bArr3[r4 & 63];
        return bArr2;
    }

    public static String encode(byte[] bArr) {
        return encode(bArr, 0, bArr.length, ALPHABET, true);
    }

    public static String encodeWebSafe(byte[] bArr, boolean z) {
        return encode(bArr, 0, bArr.length, WEBSAFE_ALPHABET, z);
    }

    public static String encode(byte[] bArr, int r2, int r3, byte[] bArr2, boolean z) {
        byte[] bArrEncode = encode(bArr, r2, r3, bArr2, Integer.MAX_VALUE);
        int length = bArrEncode.length;
        while (!z && length > 0 && bArrEncode[length - 1] == 61) {
            length--;
        }
        return new String(bArrEncode, 0, length);
    }

    public static byte[] encode(byte[] bArr, int r12, int r13, byte[] bArr2, int r15) {
        int r0 = ((r13 + 2) / 3) * 4;
        byte[] bArr3 = new byte[r0 + (r0 / r15)];
        int r1 = r13 - 2;
        int r3 = 0;
        int r7 = 0;
        int r8 = 0;
        while (r3 < r1) {
            int r4 = ((bArr[r3 + r12] << 24) >>> 8) | ((bArr[(r3 + 1) + r12] << 24) >>> 16) | ((bArr[(r3 + 2) + r12] << 24) >>> 24);
            bArr3[r7] = bArr2[r4 >>> 18];
            int r5 = r7 + 1;
            bArr3[r5] = bArr2[(r4 >>> 12) & 63];
            bArr3[r7 + 2] = bArr2[(r4 >>> 6) & 63];
            bArr3[r7 + 3] = bArr2[r4 & 63];
            r8 += 4;
            if (r8 == r15) {
                bArr3[r7 + 4] = NEW_LINE;
                r7 = r5;
                r8 = 0;
            }
            r3 += 3;
            r7 += 4;
        }
        if (r3 < r13) {
            encode3to4(bArr, r3 + r12, r13 - r3, bArr3, r7, bArr2);
            if (r8 + 4 == r15) {
                bArr3[r7 + 4] = NEW_LINE;
            }
        }
        return bArr3;
    }

    private static int decode4to3(byte[] bArr, int r6, byte[] bArr2, int r8, byte[] bArr3) {
        byte b = bArr[r6 + 2];
        if (b == 61) {
            bArr2[r8] = (byte) ((((bArr3[bArr[r6 + 1]] << 24) >>> 12) | ((bArr3[bArr[r6]] << 24) >>> 6)) >>> 16);
            return 1;
        }
        byte b2 = bArr[r6 + 3];
        if (b2 == 61) {
            int r5 = ((bArr3[bArr[r6 + 1]] << 24) >>> 12) | ((bArr3[bArr[r6]] << 24) >>> 6) | ((bArr3[b] << 24) >>> 18);
            bArr2[r8] = (byte) (r5 >>> 16);
            bArr2[r8 + 1] = (byte) (r5 >>> 8);
            return 2;
        }
        int r7 = ((bArr3[bArr[r6 + 1]] << 24) >>> 12) | ((bArr3[bArr[r6]] << 24) >>> 6) | ((bArr3[b] << 24) >>> 18) | ((bArr3[b2] << 24) >>> 24);
        bArr2[r8] = (byte) (r7 >> 16);
        bArr2[r8 + 1] = (byte) (r7 >> 8);
        bArr2[r8 + 2] = (byte) r7;
        return 3;
    }

    public static byte[] decode(String str) throws Base64DecoderException {
        byte[] bytes = str.getBytes();
        return decode(bytes, 0, bytes.length);
    }

    public static byte[] decodeWebSafe(String str) throws Base64DecoderException {
        byte[] bytes = str.getBytes();
        return decodeWebSafe(bytes, 0, bytes.length);
    }

    public static byte[] decode(byte[] bArr) throws Base64DecoderException {
        return decode(bArr, 0, bArr.length);
    }

    public static byte[] decodeWebSafe(byte[] bArr) throws Base64DecoderException {
        return decodeWebSafe(bArr, 0, bArr.length);
    }

    public static byte[] decode(byte[] bArr, int r2, int r3) throws Base64DecoderException {
        return decode(bArr, r2, r3, DECODABET);
    }

    public static byte[] decodeWebSafe(byte[] bArr, int r2, int r3) throws Base64DecoderException {
        return decode(bArr, r2, r3, WEBSAFE_DECODABET);
    }

    public static byte[] decode(byte[] bArr, int r17, int r18, byte[] bArr2) throws Base64DecoderException {
        byte[] bArr3 = new byte[((r18 * 3) / 4) + 2];
        byte[] bArr4 = new byte[4];
        int r8 = 0;
        int r9 = 0;
        for (int r7 = 0; r7 < r18; r7++) {
            int r12 = r7 + r17;
            byte b = (byte) (bArr[r12] & 127);
            byte b2 = bArr2[b];
            if (b2 < -5) {
                throw new Base64DecoderException("Bad Base64 input character at " + r7 + ": " + ((int) bArr[r12]) + "(decimal)");
            }
            if (b2 >= -1) {
                if (b == 61) {
                    int r13 = r18 - r7;
                    byte b3 = (byte) (bArr[(r18 - 1) + r17] & 127);
                    if (r8 == 0 || r8 == 1) {
                        throw new Base64DecoderException("invalid padding byte '=' at byte offset " + r7);
                    }
                    if ((r8 == 3 && r13 > 2) || (r8 == 4 && r13 > 1)) {
                        throw new Base64DecoderException("padding byte '=' falsely signals end of encoded value at offset " + r7);
                    }
                    if (b3 != 61 && b3 != 10) {
                        throw new Base64DecoderException("encoded value has invalid trailing byte");
                    }
                    break;
                    break;
                }
                int r10 = r8 + 1;
                bArr4[r8] = b;
                if (r10 == 4) {
                    r9 += decode4to3(bArr4, 0, bArr3, r9, bArr2);
                    r8 = 0;
                } else {
                    r8 = r10;
                }
            }
        }
        if (r8 != 0) {
            if (r8 == 1) {
                throw new Base64DecoderException("single trailing character at offset " + (r18 - 1));
            }
            bArr4[r8] = 61;
            r9 += decode4to3(bArr4, 0, bArr3, r9, bArr2);
        }
        byte[] bArr5 = new byte[r9];
        System.arraycopy(bArr3, 0, bArr5, 0, r9);
        return bArr5;
    }
}
