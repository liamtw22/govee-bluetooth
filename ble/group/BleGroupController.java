package com.govee.ble.group;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.govee.ble.BaseBleUtil;
import com.govee.ble.comm.BleCommImp;
import com.govee.ble.comm.IBleComm;
import com.govee.ble.event.BTStatusEvent;
import com.govee.ble.group.event.BTGroupGattConnectEvent;
import com.govee.ble.group.event.EventBleGroupConnect;
import com.ihoment.base2app.IEvent;
import com.ihoment.base2app.infra.LogInfra;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes10.dex */
public final class BleGroupController implements IEvent {

    /* renamed from: e, reason: collision with root package name */
    private static final String f80096e = "BleGroupController";
    private static final long f = 20;

    /* renamed from: g, reason: collision with root package name */
    private static final long f80097g = 1000;

    /* renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<String, ConnectModel> f80098a;

    /* renamed from: b, reason: collision with root package name */
    private final Handler f80099b;

    /* renamed from: c, reason: collision with root package name */
    private Handler f80100c;

    /* renamed from: d, reason: collision with root package name */
    private HandlerThread f80101d;

    /* renamed from: com.govee.ble.group.BleGroupController$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f80102a;

        static {
            int[] iArr = new int[BTGroupGattConnectEvent.Type.values().length];
            f80102a = iArr;
            try {
                iArr[BTGroupGattConnectEvent.Type.operationFail.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f80102a[BTGroupGattConnectEvent.Type.discoverServiceFail.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f80102a[BTGroupGattConnectEvent.Type.disconnect.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f80102a[BTGroupGattConnectEvent.Type.connectedSuc.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private static class Builder {

        /* renamed from: a, reason: collision with root package name */
        private static BleGroupController f80103a = new BleGroupController();

        private Builder() {
        }
    }

    public static class ConnectModel {

        /* renamed from: a, reason: collision with root package name */
        public String f80104a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f80105b;

        /* renamed from: c, reason: collision with root package name */
        public BluetoothDevice f80106c;

        /* renamed from: d, reason: collision with root package name */
        public BleGroupConnectImp f80107d;

        /* renamed from: e, reason: collision with root package name */
        private IBleComm f80108e;
        public BaseBleGroupGattCallback f;

        /* renamed from: g, reason: collision with root package name */
        public long f80109g;

        /* renamed from: h, reason: collision with root package name */
        public long f80110h;
    }

    public interface IMsgCallBack {
        void onCallBack(boolean z2);
    }

    public static /* synthetic */ void b(ConnectModel connectModel, IMsgCallBack iMsgCallBack, List list, UUID uuid, UUID uuid2, String str) {
        BluetoothGatt bluetoothGatt = connectModel.f80107d.getBluetoothGatt();
        if (bluetoothGatt == null) {
            return;
        }
        for (int i2 = 0; i2 < 3; i2++) {
            if (!connectModel.f80105b) {
                if (iMsgCallBack != null) {
                    iMsgCallBack.onCallBack(false);
                    return;
                }
                return;
            }
            ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue(list);
            while (concurrentLinkedQueue.size() > 0) {
                byte[] bArr = (byte[]) concurrentLinkedQueue.peek();
                if (LogInfra.openLog()) {
                    LogInfra.Log.i(f80096e, "群控类蓝牙指令：" + BaseBleUtil.bytesToHexString(bArr));
                }
                if (connectModel.f80108e.sendMsg(bluetoothGatt, uuid, uuid2, bArr)) {
                    concurrentLinkedQueue.poll();
                    SystemClock.sleep(20L);
                } else {
                    if (LogInfra.openLog()) {
                        LogInfra.Log.i(f80096e, "sendMsg false " + i2 + "   " + str);
                    }
                    SystemClock.sleep(20L);
                }
            }
            if (LogInfra.openLog()) {
                LogInfra.Log.i(f80096e, "sendMsg true " + str);
            }
            if (iMsgCallBack != null) {
                iMsgCallBack.onCallBack(true);
                return;
            }
            return;
        }
        if (iMsgCallBack != null) {
            iMsgCallBack.onCallBack(false);
        }
    }

    private boolean c(ConnectModel connectModel) {
        return System.currentTimeMillis() - connectModel.f80110h < connectModel.f80109g - 1000;
    }

    public static BleGroupController getInstance() {
        return Builder.f80103a;
    }

    private boolean h(ConnectModel connectModel) {
        if (connectModel.f80105b || connectModel.f80106c == null) {
            return false;
        }
        connectModel.f80107d.disconnectBle();
        return connectModel.f80107d.connectBle(connectModel.f80106c, connectModel.f);
    }

    private ConnectModel j(String str) {
        if (TextUtils.isEmpty(str) || this.f80098a.isEmpty()) {
            return null;
        }
        return this.f80098a.get(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(ConnectModel connectModel) {
        if (c(connectModel)) {
            h(connectModel);
        }
    }

    private void q(BluetoothGatt bluetoothGatt, final ConnectModel connectModel) {
        connectModel.f80105b = false;
        connectModel.f80107d.connectFail();
        connectModel.f80108e.disconnect();
        s(bluetoothGatt);
        if (c(connectModel)) {
            if (LogInfra.openLog()) {
                LogInfra.Log.i(f80096e, "toConnectFail() retryConnect mac = " + connectModel.f80104a);
            }
            this.f80099b.postDelayed(new Runnable() { // from class: com.govee.ble.group.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f80112c.m(connectModel);
                }
            }, 1000L);
            return;
        }
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80096e, "toConnectFail() 停止重联 mac = " + connectModel.f80104a + " isConnected = " + connectModel.f80105b);
        }
        connectModel.f80110h = 0L;
        EventBleGroupConnect.sendEventBleConnect(EventBleGroupConnect.Type.ble_connect_fail, connectModel.f80104a);
    }

    private void r(ConnectModel connectModel) {
        connectModel.f80105b = true;
        connectModel.f80107d.connectSuc();
        EventBleGroupConnect.sendEventBleConnect(EventBleGroupConnect.Type.ble_connect_suc, connectModel.f80104a);
    }

    @SuppressLint({"MissingPermission"})
    private void s(BluetoothGatt bluetoothGatt) {
        if (bluetoothGatt == null) {
            return;
        }
        try {
            bluetoothGatt.disconnect();
        } catch (Exception unused) {
        }
        try {
            bluetoothGatt.close();
        } catch (Exception unused2) {
        }
    }

    private void t(ConnectModel connectModel) {
        connectModel.f80107d.connectFail();
        connectModel.f80108e.disconnect();
        EventBleGroupConnect.sendEventBleConnect(EventBleGroupConnect.Type.ble_connect_fail, connectModel.f80104a);
    }

    public void d() {
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80096e, "closeAll()");
        }
        Iterator<String> it2 = this.f80098a.keySet().iterator();
        while (it2.hasNext()) {
            ConnectModel connectModelRemove = this.f80098a.remove(it2.next());
            if (connectModelRemove != null) {
                connectModelRemove.f80105b = false;
                connectModelRemove.f80107d.disconnectBle();
                connectModelRemove.f80108e.disconnect();
                connectModelRemove.f80110h = 0L;
            }
        }
        if (this.f80098a.isEmpty()) {
            return;
        }
        this.f80098a.clear();
    }

    public synchronized void e(String str) {
        try {
            if (LogInfra.openLog()) {
                LogInfra.Log.i(f80096e, "closeWidthMac() mac = " + str);
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            ConnectModel connectModelRemove = this.f80098a.remove(str);
            if (connectModelRemove != null) {
                connectModelRemove.f80107d.disconnectBle();
                connectModelRemove.f80108e.disconnect();
                connectModelRemove.f80105b = false;
                connectModelRemove.f80110h = 0L;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean f(BluetoothDevice bluetoothDevice, BaseBleGroupGattCallback baseBleGroupGattCallback, long j2) {
        if (bluetoothDevice == null || baseBleGroupGattCallback == null || !k()) {
            return false;
        }
        String address = bluetoothDevice.getAddress();
        ConnectModel connectModelJ = j(address);
        if (LogInfra.openLog()) {
            StringBuilder sb = new StringBuilder();
            sb.append("connectDevice address =");
            sb.append(address);
            sb.append(" ; model = ");
            sb.append(connectModelJ == null ? "" : connectModelJ.f80104a);
            LogInfra.Log.i(f80096e, sb.toString());
        }
        if (connectModelJ != null && connectModelJ.f80105b) {
            if (LogInfra.openLog()) {
                LogInfra.Log.i(f80096e, "deviceIsConnect mac = " + connectModelJ.f80104a);
            }
            EventBleGroupConnect.sendEventBleConnect(EventBleGroupConnect.Type.ble_connect_suc, connectModelJ.f80104a);
            return true;
        }
        if (connectModelJ == null) {
            connectModelJ = new ConnectModel();
            connectModelJ.f80104a = address;
            connectModelJ.f80107d = new BleGroupConnectImp(j2, address);
            connectModelJ.f80108e = new BleCommImp();
            this.f80098a.put(connectModelJ.f80104a, connectModelJ);
        }
        connectModelJ.f = baseBleGroupGattCallback;
        connectModelJ.f80106c = bluetoothDevice;
        connectModelJ.f80109g = j2;
        connectModelJ.f80110h = System.currentTimeMillis();
        baseBleGroupGattCallback.j(connectModelJ.f80104a);
        return h(connectModelJ);
    }

    public void g(String str) {
        BTGroupGattConnectEvent.manualSendBTGattDisconnectEvent(str);
    }

    public BluetoothAdapter i() {
        return BluetoothAdapter.getDefaultAdapter();
    }

    public boolean k() {
        BluetoothAdapter bluetoothAdapterI = i();
        return bluetoothAdapterI != null && bluetoothAdapterI.isEnabled();
    }

    public boolean l(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (k()) {
            ConnectModel connectModel = this.f80098a.get(str);
            return connectModel != null && connectModel.f80105b;
        }
        d();
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00cd A[Catch: all -> 0x0014, TRY_ENTER, TryCatch #1 {, blocks: (B:3:0x0001, B:11:0x0010, B:24:0x002b, B:39:0x0081, B:64:0x00cd, B:65:0x00d0, B:56:0x00bf, B:60:0x00c6), top: B:69:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[Catch: all -> 0x0014, SYNTHETIC, TryCatch #1 {, blocks: (B:3:0x0001, B:11:0x0010, B:24:0x002b, B:39:0x0081, B:64:0x00cd, B:65:0x00d0, B:56:0x00bf, B:60:0x00c6), top: B:69:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void n(final java.lang.String r10, final java.util.UUID r11, final java.util.UUID r12, final java.util.List<byte[]> r13, com.govee.ble.group.BleGroupController.IMsgCallBack r14) {
        /*
            Method dump skipped, instructions count: 211
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.ble.group.BleGroupController.n(java.lang.String, java.util.UUID, java.util.UUID, java.util.List, com.govee.ble.group.BleGroupController$IMsgCallBack):void");
    }

    public synchronized void o(String str, UUID uuid, UUID uuid2, byte[] bArr) {
        p(str, uuid, uuid2, bArr, null);
    }

    @Subscribe(threadMode = ThreadMode.ASYNC)
    public void onBTGroupGattConnectEvent(BTGroupGattConnectEvent bTGroupGattConnectEvent) {
        BTGroupGattConnectEvent.Type typeB = bTGroupGattConnectEvent.b();
        BluetoothGatt bluetoothGattA = bTGroupGattConnectEvent.a();
        String str = bTGroupGattConnectEvent.f80121c;
        boolean zC = bTGroupGattConnectEvent.c();
        if (LogInfra.openLog()) {
            LogInfra.Log.d(f80096e, "onBTGroupGattConnectEvent:" + typeB + " ; mac = " + str + " ; manualDisconnect = " + zC);
        }
        ConnectModel connectModelJ = j(str);
        if (connectModelJ == null) {
            if (LogInfra.openLog()) {
                LogInfra.Log.i(f80096e, "onBTGroupGattConnectEvent() 未找到mac = " + str + " ; 的model");
                return;
            }
            return;
        }
        if (zC) {
            t(connectModelJ);
            return;
        }
        int i2 = AnonymousClass1.f80102a[typeB.ordinal()];
        if (i2 == 1 || i2 == 2 || i2 == 3) {
            q(bluetoothGattA, connectModelJ);
        } else {
            if (i2 != 4) {
                return;
            }
            r(connectModelJ);
        }
    }

    @Subscribe(threadMode = ThreadMode.ASYNC)
    public void onBTStatusEvent(BTStatusEvent bTStatusEvent) {
        if (bTStatusEvent.a()) {
            return;
        }
        d();
    }

    public synchronized void p(String str, UUID uuid, UUID uuid2, byte[] bArr, IMsgCallBack iMsgCallBack) throws Throwable {
        try {
        } catch (Throwable th) {
            th = th;
        }
        try {
            n(str, uuid, uuid2, Collections.singletonList(bArr), iMsgCallBack);
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    @Override // com.ihoment.base2app.IEvent
    public void registerEventBus() {
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80096e, "registerEventBus()");
        }
        if (EventBus.getDefault().l(this)) {
            return;
        }
        EventBus.getDefault().s(this);
        HandlerThread handlerThread = new HandlerThread(f80096e);
        this.f80101d = handlerThread;
        handlerThread.start();
        this.f80100c = new Handler(this.f80101d.getLooper());
    }

    @Override // com.ihoment.base2app.IEvent
    public void unregisterEventBus() {
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80096e, "unregisterEventBus()");
        }
        if (EventBus.getDefault().l(this)) {
            EventBus.getDefault().x(this);
            this.f80101d.quit();
            this.f80101d = null;
            this.f80100c = null;
        }
    }

    private BleGroupController() {
        this.f80098a = new ConcurrentHashMap<>();
        this.f80099b = new Handler(Looper.getMainLooper());
    }
}