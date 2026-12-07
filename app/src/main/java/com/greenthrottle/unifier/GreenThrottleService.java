package com.greenthrottle.unifier;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.amazon.a.a.o.b.f;
import com.greenthrottle.gcs.api.ControllerEvent;
import com.greenthrottle.gcs.api.ControllerInfo;
import com.greenthrottle.gcs.api.IGTController;
import com.greenthrottle.gcs.api.IGTControllerCallback;
import com.greenthrottle.gcs.api.ServiceStatusEvent;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class GreenThrottleService {
    private static /* synthetic */ int[] $SWITCH_TABLE$com$greenthrottle$gcs$api$ControllerEvent$CommonCodes;
    private static /* synthetic */ int[] $SWITCH_TABLE$com$greenthrottle$gcs$api$ServiceStatusEvent$StatusCode;
    private HashMap<ControllerEvent.CommonCodes, ControllerEvent.CommonCodes> simpleCodeRemap;
    boolean mIsBound = false;
    boolean m_serviceIsConnected = false;
    IGTController mService = null;
    public Map<String, ControllerPlayer> m_boundPlayerControllers = new HashMap();
    private ServiceConnection mConnection = new ServiceConnection() { // from class: com.greenthrottle.unifier.GreenThrottleService.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            GreenThrottleService.this.mService = IGTController.Stub.asInterface(iBinder);
            try {
                GreenThrottleService.this.mService.registerCallback(GreenThrottleService.this.mCallback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
            GreenThrottleService.this.m_serviceIsConnected = true;
            GreenThrottleService.this.ServiceStatus(true);
            GreenThrottleService.this.doStartAutoconnect();
            GreenThrottleService.this.queryCurrentBindings();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            GreenThrottleService.this.mService = null;
            GreenThrottleService.this.m_serviceIsConnected = false;
            GreenThrottleService.this.ServiceStatus(false);
        }
    };
    private IGTControllerCallback mCallback = new IGTControllerCallback.Stub() { // from class: com.greenthrottle.unifier.GreenThrottleService.2
        @Override // com.greenthrottle.gcs.api.IGTControllerCallback
        public void commandAck(String str, String str2) throws RemoteException {
        }

        @Override // com.greenthrottle.gcs.api.IGTControllerCallback
        public void controllerEvent(ControllerEvent controllerEvent) throws RemoteException {
            GreenThrottleService.this.handleControllerEvent(controllerEvent);
        }

        @Override // com.greenthrottle.gcs.api.IGTControllerCallback
        public void serviceStatusUpdateEvent(ServiceStatusEvent serviceStatusEvent) throws RemoteException {
            GreenThrottleService.this.handleServiceStatusEvent(serviceStatusEvent);
        }

        @Override // com.greenthrottle.gcs.api.IGTControllerCallback
        public void controllerInfo(ControllerInfo[] controllerInfoArr) throws RemoteException {
            GreenThrottleService.this.handleControllerInfoMessage(controllerInfoArr);
        }
    };

    protected abstract void AnalogEvent(ControllerPlayer controllerPlayer, ControllerEvent.CommonCodes commonCodes, float f, float f2);

    protected abstract void ButtonAction(ControllerPlayer controllerPlayer, ControllerEvent.CommonCodes commonCodes, boolean z);

    protected abstract void ControllerAction(ControllerPlayer controllerPlayer, boolean z);

    protected abstract void ServiceStatus(boolean z);

    static /* synthetic */ int[] $SWITCH_TABLE$com$greenthrottle$gcs$api$ControllerEvent$CommonCodes() {
        int[] r0 = $SWITCH_TABLE$com$greenthrottle$gcs$api$ControllerEvent$CommonCodes;
        if (r0 != null) {
            return r0;
        }
        int[] r1 = new int[ControllerEvent.CommonCodes.valuesCustom().length];
        try {
            r1[ControllerEvent.CommonCodes.A_BUTTON.ordinal()] = 4;
        } catch (NoSuchFieldError unused) {
        }
        try {
            r1[ControllerEvent.CommonCodes.BACK_BUTTON.ordinal()] = 15;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            r1[ControllerEvent.CommonCodes.BUTTON_1.ordinal()] = 10;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            r1[ControllerEvent.CommonCodes.BUTTON_2.ordinal()] = 11;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            r1[ControllerEvent.CommonCodes.BUTTON_3.ordinal()] = 12;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            r1[ControllerEvent.CommonCodes.BUTTON_4.ordinal()] = 13;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            r1[ControllerEvent.CommonCodes.B_BUTTON.ordinal()] = 5;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            r1[ControllerEvent.CommonCodes.C_BUTTON.ordinal()] = 6;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            r1[ControllerEvent.CommonCodes.DIAL_ANALOG.ordinal()] = 45;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            r1[ControllerEvent.CommonCodes.DPAD_DOWN.ordinal()] = 27;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            r1[ControllerEvent.CommonCodes.DPAD_LEFT.ordinal()] = 28;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            r1[ControllerEvent.CommonCodes.DPAD_RIGHT.ordinal()] = 26;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            r1[ControllerEvent.CommonCodes.DPAD_UP.ordinal()] = 25;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            r1[ControllerEvent.CommonCodes.D_BUTTON.ordinal()] = 7;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            r1[ControllerEvent.CommonCodes.HOME_BUTTON.ordinal()] = 16;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            r1[ControllerEvent.CommonCodes.INVALID.ordinal()] = 2;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            r1[ControllerEvent.CommonCodes.L1_BUTTON.ordinal()] = 20;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            r1[ControllerEvent.CommonCodes.L2_ANALOG.ordinal()] = 43;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            r1[ControllerEvent.CommonCodes.L2_BUTTON.ordinal()] = 21;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            r1[ControllerEvent.CommonCodes.L3_BUTTON.ordinal()] = 22;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            r1[ControllerEvent.CommonCodes.LEFT_ANALOG.ordinal()] = 41;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            r1[ControllerEvent.CommonCodes.LEFT_ANALOG_AS_DPAD_DOWN.ordinal()] = 33;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            r1[ControllerEvent.CommonCodes.LEFT_ANALOG_AS_DPAD_LEFT.ordinal()] = 34;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            r1[ControllerEvent.CommonCodes.LEFT_ANALOG_AS_DPAD_RIGHT.ordinal()] = 32;
        } catch (NoSuchFieldError unused24) {
        }
        try {
            r1[ControllerEvent.CommonCodes.LEFT_ANALOG_AS_DPAD_UP.ordinal()] = 31;
        } catch (NoSuchFieldError unused25) {
        }
        try {
            r1[ControllerEvent.CommonCodes.R1_BUTTON.ordinal()] = 17;
        } catch (NoSuchFieldError unused26) {
        }
        try {
            r1[ControllerEvent.CommonCodes.R2_ANALOG.ordinal()] = 44;
        } catch (NoSuchFieldError unused27) {
        }
        try {
            r1[ControllerEvent.CommonCodes.R2_BUTTON.ordinal()] = 18;
        } catch (NoSuchFieldError unused28) {
        }
        try {
            r1[ControllerEvent.CommonCodes.R3_BUTTON.ordinal()] = 19;
        } catch (NoSuchFieldError unused29) {
        }
        try {
            r1[ControllerEvent.CommonCodes.RESERVED.ordinal()] = 48;
        } catch (NoSuchFieldError unused30) {
        }
        try {
            r1[ControllerEvent.CommonCodes.RIGHT_ANALOG.ordinal()] = 42;
        } catch (NoSuchFieldError unused31) {
        }
        try {
            r1[ControllerEvent.CommonCodes.RIGHT_ANALOG_AS_DPAD_DOWN.ordinal()] = 37;
        } catch (NoSuchFieldError unused32) {
        }
        try {
            r1[ControllerEvent.CommonCodes.RIGHT_ANALOG_AS_DPAD_LEFT.ordinal()] = 38;
        } catch (NoSuchFieldError unused33) {
        }
        try {
            r1[ControllerEvent.CommonCodes.RIGHT_ANALOG_AS_DPAD_RIGHT.ordinal()] = 36;
        } catch (NoSuchFieldError unused34) {
        }
        try {
            r1[ControllerEvent.CommonCodes.RIGHT_ANALOG_AS_DPAD_UP.ordinal()] = 35;
        } catch (NoSuchFieldError unused35) {
        }
        try {
            r1[ControllerEvent.CommonCodes.START_BUTTON.ordinal()] = 14;
        } catch (NoSuchFieldError unused36) {
        }
        try {
            r1[ControllerEvent.CommonCodes.X_BUTTON.ordinal()] = 8;
        } catch (NoSuchFieldError unused37) {
        }
        try {
            r1[ControllerEvent.CommonCodes.Y_BUTTON.ordinal()] = 9;
        } catch (NoSuchFieldError unused38) {
        }
        try {
            r1[ControllerEvent.CommonCodes.__ANALOG_BEGIN__.ordinal()] = 40;
        } catch (NoSuchFieldError unused39) {
        }
        try {
            r1[ControllerEvent.CommonCodes.__ANALOG_DPAD_BEGIN__.ordinal()] = 30;
        } catch (NoSuchFieldError unused40) {
        }
        try {
            r1[ControllerEvent.CommonCodes.__ANALOG_DPAD_END__.ordinal()] = 39;
        } catch (NoSuchFieldError unused41) {
        }
        try {
            r1[ControllerEvent.CommonCodes.__ANALOG_END__.ordinal()] = 46;
        } catch (NoSuchFieldError unused42) {
        }
        try {
            r1[ControllerEvent.CommonCodes.__BUTTONS_BEGIN__.ordinal()] = 3;
        } catch (NoSuchFieldError unused43) {
        }
        try {
            r1[ControllerEvent.CommonCodes.__BUTTONS_END__.ordinal()] = 23;
        } catch (NoSuchFieldError unused44) {
        }
        try {
            r1[ControllerEvent.CommonCodes.__DPAD_BEGIN__.ordinal()] = 24;
        } catch (NoSuchFieldError unused45) {
        }
        try {
            r1[ControllerEvent.CommonCodes.__DPAD_END__.ordinal()] = 29;
        } catch (NoSuchFieldError unused46) {
        }
        try {
            r1[ControllerEvent.CommonCodes.__FIRST__.ordinal()] = 1;
        } catch (NoSuchFieldError unused47) {
        }
        try {
            r1[ControllerEvent.CommonCodes.__LAST__.ordinal()] = 47;
        } catch (NoSuchFieldError unused48) {
        }
        $SWITCH_TABLE$com$greenthrottle$gcs$api$ControllerEvent$CommonCodes = r1;
        return r1;
    }

    static /* synthetic */ int[] $SWITCH_TABLE$com$greenthrottle$gcs$api$ServiceStatusEvent$StatusCode() {
        int[] r0 = $SWITCH_TABLE$com$greenthrottle$gcs$api$ServiceStatusEvent$StatusCode;
        if (r0 != null) {
            return r0;
        }
        int[] r1 = new int[ServiceStatusEvent.StatusCode.valuesCustom().length];
        try {
            r1[ServiceStatusEvent.StatusCode.AUTOCONNECT_BEGIN.ordinal()] = 14;
        } catch (NoSuchFieldError unused) {
        }
        try {
            r1[ServiceStatusEvent.StatusCode.AUTOCONNECT_DISABLED.ordinal()] = 18;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            r1[ServiceStatusEvent.StatusCode.AUTOCONNECT_ENABLED.ordinal()] = 17;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            r1[ServiceStatusEvent.StatusCode.AUTOCONNECT_END.ordinal()] = 15;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            r1[ServiceStatusEvent.StatusCode.AUTOCONNECT_SKIP.ordinal()] = 16;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            r1[ServiceStatusEvent.StatusCode.CONTROLLER_CONNECTED.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            r1[ServiceStatusEvent.StatusCode.CONTROLLER_CONNECT_ATTEMPT.ordinal()] = 10;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            r1[ServiceStatusEvent.StatusCode.CONTROLLER_CONNECT_FAILED.ordinal()] = 11;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            r1[ServiceStatusEvent.StatusCode.CONTROLLER_DISCONNECTED.ordinal()] = 4;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            r1[ServiceStatusEvent.StatusCode.CONTROLLER_DISCOVERYSCAN_FINISHED.ordinal()] = 6;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            r1[ServiceStatusEvent.StatusCode.CONTROLLER_DISCOVERYSCAN_STARTED.ordinal()] = 5;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            r1[ServiceStatusEvent.StatusCode.CONTROLLER_UNBOUND.ordinal()] = 9;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            r1[ServiceStatusEvent.StatusCode.CONTROLLER_VERSION.ordinal()] = 19;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            r1[ServiceStatusEvent.StatusCode.INVALID.ordinal()] = 1;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            r1[ServiceStatusEvent.StatusCode.MRU_EMPTY.ordinal()] = 12;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            r1[ServiceStatusEvent.StatusCode.MRU_NOT_EMPTY.ordinal()] = 13;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            r1[ServiceStatusEvent.StatusCode.NEW_CONTROLLER_FOUND.ordinal()] = 2;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            r1[ServiceStatusEvent.StatusCode.QUERY_BOUND_CONTROLLERS_VALUE.ordinal()] = 8;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            r1[ServiceStatusEvent.StatusCode.QUERY_NUM_CONTROLLERS_VALUE.ordinal()] = 7;
        } catch (NoSuchFieldError unused19) {
        }
        $SWITCH_TABLE$com$greenthrottle$gcs$api$ServiceStatusEvent$StatusCode = r1;
        return r1;
    }

    public GreenThrottleService() {
        this.simpleCodeRemap = null;
        this.simpleCodeRemap = new HashMap<>();
    }

    public void BindService(Activity activity) {
        if (this.mIsBound) {
            return;
        }
        this.mIsBound = activity.bindService(new Intent(IGTController.class.getName()), this.mConnection, 1);
    }

    public void UnbindService(Activity activity) {
        if (this.mIsBound) {
            IGTController iGTController = this.mService;
            if (iGTController != null) {
                try {
                    iGTController.unregisterCallback(this.mCallback);
                } catch (RemoteException unused) {
                }
            }
            activity.unbindService(this.mConnection);
            this.mIsBound = false;
        }
    }

    public void hideSystemUI(Activity activity) {
        try {
            activity.getWindow().getDecorView().getRootView().setSystemUiVisibility(3);
        } catch (NoSuchMethodError unused) {
            Log.i("GreenThrottleService", "We are not ICS");
        }
    }

    public void queryCurrentBindings() {
        IGTController iGTController;
        if (!this.mIsBound || (iGTController = this.mService) == null) {
            return;
        }
        try {
            iGTController.queryCurrentBindings();
        } catch (RemoteException unused) {
        }
    }

    public void addLeftRemap() {
        if (this.simpleCodeRemap.containsKey(ControllerEvent.CommonCodes.LEFT_ANALOG_AS_DPAD_DOWN)) {
            return;
        }
        this.simpleCodeRemap.put(ControllerEvent.CommonCodes.LEFT_ANALOG_AS_DPAD_DOWN, ControllerEvent.CommonCodes.DPAD_DOWN);
        this.simpleCodeRemap.put(ControllerEvent.CommonCodes.LEFT_ANALOG_AS_DPAD_LEFT, ControllerEvent.CommonCodes.DPAD_LEFT);
        this.simpleCodeRemap.put(ControllerEvent.CommonCodes.LEFT_ANALOG_AS_DPAD_UP, ControllerEvent.CommonCodes.DPAD_UP);
        this.simpleCodeRemap.put(ControllerEvent.CommonCodes.LEFT_ANALOG_AS_DPAD_RIGHT, ControllerEvent.CommonCodes.DPAD_RIGHT);
    }

    public void removeLeftRemap() {
        this.simpleCodeRemap.remove(ControllerEvent.CommonCodes.LEFT_ANALOG_AS_DPAD_DOWN);
        this.simpleCodeRemap.remove(ControllerEvent.CommonCodes.LEFT_ANALOG_AS_DPAD_LEFT);
        this.simpleCodeRemap.remove(ControllerEvent.CommonCodes.LEFT_ANALOG_AS_DPAD_UP);
        this.simpleCodeRemap.remove(ControllerEvent.CommonCodes.LEFT_ANALOG_AS_DPAD_RIGHT);
    }

    public void addRightRemap() {
        if (this.simpleCodeRemap.containsKey(ControllerEvent.CommonCodes.RIGHT_ANALOG_AS_DPAD_DOWN)) {
            return;
        }
        this.simpleCodeRemap.put(ControllerEvent.CommonCodes.RIGHT_ANALOG_AS_DPAD_DOWN, ControllerEvent.CommonCodes.A_BUTTON);
        this.simpleCodeRemap.put(ControllerEvent.CommonCodes.RIGHT_ANALOG_AS_DPAD_LEFT, ControllerEvent.CommonCodes.X_BUTTON);
        this.simpleCodeRemap.put(ControllerEvent.CommonCodes.RIGHT_ANALOG_AS_DPAD_UP, ControllerEvent.CommonCodes.Y_BUTTON);
        this.simpleCodeRemap.put(ControllerEvent.CommonCodes.RIGHT_ANALOG_AS_DPAD_RIGHT, ControllerEvent.CommonCodes.B_BUTTON);
    }

    public void removeRightRemap() {
        this.simpleCodeRemap.remove(ControllerEvent.CommonCodes.RIGHT_ANALOG_AS_DPAD_DOWN);
        this.simpleCodeRemap.remove(ControllerEvent.CommonCodes.RIGHT_ANALOG_AS_DPAD_LEFT);
        this.simpleCodeRemap.remove(ControllerEvent.CommonCodes.RIGHT_ANALOG_AS_DPAD_UP);
        this.simpleCodeRemap.remove(ControllerEvent.CommonCodes.RIGHT_ANALOG_AS_DPAD_RIGHT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doStartAutoconnect() {
        IGTController iGTController;
        if (!this.mIsBound || (iGTController = this.mService) == null) {
            return;
        }
        try {
            iGTController.startAutoconnect();
        } catch (RemoteException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleServiceStatusEvent(ServiceStatusEvent serviceStatusEvent) {
        if (serviceStatusEvent == null) {
            return;
        }
        int r0 = $SWITCH_TABLE$com$greenthrottle$gcs$api$ServiceStatusEvent$StatusCode()[serviceStatusEvent.code().ordinal()];
        if (r0 != 3) {
            if (r0 == 4) {
                controllerDisconnected(serviceStatusEvent.encodedData());
                return;
            } else if (r0 != 8) {
                return;
            }
        }
        StringBuilder sb = new StringBuilder("mapping received: ");
        sb.append(serviceStatusEvent.encodedData() == null ? "(null)" : serviceStatusEvent.encodedData());
        Log.i("GreenThrottleService", sb.toString());
        controllerConnected(serviceStatusEvent.encodedData());
    }

    private void controllerConnected(String str) {
        if (str.contains(f.b)) {
            String[] strArrSplit = str.split(f.b);
            String str2 = strArrSplit[0];
            ControllerPlayer controllerPlayer = new ControllerPlayer(Integer.parseInt(strArrSplit[1].split("_")[1]));
            this.m_boundPlayerControllers.put(str2, controllerPlayer.bindControllerToMe(str2));
            ControllerAction(controllerPlayer, true);
        }
    }

    private void controllerDisconnected(String str) {
        ControllerPlayer controllerPlayerRemove = this.m_boundPlayerControllers.remove(str);
        if (controllerPlayerRemove != null) {
            ControllerAction(controllerPlayerRemove, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleControllerInfoMessage(ControllerInfo[] controllerInfoArr) {
        Log.i("GreenThrottleService", "message received from service...controller info data follows:");
        if (controllerInfoArr == null) {
            Log.w("GreenThrottleService", "ControllerInfo array is null!");
            return;
        }
        if (controllerInfoArr.length == 0) {
            Log.w("GreenThrottleService", "ControllerInfo array length is 0");
            return;
        }
        for (ControllerInfo controllerInfo : controllerInfoArr) {
            StringBuilder sb = new StringBuilder("controller bt address = ");
            sb.append(controllerInfo.btAddress());
            sb.append(" controller name = ");
            String strSysCName = "(null)";
            sb.append(controllerInfo.name() == null ? "(null)" : controllerInfo.name());
            sb.append(" controller cname = ");
            if (controllerInfo.sysCName() != null) {
                strSysCName = controllerInfo.sysCName();
            }
            sb.append(strSysCName);
            sb.append(" status = ");
            sb.append(controllerInfo.state().toString());
            Log.i("GreenThrottleService", sb.toString());
        }
        Log.i("GreenThrottleService", "(no more controller info objects in message)");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleControllerEvent(ControllerEvent controllerEvent) {
        if (controllerEvent == null) {
            return;
        }
        ControllerEvent controllerEventRemap = remap(controllerEvent);
        int r0 = controllerEventRemap.cCode().v();
        if ((r0 >= ControllerEvent.CommonCodes.__DPAD_BEGIN__.v() && r0 <= ControllerEvent.CommonCodes.__DPAD_END__.v()) || ((r0 >= ControllerEvent.CommonCodes.__BUTTONS_BEGIN__.v() && r0 <= ControllerEvent.CommonCodes.__BUTTONS_END__.v()) || (r0 >= ControllerEvent.CommonCodes.__ANALOG_DPAD_BEGIN__.v() && r0 <= ControllerEvent.CommonCodes.__ANALOG_DPAD_END__.v()))) {
            controllerButtonEvent(controllerEventRemap);
        } else {
            if (r0 < ControllerEvent.CommonCodes.__ANALOG_BEGIN__.v() || r0 > ControllerEvent.CommonCodes.__ANALOG_END__.v()) {
                return;
            }
            controllerAnalogEvent(controllerEventRemap);
        }
    }

    private ControllerEvent remap(ControllerEvent controllerEvent) {
        ControllerEvent.CommonCodes commonCodes;
        if (controllerEvent.cCode() != null && (commonCodes = this.simpleCodeRemap.get(controllerEvent.cCode())) != null) {
            controllerEvent.changeCommonCode(commonCodes);
        }
        return controllerEvent;
    }

    private void controllerAnalogEvent(ControllerEvent controllerEvent) {
        float fFloatValue;
        ControllerPlayer controllerPlayer = this.m_boundPlayerControllers.get(controllerEvent.id());
        if (controllerPlayer == null) {
            Log.i("GreenThrottleService", "no player for this event");
            return;
        }
        HashMap<ControllerEvent.AnalogDataType, Double> mapAnalogData = controllerEvent.analogData();
        float fFloatValue2 = 0.0f;
        switch ($SWITCH_TABLE$com$greenthrottle$gcs$api$ControllerEvent$CommonCodes()[controllerEvent.cCode().ordinal()]) {
            case 41:
            case 42:
                fFloatValue2 = mapAnalogData.get(ControllerEvent.AnalogDataType.X_DATA).floatValue();
                fFloatValue = mapAnalogData.get(ControllerEvent.AnalogDataType.Y_DATA).floatValue();
                break;
            case 43:
            case 44:
                fFloatValue2 = mapAnalogData.get(ControllerEvent.AnalogDataType.X_DATA).floatValue();
            default:
                fFloatValue = 0.0f;
                break;
        }
        AnalogEvent(controllerPlayer, controllerEvent.cCode(), fFloatValue2, fFloatValue);
    }

    private void controllerButtonEvent(ControllerEvent controllerEvent) {
        ControllerPlayer controllerPlayer = this.m_boundPlayerControllers.get(controllerEvent.id());
        if (controllerPlayer == null) {
            Log.i("GreenThrottleService", "no player for this event");
        } else if (controllerEvent.action().equals(ControllerEvent.Action.ACTION_DOWN) || controllerEvent.action().equals(ControllerEvent.Action.ACTION_UP)) {
            ButtonAction(controllerPlayer, controllerEvent.cCode(), controllerEvent.action().equals(ControllerEvent.Action.ACTION_DOWN));
        }
    }
}
