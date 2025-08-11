package com.govee.ble.scan;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.govee.ble.BleController;
import com.govee.ble.event.EventBleBroadcastListenerTrigger;
import com.govee.ble.event.EventCheckStartScan;
import com.govee.ble.event.ScanRegisterFailEvent;
import com.govee.ble.scan.ScanResultCallbackFoundImp;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.util.CaughtRunnable;
import com.ihoment.base2app.util.LocationUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes10.dex */
public class ScanManager implements ScanResultCallbackFoundImp.ResultCallback {

    /* renamed from: m, reason: collision with root package name */
    private static final String f80214m = "ScanManager";

    /* renamed from: n, reason: collision with root package name */
    private static final long f80215n = 30000;

    /* renamed from: o, reason: collision with root package name */
    private static final long f80216o = 15000;

    /* renamed from: p, reason: collision with root package name */
    private static final long f80217p = 10000;

    /* renamed from: q, reason: collision with root package name */
    private static final int f80218q = 100;

    /* renamed from: r, reason: collision with root package name */
    private static final int f80219r = 1;

    /* renamed from: s, reason: collision with root package name */
    private static final int f80220s = 2;

    /* renamed from: t, reason: collision with root package name */
    private static final int f80221t = 3;

    /* renamed from: a, reason: collision with root package name */
    private ScanResultCallbackFoundImp f80222a;

    /* renamed from: b, reason: collision with root package name */
    private IBleScan f80223b;

    /* renamed from: c, reason: collision with root package name */
    private Handler f80224c;

    /* renamed from: d, reason: collision with root package name */
    private int f80225d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f80226e;
    private boolean f;

    /* renamed from: g, reason: collision with root package name */
    private BluetoothRegisterFailListener f80227g;

    /* renamed from: h, reason: collision with root package name */
    private ScanParams f80228h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f80229i;

    /* renamed from: j, reason: collision with root package name */
    private Handler f80230j;

    /* renamed from: k, reason: collision with root package name */
    private Runnable f80231k;

    /* renamed from: l, reason: collision with root package name */
    private Runnable f80232l;

    public interface BluetoothRegisterFailListener {
        void bluetoothRegisterFail();
    }

    private static class Builder {

        /* renamed from: a, reason: collision with root package name */
        private static ScanManager f80239a = new ScanManager();

        private Builder() {
        }
    }

    private void f() {
        if (this.f80225d == 2) {
            if (LogInfra.openLog()) {
                LogInfra.Log.i(f80214m, "checkRetryChange()");
            }
            this.f80230j.removeCallbacks(this.f80231k);
            this.f80230j.postDelayed(this.f80231k, 30000L);
        }
    }

    public static ScanManager getInstance() {
        return Builder.f80239a;
    }

    private boolean i() {
        LocationUtil.isGpsOpen();
        if (this.f && !this.f80226e && LogInfra.openLog()) {
            LogInfra.Log.i(f80214m, "makeBleScan() changeFoundBleScanType-->");
        }
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80214m, "foundBleScanTypePre = " + this.f80225d + " ; foundBleScanTypeCur = 2");
        }
        if (this.f80225d == 2) {
            return false;
        }
        this.f80225d = 2;
        if (LogInfra.openLog()) {
            LogInfra.Log.d("onScan", "foundBleScanType:2");
        }
        if (this.f80223b != null) {
            this.f80223b.stopBleScan(BleController.getInstance().q());
        }
        int i2 = this.f80225d;
        if (i2 == 3) {
            this.f80223b = new DiscoveryScanCallback(this.f80222a, true);
        } else if (i2 == 2) {
            this.f80223b = new BleScanCallbackImp21(this.f80222a);
        } else {
            this.f80223b = new LeScanCallbackImp(this.f80222a);
        }
        return true;
    }

    private synchronized void j() {
        try {
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (!EventBus.getDefault().l(this)) {
            EventBus.getDefault().s(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(ScanParams scanParams) {
        if (BleController.getInstance().v()) {
            this.f80222a.b();
            if (LogInfra.openLog()) {
                LogInfra.Log.i(f80214m, "startFoundDevice() foundBleScan = " + this.f80223b);
            }
            if (this.f80223b != null) {
                this.f80223b.startBleScan(BleController.getInstance().q(), false, scanParams);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        this.f80222a.c();
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80214m, "stopFoundDevice() foundBleScan = " + this.f80223b);
        }
        if (this.f80223b != null) {
            this.f80223b.stopBleScan(BleController.getInstance().q());
        }
    }

    private synchronized void q() {
        try {
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (EventBus.getDefault().l(this)) {
            EventBus.getDefault().x(this);
        }
    }

    public void g() {
        this.f80229i = true;
        this.f80227g = null;
        q();
        if (this.f80223b != null) {
            this.f80223b.stopBleScan(BleController.getInstance().q());
        }
        this.f80222a.a();
        this.f80224c.removeCallbacksAndMessages(null);
        this.f80230j.removeCallbacksAndMessages(null);
    }

    public boolean h() {
        return this.f80229i;
    }

    @Override // com.govee.ble.scan.ScanResultCallbackFoundImp.ResultCallback
    public void hadScan() {
        this.f80230j.removeCallbacks(this.f80231k);
        this.f = false;
        this.f80226e = true;
    }

    public void l(BluetoothRegisterFailListener bluetoothRegisterFailListener, ScanParams scanParams) {
        this.f80227g = bluetoothRegisterFailListener;
        m(scanParams);
    }

    public void m(final ScanParams scanParams) {
        this.f80229i = false;
        this.f80228h = scanParams;
        EventBleBroadcastListenerTrigger.sendEventBleBroadcastListenerTrigger(false);
        boolean zI = i();
        j();
        long j2 = zI ? 2000L : 0L;
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80214m, "startFoundDevice() delayFindTimeMills = " + j2);
        }
        this.f80224c.postDelayed(new CaughtRunnable() { // from class: com.govee.ble.scan.ScanManager.4
            @Override // com.ihoment.base2app.util.CaughtRunnable
            protected void runSafe() {
                ScanManager.this.k(scanParams);
            }
        }, j2);
        this.f80226e = false;
        f();
    }

    public void n() {
        this.f80229i = true;
        this.f80227g = null;
        this.f80228h = null;
        q();
        this.f80230j.removeCallbacks(this.f80231k);
        this.f80230j.removeCallbacks(this.f80232l);
        this.f80230j.removeMessages(100);
        this.f80224c.post(new CaughtRunnable() { // from class: com.govee.ble.scan.ScanManager.5
            @Override // com.ihoment.base2app.util.CaughtRunnable
            protected void runSafe() {
                ScanManager.this.p();
            }
        });
    }

    public void o(String str) {
        if (LogInfra.openLog()) {
            LogInfra.Log.w(f80214m, "stopFoundDevice() msg = " + str);
        }
        n();
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public void onEventCheckStartScan(EventCheckStartScan eventCheckStartScan) {
        boolean zA = eventCheckStartScan.a();
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80214m, "openCheck = " + zA);
        }
        this.f80230j.removeCallbacks(this.f80232l);
        if (zA) {
            this.f80230j.postDelayed(this.f80232l, 15000L);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public void onScanRegisterFailEvent(ScanRegisterFailEvent scanRegisterFailEvent) {
        BluetoothRegisterFailListener bluetoothRegisterFailListener = this.f80227g;
        if (bluetoothRegisterFailListener != null) {
            bluetoothRegisterFailListener.bluetoothRegisterFail();
        }
    }

    private ScanManager() {
        this.f80225d = -1;
        this.f80229i = false;
        this.f80230j = new Handler(Looper.getMainLooper()) { // from class: com.govee.ble.scan.ScanManager.1
            @Override // android.os.Handler
            public void handleMessage(@NonNull Message message) {
                super.handleMessage(message);
                if (message.what == 100) {
                    if (LogInfra.openLog()) {
                        LogInfra.Log.i(ScanManager.f80214m, "what_frequently_scan_retry");
                    }
                    ScanManager scanManager = ScanManager.this;
                    scanManager.k(scanManager.f80228h);
                }
            }
        };
        this.f80231k = new CaughtRunnable() { // from class: com.govee.ble.scan.ScanManager.2
            @Override // com.ihoment.base2app.util.CaughtRunnable
            protected void runSafe() {
                ScanManager.this.f = true;
            }
        };
        this.f80232l = new CaughtRunnable() { // from class: com.govee.ble.scan.ScanManager.3
            @Override // com.ihoment.base2app.util.CaughtRunnable
            protected void runSafe() {
                if (LogInfra.openLog()) {
                    LogInfra.Log.i(ScanManager.f80214m, "frequentlyScanRetryRunnable.run()");
                }
                ScanManager.this.p();
                ScanManager.this.f80230j.sendEmptyMessageDelayed(100, 10000L);
            }
        };
        HandlerThread handlerThread = new HandlerThread(f80214m, 10);
        handlerThread.start();
        this.f80222a = new ScanResultCallbackFoundImp(handlerThread, this);
        this.f80224c = new Handler(handlerThread.getLooper());
        i();
    }
}