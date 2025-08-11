package com.govee.ble.scan;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.text.TextUtils;
import com.govee.ble.event.EventCheckStartScan;
import com.govee.ble.scan.DiscoveryBroadcastReceiver;
import com.ihoment.base2app.infra.LogInfra;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes10.dex */
public class DiscoveryScanCallback implements IBleScan, DiscoveryBroadcastReceiver.DiscoveryCallback {

    /* renamed from: m, reason: collision with root package name */
    private static final String f80195m = "DiscoveryScanCallback";

    /* renamed from: a, reason: collision with root package name */
    private final ScanResultCallback f80196a;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f80198c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f80199d;

    /* renamed from: e, reason: collision with root package name */
    private ScanParams f80200e;

    /* renamed from: h, reason: collision with root package name */
    private BluetoothAdapter f80202h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f80203i;
    private final ConcurrentMap<String, Long> f = new ConcurrentHashMap();

    /* renamed from: g, reason: collision with root package name */
    private final ConcurrentMap<String, Integer> f80201g = new ConcurrentHashMap();

    /* renamed from: j, reason: collision with root package name */
    private boolean f80204j = true;

    /* renamed from: k, reason: collision with root package name */
    private boolean f80205k = false;

    /* renamed from: l, reason: collision with root package name */
    private int f80206l = 0;

    /* renamed from: b, reason: collision with root package name */
    private final DiscoveryBroadcastReceiver f80197b = new DiscoveryBroadcastReceiver(this);

    public DiscoveryScanCallback(ScanResultCallback scanResultCallback, boolean z2) {
        this.f80196a = scanResultCallback;
        this.f80198c = z2;
    }

    private void a() {
        if (this.f80197b.b()) {
            return;
        }
        this.f80197b.c();
    }

    private void b() {
        if (this.f80197b.b()) {
            this.f80197b.d();
        }
    }

    private int[] c(BluetoothDevice bluetoothDevice, int i2) {
        int[] iArr = new int[2];
        if (this.f80200e != null) {
            String address = bluetoothDevice.getAddress();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l2 = this.f.get(address);
            if (l2 == null) {
                this.f.put(address, Long.valueOf(jCurrentTimeMillis));
                this.f80201g.put(address, Integer.valueOf(i2));
            } else {
                if (!this.f80204j) {
                    if (jCurrentTimeMillis - l2.longValue() < 3000) {
                        iArr[0] = 1;
                        return iArr;
                    }
                    this.f.put(address, Long.valueOf(jCurrentTimeMillis));
                }
                if (this.f80205k) {
                    Integer num = this.f80201g.get(address);
                    if (num == null) {
                        iArr[0] = 1;
                        return iArr;
                    }
                    if (this.f80206l == 0) {
                        if (i2 <= num.intValue()) {
                            iArr[0] = 1;
                            return iArr;
                        }
                        this.f80201g.put(address, Integer.valueOf(i2));
                    } else {
                        if (i2 < Math.min(num.intValue() - this.f80206l, num.intValue() + this.f80206l)) {
                            iArr[0] = 1;
                            return iArr;
                        }
                        if (i2 > num.intValue()) {
                            this.f80201g.put(address, Integer.valueOf(i2));
                        } else {
                            i2 = num.intValue();
                        }
                    }
                }
            }
        }
        iArr[1] = i2;
        return iArr;
    }

    @Override // com.govee.ble.scan.DiscoveryBroadcastReceiver.DiscoveryCallback
    public void onDiscoveryEnd() {
        BluetoothAdapter bluetoothAdapter;
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80195m, "onDiscoveryEnd() needCycleDiscovery = " + this.f80198c);
        }
        if (!this.f80198c || this.f80199d || (bluetoothAdapter = this.f80202h) == null) {
            return;
        }
        try {
            boolean zStartDiscovery = bluetoothAdapter.startDiscovery();
            if (LogInfra.openLog()) {
                LogInfra.Log.i(f80195m, "startDiscovery = " + zStartDiscovery);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.govee.ble.scan.DiscoveryBroadcastReceiver.DiscoveryCallback
    public void onDiscoveryFound(BluetoothDevice bluetoothDevice, int i2) {
        ScanResultCallback scanResultCallback;
        if (LogInfra.openLog()) {
            String name = bluetoothDevice.getName();
            if (!TextUtils.isEmpty(name)) {
                LogInfra.Log.d("DiscoveryScanCallback onScan", "onDiscoveryFound() device.address = " + bluetoothDevice.getAddress() + "   name:" + name);
            }
        }
        if (this.f80203i) {
            EventCheckStartScan.sendEventCheckStartScan(false);
            this.f80203i = false;
        }
        int[] iArrC = c(bluetoothDevice, i2);
        if (iArrC[0] <= 0 && (scanResultCallback = this.f80196a) != null) {
            scanResultCallback.onResult(bluetoothDevice, null, iArrC[1]);
        }
    }

    @Override // com.govee.ble.scan.DiscoveryBroadcastReceiver.DiscoveryCallback
    public void onDiscoveryStart() {
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80195m, "onDiscoveryStart()");
        }
    }

    @Override // com.govee.ble.scan.IBleScan
    public boolean startBleScan(BluetoothAdapter bluetoothAdapter, boolean z2, ScanParams scanParams) {
        this.f80202h = bluetoothAdapter;
        this.f80200e = scanParams;
        if (scanParams != null) {
            this.f80204j = scanParams.f80244e;
            this.f80205k = scanParams.f;
            this.f80206l = scanParams.f80245g;
        }
        this.f80199d = false;
        this.f.clear();
        this.f80201g.clear();
        a();
        if (bluetoothAdapter == null) {
            return false;
        }
        try {
            boolean zStartDiscovery = bluetoothAdapter.startDiscovery();
            if (!zStartDiscovery) {
                return zStartDiscovery;
            }
            EventCheckStartScan.sendEventCheckStartScan(true);
            this.f80203i = true;
            return zStartDiscovery;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // com.govee.ble.scan.IBleScan
    public void stopBleScan(BluetoothAdapter bluetoothAdapter) {
        this.f80202h = null;
        this.f80199d = true;
        this.f80200e = null;
        this.f80204j = true;
        this.f80205k = false;
        this.f80206l = 0;
        b();
        this.f.clear();
        this.f80201g.clear();
        if (bluetoothAdapter == null) {
            return;
        }
        try {
            boolean zCancelDiscovery = bluetoothAdapter.cancelDiscovery();
            if (LogInfra.openLog()) {
                LogInfra.Log.i(f80195m, "cancelDiscovery = " + zCancelDiscovery);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}