package com.govee.ble.group.v1;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.govee.base2home.constant.PathBaseHome;
import com.govee.base2home.util.SchemeUtils;
import com.govee.base2light.Base2LightService;
import com.govee.base2light.connect.ConnectManager;
import com.govee.ble.BaseBleUtil;
import com.govee.ble.IBleWriteCharacteristicResultCallback;
import com.govee.ble.IRegister4WriteCallback;
import com.govee.ble.comm.BleCommImp;
import com.govee.ble.comm.IBleComm;
import com.govee.ble.comm.SendCommandObserve;
import com.govee.ble.event.BTStatusEvent;
import com.govee.ble.group.v1.GroupGattCallbackV1;
import com.ihoment.base2app.IEvent;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.functions.Function0;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes10.dex */
public final class GroupControllerV1 implements IEvent {

    /* renamed from: d, reason: collision with root package name */
    private static final String f80142d = "Connect_GroupControllerV1";

    /* renamed from: e, reason: collision with root package name */
    public static GroupControllerV1 f80143e = Builder.f80147a;

    /* renamed from: a, reason: collision with root package name */
    private ExecutorService f80144a;

    /* renamed from: b, reason: collision with root package name */
    private final ConcurrentHashMap<String, GroupDevice4BleOp> f80145b;

    /* renamed from: c, reason: collision with root package name */
    private final ConcurrentHashMap<String, GroupGattCallbackV1.BLEConnectResultCallback<Boolean>> f80146c;

    private static class Builder {

        /* renamed from: a, reason: collision with root package name */
        private static final GroupControllerV1 f80147a = new GroupControllerV1();

        private Builder() {
        }
    }

    static final class GroupDevice4BleOp {

        /* renamed from: l, reason: collision with root package name */
        private static final int f80148l = 100;

        /* renamed from: a, reason: collision with root package name */
        BluetoothGatt f80149a;

        /* renamed from: b, reason: collision with root package name */
        private BluetoothDevice f80150b;

        /* renamed from: c, reason: collision with root package name */
        private BluetoothGattCallback f80151c;

        /* renamed from: d, reason: collision with root package name */
        private IBleWriteCharacteristicResultCallback f80152d;

        /* renamed from: e, reason: collision with root package name */
        String f80153e;

        /* renamed from: g, reason: collision with root package name */
        ConnectImpV1 f80154g;

        /* renamed from: j, reason: collision with root package name */
        private final long f80157j;
        private int f = 0;

        /* renamed from: h, reason: collision with root package name */
        IBleComm f80155h = new BleCommImp();

        /* renamed from: k, reason: collision with root package name */
        private final Handler f80158k = new Handler(Looper.getMainLooper()) { // from class: com.govee.ble.group.v1.GroupControllerV1.GroupDevice4BleOp.1
            @Override // android.os.Handler
            public void handleMessage(@NonNull Message message) {
                super.handleMessage(message);
                if (message.what != 100 || GroupDevice4BleOp.this.j()) {
                    return;
                }
                GroupDevice4BleOp.this.f80154g.c();
                if (GroupDevice4BleOp.this.f80151c != null && (GroupDevice4BleOp.this.f80151c instanceof IRegister4WriteCallback)) {
                    ((IRegister4WriteCallback) GroupDevice4BleOp.this.f80151c).setWriteCallback(GroupDevice4BleOp.this.f80152d);
                }
                GroupDevice4BleOp groupDevice4BleOp = GroupDevice4BleOp.this;
                boolean zConnectBle = groupDevice4BleOp.f80154g.connectBle(groupDevice4BleOp.f80150b, GroupDevice4BleOp.this.f80151c);
                if (!zConnectBle) {
                    GroupControllerV1.f80143e.p(GroupDevice4BleOp.this.f80153e, false);
                }
                if (LogInfra.openLog()) {
                    LogInfra.Log.i(GroupControllerV1.f80142d, "handleMessage() bleAddress = " + GroupDevice4BleOp.this.f80153e + " ; connectBle = " + zConnectBle);
                }
            }
        };

        /* renamed from: i, reason: collision with root package name */
        private long f80156i = System.currentTimeMillis();

        GroupDevice4BleOp(String str, long j2) {
            this.f80153e = str;
            this.f80157j = j2;
            this.f80154g = new ConnectImpV1(j2 + 10000);
        }

        boolean e() {
            LogInfra.Log.i(GroupControllerV1.f80142d, "onEventGroupConnectV1() checkRetryConnect,initTimeMills = " + this.f80156i + ",connectOvertimeMills = " + this.f80157j);
            return Math.abs(System.currentTimeMillis() - this.f80156i) < this.f80157j;
        }

        void f() {
            g(false);
        }

        void g(boolean z2) {
            if (z2) {
                this.f80156i = System.currentTimeMillis();
            }
            m(false);
            this.f80154g.disconnectBle();
            this.f80155h.disconnect();
            BaseBleUtil.closeGatt(this.f80149a);
            this.f80149a = null;
            this.f80158k.removeCallbacksAndMessages(null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        boolean h(BluetoothDevice bluetoothDevice, BluetoothGattCallback bluetoothGattCallback, IBleWriteCharacteristicResultCallback iBleWriteCharacteristicResultCallback) {
            this.f = 0;
            this.f80150b = bluetoothDevice;
            this.f80151c = bluetoothGattCallback;
            this.f80152d = iBleWriteCharacteristicResultCallback;
            if (bluetoothGattCallback instanceof IRegister4WriteCallback) {
                ((IRegister4WriteCallback) bluetoothGattCallback).setWriteCallback(iBleWriteCharacteristicResultCallback);
            }
            return this.f80154g.connectBle(bluetoothDevice, bluetoothGattCallback);
        }

        BluetoothGattCallback i() {
            return this.f80151c;
        }

        boolean j() {
            return this.f == 2;
        }

        boolean k(UUID uuid, UUID uuid2, byte[] bArr) {
            BluetoothGatt bluetoothGatt = this.f80154g.getBluetoothGatt();
            if (bluetoothGatt != null) {
                return this.f80155h.sendMsg(bluetoothGatt, uuid, uuid2, bArr);
            }
            return false;
        }

        void l() {
            if (LogInfra.openLog()) {
                LogInfra.Log.i(GroupControllerV1.f80142d, "tryConnect() bleAddress = " + this.f80153e);
            }
            this.f = 0;
            this.f80158k.removeMessages(100);
            this.f80158k.sendEmptyMessageDelayed(100, 300L);
        }

        void m(boolean z2) {
            this.f = z2 ? 2 : 1;
            this.f80158k.removeMessages(100);
            ConnectImpV1 connectImpV1 = this.f80154g;
            if (connectImpV1 != null) {
                if (z2) {
                    connectImpV1.connectSuc();
                } else {
                    connectImpV1.connectFail();
                }
            }
        }
    }

    public static /* synthetic */ String a(String str) {
        return "beConnectFailAfterScanOvertime() bleAddress = " + str;
    }

    public static BluetoothAdapter getBluetoothAdapter() {
        return BluetoothAdapter.getDefaultAdapter();
    }

    public static BluetoothDevice getBluetoothDeviceByAddress(String str) {
        BluetoothAdapter bluetoothAdapter = getBluetoothAdapter();
        if (bluetoothAdapter != null && BluetoothAdapter.checkBluetoothAddress(str)) {
            return bluetoothAdapter.getRemoteDevice(str);
        }
        return null;
    }

    public static boolean isBlueToothOpen() {
        BluetoothAdapter bluetoothAdapter = getBluetoothAdapter();
        return bluetoothAdapter != null && bluetoothAdapter.isEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(String str, boolean z2) {
        LogInfra.Log.i(f80142d, "removeConnectResultCallback");
        SendCommandObserve.getInstance().f(str, z2);
        if (str == null || TextUtils.isEmpty(str)) {
            return;
        }
        String strReplace = str.replace(":", "");
        if (this.f80146c.size() == 0 || !this.f80146c.containsKey(strReplace)) {
            LogInfra.Log.i(f80142d, "notifyResult,address=" + strReplace + "--->list is null--->size = " + this.f80146c.size());
            return;
        }
        LogInfra.Log.i(f80142d, "notifyResult,address=" + strReplace + "--->result = " + z2);
        this.f80146c.get(strReplace).result(Boolean.valueOf(z2));
    }

    private void q(boolean z2) {
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80142d, "register() register = " + z2);
        }
        if (z2) {
            if (EventBus.getDefault().l(this)) {
                return;
            }
            EventBus.getDefault().s(this);
            this.f80144a = Executors.newFixedThreadPool(3);
            return;
        }
        if (EventBus.getDefault().l(this)) {
            EventBus.getDefault().x(this);
            ExecutorService executorService = this.f80144a;
            if (executorService != null) {
                executorService.shutdown();
            }
            this.f80144a = null;
        }
    }

    private void v(UUID uuid, UUID uuid2, byte[] bArr, GroupDevice4BleOp groupDevice4BleOp) {
        boolean zK = groupDevice4BleOp.k(uuid, uuid2, bArr);
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80142d, "sendMsg() sendMsg = " + zK + " ; bleAddress = " + groupDevice4BleOp.f80153e + "--->" + BaseBleUtil.bytesToHexString(bArr));
        }
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80142d, "sendMsg() serviceUUID = " + uuid + " ; characteristicUUID = " + uuid2);
        }
        for (int i2 = 0; !zK && i2 < 2; i2++) {
            SystemClock.sleep(20L);
            zK = groupDevice4BleOp.k(uuid, uuid2, bArr);
        }
    }

    public void c(String str, GroupGattCallbackV1.BLEConnectResultCallback<Boolean> bLEConnectResultCallback) {
        LogInfra.Log.i(f80142d, "addConnectResultCallback,address");
        if (str == null || TextUtils.isEmpty(str)) {
            return;
        }
        String strReplace = str.replace(":", "");
        this.f80146c.put(strReplace, bLEConnectResultCallback);
        LogInfra.Log.i(f80142d, "addConnectResultCallback,address = " + strReplace + "--->size = " + this.f80146c.size());
    }

    public void d(final String str, long j2) {
        SafeLog.i(f80142d, (Function0<String>) new Function0() { // from class: com.govee.ble.group.v1.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GroupControllerV1.a(str);
            }
        });
        GroupDevice4BleOp groupDevice4BleOp = this.f80145b.get(str);
        if (groupDevice4BleOp != null) {
            groupDevice4BleOp.m(false);
            return;
        }
        GroupDevice4BleOp groupDevice4BleOp2 = new GroupDevice4BleOp(str, j2);
        groupDevice4BleOp2.m(false);
        this.f80145b.put(str, groupDevice4BleOp2);
    }

    public void e(List<String> list) {
        if (list == null || list.isEmpty()) {
            f();
            return;
        }
        Iterator<GroupDevice4BleOp> it2 = this.f80145b.values().iterator();
        while (it2.hasNext()) {
            GroupDevice4BleOp next = it2.next();
            if (!list.contains(next.f80153e)) {
                next.f();
                it2.remove();
            }
        }
    }

    public void f() {
        Iterator<GroupDevice4BleOp> it2 = this.f80145b.values().iterator();
        while (it2.hasNext()) {
            it2.next().f();
            it2.remove();
        }
    }

    public void g(String str) {
        GroupDevice4BleOp groupDevice4BleOp = this.f80145b.get(str);
        if (groupDevice4BleOp != null) {
            groupDevice4BleOp.f();
            this.f80145b.remove(str);
        }
    }

    public boolean h(BluetoothDevice bluetoothDevice, BluetoothGattCallback bluetoothGattCallback, IBleWriteCharacteristicResultCallback iBleWriteCharacteristicResultCallback, long j2) {
        if (bluetoothGattCallback == null) {
            return false;
        }
        boolean zIsBlueToothOpen = isBlueToothOpen();
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80142d, "connect() blueToothOpen = " + zIsBlueToothOpen);
        }
        if (!zIsBlueToothOpen) {
            return false;
        }
        String address = bluetoothDevice.getAddress();
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80142d, "connect() address = " + address);
        }
        GroupDevice4BleOp groupDevice4BleOp = this.f80145b.get(address);
        if (groupDevice4BleOp == null) {
            GroupDevice4BleOp groupDevice4BleOp2 = new GroupDevice4BleOp(address, j2);
            this.f80145b.put(address, groupDevice4BleOp2);
            return groupDevice4BleOp2.h(bluetoothDevice, bluetoothGattCallback, iBleWriteCharacteristicResultCallback);
        }
        boolean zJ = groupDevice4BleOp.j();
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80142d, "connect() connected = " + zJ);
        }
        if (!zJ) {
            groupDevice4BleOp.g(true);
            return groupDevice4BleOp.h(bluetoothDevice, bluetoothGattCallback, iBleWriteCharacteristicResultCallback);
        }
        EventConnect4GroupOp.sendEventConnect4GroupOp(address, true);
        p(address, true);
        return true;
    }

    public boolean i(String str, BluetoothGattCallback bluetoothGattCallback, long j2) {
        BluetoothDevice bluetoothDeviceByAddress = getBluetoothDeviceByAddress(str);
        if (bluetoothDeviceByAddress == null) {
            return false;
        }
        return h(bluetoothDeviceByAddress, bluetoothGattCallback, null, j2);
    }

    public boolean j(String str, BluetoothGattCallback bluetoothGattCallback, IBleWriteCharacteristicResultCallback iBleWriteCharacteristicResultCallback, long j2) {
        BluetoothDevice bluetoothDeviceByAddress = getBluetoothDeviceByAddress(str);
        if (bluetoothDeviceByAddress == null) {
            return false;
        }
        return h(bluetoothDeviceByAddress, bluetoothGattCallback, iBleWriteCharacteristicResultCallback, j2);
    }

    public int k() {
        Iterator<GroupDevice4BleOp> it2 = this.f80145b.values().iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            if (it2.next().j()) {
                i2++;
            }
        }
        return i2;
    }

    public HashMap<String, Integer> l() {
        HashMap<String, Integer> map = new HashMap<>();
        for (GroupDevice4BleOp groupDevice4BleOp : this.f80145b.values()) {
            map.put(groupDevice4BleOp.f80153e, Integer.valueOf(groupDevice4BleOp.f));
        }
        return map;
    }

    public GroupGattCallbackV1 m(String str) {
        GroupDevice4BleOp groupDevice4BleOp = this.f80145b.get(str);
        if (groupDevice4BleOp == null || !(groupDevice4BleOp.i() instanceof GroupGattCallbackV1)) {
            return null;
        }
        return (GroupGattCallbackV1) groupDevice4BleOp.i();
    }

    public boolean n() {
        Iterator<GroupDevice4BleOp> it2 = this.f80145b.values().iterator();
        while (it2.hasNext()) {
            if (it2.next().j()) {
                return true;
            }
        }
        return false;
    }

    public boolean o(String str) {
        GroupDevice4BleOp groupDevice4BleOp = this.f80145b.get(str);
        if (groupDevice4BleOp != null) {
            return groupDevice4BleOp.j();
        }
        return false;
    }

    @Subscribe(priority = 100, threadMode = ThreadMode.MAIN_ORDERED)
    public void onBTStatusEvent(BTStatusEvent bTStatusEvent) {
        boolean zA = bTStatusEvent.a();
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80142d, "onBTStatusEvent() btOpen = " + zA);
        }
        if (zA) {
            return;
        }
        f();
        Iterator<Map.Entry<String, GroupGattCallbackV1.BLEConnectResultCallback<Boolean>>> it2 = this.f80146c.entrySet().iterator();
        while (it2.hasNext()) {
            p(it2.next().getKey(), false);
        }
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEventConnectOvertimeV1(EventConnectOvertimeV1 eventConnectOvertimeV1) {
        String str = eventConnectOvertimeV1.f80132a;
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80142d, "onEventConnectOvertimeV1() bleAddress = " + str);
        }
        GroupDevice4BleOp groupDevice4BleOp = this.f80145b.get(str);
        if (groupDevice4BleOp != null) {
            groupDevice4BleOp.m(false);
            EventConnect4GroupOp.sendEventConnect4GroupOp(str, false);
            p(str, false);
        }
    }

    @Subscribe(threadMode = ThreadMode.ASYNC)
    public void onEventGroupConnectV1(EventGroupConnectV1 eventGroupConnectV1) {
        boolean z2 = eventGroupConnectV1.f80137a;
        BluetoothGatt bluetoothGatt = eventGroupConnectV1.f80138b;
        String address = bluetoothGatt.getDevice().getAddress();
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80142d, "onEventGroupConnectV1() address = " + address + " ; connectSuc = " + z2);
        }
        GroupDevice4BleOp groupDevice4BleOp = this.f80145b.get(address);
        if (groupDevice4BleOp == null) {
            if (LogInfra.openLog()) {
                LogInfra.Log.e(f80142d, "onEventGroupConnectV1() 未找到对应address 的 op = " + address + " ; size = " + this.f80145b.size());
                return;
            }
            return;
        }
        groupDevice4BleOp.f80149a = bluetoothGatt;
        if (z2) {
            groupDevice4BleOp.m(true);
            EventConnect4GroupOp.sendEventConnect4GroupOp(address, true);
            p(address, true);
            return;
        }
        boolean zE = groupDevice4BleOp.e();
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80142d, "onEventGroupConnectV1() checkRetryConnect = " + zE);
        }
        if (zE) {
            groupDevice4BleOp.f();
            groupDevice4BleOp.l();
        } else {
            groupDevice4BleOp.m(false);
            p(address, false);
        }
        EventConnect4GroupOp.sendEventConnect4GroupOp(address, false);
    }

    public void r(String str) {
        Base2LightService base2LightService = (Base2LightService) SchemeUtils.getService(PathBaseHome.f28435a);
        LogInfra.Log.i(f80142d, "removeBle bleAddress = " + str + ",service = " + base2LightService);
        if (base2LightService != null) {
            base2LightService.stopHeart(str);
        }
        SendCommandObserve.getInstance().e(str);
        s(str);
        ConnectManager.getInstance().e(str);
        GroupDevice4BleOp groupDevice4BleOpRemove = this.f80145b.remove(str);
        if (groupDevice4BleOpRemove != null) {
            groupDevice4BleOpRemove.f();
        }
    }

    @Override // com.ihoment.base2app.IEvent
    public void registerEventBus() {
        q(true);
    }

    public void s(String str) {
        LogInfra.Log.i(f80142d, "removeConnectResultCallback");
        if (str == null || TextUtils.isEmpty(str)) {
            return;
        }
        String strReplace = str.replace(":", "");
        this.f80146c.remove(strReplace);
        LogInfra.Log.i(f80142d, "removeConnectResultCallback,address = " + strReplace + "--->size = " + this.f80146c.size());
    }

    public void t(String str, UUID uuid, UUID uuid2, byte[] bArr) {
        GroupDevice4BleOp groupDevice4BleOp = this.f80145b.get(str);
        if (LogInfra.openLog()) {
            StringBuilder sb = new StringBuilder();
            sb.append("sendMsg(), isConnect=");
            sb.append(groupDevice4BleOp != null && groupDevice4BleOp.j());
            LogInfra.Log.i(f80142d, sb.toString());
        }
        if (groupDevice4BleOp == null || !groupDevice4BleOp.j()) {
            return;
        }
        v(uuid, uuid2, bArr, groupDevice4BleOp);
    }

    public void u(UUID uuid, UUID uuid2, byte[] bArr) {
        for (GroupDevice4BleOp groupDevice4BleOp : this.f80145b.values()) {
            if (groupDevice4BleOp.j()) {
                v(uuid, uuid2, bArr, groupDevice4BleOp);
            }
        }
    }

    @Override // com.ihoment.base2app.IEvent
    public void unregisterEventBus() {
        q(false);
        f();
    }

    public boolean w(String str, UUID uuid, UUID uuid2, byte[] bArr) {
        GroupDevice4BleOp groupDevice4BleOp = this.f80145b.get(str);
        if (groupDevice4BleOp != null && groupDevice4BleOp.j()) {
            return groupDevice4BleOp.k(uuid, uuid2, bArr);
        }
        return false;
    }

    public boolean x(String str, UUID uuid, UUID uuid2, byte[] bArr) {
        GroupDevice4BleOp groupDevice4BleOp = this.f80145b.get(str);
        if (LogInfra.openLog()) {
            StringBuilder sb = new StringBuilder();
            sb.append("sendMsg(), isConnect=");
            sb.append(groupDevice4BleOp != null && groupDevice4BleOp.j());
            LogInfra.Log.i(f80142d, sb.toString());
        }
        if (groupDevice4BleOp == null || !groupDevice4BleOp.j()) {
            return false;
        }
        return groupDevice4BleOp.k(uuid, uuid2, bArr);
    }

    private GroupControllerV1() {
        this.f80144a = Executors.newFixedThreadPool(3);
        this.f80145b = new ConcurrentHashMap<>();
        this.f80146c = new ConcurrentHashMap<>();
    }
}