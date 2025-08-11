package com.govee.ble.scan;

import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.ihoment.base2app.BaseApplication;
import com.ihoment.base2app.infra.LogInfra;

/* loaded from: classes10.dex */
public class DiscoveryBroadcastReceiver extends BroadcastReceiver {

    /* renamed from: c, reason: collision with root package name */
    private static final String f80192c = "DiscoveryBroadcastReceiver";

    /* renamed from: a, reason: collision with root package name */
    private final DiscoveryCallback f80193a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f80194b;

    public interface DiscoveryCallback {
        void onDiscoveryEnd();

        void onDiscoveryFound(BluetoothDevice bluetoothDevice, int i2);

        void onDiscoveryStart();
    }

    public DiscoveryBroadcastReceiver(DiscoveryCallback discoveryCallback) {
        this.f80193a = discoveryCallback;
    }

    private IntentFilter a() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_STARTED");
        intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_FINISHED");
        intentFilter.addAction("android.bluetooth.device.action.FOUND");
        return intentFilter;
    }

    public boolean b() {
        return this.f80194b;
    }

    public void c() {
        this.f80194b = true;
        try {
            BaseApplication.getContext().registerReceiver(this, a());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void d() {
        this.f80194b = false;
        try {
            BaseApplication.getContext().unregisterReceiver(this);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if ("android.bluetooth.adapter.action.DISCOVERY_STARTED".equals(action)) {
            if (LogInfra.openLog()) {
                LogInfra.Log.i(f80192c, "ACTION_DISCOVERY_STARTED");
            }
            DiscoveryCallback discoveryCallback = this.f80193a;
            if (discoveryCallback != null) {
                discoveryCallback.onDiscoveryStart();
                return;
            }
            return;
        }
        if ("android.bluetooth.adapter.action.DISCOVERY_FINISHED".equals(action)) {
            if (LogInfra.openLog()) {
                LogInfra.Log.i(f80192c, "ACTION_DISCOVERY_FINISHED");
            }
            DiscoveryCallback discoveryCallback2 = this.f80193a;
            if (discoveryCallback2 != null) {
                discoveryCallback2.onDiscoveryEnd();
                return;
            }
            return;
        }
        BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
        if (bluetoothDevice == null) {
            return;
        }
        short shortExtra = intent.getShortExtra("android.bluetooth.device.extra.RSSI", (short) 0);
        DiscoveryCallback discoveryCallback3 = this.f80193a;
        if (discoveryCallback3 != null) {
            discoveryCallback3.onDiscoveryFound(bluetoothDevice, shortExtra);
        }
    }
}