package com.govee.ble.scan;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.text.TextUtils;
import com.govee.ble.event.EventCheckStartScan;
import com.ihoment.base2app.infra.LogInfra;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes10.dex */
public class LeScanCallbackImp implements BluetoothAdapter.LeScanCallback, IBleScan {

    /* renamed from: a, reason: collision with root package name */
    private final ScanResultCallback f80207a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f80208b;

    /* renamed from: c, reason: collision with root package name */
    private ScanParams f80209c;

    /* renamed from: d, reason: collision with root package name */
    private final ConcurrentMap<String, Long> f80210d = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    private final ConcurrentMap<String, Integer> f80211e = new ConcurrentHashMap();
    private boolean f = true;

    /* renamed from: g, reason: collision with root package name */
    private boolean f80212g = false;

    /* renamed from: h, reason: collision with root package name */
    private int f80213h = 0;

    public LeScanCallbackImp(ScanResultCallback scanResultCallback) {
        this.f80207a = scanResultCallback;
    }

    private int[] a(BluetoothDevice bluetoothDevice, int i2) {
        int[] iArr = new int[2];
        if (this.f80209c != null) {
            String address = bluetoothDevice.getAddress();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l2 = this.f80210d.get(address);
            if (l2 == null) {
                this.f80210d.put(address, Long.valueOf(jCurrentTimeMillis));
                this.f80211e.put(address, Integer.valueOf(i2));
            } else {
                if (!this.f) {
                    if (jCurrentTimeMillis - l2.longValue() < 3000) {
                        iArr[0] = 1;
                        return iArr;
                    }
                    this.f80210d.put(address, Long.valueOf(jCurrentTimeMillis));
                }
                if (this.f80212g) {
                    Integer num = this.f80211e.get(address);
                    if (num == null) {
                        iArr[0] = 1;
                        return iArr;
                    }
                    if (this.f80213h == 0) {
                        if (i2 <= num.intValue()) {
                            iArr[0] = 1;
                            return iArr;
                        }
                        this.f80211e.put(address, Integer.valueOf(i2));
                    } else {
                        if (i2 < Math.min(num.intValue() - this.f80213h, num.intValue() + this.f80213h)) {
                            iArr[0] = 1;
                            return iArr;
                        }
                        if (i2 > num.intValue()) {
                            this.f80211e.put(address, Integer.valueOf(i2));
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

    @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
    public void onLeScan(BluetoothDevice bluetoothDevice, int i2, byte[] bArr) {
        ScanResultCallback scanResultCallback;
        if (LogInfra.openLog()) {
            String name = bluetoothDevice.getName();
            if (!TextUtils.isEmpty(name)) {
                LogInfra.Log.d("LeScanCallbackImp onScan", "onDiscoveryFound() device.address = " + bluetoothDevice.getAddress() + "   name:" + name + " ; rssi = " + i2);
            }
        }
        if (this.f80208b) {
            EventCheckStartScan.sendEventCheckStartScan(false);
            this.f80208b = false;
        }
        int[] iArrA = a(bluetoothDevice, i2);
        if (iArrA[0] <= 0 && (scanResultCallback = this.f80207a) != null) {
            scanResultCallback.onResult(bluetoothDevice, bArr, iArrA[1]);
        }
    }

    @Override // com.govee.ble.scan.IBleScan
    public boolean startBleScan(BluetoothAdapter bluetoothAdapter, boolean z2, ScanParams scanParams) {
        UUID[] uuidArr;
        if (bluetoothAdapter == null) {
            return false;
        }
        this.f80209c = scanParams;
        if (scanParams != null) {
            this.f = scanParams.f80244e;
            this.f80212g = scanParams.f;
            this.f80213h = scanParams.f80245g;
        }
        if (scanParams != null) {
            try {
                uuidArr = scanParams.f80240a;
            } catch (Exception e2) {
                e2.printStackTrace();
                return false;
            }
        } else {
            uuidArr = null;
        }
        this.f80210d.clear();
        this.f80211e.clear();
        boolean zStartLeScan = bluetoothAdapter.startLeScan(uuidArr, this);
        if (zStartLeScan) {
            EventCheckStartScan.sendEventCheckStartScan(true);
            this.f80208b = true;
        }
        return zStartLeScan;
    }

    @Override // com.govee.ble.scan.IBleScan
    public void stopBleScan(BluetoothAdapter bluetoothAdapter) {
        if (bluetoothAdapter == null) {
            return;
        }
        try {
            this.f80209c = null;
            this.f = true;
            this.f80212g = false;
            this.f80213h = 0;
            this.f80210d.clear();
            this.f80211e.clear();
            bluetoothAdapter.stopLeScan(this);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}