package com.greenthrottle.gcs.api;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class ControllerInfo implements Parcelable {
    public static final Parcelable.Creator<ControllerInfo> CREATOR = new Parcelable.Creator<ControllerInfo>() { // from class: com.greenthrottle.gcs.api.ControllerInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ControllerInfo createFromParcel(Parcel parcel) {
            return new ControllerInfo(parcel, (ControllerInfo) null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ControllerInfo[] newArray(int r1) {
            return new ControllerInfo[r1];
        }
    };
    String m_btAddress;
    String m_name;
    int m_player_light;
    Boolean m_saved;
    ControllerState m_state;
    String m_systemCommonName;

    public enum ControllerState {
        INVALID,
        DISCOVERED,
        CONNECTED_UNBOUND,
        CONNECTED_BOUND,
        DISCONNECTED;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static ControllerState[] valuesCustom() {
            ControllerState[] controllerStateArrValuesCustom = values();
            int length = controllerStateArrValuesCustom.length;
            ControllerState[] controllerStateArr = new ControllerState[length];
            System.arraycopy(controllerStateArrValuesCustom, 0, controllerStateArr, 0, length);
            return controllerStateArr;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int r2) {
        parcel.writeString(this.m_btAddress);
        parcel.writeString(this.m_name);
        parcel.writeString(this.m_systemCommonName);
        parcel.writeValue(this.m_state);
        parcel.writeByte(this.m_saved.booleanValue() ? (byte) 1 : (byte) 0);
    }

    private ControllerInfo(Parcel parcel) {
        this.m_saved = false;
        this.m_player_light = 0;
        this.m_btAddress = parcel.readString();
        this.m_name = parcel.readString();
        this.m_systemCommonName = parcel.readString();
        this.m_state = (ControllerState) parcel.readValue(ControllerState.class.getClassLoader());
        this.m_saved = Boolean.valueOf(parcel.readByte() == 1);
    }

    /* synthetic */ ControllerInfo(Parcel parcel, ControllerInfo controllerInfo) {
        this(parcel);
    }

    public ControllerInfo(String str, ControllerState controllerState) {
        this.m_saved = false;
        this.m_player_light = 0;
        this.m_btAddress = str;
        setName(str);
        setSysCName(null);
        setState(controllerState);
    }

    public ControllerInfo(String str, ControllerState controllerState, boolean z) {
        this.m_saved = false;
        this.m_player_light = 0;
        this.m_btAddress = str;
        setName(str);
        setSysCName(null);
        setState(controllerState);
        this.m_saved = Boolean.valueOf(z);
    }

    public String btAddress() {
        return this.m_btAddress;
    }

    public String name() {
        return this.m_name;
    }

    public String updateName(String str) {
        String str2 = this.m_name;
        setName(str);
        return str2;
    }

    public void setName(String str) {
        if (str == null) {
            str = new String("");
        }
        this.m_name = str;
    }

    public boolean hasName() {
        String str = this.m_name;
        if (str != null) {
            return str.isEmpty();
        }
        return false;
    }

    public String sysCName() {
        return this.m_systemCommonName;
    }

    public String updateSysCName(String str) {
        String str2 = this.m_systemCommonName;
        setSysCName(str);
        return str2;
    }

    public void setSysCName(String str) {
        if (str == null) {
            str = new String("");
        }
        this.m_systemCommonName = str;
    }

    public boolean hasSysCName() {
        String str = this.m_systemCommonName;
        if (str != null) {
            return !str.isEmpty();
        }
        return false;
    }

    public ControllerState state() {
        return this.m_state;
    }

    public boolean isSaved() {
        return this.m_saved.booleanValue();
    }

    public ControllerState updateState(ControllerState controllerState) {
        ControllerState controllerState2 = this.m_state;
        setState(controllerState);
        return controllerState2;
    }

    public void setState(ControllerState controllerState) {
        if (controllerState == null) {
            controllerState = ControllerState.INVALID;
        }
        this.m_state = controllerState;
    }

    public static boolean controllerSetContainsBtAddr(Set<ControllerInfo> set, String str) {
        Iterator<ControllerInfo> it = set.iterator();
        while (it.hasNext()) {
            if (it.next().m_btAddress.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public void setPlayerLight(int r1) {
        this.m_player_light = r1;
    }

    public int getPlayerLight() {
        return this.m_player_light;
    }
}
