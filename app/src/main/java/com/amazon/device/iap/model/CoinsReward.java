package com.amazon.device.iap.model;

/* JADX INFO: loaded from: classes.dex */
public final class CoinsReward {
    private final int amount;

    protected CoinsReward(int r1) {
        this.amount = r1;
    }

    protected static final CoinsReward from(int r1) {
        if (r1 > 0) {
            return new CoinsReward(r1);
        }
        return null;
    }

    public int getAmount() {
        return this.amount;
    }
}
