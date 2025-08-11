package com.govee.ble.comm;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.govee.db.memory.ShortMemoryMgr;
import com.govee.encryp.ble.EncryptWriter;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.functions.Function0;

/* loaded from: classes10.dex */
public class BleCommImp implements IBleComm {

    /* renamed from: c, reason: collision with root package name */
    private static final String f80054c = "Connect_BleCommImp";

    /* renamed from: d, reason: collision with root package name */
    private static UUID f80055d = UUID.fromString("00002902-0000-1000-8000-00805f9b34fb");

    /* renamed from: a, reason: collision with root package name */
    private final List<String> f80056a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private final HashMap<String, BluetoothGattCharacteristic> f80057b = new HashMap<>();

    public static /* synthetic */ String a() {
        return "-----------不支持蓝牙快速连接的版本 ";
    }

    public static /* synthetic */ String b() {
        return "-----------支持蓝牙快速连接的版本 ";
    }

    private synchronized boolean c(BluetoothGatt bluetoothGatt, UUID uuid) {
        if (bluetoothGatt == null) {
            return false;
        }
        BluetoothGattService service = bluetoothGatt.getService(uuid);
        if (service == null) {
            if (LogInfra.openLog()) {
                LogInfra.Log.i(f80054c, "enableServiceUUID() service is empty");
            }
            return false;
        }
        List<BluetoothGattCharacteristic> characteristics = service.getCharacteristics();
        if (characteristics != null && !characteristics.isEmpty()) {
            if (LogInfra.openLog()) {
                LogInfra.Log.w(f80054c, "characteristics.size() = " + characteristics.size());
            }
            for (BluetoothGattCharacteristic bluetoothGattCharacteristic : characteristics) {
                UUID uuid2 = bluetoothGattCharacteristic.getUuid();
                boolean characteristicNotification = bluetoothGatt.setCharacteristicNotification(bluetoothGattCharacteristic, true);
                if (LogInfra.openLog() && !characteristicNotification) {
                    LogInfra.Log.i(f80054c, "UUID = " + uuid2 + " ; setCharacteristicNotification = false");
                }
                if (characteristicNotification) {
                    this.f80057b.put(uuid2.toString(), bluetoothGattCharacteristic);
                }
                List<BluetoothGattDescriptor> descriptors = bluetoothGattCharacteristic.getDescriptors();
                if (descriptors != null) {
                    for (BluetoothGattDescriptor bluetoothGattDescriptor : descriptors) {
                        boolean value = bluetoothGattDescriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
                        boolean zWriteDescriptor = bluetoothGatt.writeDescriptor(bluetoothGattDescriptor);
                        if (LogInfra.openLog() && !zWriteDescriptor) {
                            LogInfra.Log.i(f80054c, "setValue = " + value + " ; writeDescriptor = false");
                        }
                        SystemClock.sleep(100L);
                    }
                }
                SystemClock.sleep(300L);
            }
            return true;
        }
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80054c, "enableServiceUUID() characteristics is empty");
        }
        return false;
    }

    private boolean d(BluetoothGatt bluetoothGatt) {
        return true;
    }

    private synchronized boolean e(BluetoothGatt bluetoothGatt, UUID uuid) {
        if (bluetoothGatt == null) {
            return false;
        }
        try {
            BluetoothGattService service = bluetoothGatt.getService(uuid);
            if (service == null) {
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            List<BluetoothGattCharacteristic> characteristics = service.getCharacteristics();
            if (characteristics != null && !characteristics.isEmpty()) {
                Iterator<BluetoothGattCharacteristic> it2 = characteristics.iterator();
                while (it2.hasNext()) {
                    LogInfra.Log.i("ShortMemoryMgr", "enableServiceUUIDV2() setCharacteristicNotification = " + bluetoothGatt.setCharacteristicNotification(it2.next(), true));
                }
                LogInfra.Log.e("ShortMemoryMgr", "enableServiceUUIDV2() end---> spendTimeMills= " + Math.abs(System.currentTimeMillis() - jCurrentTimeMillis));
                return true;
            }
            return false;
        } finally {
        }
    }

    private boolean f(BluetoothGatt bluetoothGatt, UUID uuid) {
        BluetoothGattService service;
        if (bluetoothGatt == null || (service = bluetoothGatt.getService(uuid)) == null) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LogInfra.Log.i(f80054c, "enableServiceUUIDV3() start--->");
        List<BluetoothGattCharacteristic> characteristics = service.getCharacteristics();
        if (characteristics == null || characteristics.isEmpty()) {
            return false;
        }
        Iterator<BluetoothGattCharacteristic> it2 = characteristics.iterator();
        while (it2.hasNext()) {
            it2.next().getDescriptors();
        }
        LogInfra.Log.e(f80054c, "enableServiceUUIDV3() end---> spendTimeMills= " + Math.abs(System.currentTimeMillis() - jCurrentTimeMillis));
        return true;
    }

    private BluetoothGattCharacteristic g(@NonNull BluetoothGatt bluetoothGatt, UUID uuid, UUID uuid2) {
        BluetoothGattCharacteristic characteristic;
        BluetoothGattDescriptor descriptor;
        BluetoothGattService service = bluetoothGatt.getService(uuid);
        if (service != null && (characteristic = service.getCharacteristic(uuid2)) != null && bluetoothGatt.setCharacteristicNotification(characteristic, true) && (descriptor = characteristic.getDescriptor(f80055d)) != null && descriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE)) {
            boolean zWriteDescriptor = bluetoothGatt.writeDescriptor(descriptor);
            if (LogInfra.openLog() && !zWriteDescriptor) {
                LogInfra.Log.i(f80054c, "writeDescriptor = false");
            }
            if (zWriteDescriptor) {
                return characteristic;
            }
        }
        return null;
    }

    @Override // com.govee.ble.comm.IBleComm
    public void disconnect() {
        synchronized (this) {
            this.f80057b.clear();
            this.f80056a.clear();
        }
    }

    @Override // com.govee.ble.comm.IBleComm
    public synchronized boolean sendMsg(BluetoothGatt bluetoothGatt, UUID uuid, UUID uuid2, byte[] bArr) {
        boolean zC;
        try {
            String string = uuid.toString();
            if (!this.f80056a.contains(string)) {
                if (ShortMemoryMgr.f86817a.c().f(bluetoothGatt.getDevice().getAddress(), uuid)) {
                    SafeLog.Companion.w("BleFastConnect", new Function0() { // from class: com.govee.ble.comm.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BleCommImp.b();
                        }
                    });
                    zC = e(bluetoothGatt, uuid);
                } else {
                    SafeLog.Companion.v("BleFastConnect", new Function0() { // from class: com.govee.ble.comm.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BleCommImp.a();
                        }
                    });
                    zC = c(bluetoothGatt, uuid);
                }
                if (LogInfra.openLog() && !zC) {
                    LogInfra.Log.i(f80054c, "serviceUUID = " + uuid + " ; characteristicUUID = " + uuid2 + " ; enableServiceUUID = false");
                }
                if (!zC) {
                    return false;
                }
                this.f80056a.add(string);
            }
            String string2 = uuid2.toString();
            BluetoothGattCharacteristic bluetoothGattCharacteristicG = this.f80057b.get(string2);
            if (bluetoothGattCharacteristicG == null && bluetoothGatt != null && ShortMemoryMgr.f86817a.c().f(bluetoothGatt.getDevice().getAddress(), uuid)) {
                BluetoothGattService service = bluetoothGatt.getService(uuid);
                if (service == null) {
                    return false;
                }
                bluetoothGattCharacteristicG = service.getCharacteristic(uuid2);
                this.f80057b.put(string2, bluetoothGattCharacteristicG);
            } else if (bluetoothGattCharacteristicG == null) {
                bluetoothGattCharacteristicG = g(bluetoothGatt, uuid, uuid2);
                if (bluetoothGattCharacteristicG == null) {
                    if (LogInfra.openLog()) {
                        LogInfra.Log.i(f80054c, "未找到指定的serviceUuid = " + uuid + " ; characteristicUuid =" + uuid2 + " 的characteristic");
                    }
                    return false;
                }
                SystemClock.sleep(300L);
                this.f80057b.put(string2, bluetoothGattCharacteristicG);
            }
            if (bluetoothGattCharacteristicG == null) {
                return false;
            }
            SendCommandObserve.getInstance().f(bluetoothGatt.getDevice().getAddress(), false);
            if (LogInfra.openLog()) {
                LogInfra.Log.i("SendMsg", "bluetoothGattCharacteristic = " + bluetoothGattCharacteristicG.getUuid() + "  " + bluetoothGattCharacteristicG.getService().getUuid());
            }
            boolean zEncryptWriteValue = EncryptWriter.encryptWriteValue(bluetoothGatt, bluetoothGattCharacteristicG, bArr);
            if (LogInfra.openLog() && !zEncryptWriteValue) {
                LogInfra.Log.i(f80054c, "writeCharacteristic = false");
            }
            return zEncryptWriteValue;
        } catch (Throwable th) {
            throw th;
        }
    }
}