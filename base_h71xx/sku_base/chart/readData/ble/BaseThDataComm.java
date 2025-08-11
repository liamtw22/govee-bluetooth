package com.govee.base_h71xx.sku_base.chart.readData.ble;

import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.govee.base2home.pact.BleUtil;
import com.govee.base2home.util.CaughtRunnable;
import com.govee.base2light.ble.AbsBle;
import com.govee.base2light.ble.IBleOpData;
import com.govee.base2light.ble.IDataComm;
import com.govee.base2light.ble.controller.AbsSingleController;
import com.govee.base2light.ble.ota.v3.OtaOpV3;
import com.govee.base2newth.ThConsV1;
import com.govee.base2newth.data.EventDataProgress;
import com.govee.base2newth.data.EventDataResult;
import com.govee.base2newth.db.DbController;
import com.govee.base2newth.db.TemHum;
import com.govee.base_h71xx.sku_base.chart.readData.EventThDataRefresh;
import com.govee.base_h71xx.sku_base.chart.readData.ThDataRecordConfig;
import com.ihoment.base2app.infra.LogInfra;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public abstract class BaseThDataComm implements IDataComm, IBleOpData {

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    private static final String f78916l = "BaseThDataComm";

    /* renamed from: q, reason: collision with root package name */
    private static final long f78921q = 5000;

    /* renamed from: r, reason: collision with root package name */
    private static final int f78922r = 5;

    /* renamed from: s, reason: collision with root package name */
    private static boolean f78923s;

    /* renamed from: a, reason: collision with root package name */
    @Nullable
    private String f78924a;

    /* renamed from: b, reason: collision with root package name */
    @Nullable
    private String f78925b;

    /* renamed from: c, reason: collision with root package name */
    private int f78926c;

    /* renamed from: d, reason: collision with root package name */
    private int f78927d;

    /* renamed from: e, reason: collision with root package name */
    private long f78928e;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    private HandlerThread f78929g;

    /* renamed from: h, reason: collision with root package name */
    @Nullable
    private Handler f78930h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    private final FinishRunnable f78931i = new FinishRunnable(false);

    /* renamed from: j, reason: collision with root package name */
    @Nullable
    private String f78932j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public static final Companion f78915k = new Companion(null);

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    private static final String f78917m = "00010203-0405-0607-0809-0a0b0c0d2d00";

    /* renamed from: o, reason: collision with root package name */
    private static final UUID f78919o = UUID.fromString(f78917m);

    /* renamed from: n, reason: collision with root package name */
    @NotNull
    private static final String f78918n = "00010203-0405-0607-0809-0a0b0c0d2d20";

    /* renamed from: p, reason: collision with root package name */
    private static final UUID f78920p = UUID.fromString(f78918n);

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final class FinishRunnable extends CaughtRunnable {

        /* renamed from: c, reason: collision with root package name */
        private boolean f78933c;

        public FinishRunnable(boolean z2) {
            this.f78933c = z2;
        }

        @Override // com.govee.base2home.util.CaughtRunnable
        protected void a() {
            if (LogInfra.openLog()) {
                LogInfra.Log.w(BaseThDataComm.f78916l, "FinishRunnable readOver = " + this.f78933c);
            }
            EventDataResult.sendEventDataResult(this.f78933c);
            BaseThDataComm.this.release();
        }

        public final void b(boolean z2) {
            this.f78933c = z2;
        }
    }

    private final class ReceiveTemHumRunnable extends CaughtRunnable {

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        private byte[] f78935c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ BaseThDataComm f78936d;

        public ReceiveTemHumRunnable(@NotNull BaseThDataComm baseThDataComm, byte[] value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.f78936d = baseThDataComm;
            this.f78935c = value;
        }

        @Override // com.govee.base2home.util.CaughtRunnable
        protected void a() {
            this.f78936d.b(this.f78935c);
        }

        @NotNull
        public final byte[] b() {
            return this.f78935c;
        }

        public final void c(@NotNull byte[] bArr) {
            Intrinsics.checkNotNullParameter(bArr, "<set-?>");
            this.f78935c = bArr;
        }
    }

    private final void a(boolean z2, boolean z5) {
        Handler handler = this.f78930h;
        Intrinsics.checkNotNull(handler);
        handler.removeCallbacks(this.f78931i);
        this.f78931i.b(z5);
        Handler handler2 = this.f78930h;
        Intrinsics.checkNotNull(handler2);
        handler2.postDelayed(this.f78931i, z2 ? 10L : 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(byte[] bArr) {
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f78916l, "doParse() curTime = " + this.f78928e + " ; startTime = " + this.f78927d + " ; value2HexString = " + BleUtil.bytesToHexString(bArr));
        }
        byte[] bArr2 = new byte[2];
        System.arraycopy(bArr, 0, bArr2, 0, 2);
        ArrayList arrayList = new ArrayList();
        int signedInt = BleUtil.getSignedInt(bArr2, true);
        for (byte[] bArr3 : d(bArr)) {
            long j2 = this.f78928e - signedInt;
            signedInt--;
            if (!e(bArr3) && j2 >= this.f78928e - ThConsV1.I) {
                int[] thValue = com.govee.base2newth.chart.BleUtil.parseThValue(bArr3);
                int i2 = thValue[0];
                int i3 = thValue[1];
                if (LogInfra.openLog()) {
                    LogInfra.Log.i(f78916l, "doParse() time = " + j2 + " ; tem = " + i2 + " ; hum = " + i3);
                }
                arrayList.add(new TemHum(i2, i3, com.govee.base2newth.chart.BleUtil.getValidTimeStamp(j2), 2));
                this.f78926c++;
            }
        }
        if (!arrayList.isEmpty()) {
            DbController.insertDeviceData(this.f78924a, this.f78925b, arrayList);
            ThDataRecordConfig thDataRecordConfigB = ThDataRecordConfig.Companion.b();
            Intrinsics.checkNotNull(thDataRecordConfigB);
            thDataRecordConfigB.updateStartTime(((TemHum) arrayList.get(arrayList.size() - 1)).getTime(), this.f78924a, this.f78925b);
        }
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f78916l, "doParse() all = " + this.f78927d + " ; progress = " + this.f78926c);
        }
        int i5 = this.f78927d / 4;
        int i6 = this.f78926c;
        if (i6 % i5 == 0 || i6 % 240 == 0) {
            EventThDataRefresh.f78914a.a();
        }
        EventDataProgress.sendEventDataProgress(this.f78927d, this.f78926c);
    }

    private final byte[][] d(byte[] bArr) {
        byte[][] bArr2 = new byte[6][];
        for (int i2 = 0; i2 < 6; i2++) {
            bArr2[i2] = new byte[3];
        }
        int i3 = 2;
        for (int i5 = 0; i5 < 6; i5++) {
            byte[] bArr3 = bArr2[i5];
            System.arraycopy(bArr, i3, bArr3, 0, bArr3.length);
            i3 += 3;
        }
        return bArr2;
    }

    private final boolean e(byte[] bArr) {
        for (byte b3 : bArr) {
            if (b3 != -1) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f78916l, "prepareReadData()");
        }
        i(new ControllerHeartPrepare());
    }

    private final void g() {
        this.f++;
        Handler handler = this.f78930h;
        Intrinsics.checkNotNull(handler);
        handler.postDelayed(new CaughtRunnable() { // from class: com.govee.base_h71xx.sku_base.chart.readData.ble.BaseThDataComm$readDataAgain$1
            @Override // com.govee.base2home.util.CaughtRunnable
            protected void a() {
                this.f78937c.f();
            }
        }, 4000L);
    }

    private final synchronized void h(boolean z2) {
        try {
            try {
                if (z2) {
                    if (!EventBus.getDefault().l(this)) {
                        EventBus.getDefault().s(this);
                    }
                } else if (EventBus.getDefault().l(this)) {
                    EventBus.getDefault().x(this);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void i(AbsSingleController absSingleController) {
        if (!OtaOpV3.getInstance().inOta()) {
            c().g0(absSingleController);
        } else if (LogInfra.openLog()) {
            LogInfra.Log.i(f78916l, "配置Wi-Fi/OTA，退出读取缓存数据");
        }
    }

    private final void j() {
        Intrinsics.checkNotNull(ThDataRecordConfig.Companion.b());
        this.f78927d = r0.getStartOffTime(this.f78932j) - 10000;
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f78916l, "transport() mAllDataSize = " + this.f78927d);
        }
        i(new ControllerHeartTimeRange(this.f78927d, 1000));
    }

    @NotNull
    public abstract AbsBle c();

    @Override // com.govee.base2light.ble.IAbsComm
    @NotNull
    public UUID characteristicUUID() {
        UUID characteristicUUID = f78920p;
        Intrinsics.checkNotNullExpressionValue(characteristicUUID, "characteristicUUID");
        return characteristicUUID;
    }

    @Override // com.govee.base2light.ble.IDataComm
    public boolean inDataComm() {
        return f78923s;
    }

    @Override // com.govee.base2light.ble.IAbsComm
    public boolean isSelfComm(@NotNull String serviceUuid, @NotNull String characteristicUuid, @NotNull byte[] values) {
        Intrinsics.checkNotNullParameter(serviceUuid, "serviceUuid");
        Intrinsics.checkNotNullParameter(characteristicUuid, "characteristicUuid");
        Intrinsics.checkNotNullParameter(values, "values");
        return f78923s && Intrinsics.areEqual(f78917m, serviceUuid) && Intrinsics.areEqual(f78918n, characteristicUuid);
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onEventDataOver(@NotNull EventDataOver event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int iA = event.a();
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f78916l, "onEventDataOver() packageNums = " + iA);
        }
        a(true, true);
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onEventDataQuerying(@Nullable EventDataQuerying eventDataQuerying) {
        a(false, false);
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onEventReadDataPrepare(@NotNull EventReadDataPrepare event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zD = event.d();
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f78916l, "onEventHeartPrepare() result = " + zD);
        }
        if (zD) {
            this.f = 0;
            f78923s = true;
            c().n(event);
            j();
            return;
        }
        if (this.f < 5) {
            g();
        } else {
            a(true, false);
        }
        c().n(event);
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onEventReadDataTimeRange(@NotNull EventThDataReadTimeRange event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zD = event.d();
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f78916l, "onEventHeartTimeRange() result = " + zD);
        }
        if (zD) {
            this.f = 0;
            a(false, false);
        } else if (this.f < 5) {
            g();
        } else {
            a(true, false);
        }
        c().n(event);
    }

    @Override // com.govee.base2light.ble.IAbsComm
    public boolean parse(@NotNull String serviceUuid, @NotNull String characteristicUuid, @NotNull byte[] values) {
        Intrinsics.checkNotNullParameter(serviceUuid, "serviceUuid");
        Intrinsics.checkNotNullParameter(characteristicUuid, "characteristicUuid");
        Intrinsics.checkNotNullParameter(values, "values");
        if (!f78923s) {
            return true;
        }
        a(false, false);
        ReceiveTemHumRunnable receiveTemHumRunnable = new ReceiveTemHumRunnable(this, values);
        Handler handler = this.f78930h;
        Intrinsics.checkNotNull(handler);
        handler.post(receiveTemHumRunnable);
        return true;
    }

    @Override // com.govee.base2light.ble.IAbsComm
    public int parsePriority() {
        return 4;
    }

    @Override // com.govee.base2light.ble.IDataComm
    public void release() {
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f78916l, "release()");
        }
        f78923s = false;
        h(false);
        Handler handler = this.f78930h;
        if (handler != null) {
            Intrinsics.checkNotNull(handler);
            handler.removeCallbacksAndMessages(null);
        }
        HandlerThread handlerThread = this.f78929g;
        if (handlerThread != null) {
            Intrinsics.checkNotNull(handlerThread);
            handlerThread.quitSafely();
        }
    }

    @Override // com.govee.base2light.ble.IAbsComm
    @NotNull
    public UUID serviceUUID() {
        UUID serviceUUID = f78919o;
        Intrinsics.checkNotNullExpressionValue(serviceUUID, "serviceUUID");
        return serviceUUID;
    }

    @Override // com.govee.base2light.ble.IBleOpData
    public void startDataOp(@NotNull String sku, @NotNull String device) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        if (TextUtils.isEmpty(sku) || TextUtils.isEmpty(device) || inDataComm()) {
            return;
        }
        h(true);
        this.f78924a = sku;
        this.f78925b = device;
        this.f78926c = 0;
        this.f = 0;
        HandlerThread handlerThread = new HandlerThread("ThDataCommBleBbqV1", 10);
        this.f78929g = handlerThread;
        Intrinsics.checkNotNull(handlerThread);
        handlerThread.start();
        HandlerThread handlerThread2 = this.f78929g;
        Intrinsics.checkNotNull(handlerThread2);
        this.f78930h = new Handler(handlerThread2.getLooper());
        this.f78932j = sku + "_" + device;
        this.f78928e = System.currentTimeMillis();
        f();
    }
}