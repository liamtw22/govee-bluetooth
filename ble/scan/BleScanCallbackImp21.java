package com.govee.ble.scan;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.ParcelUuid;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.govee.ble.BleController;
import com.govee.ble.event.EventCheckStartScan;
import com.govee.ble.event.ScanRegisterFailEvent;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.jvm.functions.Function0;

/* loaded from: classes10.dex */
public class BleScanCallbackImp21 extends ScanCallback implements IBleScan {

    /* renamed from: j, reason: collision with root package name */
    private static final int f80180j = 1000;

    /* renamed from: k, reason: collision with root package name */
    private static final long f80181k = 20000;

    /* renamed from: l, reason: collision with root package name */
    private static final String f80182l = "BleScanCallbackImp21";

    /* renamed from: a, reason: collision with root package name */
    private final ScanResultCallback f80183a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f80184b;

    /* renamed from: e, reason: collision with root package name */
    private ScanParams f80187e;

    /* renamed from: c, reason: collision with root package name */
    private final ConcurrentMap<String, Long> f80185c = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    private final ConcurrentMap<String, Integer> f80186d = new ConcurrentHashMap();
    private final Handler f = new Handler(Looper.getMainLooper()) { // from class: com.govee.ble.scan.BleScanCallbackImp21.1
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            BleScanCallbackImp21.this.e(message.what);
        }
    };

    /* renamed from: g, reason: collision with root package name */
    private boolean f80188g = true;

    /* renamed from: h, reason: collision with root package name */
    private boolean f80189h = false;

    /* renamed from: i, reason: collision with root package name */
    private int f80190i = 0;

    public BleScanCallbackImp21(ScanResultCallback scanResultCallback) {
        this.f80183a = scanResultCallback;
    }

    public static /* synthetic */ String a(BluetoothDevice bluetoothDevice) {
        return "onResult() filterResult---> device.address = " + bluetoothDevice.getAddress();
    }

    public static /* synthetic */ String b(BluetoothDevice bluetoothDevice) {
        return "onResult() notifyResult---> device.address = " + bluetoothDevice.getAddress();
    }

    private ScanSettings d(boolean z2) {
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80182l, "buildSetting() lowPower :" + z2);
        }
        ScanSettings.Builder builder = new ScanSettings.Builder();
        builder.setScanMode(z2 ? 1 : 2);
        return builder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(int i2) {
        LogInfra.Log.i(f80182l, "doWhat() what = " + i2);
        if (i2 == 1000) {
            ScanRegisterFailEvent.sendScanRegisterFailEvent();
        }
    }

    private List<ScanFilter> f(ScanParams scanParams) {
        if (LogInfra.openLog()) {
            LogInfra.Log.w(f80182l, "getFilters()");
        }
        if (scanParams == null) {
            return null;
        }
        UUID[] uuidArr = scanParams.f80240a;
        ArrayList arrayList = new ArrayList();
        if (uuidArr != null && uuidArr.length > 0) {
            for (UUID uuid : uuidArr) {
                if (LogInfra.openLog()) {
                    LogInfra.Log.w(f80182l, "getFilters() uuid = " + uuid);
                }
                try {
                    arrayList.add(new ScanFilter.Builder().setServiceUuid(ParcelUuid.fromString(uuid.toString())).build());
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
        String[] strArr = scanParams.f80241b;
        if (strArr != null && strArr.length > 0) {
            for (String str : strArr) {
                if (LogInfra.openLog()) {
                    LogInfra.Log.w(f80182l, "getFilters() mac = " + str);
                }
                try {
                    arrayList.add(new ScanFilter.Builder().setDeviceAddress(str).build());
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        }
        String[] strArr2 = scanParams.f80242c;
        if (strArr2 != null && strArr2.length > 0) {
            for (String str2 : strArr2) {
                if (LogInfra.openLog()) {
                    LogInfra.Log.w(f80182l, "getFilters() bleName = " + str2);
                }
                try {
                    arrayList.add(new ScanFilter.Builder().setDeviceName(str2).build());
                } catch (Exception e5) {
                    e5.printStackTrace();
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    private int[] g(BluetoothDevice bluetoothDevice, int i2) {
        int[] iArr = new int[2];
        if (this.f80187e != null) {
            String address = bluetoothDevice.getAddress();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l2 = this.f80185c.get(address);
            if (l2 == null) {
                this.f80185c.put(address, Long.valueOf(jCurrentTimeMillis));
                this.f80186d.put(address, Integer.valueOf(i2));
            } else {
                if (!this.f80188g) {
                    if (jCurrentTimeMillis - l2.longValue() < 3000) {
                        iArr[0] = 1;
                        return iArr;
                    }
                    this.f80185c.put(address, Long.valueOf(jCurrentTimeMillis));
                }
                if (this.f80189h) {
                    Integer num = this.f80186d.get(address);
                    if (num == null) {
                        iArr[0] = 1;
                        return iArr;
                    }
                    if (this.f80190i == 0) {
                        if (i2 <= num.intValue()) {
                            iArr[0] = 1;
                            return iArr;
                        }
                        this.f80186d.put(address, Integer.valueOf(i2));
                    } else {
                        if (i2 < Math.min(num.intValue() - this.f80190i, num.intValue() + this.f80190i)) {
                            iArr[0] = 1;
                            return iArr;
                        }
                        if (i2 > num.intValue()) {
                            this.f80186d.put(address, Integer.valueOf(i2));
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

    private void h(ScanResult scanResult) {
        this.f.removeMessages(1000);
        if (BleController.getInstance().v()) {
            final BluetoothDevice device = scanResult.getDevice();
            ScanParams scanParams = this.f80187e;
            if (scanParams != null && !TextUtils.isEmpty(scanParams.f80243d)) {
                String str = this.f80187e.f80243d;
                String name = device.getName();
                if (name == null || TextUtils.isEmpty(name) || !name.contains(str)) {
                    return;
                }
                if (LogInfra.openLog()) {
                    LogInfra.Log.i(f80182l, "符合 sku 名称 name = " + name);
                }
            }
            int[] iArrG = g(device, scanResult.getRssi());
            if (iArrG[0] > 0) {
                if (SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    SafeLog.Companion.i(f80182l, new Function0() { // from class: com.govee.ble.scan.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BleScanCallbackImp21.a(device);
                        }
                    });
                    return;
                }
                return;
            }
            ScanRecord scanRecord = scanResult.getScanRecord();
            byte[] bytes = scanRecord != null ? scanRecord.getBytes() : null;
            if (SafeLog.BLE_BROADCAST_LOG_OPEN) {
                SafeLog.Companion.i(f80182l, new Function0() { // from class: com.govee.ble.scan.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BleScanCallbackImp21.b(device);
                    }
                });
            }
            ScanResultCallback scanResultCallback = this.f80183a;
            if (scanResultCallback != null) {
                scanResultCallback.onResult(device, bytes, iArrG[1]);
            }
        }
    }

    @Override // android.bluetooth.le.ScanCallback
    public void onBatchScanResults(List<ScanResult> list) {
        super.onBatchScanResults(list);
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<ScanResult> it2 = list.iterator();
        while (it2.hasNext()) {
            h(it2.next());
        }
    }

    @Override // android.bluetooth.le.ScanCallback
    public void onScanFailed(int i2) {
        LogInfra.Log.w(f80182l, "onScanFailed() errorCode = " + i2);
        super.onScanFailed(i2);
        if (2 == i2) {
            this.f.removeMessages(1000);
            this.f.sendEmptyMessageDelayed(1000, 20000L);
        }
    }

    @Override // android.bluetooth.le.ScanCallback
    public void onScanResult(int i2, ScanResult scanResult) {
        super.onScanResult(i2, scanResult);
        if (this.f80184b) {
            EventCheckStartScan.sendEventCheckStartScan(false);
            this.f80184b = false;
        }
        h(scanResult);
    }

    @Override // com.govee.ble.scan.IBleScan
    @SuppressLint({"MissingPermission"})
    public boolean startBleScan(BluetoothAdapter bluetoothAdapter, boolean z2, ScanParams scanParams) {
        if (bluetoothAdapter == null) {
            return false;
        }
        try {
            BluetoothLeScanner bluetoothLeScanner = bluetoothAdapter.getBluetoothLeScanner();
            if (bluetoothLeScanner != null) {
                this.f80187e = scanParams;
                if (scanParams != null) {
                    this.f80188g = scanParams.f80244e;
                    this.f80189h = scanParams.f;
                    this.f80190i = scanParams.f80245g;
                }
                try {
                    this.f80184b = true;
                    this.f80185c.clear();
                    this.f80186d.clear();
                    bluetoothLeScanner.startScan(f(scanParams), d(z2), this);
                    EventCheckStartScan.sendEventCheckStartScan(true);
                    return true;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    @Override // com.govee.ble.scan.IBleScan
    @SuppressLint({"MissingPermission"})
    public void stopBleScan(BluetoothAdapter bluetoothAdapter) {
        BluetoothLeScanner bluetoothLeScanner;
        if (bluetoothAdapter == null || (bluetoothLeScanner = bluetoothAdapter.getBluetoothLeScanner()) == null) {
            return;
        }
        try {
            this.f80187e = null;
            this.f80188g = true;
            this.f80189h = false;
            this.f80190i = 0;
            this.f80185c.clear();
            this.f80186d.clear();
            if (bluetoothAdapter.isEnabled()) {
                if (LogInfra.openLog()) {
                    LogInfra.Log.i(f80182l, "stopBleScan()");
                }
                bluetoothLeScanner.stopScan(this);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}