package com.bda.controller;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class MotionEvent extends BaseEvent implements Parcelable {
    public static final int AXIS_LTRIGGER = 17;
    public static final int AXIS_RTRIGGER = 18;
    public static final int AXIS_RZ = 14;
    public static final int AXIS_X = 0;
    public static final int AXIS_Y = 1;
    public static final int AXIS_Z = 11;
    public static final Parcelable.Creator<MotionEvent> CREATOR = new ParcelableCreator();
    final SparseArray<Float> mAxis;
    final SparseArray<Float> mPrecision;

    @Override // com.bda.controller.BaseEvent, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final int findPointerIndex(int r1) {
        return -1;
    }

    public final int getPointerCount() {
        return 1;
    }

    public final int getPointerId(int r1) {
        return 0;
    }

    public MotionEvent(long j, int r3, float f, float f2, float f3, float f4, float f5, float f6) {
        super(j, r3);
        SparseArray<Float> sparseArray = new SparseArray<>(4);
        this.mAxis = sparseArray;
        sparseArray.put(0, Float.valueOf(f));
        sparseArray.put(1, Float.valueOf(f2));
        sparseArray.put(11, Float.valueOf(f3));
        sparseArray.put(14, Float.valueOf(f4));
        SparseArray<Float> sparseArray2 = new SparseArray<>(2);
        this.mPrecision = sparseArray2;
        sparseArray2.put(0, Float.valueOf(f5));
        sparseArray2.put(1, Float.valueOf(f6));
    }

    public MotionEvent(long j, int r6, int[] r7, float[] fArr, int[] r9, float[] fArr2) {
        super(j, r6);
        int length = r7.length;
        this.mAxis = new SparseArray<>(length);
        for (int r8 = 0; r8 < length; r8++) {
            this.mAxis.put(r7[r8], Float.valueOf(fArr[r8]));
        }
        int length2 = r9.length;
        this.mPrecision = new SparseArray<>(length2);
        for (int r5 = 0; r5 < length2; r5++) {
            this.mPrecision.put(r9[r5], Float.valueOf(fArr2[r5]));
        }
    }

    MotionEvent(Parcel parcel) {
        super(parcel);
        int r0 = parcel.readInt();
        this.mAxis = new SparseArray<>(r0);
        for (int r2 = 0; r2 < r0; r2++) {
            this.mAxis.put(parcel.readInt(), Float.valueOf(parcel.readFloat()));
        }
        this.mPrecision = new SparseArray<>(parcel.readInt());
        for (int r1 = 0; r1 < r0; r1++) {
            this.mPrecision.put(parcel.readInt(), Float.valueOf(parcel.readFloat()));
        }
    }

    public final float getAxisValue(int r2) {
        return getAxisValue(r2, 0);
    }

    public final float getAxisValue(int r2, int r3) {
        if (r3 == 0) {
            return this.mAxis.get(r2, Float.valueOf(0.0f)).floatValue();
        }
        return 0.0f;
    }

    public final float getRawX() {
        return getX();
    }

    public final float getRawY() {
        return getY();
    }

    public final float getX() {
        return getAxisValue(0, 0);
    }

    public final float getX(int r2) {
        return getAxisValue(0, r2);
    }

    public final float getXPrecision() {
        return this.mPrecision.get(0, Float.valueOf(0.0f)).floatValue();
    }

    public final float getY() {
        return getAxisValue(1, 0);
    }

    public final float getY(int r2) {
        return getAxisValue(1, r2);
    }

    public final float getYPrecision() {
        return this.mPrecision.get(1, Float.valueOf(0.0f)).floatValue();
    }

    @Override // com.bda.controller.BaseEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int r5) {
        super.writeToParcel(parcel, r5);
        int size = this.mAxis.size();
        parcel.writeInt(size);
        for (int r1 = 0; r1 < size; r1++) {
            parcel.writeInt(this.mAxis.keyAt(r1));
            parcel.writeFloat(this.mAxis.valueAt(r1).floatValue());
        }
        int size2 = this.mPrecision.size();
        parcel.writeInt(size2);
        for (int r0 = 0; r0 < size2; r0++) {
            parcel.writeInt(this.mPrecision.keyAt(r0));
            parcel.writeFloat(this.mPrecision.valueAt(r0).floatValue());
        }
    }

    static class ParcelableCreator implements Parcelable.Creator<MotionEvent> {
        ParcelableCreator() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MotionEvent createFromParcel(Parcel parcel) {
            return new MotionEvent(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MotionEvent[] newArray(int r1) {
            return new MotionEvent[r1];
        }
    }
}
