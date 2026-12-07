package com.sega;

/* JADX INFO: loaded from: classes.dex */
public enum RESULT {
    S_OK(0),
    S_ERROR(1),
    S_FAILED(2),
    S_NOT_INITED(3),
    S_INITED(4),
    S_NETWORK_ERROR(5),
    S_NOT_EXIST(6),
    S_EXIST(7),
    S_NULL_POINTER(8),
    S_NOT_SIGNED_IN(9),
    S_EMPTY(10),
    S_FULL(11),
    S_PAUSE(12),
    S_RUN(13),
    S_SAME_VALUE(14),
    S_DIFF_VALUE(15);

    private final int value;

    RESULT(int r3) {
        this.value = r3;
    }

    public int getValue() {
        return this.value;
    }

    public boolean Compare(int r2) {
        return this.value == r2;
    }

    public static RESULT createValue(int r3) {
        RESULT[] resultArrValues = values();
        for (int r1 = 0; r1 < resultArrValues.length; r1++) {
            if (resultArrValues[r1].Compare(r3)) {
                return resultArrValues[r1];
            }
        }
        return S_OK;
    }
}
