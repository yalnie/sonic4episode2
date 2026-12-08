package com.mineloader.fox;

import com.sega.sonic4episode2.R;

import android.app.Activity;
import android.app.AlertDialog;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothServerSocket;
import android.bluetooth.BluetoothSocket;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import android.view.KeyEvent;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import com.sega.f2fextension.Android_Utils;
import com.sega.f2fextension.utils.CallableX;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class bluetoothservice {
    private static final boolean D = true;
    public static final String DEVICE_NAME = "device_bluetooth";
    public static final int MESSAGE_DEVICE_NAME = 4;
    public static final int MESSAGE_READ = 2;
    public static final int MESSAGE_STATE_CHANGE = 1;
    public static final int MESSAGE_STOP_DEVICELISTACTIVITY = 1;
    public static final int MESSAGE_TOAST = 5;
    public static final int MESSAGE_WRITE = 3;
    private static final String NAME = "BluetoothServer";
    private static final int REQUEST_CONNECT_DEVICE = 20002;
    private static final int REQUEST_CONNECT_RESULT = 20003;
    private static final int REQUEST_ENABLE_BT = 20001;
    private static final int REQUEST_ENABLE_BT_DeviceVisual = 20004;
    public static final int STATE_CANCELSELECTDEVICE = 7;
    public static final int STATE_CONNECTED = 4;
    public static final int STATE_CONNECTFAIL = 5;
    public static final int STATE_CONNECTING = 3;
    public static final int STATE_CONNECTREADY = 6;
    public static final int STATE_INITED = 1;
    public static final int STATE_LISTEN = 2;
    public static final int STATE_NONE = 0;
    private static final String TAG = "SSEGA BluetoothService";
    public static final String TOAST = "toast";
    private static int mIsStarter;
    private AcceptThread mAcceptThread;
    private ConnectThread mConnectThread;
    private ConnectedThread mConnectedThread;
    public ArrayList<String> mDevicesArray;
    private static bluetoothservice instance = new bluetoothservice();
    private static final UUID MY_UUID = UUID.fromString("fa87c0d0-afac-11de-8a39-0800200c9a66");
    public static String REMOTE_DEVICENAME = "";
    public Activity context = null;
    private BluetoothAdapter mAdapter = null;
    private boolean m_askedDeviceVisual = false;
    private int mState = 0;

    public static native void RecvData(int r0, byte[] bArr);

    public static bluetoothservice getInstance() {
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void setState(int r5) {
        Log.e(TAG, "setState() " + this.mState + " -> " + r5);
        if (this.mState == r5) {
            Log.e(TAG, "recomein! " + this.mState + " -> " + r5);
        }
        if (r5 == 5) {
            foxJniLib.safeStartGameThread();
        }
        this.mState = r5;
    }

    public synchronized int getState() {
        return this.mState;
    }

    public synchronized int isStarter() {
        return mIsStarter;
    }

    public synchronized boolean Init(Activity activity) {
        if (this.mAdapter != null) {
            return true;
        }
        mIsStarter = 0;
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        this.mAdapter = defaultAdapter;
        if (defaultAdapter == null) {
            return false;
        }
        this.context = activity;
        if (!defaultAdapter.isEnabled() && new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE").resolveActivityInfo(this.context.getPackageManager(), 0) == null) {
            this.mAdapter = null;
            return false;
        }
        this.mDevicesArray = new ArrayList<>();
        setState(1);
        return true;
    }

    public boolean isEnable() {
        return this.mAdapter != null;
    }

    public void Destroy() {
        if (this.mAdapter == null) {
            return;
        }
        stop();
        this.mAdapter = null;
    }

    public void start() {
        Log.e(TAG, "start");
        if (this.mAdapter == null) {
            return;
        }
        mIsStarter = 0;
        this.m_askedDeviceVisual = false;
        startlisten();
    }

    public synchronized void stop() {
        Log.e(TAG, "stop");
        if (this.mAdapter == null) {
            return;
        }
        if (Android_Utils.getActivity().checkBluetoothScanPermission() && Android_Utils.getActivity().checkBluetoothConnectPermission() && this.mAdapter.isDiscovering()) {
            this.mAdapter.cancelDiscovery();
        }
        AcceptThread acceptThread = this.mAcceptThread;
        if (acceptThread != null) {
            acceptThread.cancel();
            this.mAcceptThread = null;
        }
        ConnectThread connectThread = this.mConnectThread;
        if (connectThread != null) {
            connectThread.cancel();
            this.mConnectThread = null;
        }
        ConnectedThread connectedThread = this.mConnectedThread;
        if (connectedThread != null) {
            connectedThread.cancel();
            this.mConnectedThread = null;
        }
        mIsStarter = 0;
        setState(1);
    }

    public synchronized void startlisten() {
        Log.e(TAG, "startlisten() ");
        if (this.mAdapter == null) {
            return;
        }
        Log.e(TAG, "startlisten() 1");
        if (!this.mAdapter.isEnabled()) {
            Log.e(TAG, "startlisten: adapter not enable -> try to connect");
            CallableX callableX = new CallableX() { // from class: com.mineloader.fox.bluetoothservice$$ExternalSyntheticLambda0
                @Override // com.sega.f2fextension.utils.CallableX
                public final void call() {
                    bluetoothservice.this.m235lambda$startlisten$0$commineloaderfoxbluetoothservice();
                }
            };
            if (!Android_Utils.getActivity().checkBluetoothConnectPermission()) {
                Log.e(TAG, "startlisten() requestBluetoohConnectPermission");
                Android_Utils.getActivity().requestBluetoohConnectPermission(callableX, new CallableX() { // from class: com.mineloader.fox.bluetoothservice$$ExternalSyntheticLambda1
                    @Override // com.sega.f2fextension.utils.CallableX
                    public final void call() {
                        bluetoothservice.this.m236lambda$startlisten$1$commineloaderfoxbluetoothservice();
                    }
                });
            } else {
                Log.e(TAG, "startlisten() requestEnableBluetooth 0");
                callableX.call();
            }
            return;
        }
        Log.e(TAG, "startlisten() adapter enable 0");
        if (!Android_Utils.getActivity().checkBluetoothConnectPermission()) {
            Android_Utils.getActivity().requestBluetoohConnectPermission(new CallableX() { // from class: com.mineloader.fox.bluetoothservice$$ExternalSyntheticLambda2
                @Override // com.sega.f2fextension.utils.CallableX
                public final void call() {
                    bluetoothservice.this.m237lambda$startlisten$2$commineloaderfoxbluetoothservice();
                }
            }, new CallableX() { // from class: com.mineloader.fox.bluetoothservice$$ExternalSyntheticLambda3
                @Override // com.sega.f2fextension.utils.CallableX
                public final void call() {
                    bluetoothservice.this.m238lambda$startlisten$3$commineloaderfoxbluetoothservice();
                }
            });
        } else if (!Android_Utils.getActivity().checkBluetoothScanPermission()) {
            Log.e(TAG, "startlisten() adapter enable requestBluethoothScanPermission");
            Android_Utils.getActivity().requestBluethoothScanPermission(new CallableX() { // from class: com.mineloader.fox.bluetoothservice$$ExternalSyntheticLambda4
                @Override // com.sega.f2fextension.utils.CallableX
                public final void call() {
                    bluetoothservice.this.m239lambda$startlisten$4$commineloaderfoxbluetoothservice();
                }
            }, new CallableX() { // from class: com.mineloader.fox.bluetoothservice$$ExternalSyntheticLambda5
                @Override // com.sega.f2fextension.utils.CallableX
                public final void call() {
                    bluetoothservice.this.m240lambda$startlisten$5$commineloaderfoxbluetoothservice();
                }
            });
        } else {
            Log.e(TAG, "startlisten() adapter enable onBluetoothEnable");
            onBluetoothEnable();
        }
    }

    /* JADX INFO: renamed from: lambda$startlisten$0$com-mineloader-fox-bluetoothservice, reason: not valid java name */
    /* synthetic */ void m235lambda$startlisten$0$commineloaderfoxbluetoothservice() {
        Log.e(TAG, "startlisten() requestEnableBluetooth");
        Android_Utils.getActivity().requestEnableBluetooth(new ActivityResultCallback<ActivityResult>() { // from class: com.mineloader.fox.bluetoothservice.1
            @Override // androidx.activity.result.ActivityResultCallback
            public void onActivityResult(ActivityResult activityResult) {
                if (activityResult.getResultCode() != -1) {
                    bluetoothservice.this.setState(7);
                    Log.e(bluetoothservice.TAG, "BT not enabled");
                } else {
                    activityResult.getData();
                    Log.e(bluetoothservice.TAG, "BT enabled");
                    bluetoothservice.this.startlisten();
                }
            }
        });
    }

    /* JADX INFO: renamed from: lambda$startlisten$1$com-mineloader-fox-bluetoothservice, reason: not valid java name */
    /* synthetic */ void m236lambda$startlisten$1$commineloaderfoxbluetoothservice() {
        setState(7);
        Log.e(TAG, "startlisten Request location NOT granted.");
    }

    /* JADX INFO: renamed from: lambda$startlisten$2$com-mineloader-fox-bluetoothservice, reason: not valid java name */
    /* synthetic */ void m237lambda$startlisten$2$commineloaderfoxbluetoothservice() {
        Android_Utils.getActivity().requestEnableBluetooth(new ActivityResultCallback<ActivityResult>() { // from class: com.mineloader.fox.bluetoothservice.2
            @Override // androidx.activity.result.ActivityResultCallback
            public void onActivityResult(ActivityResult activityResult) {
                if (activityResult.getResultCode() != -1) {
                    bluetoothservice.this.setState(7);
                    Log.e(bluetoothservice.TAG, "BT not enabled");
                } else {
                    activityResult.getData();
                    Log.e(bluetoothservice.TAG, "BT enabled");
                    bluetoothservice.this.startlisten();
                }
            }
        });
    }

    /* JADX INFO: renamed from: lambda$startlisten$3$com-mineloader-fox-bluetoothservice, reason: not valid java name */
    /* synthetic */ void m238lambda$startlisten$3$commineloaderfoxbluetoothservice() {
        setState(7);
        Log.e(TAG, "Request location NOT granted.");
    }

    /* JADX INFO: renamed from: lambda$startlisten$4$com-mineloader-fox-bluetoothservice, reason: not valid java name */
    /* synthetic */ void m239lambda$startlisten$4$commineloaderfoxbluetoothservice() {
        Log.e(TAG, "Request Scane permission granted.");
        startlisten();
    }

    /* JADX INFO: renamed from: lambda$startlisten$5$com-mineloader-fox-bluetoothservice, reason: not valid java name */
    /* synthetic */ void m240lambda$startlisten$5$commineloaderfoxbluetoothservice() {
        Log.e(TAG, "Request Scane permission NOT granted.");
        setState(7);
    }

    public void onBluetoothEnable() {
        Log.e(TAG, "onBluetoothEnable");
        if (!Android_Utils.getActivity().checkBluetoothAdvertisePermission()) {
            Log.e(TAG, "checkBluetoothAdvertisePermission false");
            Android_Utils.getActivity().requestBluetoothAdvertisePermission(new CallableX() { // from class: com.mineloader.fox.bluetoothservice$$ExternalSyntheticLambda6
                @Override // com.sega.f2fextension.utils.CallableX
                public final void call() {
                    bluetoothservice.this.m233lambda$onBluetoothEnable$6$commineloaderfoxbluetoothservice();
                }
            }, new CallableX() { // from class: com.mineloader.fox.bluetoothservice$$ExternalSyntheticLambda7
                @Override // com.sega.f2fextension.utils.CallableX
                public final void call() {
                    bluetoothservice.this.m234lambda$onBluetoothEnable$7$commineloaderfoxbluetoothservice();
                }
            });
        } else {
            Log.e(TAG, "checkBluetoothAdvertisePermission true");
            startDiscovery();
        }
    }

    /* JADX INFO: renamed from: lambda$onBluetoothEnable$6$com-mineloader-fox-bluetoothservice, reason: not valid java name */
    /* synthetic */ void m233lambda$onBluetoothEnable$6$commineloaderfoxbluetoothservice() {
        Log.e(TAG, "requestBluetoothAdvertisePermission granted");
        startDiscovery();
    }

    /* JADX INFO: renamed from: lambda$onBluetoothEnable$7$com-mineloader-fox-bluetoothservice, reason: not valid java name */
    /* synthetic */ void m234lambda$onBluetoothEnable$7$commineloaderfoxbluetoothservice() {
        Log.e(TAG, "requestBluetoothAdvertisePermission NOT granted");
        setState(7);
    }

    public void startDiscovery() {
        Log.e(TAG, "startDiscovery");
        if (!this.m_askedDeviceVisual && this.mAdapter.getScanMode() != 23) {
            Log.e(TAG, "requestBluetoothDiscoverable");
            Android_Utils.getActivity().requestBluetoothDiscoverable(new ActivityResultCallback<ActivityResult>() { // from class: com.mineloader.fox.bluetoothservice.3
                @Override // androidx.activity.result.ActivityResultCallback
                public void onActivityResult(ActivityResult activityResult) {
                    Log.e(bluetoothservice.TAG, "requestBluetoothDiscoverable onActivityResult");
                    if (bluetoothservice.this.mState != 7) {
                        Log.e(bluetoothservice.TAG, "requestBluetoothDiscoverable onActivityResult startlisten");
                        bluetoothservice.this.startlisten();
                    } else {
                        Log.e(bluetoothservice.TAG, "requestBluetoothDiscoverable onActivityResult STATE_CANCELSELECTDEVICE");
                    }
                }
            });
            this.m_askedDeviceVisual = true;
            return;
        }
        ConnectThread connectThread = this.mConnectThread;
        if (connectThread != null) {
            connectThread.cancel();
            this.mConnectThread = null;
        }
        ConnectedThread connectedThread = this.mConnectedThread;
        if (connectedThread != null) {
            connectedThread.cancel();
            this.mConnectedThread = null;
        }
        if (this.mAcceptThread == null) {
            AcceptThread acceptThread = new AcceptThread();
            this.mAcceptThread = acceptThread;
            acceptThread.start();
        }
        setState(2);
        Log.e(TAG, "startDiscovery STATE_LISTEN");
        ActivityResultCallback<ActivityResult> activityResultCallback = new ActivityResultCallback<ActivityResult>() { // from class: com.mineloader.fox.bluetoothservice.4
            @Override // androidx.activity.result.ActivityResultCallback
            public void onActivityResult(ActivityResult activityResult) {
                int resultCode = activityResult.getResultCode();
                Intent data = activityResult.getData();
                if (resultCode != -1) {
                    if (resultCode == 2 || resultCode == 0) {
                        Log.e(bluetoothservice.TAG, "startDiscovery DeviceListActivity startActivityForResult STATE_CANCELSELECTDEVICE");
                        bluetoothservice.this.setState(7);
                        return;
                    }
                    return;
                }
                String str = bluetoothservice.this.mDevicesArray.get(Integer.parseInt(data.getExtras().getString(DeviceListActivity.EXTRA_DEVICE_ADDRESS)));
                String strSubstring = str.substring(str.length() - 17);
                Log.e(bluetoothservice.TAG, "startDiscovery DeviceListActivity startActivityForResult RESULT_OK:" + str + "-macaddress:" + strSubstring);
                bluetoothservice.this.connect(bluetoothservice.this.mAdapter.getRemoteDevice(strSubstring));
                int unused = bluetoothservice.mIsStarter = 1;
            }
        };
        Intent intent = new Intent(this.context, (Class<?>) DeviceListActivity.class);
        Log.e(TAG, "startDiscovery startActivityForResult DeviceListActivity");
        Android_Utils.getActivity().startActivityForResult(intent, activityResultCallback);
    }

    public void send(byte[] bArr) {
        synchronized (this) {
            int r0 = this.mState;
            if (r0 == 4 || r0 == 6) {
                this.mConnectedThread.write(bArr);
            }
        }
    }

    public void AcceptQueryConnect() {
        Log.e(TAG, "ACCEPT remote CONNECT");
        send("ACCEPT-CONNECT".getBytes());
        setState(4);
    }

    public void RejectQueryConnect() {
        Log.e(TAG, "REJECT remote CONNECT");
        send("REJECT-CONNECT".getBytes());
        start();
    }

    private class AcceptThread extends Thread {
        private final BluetoothServerSocket mmServerSocket;

        public AcceptThread() {
            BluetoothServerSocket bluetoothServerSocketListenUsingInsecureRfcommWithServiceRecord;
            try {
                bluetoothServerSocketListenUsingInsecureRfcommWithServiceRecord = bluetoothservice.this.mAdapter.listenUsingInsecureRfcommWithServiceRecord(bluetoothservice.NAME, bluetoothservice.MY_UUID);
            } catch (IOException e) {
                Log.e(bluetoothservice.TAG, "listen() failed", e);
                bluetoothServerSocketListenUsingInsecureRfcommWithServiceRecord = null;
            }
            this.mmServerSocket = bluetoothServerSocketListenUsingInsecureRfcommWithServiceRecord;
        }

        /* JADX WARN: Code duplicated, block: B:54:0x0099 A[SYNTHETIC] */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Log.e(bluetoothservice.TAG, "BEGIN mAcceptThread" + this);
            setName("AcceptThread");
            Timer timer = new Timer();
            boolean z = false;
            while (bluetoothservice.this.mState != 4 && bluetoothservice.this.mState != 6 && this.mmServerSocket != null) {
                try {
                    if (Build.VERSION.SDK_INT < 26) {
                        timer.schedule(new TimerTask() { // from class: com.mineloader.fox.bluetoothservice.AcceptThread.1
                            @Override // java.util.TimerTask, java.lang.Runnable
                            public void run() {
                                Log.e(bluetoothservice.TAG, "securityTimer trigger with staet : " + bluetoothservice.this.mState);
                                if (bluetoothservice.this.mState != 4) {
                                    bluetoothservice.this.setState(5);
                                }
                            }
                        }, 25000L);
                    }
                    BluetoothSocket bluetoothSocketAccept = this.mmServerSocket.accept();
                    if (bluetoothSocketAccept != null) {
                        synchronized (bluetoothservice.this) {
                            int r6 = bluetoothservice.this.mState;
                            try {
                                if (r6 == 0 || r6 == 6) {
                                    bluetoothSocketAccept.close();
                                } else if (r6 == 2 || r6 == 3) {
                                    if (DeviceListActivity.deviceListActivity != null) {
                                        DeviceListActivity.deviceListActivity.setFoxMsg(1);
                                    }
                                    bluetoothservice.REMOTE_DEVICENAME = bluetoothSocketAccept.getRemoteDevice().getName();
                                    bluetoothservice.getInstance().context.runOnUiThread(new Runnable() { // from class: com.mineloader.fox.bluetoothservice.AcceptThread.2
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Activity activity = bluetoothservice.getInstance().context;
                                            String string = activity.getResources().getText(R.string.query_connect).toString();
                                            String string2 = activity.getResources().getText(R.string.buttonyes).toString();
                                            String string3 = activity.getResources().getText(R.string.buttonno).toString();
                                            String str = bluetoothservice.REMOTE_DEVICENAME + " " + string;
                                            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
                                            builder.setMessage(str).setCancelable(false).setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.mineloader.fox.bluetoothservice.AcceptThread.2.3
                                                @Override // android.content.DialogInterface.OnKeyListener
                                                public boolean onKey(DialogInterface dialogInterface, int r3, KeyEvent keyEvent) {
                                                    if (keyEvent.getAction() != 1) {
                                                        return false;
                                                    }
                                                    if (r3 == 96 || r3 == 108 || r3 == 66 || r3 == 8) {
                                                        bluetoothservice.getInstance().AcceptQueryConnect();
                                                        dialogInterface.cancel();
                                                        return true;
                                                    }
                                                    if (r3 != 97 && r3 != 109 && r3 != 111 && r3 != 9) {
                                                        return false;
                                                    }
                                                    bluetoothservice.getInstance().RejectQueryConnect();
                                                    dialogInterface.cancel();
                                                    return true;
                                                }
                                            }).setPositiveButton(string2, new DialogInterface.OnClickListener() { // from class: com.mineloader.fox.bluetoothservice.AcceptThread.2.2
                                                @Override // android.content.DialogInterface.OnClickListener
                                                public void onClick(DialogInterface dialogInterface, int r2) {
                                                    bluetoothservice.getInstance().AcceptQueryConnect();
                                                }
                                            }).setNegativeButton(string3, new DialogInterface.OnClickListener() { // from class: com.mineloader.fox.bluetoothservice.AcceptThread.2.1
                                                @Override // android.content.DialogInterface.OnClickListener
                                                public void onClick(DialogInterface dialogInterface, int r2) {
                                                    bluetoothservice.getInstance().RejectQueryConnect();
                                                    dialogInterface.cancel();
                                                }
                                            });
                                            builder.show();
                                        }
                                    });
                                    bluetoothservice.this.connected(bluetoothSocketAccept, bluetoothSocketAccept.getRemoteDevice());
                                    z = true;
                                }
                            } catch (IOException e) {
                                Log.e(bluetoothservice.TAG, "Could not close unwanted socket", e);
                            }
                        }
                        if (z) {
                            break;
                        }
                    } else {
                        Log.e(bluetoothservice.TAG, "No accept any connect request!");
                    }
                } catch (IOException e2) {
                    Log.e(bluetoothservice.TAG, "accept() failed", e2);
                    if (bluetoothservice.this.mState != 5 && bluetoothservice.this.mState != 6) {
                        bluetoothservice.this.setState(5);
                    }
                    break;
                }
            }
            synchronized (bluetoothservice.this) {
                if (bluetoothservice.this.mAcceptThread == this) {
                    bluetoothservice.this.mAcceptThread = null;
                }
            }
            Log.i(bluetoothservice.TAG, "END mAcceptThread");
        }

        public void cancel() {
            Log.e(bluetoothservice.TAG, "cancel " + this);
            try {
                this.mmServerSocket.close();
            } catch (IOException e) {
                Log.e(bluetoothservice.TAG, "close() of server failed", e);
            }
        }
    }

    private class ConnectThread extends Thread {
        private final BluetoothDevice mmDevice;
        private BluetoothSocket mmSocket;

        public ConnectThread(BluetoothDevice bluetoothDevice) {
            this.mmDevice = bluetoothDevice;
            try {
                this.mmSocket = bluetoothDevice.createInsecureRfcommSocketToServiceRecord(bluetoothservice.MY_UUID);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Log.i(bluetoothservice.TAG, "BEGIN mConnectThread");
            setName("ConnectThread");
            bluetoothservice.this.mAdapter.cancelDiscovery();
            BluetoothSocket bluetoothSocket = this.mmSocket;
            if (bluetoothSocket == null) {
                bluetoothservice.this.setState(5);
                return;
            }
            try {
                bluetoothSocket.connect();
                synchronized (bluetoothservice.this) {
                    bluetoothservice.this.mConnectThread = null;
                }
                bluetoothservice.this.connected(this.mmSocket, this.mmDevice);
            } catch (Exception unused) {
                bluetoothservice.this.connectionFailed();
                try {
                    this.mmSocket.close();
                } catch (IOException e) {
                    Log.e(bluetoothservice.TAG, "unable to close() socket during connection failure", e);
                }
                bluetoothservice.this.setState(5);
            }
        }

        public void cancel() {
            try {
                BluetoothSocket bluetoothSocket = this.mmSocket;
                if (bluetoothSocket != null) {
                    bluetoothSocket.close();
                }
            } catch (IOException e) {
                Log.e(bluetoothservice.TAG, "close() of connect socket failed", e);
            }
        }
    }

    private class ConnectedThread extends Thread {
        private final InputStream mmInStream;
        private final OutputStream mmOutStream;
        private final BluetoothSocket mmSocket;

        public ConnectedThread(BluetoothSocket bluetoothSocket) {
            InputStream inputStream;
            Log.e(bluetoothservice.TAG, "create ConnectedThread");
            this.mmSocket = bluetoothSocket;
            setName("ConnectedThread");
            OutputStream outputStream = null;
            try {
                inputStream = bluetoothSocket.getInputStream();
                try {
                    outputStream = bluetoothSocket.getOutputStream();
                } catch (IOException e) {
                    Log.e(bluetoothservice.TAG, "temp sockets not created", e);
                }
            } catch (IOException e2) {
                Log.e(bluetoothservice.TAG, "temp sockets not created", e2);
                inputStream = null;
            }
            this.mmInStream = inputStream;
            this.mmOutStream = outputStream;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Log.i(bluetoothservice.TAG, "BEGIN mConnectedThread");
            byte[] bArr = new byte[20];
            while (true) {
                try {
                    int r2 = this.mmInStream.read(bArr);
                    if (bluetoothservice.this.mState != 4) {
                        if (bluetoothservice.this.mState == 6) {
                            String str = new String(bArr, 0, r2);
                            if (str.equalsIgnoreCase("ACCEPT-CONNECT")) {
                                Log.e(bluetoothservice.TAG, "remote ACCEPT CONNECT");
                                bluetoothservice.this.setState(4);
                            } else if (str.equalsIgnoreCase("REJECT-CONNECT")) {
                                Log.e(bluetoothservice.TAG, "remote REJECT CONNECT");
                                start();
                                return;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        bluetoothservice.RecvData(r2, bArr);
                    }
                } catch (Exception e) {
                    Log.e(bluetoothservice.TAG, "read buffer error,disconnected!", e);
                    bluetoothservice.this.connectionLost();
                    return;
                }
            }
        }

        public void write(byte[] bArr) {
            try {
                this.mmOutStream.write(bArr);
            } catch (IOException e) {
                Log.e(bluetoothservice.TAG, "Exception during write", e);
            }
        }

        public void cancel() {
            try {
                this.mmSocket.close();
            } catch (IOException e) {
                Log.e(bluetoothservice.TAG, "close() of connect socket failed", e);
            }
        }
    }

    public synchronized void connect(String str) {
        BluetoothDevice remoteDevice = this.mAdapter.getRemoteDevice(str);
        if (remoteDevice != null) {
            connect(remoteDevice);
        }
    }

    public synchronized void connect(BluetoothDevice bluetoothDevice) {
        ConnectThread connectThread;
        if (bluetoothDevice == null) {
            return;
        }
        if (this.mState == 3) {
            return;
        }
        if (this.mConnectedThread != null) {
            return;
        }
        Log.e(TAG, "connect to: " + bluetoothDevice.getName() + "(" + bluetoothDevice + ")");
        if (this.mState == 3 && (connectThread = this.mConnectThread) != null) {
            connectThread.cancel();
            this.mConnectThread = null;
        }
        ConnectedThread connectedThread = this.mConnectedThread;
        if (connectedThread != null) {
            connectedThread.cancel();
            this.mConnectedThread = null;
        }
        ConnectThread connectThread2 = new ConnectThread(bluetoothDevice);
        this.mConnectThread = connectThread2;
        connectThread2.start();
        setState(3);
    }

    public synchronized void connected(BluetoothSocket bluetoothSocket, BluetoothDevice bluetoothDevice) {
        Log.e(TAG, "connected");
        ConnectedThread connectedThread = this.mConnectedThread;
        if (connectedThread != null) {
            connectedThread.cancel();
            this.mConnectedThread = null;
        }
        ConnectedThread connectedThread2 = new ConnectedThread(bluetoothSocket);
        this.mConnectedThread = connectedThread2;
        connectedThread2.setPriority(10);
        this.mConnectedThread.start();
        setState(6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectionLost() {
        setState(5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectionFailed() {
        if (this.mState == 3) {
            setState(5);
        }
    }
}
