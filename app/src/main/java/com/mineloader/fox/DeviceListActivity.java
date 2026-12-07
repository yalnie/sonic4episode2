package com.mineloader.fox;

import com.sega.sonic4episode2.R;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import java.util.Set;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes.dex */
public class DeviceListActivity extends Activity {
    private static final boolean D = true;
    public static String EXTRA_DEVICE_ADDRESS = "device_address";
    private static final String TAG = "DeviceListActivity";
    public static DeviceListActivity deviceListActivity;
    private BluetoothAdapter mBtAdapter;
    private ArrayAdapter<String> mNewDevicesArrayAdapter;
    private int res_id_button_cancel;
    private int res_id_new_devices;
    private int res_layout_device_list;
    private int res_layout_device_name;
    ListView newDevicesListView = null;
    private Handler fox_handler = new Handler() { // from class: com.mineloader.fox.DeviceListActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                Intent intent = new Intent();
                intent.putExtra(DeviceListActivity.EXTRA_DEVICE_ADDRESS, "cancel");
                DeviceListActivity.this.setResult(3, intent);
                DeviceListActivity.deviceListActivity.finish();
            }
        }
    };
    private AdapterView.OnItemClickListener mDeviceClickListener = new AdapterView.OnItemClickListener() { // from class: com.mineloader.fox.DeviceListActivity.3
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int r3, long j) {
            DeviceListActivity.this.mBtAdapter.cancelDiscovery();
            String string = ((TextView) view).getText().toString();
            if (string != DeviceListActivity.this.getResources().getText(R.string.none_found).toString()) {
                String strSubstring = string.substring(0, string.indexOf(58));
                Intent intent = new Intent();
                intent.putExtra(DeviceListActivity.EXTRA_DEVICE_ADDRESS, strSubstring);
                DeviceListActivity.this.setResult(-1, intent);
                DeviceListActivity.this.finish();
            }
        }
    };
    private final BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.mineloader.fox.DeviceListActivity.4
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if ("android.bluetooth.device.action.FOUND".equals(action)) {
                BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                if (bluetoothDevice.getBondState() == 12 || bluetoothDevice.getName() == "") {
                    return;
                }
                String str = bluetoothDevice.getName() + IOUtils.LINE_SEPARATOR_UNIX + bluetoothDevice.getAddress();
                if (bluetoothservice.getInstance().mDevicesArray.indexOf(str) < 0) {
                    int count = DeviceListActivity.this.mNewDevicesArrayAdapter.getCount();
                    DeviceListActivity.this.mNewDevicesArrayAdapter.add(count + ": " + bluetoothDevice.getName());
                    bluetoothservice.getInstance().mDevicesArray.add(str);
                    return;
                }
                Log.w(DeviceListActivity.TAG, "find the same device!");
                return;
            }
            if ("android.bluetooth.adapter.action.DISCOVERY_FINISHED".equals(action)) {
                DeviceListActivity.this.setProgressBarIndeterminateVisibility(false);
                DeviceListActivity.this.setTitle(R.string.select_device);
                if (DeviceListActivity.this.mNewDevicesArrayAdapter.getCount() == 0) {
                    DeviceListActivity.this.mNewDevicesArrayAdapter.add(DeviceListActivity.this.getResources().getText(R.string.none_found).toString());
                }
            }
        }
    };

    public void setFoxMsg(int r2) {
        this.fox_handler.sendEmptyMessage(r2);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        deviceListActivity = this;
        this.res_layout_device_list = getResources().getIdentifier("device_list", "layout", FoxActivity_Core.PackageName);
        this.res_id_button_cancel = getResources().getIdentifier("button_cancel", "id", FoxActivity_Core.PackageName);
        this.res_layout_device_name = getResources().getIdentifier("device_name", "layout", FoxActivity_Core.PackageName);
        this.res_id_new_devices = getResources().getIdentifier("new_devices", "id", FoxActivity_Core.PackageName);
        requestWindowFeature(5);
        setContentView(this.res_layout_device_list);
        setResult(0);
        Button button = (Button) findViewById(this.res_id_button_cancel);
        button.setFocusable(false);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.mineloader.fox.DeviceListActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Intent intent = new Intent();
                intent.putExtra(DeviceListActivity.EXTRA_DEVICE_ADDRESS, "cancel");
                DeviceListActivity.this.setResult(2, intent);
                DeviceListActivity.this.finish();
            }
        });
        this.mNewDevicesArrayAdapter = new ArrayAdapter<>(this, this.res_layout_device_name);
        ListView listView = (ListView) findViewById(this.res_id_new_devices);
        this.newDevicesListView = listView;
        listView.setTranscriptMode(1);
        this.newDevicesListView.setAdapter((ListAdapter) this.mNewDevicesArrayAdapter);
        this.newDevicesListView.setOnItemClickListener(this.mDeviceClickListener);
        registerReceiver(this.mReceiver, new IntentFilter("android.bluetooth.device.action.FOUND"));
        registerReceiver(this.mReceiver, new IntentFilter("android.bluetooth.adapter.action.DISCOVERY_FINISHED"));
        this.mBtAdapter = BluetoothAdapter.getDefaultAdapter();
        doDiscovery();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        BluetoothAdapter bluetoothAdapter = this.mBtAdapter;
        if (bluetoothAdapter != null) {
            bluetoothAdapter.cancelDiscovery();
        }
        unregisterReceiver(this.mReceiver);
    }

    private void doDiscovery() {
        Log.d(TAG, "doDiscovery()");
        setProgressBarIndeterminateVisibility(true);
        setTitle(R.string.scanning);
        this.mNewDevicesArrayAdapter.clear();
        bluetoothservice.getInstance().mDevicesArray.clear();
        Set<BluetoothDevice> bondedDevices = this.mBtAdapter.getBondedDevices();
        if (bondedDevices.size() > 0) {
            findViewById(this.res_id_new_devices).setVisibility(0);
            for (BluetoothDevice bluetoothDevice : bondedDevices) {
                String str = bluetoothDevice.getName() + IOUtils.LINE_SEPARATOR_UNIX + bluetoothDevice.getAddress();
                if (bluetoothservice.getInstance().mDevicesArray.indexOf(str) < 0) {
                    int count = this.mNewDevicesArrayAdapter.getCount();
                    this.mNewDevicesArrayAdapter.add(count + ": " + bluetoothDevice.getName());
                    bluetoothservice.getInstance().mDevicesArray.add(str);
                }
            }
        }
        if (this.mBtAdapter.isDiscovering()) {
            this.mBtAdapter.cancelDiscovery();
        }
        this.mBtAdapter.startDiscovery();
    }

    public void SelectPalyer() {
        View selectedView = this.newDevicesListView.getSelectedView();
        if (selectedView == null) {
            return;
        }
        this.mBtAdapter.cancelDiscovery();
        String string = ((TextView) selectedView).getText().toString();
        if (string != getResources().getText(R.string.none_found).toString()) {
            String strSubstring = string.substring(0, string.indexOf(58));
            Intent intent = new Intent();
            intent.putExtra(EXTRA_DEVICE_ADDRESS, strSubstring);
            setResult(-1, intent);
            finish();
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int r3, KeyEvent keyEvent) {
        if (foxJniLib.isPadConfirmButton(r3)) {
            SelectPalyer();
            return true;
        }
        if (foxJniLib.isPadCancelButton(r3)) {
            Intent intent = new Intent();
            intent.putExtra(EXTRA_DEVICE_ADDRESS, "cancel");
            setResult(2, intent);
            finish();
            return true;
        }
        return super.onKeyUp(r3, keyEvent);
    }
}
