package com.greenthrottle.gcs.api;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ControllerEvent implements Parcelable {
    public static final Parcelable.Creator<ControllerEvent> CREATOR = new Parcelable.Creator<ControllerEvent>() { // from class: com.greenthrottle.gcs.api.ControllerEvent.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ControllerEvent createFromParcel(Parcel parcel) {
            return new ControllerEvent(parcel, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ControllerEvent[] newArray(int r1) {
            return new ControllerEvent[r1];
        }
    };
    protected static Double Default_Twist_Axis_Max;
    protected static Double Default_Twist_Axis_Min;
    protected static Double Default_X_Axis_Max;
    protected static Double Default_X_Axis_Min;
    protected static Double Default_Y_Axis_Max;
    protected static Double Default_Y_Axis_Min;
    protected static Double Default_Z_Axis_Max;
    protected static Double Default_Z_Axis_Min;
    protected Action m_action;
    protected CommonCodes m_cCode;
    protected String m_controllerId;
    protected HashMap<AnalogDataType, Double> m_optional_analogData;
    protected KeyEvent m_optional_assocKeyEvent;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public enum Action {
        INVALID,
        UPDATE,
        ACTION_DOWN,
        ACTION_UP,
        STROBE_TO_ON,
        STROBE_TO_OFF,
        RESERVED;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static Action[] valuesCustom() {
            Action[] actionArrValuesCustom = values();
            int length = actionArrValuesCustom.length;
            Action[] actionArr = new Action[length];
            System.arraycopy(actionArrValuesCustom, 0, actionArr, 0, length);
            return actionArr;
        }

        public static Action makeFromInt(int r1) {
            if (r1 >= 0 && r1 < valuesCustom().length) {
                return valuesCustom()[r1];
            }
            return RESERVED;
        }
    }

    public enum CommonCodes {
        __FIRST__(0, "don't use"),
        INVALID(-1, "(invalid)"),
        __BUTTONS_BEGIN__(0, "don't use"),
        A_BUTTON(0, "A Button"),
        B_BUTTON(1, "B Button"),
        C_BUTTON(2, "C Button"),
        D_BUTTON(3, "D Button"),
        X_BUTTON(4, "X Button"),
        Y_BUTTON(5, "Y Button"),
        BUTTON_1(6, "Button 1"),
        BUTTON_2(7, "Button 2"),
        BUTTON_3(8, "Button 3"),
        BUTTON_4(9, "Button 4"),
        START_BUTTON(15, "Start Button"),
        BACK_BUTTON(16, "Select Button"),
        HOME_BUTTON(17, "Home Button"),
        R1_BUTTON(20, "R1 Button"),
        R2_BUTTON(21, "R2 Button"),
        R3_BUTTON(22, "R3 Button"),
        L1_BUTTON(23, "L1 Button"),
        L2_BUTTON(24, "L2 Button"),
        L3_BUTTON(25, "L3 Button"),
        __BUTTONS_END__(25, "don't use"),
        __DPAD_BEGIN__(30, "don't use"),
        DPAD_UP(30, "DPAD Up"),
        DPAD_RIGHT(31, "DPAD Right"),
        DPAD_DOWN(32, "DPAD Down"),
        DPAD_LEFT(33, "DPAD Left"),
        __DPAD_END__(33, "don't use"),
        __ANALOG_DPAD_BEGIN__(40, "don't use"),
        LEFT_ANALOG_AS_DPAD_UP(40, "LEFT ANALOG-as-DPAD Up"),
        LEFT_ANALOG_AS_DPAD_RIGHT(41, "LEFT ANALOG-as-DPAD Right"),
        LEFT_ANALOG_AS_DPAD_DOWN(42, "LEFT ANALOG-as-DPAD Down"),
        LEFT_ANALOG_AS_DPAD_LEFT(43, "LEFT ANALOG-as-DPAD Left"),
        RIGHT_ANALOG_AS_DPAD_UP(50, "RIGHT ANALOG-as-DPAD Up"),
        RIGHT_ANALOG_AS_DPAD_RIGHT(51, "RIGHT ANALOG-as-DPAD Right"),
        RIGHT_ANALOG_AS_DPAD_DOWN(52, "RIGHT ANALOG-as-DPAD Down"),
        RIGHT_ANALOG_AS_DPAD_LEFT(53, "RIGHT ANALOG-as-DPAD Left"),
        __ANALOG_DPAD_END__(53, "don't use"),
        __ANALOG_BEGIN__(60, "don't use--convenience"),
        LEFT_ANALOG(60, "LEFT ANALOG STICK"),
        RIGHT_ANALOG(61, "RIGHT_ANALOG_STICK"),
        L2_ANALOG(62, "L2 ANALOG"),
        R2_ANALOG(63, "R2 ANALOG"),
        DIAL_ANALOG(64, "DIAL ANALOG"),
        __ANALOG_END__(64, "don't use--convenience"),
        __LAST__(64, "don't use"),
        RESERVED(1000, "message is too new for this API version");

        String name;
        int val;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static CommonCodes[] valuesCustom() {
            CommonCodes[] commonCodesArrValuesCustom = values();
            int length = commonCodesArrValuesCustom.length;
            CommonCodes[] commonCodesArr = new CommonCodes[length];
            System.arraycopy(commonCodesArrValuesCustom, 0, commonCodesArr, 0, length);
            return commonCodesArr;
        }

        CommonCodes(int r3, String str) {
            this.val = r3;
            this.name = str;
        }

        public static CommonCodes makeFromInt(int r1) {
            if (r1 >= 0 && r1 < valuesCustom().length) {
                return valuesCustom()[r1];
            }
            return RESERVED;
        }

        public static CommonCodes[] makeFromIntAllAlternatives(int r7) {
            if (r7 < __FIRST__.v() || r7 > __LAST__.v()) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (CommonCodes commonCodes : valuesCustom()) {
                if (r7 == commonCodes.v()) {
                    arrayList.add(commonCodes);
                }
            }
            if (arrayList.size() > 0) {
                return (CommonCodes[]) arrayList.toArray(new CommonCodes[arrayList.size()]);
            }
            return null;
        }

        public int v() {
            return this.val;
        }

        public String n() {
            return this.name;
        }

        public boolean isEqual(Object obj) {
            return obj != null && (obj instanceof CommonCodes) && v() == ((CommonCodes) obj).v();
        }
    }

    public enum AnalogDataType {
        INVALID,
        X_MIN,
        X_MAX,
        Y_MIN,
        Y_MAX,
        Z_MIN,
        Z_MAX,
        TWIST_MIN,
        TWIST_MAX,
        X_DATA,
        Y_DATA,
        Z_DATA,
        TWIST_DATA,
        RESERVED;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static AnalogDataType[] valuesCustom() {
            AnalogDataType[] analogDataTypeArrValuesCustom = values();
            int length = analogDataTypeArrValuesCustom.length;
            AnalogDataType[] analogDataTypeArr = new AnalogDataType[length];
            System.arraycopy(analogDataTypeArrValuesCustom, 0, analogDataTypeArr, 0, length);
            return analogDataTypeArr;
        }

        public static AnalogDataType makeFromInt(int r1) {
            if (r1 >= 0 && r1 < valuesCustom().length) {
                return valuesCustom()[r1];
            }
            return RESERVED;
        }
    }

    static {
        Double dValueOf = Double.valueOf(-127.0d);
        Default_X_Axis_Min = dValueOf;
        Default_Y_Axis_Min = dValueOf;
        Default_Z_Axis_Min = dValueOf;
        Default_Twist_Axis_Min = dValueOf;
        Double dValueOf2 = Double.valueOf(127.0d);
        Default_X_Axis_Max = dValueOf2;
        Default_Y_Axis_Max = dValueOf2;
        Default_Z_Axis_Max = dValueOf2;
        Default_Twist_Axis_Max = dValueOf2;
    }

    private ControllerEvent(Parcel parcel) {
        this.m_controllerId = parcel.readString();
        this.m_action = Action.makeFromInt(parcel.readInt());
        this.m_cCode = CommonCodes.makeFromInt(parcel.readInt());
        this.m_optional_analogData = new HashMap<>();
        int r0 = parcel.readInt();
        if (r0 >= 1) {
            this.m_optional_analogData.put(AnalogDataType.X_DATA, Double.valueOf(parcel.readDouble()));
        }
        if (r0 == 2) {
            this.m_optional_analogData.put(AnalogDataType.Y_DATA, Double.valueOf(parcel.readDouble()));
        }
    }

    /* synthetic */ ControllerEvent(Parcel parcel, ControllerEvent controllerEvent) {
        this(parcel);
    }

    public ControllerEvent(String str, Action action, CommonCodes commonCodes) {
        this.m_controllerId = str;
        this.m_action = action;
        this.m_cCode = commonCodes;
    }

    public ControllerEvent(String str, CommonCodes commonCodes, HashMap<AnalogDataType, Double> map, boolean z) {
        HashMap<AnalogDataType, Double> map2;
        this.m_controllerId = str;
        this.m_action = Action.UPDATE;
        this.m_cCode = commonCodes;
        if (map != null) {
            map2 = (HashMap) map.clone();
        } else {
            map2 = new HashMap<>();
        }
        this.m_optional_analogData = map2;
        if (z) {
            if (map2.containsKey(AnalogDataType.X_DATA) && (!this.m_optional_analogData.containsKey(AnalogDataType.X_MAX) || !this.m_optional_analogData.containsKey(AnalogDataType.X_MIN))) {
                this.m_optional_analogData.put(AnalogDataType.X_MIN, new Double(Default_X_Axis_Min.doubleValue()));
                this.m_optional_analogData.put(AnalogDataType.X_MAX, new Double(Default_X_Axis_Max.doubleValue()));
            }
            if (this.m_optional_analogData.containsKey(AnalogDataType.Y_DATA) && (!this.m_optional_analogData.containsKey(AnalogDataType.Y_MAX) || !this.m_optional_analogData.containsKey(AnalogDataType.Y_MIN))) {
                this.m_optional_analogData.put(AnalogDataType.Y_MIN, new Double(Default_Y_Axis_Min.doubleValue()));
                this.m_optional_analogData.put(AnalogDataType.Y_MAX, new Double(Default_Y_Axis_Max.doubleValue()));
            }
            if (this.m_optional_analogData.containsKey(AnalogDataType.Z_DATA) && (!this.m_optional_analogData.containsKey(AnalogDataType.Z_MAX) || !this.m_optional_analogData.containsKey(AnalogDataType.Z_MIN))) {
                this.m_optional_analogData.put(AnalogDataType.Z_MIN, new Double(Default_Z_Axis_Min.doubleValue()));
                this.m_optional_analogData.put(AnalogDataType.Z_MAX, new Double(Default_Z_Axis_Max.doubleValue()));
            }
            if (this.m_optional_analogData.containsKey(AnalogDataType.TWIST_DATA)) {
                if (this.m_optional_analogData.containsKey(AnalogDataType.TWIST_MAX) && this.m_optional_analogData.containsKey(AnalogDataType.TWIST_MIN)) {
                    return;
                }
                this.m_optional_analogData.put(AnalogDataType.TWIST_MIN, new Double(Default_Twist_Axis_Min.doubleValue()));
                this.m_optional_analogData.put(AnalogDataType.TWIST_MAX, new Double(Default_Twist_Axis_Max.doubleValue()));
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{ ControllerId: " + this.m_controllerId);
        if (this.m_cCode != null) {
            sb.append(", Action: " + this.m_action.toString() + " . Which: " + this.m_cCode.n());
        }
        sb.append(" , ");
        sb.append(analogValuesToString());
        sb.append(" }");
        return sb.toString();
    }

    public String analogValuesToString() {
        if (this.m_optional_analogData == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder("analog_data = { ");
        for (Map.Entry<AnalogDataType, Double> entry : this.m_optional_analogData.entrySet()) {
            sb.append("(");
            sb.append(entry.getKey().toString());
            sb.append(" , ");
            sb.append(entry.getValue());
            sb.append(") ");
        }
        sb.append(" }");
        return sb.toString();
    }

    public String toCodeString() {
        if (this.m_cCode != null) {
            return "{ " + this.m_cCode.n() + " }";
        }
        return "{}";
    }

    public boolean isValid() {
        return !this.m_action.equals(Action.INVALID);
    }

    public String id() {
        return this.m_controllerId;
    }

    public Action action() {
        return this.m_action;
    }

    public HashMap<AnalogDataType, Double> analogData() {
        return this.m_optional_analogData;
    }

    public int code() {
        CommonCodes commonCodes = this.m_cCode;
        if (commonCodes != null) {
            return commonCodes.v();
        }
        return CommonCodes.INVALID.v();
    }

    public CommonCodes cCode() {
        return this.m_cCode;
    }

    public void changeCommonCode(CommonCodes commonCodes) {
        this.m_cCode = commonCodes;
    }

    public KeyEvent keyEvent() {
        return this.m_optional_assocKeyEvent;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int r4) {
        parcel.writeString(this.m_controllerId);
        parcel.writeInt(this.m_action.ordinal());
        parcel.writeInt(this.m_cCode.ordinal());
        HashMap<AnalogDataType, Double> map = this.m_optional_analogData;
        int size = map != null ? map.size() : 0;
        if (size > 0) {
            parcel.writeInt(size);
            parcel.writeDouble(this.m_optional_analogData.get(AnalogDataType.X_DATA).doubleValue());
            if (size == 2) {
                parcel.writeDouble(this.m_optional_analogData.get(AnalogDataType.Y_DATA).doubleValue());
                return;
            }
            return;
        }
        parcel.writeInt(0);
    }

    public void setId(String str) {
        this.m_controllerId = str;
    }
}
