package com.govee.ble;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.govee.ble.comm.BleCommImp;
import com.govee.ble.comm.IBleComm;
import com.govee.ble.connect.BleConnectImp;
import com.govee.ble.connect.IBleConnect;
import com.govee.ble.event.BTGattConnectEvent;
import com.govee.ble.event.BTStatusEvent;
import com.govee.ble.event.EventBleBroadcastListenerTrigger;
import com.govee.ble.event.EventBleConnect;
import com.govee.ble.group.BleGroupController;
import com.ihoment.base2app.BaseApplication;
import com.ihoment.base2app.IEvent;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.CaughtRunnable;
import com.ihoment.base2app.util.ThreadPoolUtil;
import java.util.List;
import java.util.UUID;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes10.dex */
public final class BleController implements IEvent {

    /* renamed from: o, reason: collision with root package name */
    private static final String f80023o = "BleController";

    /* renamed from: p, reason: collision with root package name */
    private static final long f80024p = 60000;

    /* renamed from: q, reason: collision with root package name */
    private static final long f80025q = 180000;

    /* renamed from: r, reason: collision with root package name */
    private static final int f80026r = 15000;

    /* renamed from: a, reason: collision with root package name */
    private final IBleConnect f80027a;

    /* renamed from: b, reason: collision with root package name */
    private final IBleComm f80028b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f80029c;

    /* renamed from: d, reason: collision with root package name */
    private String f80030d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f80031e;
    private final Handler f;

    /* renamed from: g, reason: collision with root package name */
    private ReconnectInfo f80032g;

    /* renamed from: h, reason: collision with root package name */
    private String f80033h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f80034i;

    /* renamed from: j, reason: collision with root package name */
    private final GattDiscoveringServiceOvertimeRunnable f80035j;

    /* renamed from: k, reason: collision with root package name */
    private final Runnable f80036k;

    /* renamed from: l, reason: collision with root package name */
    private IBleWriteCharacteristicResultCallback f80037l;

    /* renamed from: m, reason: collision with root package name */
    private final Runnable f80038m;

    /* renamed from: n, reason: collision with root package name */
    private BluetoothGatt f80039n;

    /* renamed from: com.govee.ble.BleController$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f80046a;

        static {
            int[] iArr = new int[BTGattConnectEvent.Type.values().length];
            f80046a = iArr;
            try {
                iArr[BTGattConnectEvent.Type.operationFail.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f80046a[BTGattConnectEvent.Type.discoverServiceFail.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f80046a[BTGattConnectEvent.Type.disconnect.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f80046a[BTGattConnectEvent.Type.connectedSuc.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f80046a[BTGattConnectEvent.Type.discoveringService.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private static class Builder {

        /* renamed from: a, reason: collision with root package name */
        private static BleController f80047a = new BleController();

        private Builder() {
        }
    }

    private static class GattDiscoveringServiceOvertimeRunnable extends CaughtRunnable {

        /* renamed from: c, reason: collision with root package name */
        public BluetoothGatt f80048c;

        @Override // com.ihoment.base2app.util.CaughtRunnable
        protected void runSafe() {
            if (LogInfra.openLog()) {
                LogInfra.Log.i(BleController.f80023o, "GattDiscoveringServiceOvertimeRunnable runSafe() discoverServiceFail");
            }
            BTGattConnectEvent.sendBTGattConnectEvent(this.f80048c, BTGattConnectEvent.Type.discoverServiceFail, 0);
        }

        private GattDiscoveringServiceOvertimeRunnable() {
        }
    }

    private static class ReconnectInfo {

        /* renamed from: a, reason: collision with root package name */
        public boolean f80049a;

        /* renamed from: b, reason: collision with root package name */
        public BluetoothGattCallback f80050b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f80051c;

        /* renamed from: d, reason: collision with root package name */
        public BluetoothDevice f80052d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f80053e;

        private ReconnectInfo() {
            this.f80049a = true;
            this.f80051c = true;
        }
    }

    private void E(String str) {
        this.f80033h = str;
    }

    private void I(BluetoothGatt bluetoothGatt, int i2) {
        BluetoothDevice device;
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80023o, "toConnectFail()");
        }
        String address = (bluetoothGatt == null || (device = bluetoothGatt.getDevice()) == null) ? "" : device.getAddress();
        this.f80039n = null;
        this.f80029c = false;
        this.f80030d = null;
        K(bluetoothGatt);
        this.f80027a.connectFail();
        this.f80028b.disconnect();
        boolean zF = f();
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80023o, "toConnectFail() checkNeedReconnect = " + zF);
        }
        if (zF) {
            this.f.post(this.f80038m);
        } else {
            g();
            EventBleConnect.sendEventBleConnect(EventBleConnect.Type.ble_connect_fail, address, i2);
        }
    }

    private void J(BluetoothGatt bluetoothGatt) {
        BluetoothDevice device;
        String address = (bluetoothGatt == null || (device = bluetoothGatt.getDevice()) == null) ? "" : device.getAddress();
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80023o, "toConnectSuc");
        }
        this.f80039n = bluetoothGatt;
        g();
        this.f80029c = true;
        this.f80030d = address;
        this.f80027a.connectSuc();
        EventBleConnect.sendEventBleConnect(EventBleConnect.Type.ble_connect_suc, address, 0);
    }

    private void K(BluetoothGatt bluetoothGatt) {
        if (bluetoothGatt == null) {
            return;
        }
        try {
            bluetoothGatt.close();
        } catch (Exception unused) {
        }
        try {
            bluetoothGatt.disconnect();
        } catch (Exception unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L() {
        BluetoothDevice device;
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80023o, "toDoManualDisconnect");
        }
        BluetoothGatt bluetoothGatt = this.f80027a.getBluetoothGatt();
        String address = (bluetoothGatt == null || (device = bluetoothGatt.getDevice()) == null) ? "" : device.getAddress();
        this.f80039n = null;
        g();
        this.f80029c = false;
        this.f80030d = null;
        this.f80027a.disconnectBle();
        this.f80028b.disconnect();
        EventBleConnect.sendEventBleConnect(EventBleConnect.Type.ble_connect_fail, address, 0);
    }

    public static BleController buildSpecialInstance(String str) {
        BleController bleController = new BleController();
        bleController.E(str);
        bleController.f80034i = false;
        return bleController;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f() {
        ReconnectInfo reconnectInfo;
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80023o, "checkNeedReconnect() isConnectTimeout = " + this.f80031e);
        }
        if (this.f80031e || (reconnectInfo = this.f80032g) == null) {
            return false;
        }
        if (!reconnectInfo.f80049a && BaseApplication.getBaseApplication().isInBackground()) {
            return false;
        }
        ReconnectInfo reconnectInfo2 = this.f80032g;
        return (reconnectInfo2.f80052d == null || reconnectInfo2.f80050b == null) ? false : true;
    }

    private void g() {
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80023o, "clearReconnectInfo()");
        }
        this.f.removeCallbacks(this.f80036k);
        this.f.removeCallbacks(this.f80038m);
        this.f80031e = false;
        this.f80032g = null;
    }

    public static BleController getInstance() {
        return Builder.f80047a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean m(boolean z2, BluetoothDevice bluetoothDevice, BluetoothGattCallback bluetoothGattCallback, boolean z5) {
        if (bluetoothDevice == null || bluetoothGattCallback == null || !v()) {
            return false;
        }
        if (this.f80029c) {
            H();
        }
        if (z5) {
            EventBleBroadcastListenerTrigger.sendEventBleBroadcastListenerTrigger(false);
        }
        IBleWriteCharacteristicResultCallback iBleWriteCharacteristicResultCallback = this.f80037l;
        if (iBleWriteCharacteristicResultCallback != null && (bluetoothGattCallback instanceof AbsBluetoothGattCallback)) {
            ((AbsBluetoothGattCallback) bluetoothGattCallback).l(iBleWriteCharacteristicResultCallback);
        }
        return this.f80027a.connectBle(z2, bluetoothDevice, bluetoothGattCallback);
    }

    private boolean n(BluetoothDevice bluetoothDevice, BluetoothGattCallback bluetoothGattCallback, long j2, boolean z2, boolean z5) {
        return o(false, bluetoothDevice, bluetoothGattCallback, j2, z2, z5);
    }

    private boolean o(boolean z2, BluetoothDevice bluetoothDevice, BluetoothGattCallback bluetoothGattCallback, long j2, boolean z5, boolean z6) {
        this.f.removeCallbacks(this.f80036k);
        this.f.removeCallbacks(this.f80038m);
        boolean zM = m(z2, bluetoothDevice, bluetoothGattCallback, z6);
        if (zM) {
            ReconnectInfo reconnectInfo = new ReconnectInfo();
            this.f80032g = reconnectInfo;
            reconnectInfo.f80053e = z2;
            reconnectInfo.f80052d = bluetoothDevice;
            reconnectInfo.f80050b = bluetoothGattCallback;
            reconnectInfo.f80051c = z6;
            reconnectInfo.f80049a = z5;
            if (j2 == 0) {
                this.f80031e = true;
                return zM;
            }
            this.f.postDelayed(this.f80036k, j2);
        }
        return zM;
    }

    private void x(BluetoothGatt bluetoothGatt) {
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80023o, "postDiscoverOvertime()");
        }
        this.f.removeCallbacks(this.f80035j);
        GattDiscoveringServiceOvertimeRunnable gattDiscoveringServiceOvertimeRunnable = this.f80035j;
        gattDiscoveringServiceOvertimeRunnable.f80048c = bluetoothGatt;
        this.f.postDelayed(gattDiscoveringServiceOvertimeRunnable, f80025q);
    }

    private void z() {
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80023o, "removeDiscoverOvertime()");
        }
        this.f.removeCallbacks(this.f80035j);
    }

    public boolean A(int i2) {
        BluetoothGatt bluetoothGatt = this.f80027a.getBluetoothGatt();
        if (bluetoothGatt != null) {
            return bluetoothGatt.requestMtu(i2);
        }
        return false;
    }

    public synchronized void B(final UUID uuid, final UUID uuid2, final List<byte[]> list, BleGroupController.IMsgCallBack iMsgCallBack) {
        final BleGroupController.IMsgCallBack iMsgCallBack2;
        try {
            if (uuid == null || uuid2 == null || list == null) {
                if (iMsgCallBack != null) {
                    iMsgCallBack.onCallBack(false);
                }
                return;
            }
            try {
                iMsgCallBack2 = iMsgCallBack;
            } catch (Throwable th) {
                th = th;
                iMsgCallBack2 = iMsgCallBack;
            }
            try {
                ThreadPoolUtil.runInSingleThread(new CaughtRunnable() { // from class: com.govee.ble.BleController.3
                    /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
                    
                        android.os.SystemClock.sleep(20);
                        r1 = r1 + 1;
                     */
                    @Override // com.ihoment.base2app.util.CaughtRunnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    protected void runSafe() {
                        /*
                            r7 = this;
                            r0 = 0
                            r1 = r0
                        L2:
                            r2 = 3
                            if (r1 >= r2) goto L6e
                            com.govee.ble.BleController r2 = com.govee.ble.BleController.this
                            boolean r2 = r2.w()
                            if (r2 != 0) goto L15
                            com.govee.ble.group.BleGroupController$IMsgCallBack r1 = r2
                            if (r1 == 0) goto L75
                            r1.onCallBack(r0)
                            return
                        L15:
                            java.util.concurrent.ConcurrentLinkedQueue r2 = new java.util.concurrent.ConcurrentLinkedQueue
                            java.util.List r3 = r3
                            r2.<init>(r3)
                        L1c:
                            int r3 = r2.size()
                            if (r3 <= 0) goto L65
                            java.lang.Object r3 = r2.peek()
                            byte[] r3 = (byte[]) r3
                            boolean r4 = com.ihoment.base2app.infra.LogInfra.openLog()
                            if (r4 == 0) goto L48
                            java.lang.StringBuilder r4 = new java.lang.StringBuilder
                            r4.<init>()
                            java.lang.String r5 = "群控类蓝牙指令："
                            r4.append(r5)
                            java.lang.String r5 = com.govee.ble.BaseBleUtil.bytesToHexString(r3)
                            r4.append(r5)
                            java.lang.String r4 = r4.toString()
                            java.lang.String r5 = "BleController"
                            com.ihoment.base2app.infra.LogInfra.Log.i(r5, r4)
                        L48:
                            com.govee.ble.BleController r4 = com.govee.ble.BleController.this
                            java.util.UUID r5 = r4
                            java.util.UUID r6 = r5
                            boolean r3 = r4.C(r5, r6, r3)
                            if (r3 == 0) goto L5d
                            r2.poll()
                            r3 = 100
                            android.os.SystemClock.sleep(r3)
                            goto L1c
                        L5d:
                            r2 = 20
                            android.os.SystemClock.sleep(r2)
                            int r1 = r1 + 1
                            goto L2
                        L65:
                            com.govee.ble.group.BleGroupController$IMsgCallBack r0 = r2
                            if (r0 == 0) goto L75
                            r1 = 1
                            r0.onCallBack(r1)
                            return
                        L6e:
                            com.govee.ble.group.BleGroupController$IMsgCallBack r1 = r2
                            if (r1 == 0) goto L75
                            r1.onCallBack(r0)
                        L75:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.govee.ble.BleController.AnonymousClass3.runSafe():void");
                    }
                });
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                if (iMsgCallBack2 == null) {
                    throw th3;
                }
                iMsgCallBack2.onCallBack(false);
                throw th3;
            }
        } finally {
        }
    }

    public synchronized boolean C(UUID uuid, UUID uuid2, byte[] bArr) {
        boolean z2 = false;
        if (uuid == null || uuid2 == null || bArr == null) {
            return false;
        }
        if (!v()) {
            return false;
        }
        if (!this.f80029c) {
            return false;
        }
        BluetoothGatt bluetoothGatt = this.f80027a.getBluetoothGatt();
        if (bluetoothGatt != null) {
            if (this.f80028b.sendMsg(bluetoothGatt, uuid, uuid2, bArr)) {
                z2 = true;
            }
        }
        return z2;
    }

    public void D(boolean z2) {
        this.f80029c = z2;
    }

    public void F(IBleWriteCharacteristicResultCallback iBleWriteCharacteristicResultCallback) {
        this.f80037l = iBleWriteCharacteristicResultCallback;
    }

    public boolean G() {
        BluetoothAdapter bluetoothAdapterQ = q();
        if (LogInfra.openLog()) {
            LogInfra.Log.i("BleOtaManager", "isLe2MPhySupported" + bluetoothAdapterQ.isLe2MPhySupported());
            LogInfra.Log.i("BleOtaManager", "isLeCodedPhySupported" + bluetoothAdapterQ.isLeCodedPhySupported());
            LogInfra.Log.i("BleOtaManager", "isLeExtendedAdvertisingSupported" + bluetoothAdapterQ.isLeExtendedAdvertisingSupported());
            LogInfra.Log.i("BleOtaManager", "isLePeriodicAdvertisingSupported" + bluetoothAdapterQ.isLePeriodicAdvertisingSupported());
        }
        if (bluetoothAdapterQ.isLe2MPhySupported()) {
            return true;
        }
        if (!LogInfra.openLog()) {
            return false;
        }
        LogInfra.Log.i("BleOtaManager", "不支持Ble5.0");
        return false;
    }

    public void H() {
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80023o, "toBtClose()");
        }
        z();
        g();
        this.f80029c = false;
        this.f80030d = null;
        this.f80027a.disconnectBle();
        this.f80028b.disconnect();
    }

    public boolean h(BluetoothDevice bluetoothDevice, BluetoothGattCallback bluetoothGattCallback) {
        return n(bluetoothDevice, bluetoothGattCallback, 15000L, true, true);
    }

    public boolean i(BluetoothDevice bluetoothDevice, BluetoothGattCallback bluetoothGattCallback, boolean z2) {
        return n(bluetoothDevice, bluetoothGattCallback, 15000L, z2, true);
    }

    public boolean j(BluetoothDevice bluetoothDevice, BluetoothGattCallback bluetoothGattCallback, boolean z2) {
        return o(true, bluetoothDevice, bluetoothGattCallback, 15000L, z2, true);
    }

    public boolean k(BluetoothDevice bluetoothDevice, BluetoothGattCallback bluetoothGattCallback, int i2) {
        return n(bluetoothDevice, bluetoothGattCallback, i2, false, false);
    }

    public void l() {
        BTGattConnectEvent.manualSendBTGattDisconnectEvent(this.f80033h);
    }

    @Subscribe(threadMode = ThreadMode.ASYNC)
    public void onBTGattConnectEvent(BTGattConnectEvent bTGattConnectEvent) {
        String strA = bTGattConnectEvent.a();
        if (!TextUtils.isEmpty(this.f80033h) && !TextUtils.isEmpty(strA) && !TextUtils.equals(this.f80033h, strA)) {
            SafeLog.i(f80023o, "onBTGattConnectEvent() 拦截此事件 finalConnectBleAddress = " + this.f80033h + " , address = " + strA + " class = " + this);
            return;
        }
        boolean zE = bTGattConnectEvent.e();
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80023o, "onBTGattConnectEvent() manualDisconnect = " + zE);
        }
        if (zE) {
            z();
            L();
            return;
        }
        BluetoothGatt bluetoothGattC = bTGattConnectEvent.c();
        if (this.f80027a.getBluetoothGatt() == null) {
            if (LogInfra.openLog()) {
                LogInfra.Log.i(f80023o, "onBTGattConnectEvent() bluetoothGatt is empty");
            }
            z();
            K(bluetoothGattC);
            return;
        }
        BTGattConnectEvent.Type typeD = bTGattConnectEvent.d();
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80023o, "type = " + typeD);
        }
        int i2 = AnonymousClass4.f80046a[typeD.ordinal()];
        if (i2 == 1 || i2 == 2 || i2 == 3) {
            z();
            I(bluetoothGattC, bTGattConnectEvent.b());
        } else if (i2 == 4) {
            z();
            J(bluetoothGattC);
        } else {
            if (i2 != 5) {
                return;
            }
            x(bluetoothGattC);
        }
    }

    @Subscribe(threadMode = ThreadMode.ASYNC)
    public void onBTStatusEvent(BTStatusEvent bTStatusEvent) {
        if (bTStatusEvent.a()) {
            return;
        }
        H();
    }

    public synchronized boolean p(UUID uuid, UUID uuid2) {
        BluetoothGattService service;
        BluetoothGattCharacteristic characteristic;
        if (uuid == null || uuid2 == null) {
            return false;
        }
        if (!v()) {
            return false;
        }
        if (!this.f80029c) {
            return false;
        }
        BluetoothGatt bluetoothGatt = this.f80027a.getBluetoothGatt();
        if (bluetoothGatt == null || (service = bluetoothGatt.getService(uuid)) == null || (characteristic = service.getCharacteristic(uuid2)) == null) {
            return false;
        }
        return bluetoothGatt.setCharacteristicNotification(characteristic, true);
    }

    public BluetoothAdapter q() {
        return BluetoothAdapter.getDefaultAdapter();
    }

    public BluetoothDevice r(String str) {
        BluetoothAdapter bluetoothAdapterQ = q();
        if (bluetoothAdapterQ != null && BluetoothAdapter.checkBluetoothAddress(str)) {
            return bluetoothAdapterQ.getRemoteDevice(str);
        }
        return null;
    }

    @Override // com.ihoment.base2app.IEvent
    public void registerEventBus() {
        boolean zL = EventBus.getDefault().l(this);
        SafeLog.i(f80023o, "registerEventBus() this = " + hashCode() + " isSingleManger = " + this.f80034i);
        if (zL) {
            return;
        }
        EventBus.getDefault().s(this);
    }

    public BluetoothGatt s() {
        return this.f80027a.getBluetoothGatt();
    }

    public String t() {
        return this.f80030d;
    }

    public String u() {
        BluetoothDevice bluetoothDeviceR = r(this.f80030d);
        return (!this.f80029c || bluetoothDeviceR == null) ? "" : bluetoothDeviceR.getName();
    }

    @Override // com.ihoment.base2app.IEvent
    public void unregisterEventBus() {
        SafeLog.i(f80023o, "unregisterEventBus() this = " + hashCode() + " isSingleManger = " + this.f80034i);
        if (EventBus.getDefault().l(this)) {
            EventBus.getDefault().x(this);
        }
    }

    public boolean v() {
        try {
            BluetoothAdapter bluetoothAdapterQ = q();
            if (bluetoothAdapterQ != null) {
                return bluetoothAdapterQ.isEnabled();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean w() {
        if (!v()) {
            this.f80030d = null;
            this.f80029c = false;
        }
        return this.f80029c;
    }

    public void y() {
        BluetoothGatt bluetoothGatt = this.f80039n;
        if (bluetoothGatt != null) {
            bluetoothGatt.readRemoteRssi();
        }
    }

    private BleController() {
        this.f80031e = false;
        this.f = new Handler(Looper.getMainLooper());
        this.f80034i = true;
        this.f80035j = new GattDiscoveringServiceOvertimeRunnable();
        this.f80036k = new CaughtRunnable() { // from class: com.govee.ble.BleController.1
            @Override // com.ihoment.base2app.util.CaughtRunnable
            public void runSafe() {
                BleController.this.f80031e = true;
            }
        };
        this.f80038m = new CaughtRunnable() { // from class: com.govee.ble.BleController.2
            @Override // com.ihoment.base2app.util.CaughtRunnable
            public void runSafe() {
                boolean zF = BleController.this.f();
                if (LogInfra.openLog()) {
                    LogInfra.Log.i(BleController.f80023o, "mReconnectRunnable.run() checkNeedReconnect = " + zF);
                }
                if (zF) {
                    BleController bleController = BleController.this;
                    if (bleController.m(bleController.f80032g.f80053e, BleController.this.f80032g.f80052d, BleController.this.f80032g.f80050b, BleController.this.f80032g.f80051c)) {
                        return;
                    }
                }
                BleController.this.L();
            }
        };
        BleConnectImp bleConnectImp = new BleConnectImp(60000L);
        this.f80027a = bleConnectImp;
        SafeLog.i(f80023o, "BleController() bleConnect = " + bleConnectImp);
        this.f80028b = new BleCommImp();
        SafeLog.i(f80023o, "BleController() create = " + this);
    }
}