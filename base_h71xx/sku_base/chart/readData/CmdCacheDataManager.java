package com.govee.base_h71xx.sku_base.chart.readData;

import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.govee.base2home.pact.BleUtil;
import com.govee.base2light.ac.AbsIotManagerV1;
import com.govee.base2newth.data.EventDataResult;
import com.govee.base2newth.db.DbController;
import com.govee.base2newth.db.TemHum;
import com.govee.base_h71xx.sku_base.iot.ResultPt;
import com.govee.home.R2;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.util.CaughtRunnable;
import com.ihoment.base2app.util.JsonUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class CmdCacheDataManager {

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    private static final String f78900i = "CmdCacheDataManager";

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f78902a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f78903b;

    /* renamed from: c, reason: collision with root package name */
    @Nullable
    private HandlerThread f78904c;

    /* renamed from: d, reason: collision with root package name */
    @Nullable
    private Handler f78905d;

    /* renamed from: e, reason: collision with root package name */
    private final int f78906e;
    private boolean f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private final CaughtRunnable f78907g;

    /* renamed from: h, reason: collision with root package name */
    @NotNull
    public static final Companion f78899h = new Companion(null);

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    private static final Map<String, CmdCacheDataManager> f78901j = new HashMap();

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final String a(String str, String str2) {
            return str + "_" + str2;
        }

        @NotNull
        public final synchronized CmdCacheDataManager b(@NotNull String sku, @NotNull String device) {
            CmdCacheDataManager cmdCacheDataManager;
            Intrinsics.checkNotNullParameter(sku, "sku");
            Intrinsics.checkNotNullParameter(device, "device");
            String strA = a(sku, device);
            cmdCacheDataManager = (CmdCacheDataManager) CmdCacheDataManager.f78901j.get(strA);
            if (cmdCacheDataManager == null) {
                cmdCacheDataManager = new CmdCacheDataManager(sku, device, null);
                CmdCacheDataManager.f78901j.put(strA, cmdCacheDataManager);
            }
            return cmdCacheDataManager;
        }

        private Companion() {
        }
    }

    public /* synthetic */ CmdCacheDataManager(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        ResultPt resultPt = (ResultPt) JsonUtil.fromJson(AbsIotManagerV1.getJsonObjectStr(str, "op"), ResultPt.class);
        if (resultPt == null) {
            return;
        }
        List<byte[]> ptBytes = resultPt.getPtBytes();
        if (ptBytes.isEmpty()) {
            return;
        }
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f78900i, "parseJson() ptBytes.size = " + ptBytes.size());
        }
        if (ptBytes.size() < 2) {
            return;
        }
        byte[] bArrRemove = ptBytes.remove(0);
        int[] iArrD = d(bArrRemove);
        if (LogInfra.openLog()) {
            String string = Arrays.toString(bArrRemove);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            LogInfra.Log.i(f78900i, "parseJson() indexResult = " + string);
        }
        if (iArrD[0] == 0) {
            return;
        }
        List<TemHum> listG = g(iArrD[2], ptBytes);
        DbController.insertDeviceData(this.f78902a, this.f78903b, listG);
        EventThDataRefresh.f78914a.a();
        ThDataRecordConfig thDataRecordConfigB = ThDataRecordConfig.Companion.b();
        Intrinsics.checkNotNull(thDataRecordConfigB);
        thDataRecordConfigB.updateStartTime(listG.get(listG.size() - 1).getTime(), this.f78902a, this.f78903b);
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f78900i, "iot读取成功 数据条数：" + listG.size());
        }
    }

    private final boolean c(byte[] bArr) {
        return bArr[0] == -1 && bArr[1] == -1 && bArr[2] == -1;
    }

    private final int[] d(byte[] bArr) {
        int[] iArr = {-1, -1};
        if (bArr != null && bArr.length == 20) {
            if (LogInfra.openLog()) {
                LogInfra.Log.i(f78900i, "parseIndexBytes() indexBytes = " + BleUtil.bytesToHexString(bArr));
            }
            if (bArr[0] == 51 && bArr[1] == -38) {
                byte[] bArr2 = new byte[4];
                System.arraycopy(bArr, 6, bArr2, 0, 4);
                iArr[0] = BleUtil.getSignedInt(bArr2, true);
            }
        }
        return iArr;
    }

    private final List<TemHum> f(int i2, byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f78900i, "parseOnePkgTh() value = " + BleUtil.bytesToHexString(bArr));
        }
        byte[] bArr2 = new byte[2];
        System.arraycopy(bArr, 0, bArr2, 0, 2);
        int signedInt = BleUtil.getSignedInt(bArr2, true);
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f78900i, "parseOnePkgTh() timeOffsetMinutes = " + signedInt);
        }
        byte[] bArr3 = new byte[18];
        System.arraycopy(bArr, 2, bArr3, 0, 18);
        int i3 = 0;
        for (int i5 = 0; i5 < 6; i5++) {
            byte b3 = bArr3[i3];
            byte b5 = bArr3[i3 + 1];
            byte[] bArr4 = {b3, b5, b5};
            if (c(bArr4)) {
                signedInt--;
                i3 += 3;
            } else {
                int i6 = i2 - signedInt;
                signedInt--;
                i3 += 3;
                if (signedInt <= this.f78906e && signedInt >= 0) {
                    int[] thValue = com.govee.base2newth.chart.BleUtil.parseThValue(bArr4);
                    int i7 = thValue[0];
                    int i8 = thValue[1];
                    if (LogInfra.openLog()) {
                        LogInfra.Log.i(f78900i, "doParse() time = " + i6 + " ; tem = " + i7 + " ; hum = " + i8);
                    }
                    arrayList.add(new TemHum(i7, i8, com.govee.base2newth.chart.BleUtil.getValidTimeStamp(i6), 1));
                }
            }
        }
        return arrayList;
    }

    private final List<TemHum> g(int i2, List<byte[]> list) {
        ArrayList arrayList = new ArrayList();
        int i3 = i2 / 60;
        for (byte[] bArr : list) {
            if (bArr[0] == -18 && bArr[1] == 1) {
                if (LogInfra.openLog()) {
                    LogInfra.Log.i(f78900i, "结束包：探针id =");
                }
                EventDataResult.sendEventDataResult(true);
                h();
            } else {
                arrayList.addAll(f(i3, bArr));
            }
        }
        return arrayList;
    }

    public final boolean b() {
        return this.f;
    }

    public final void e(@Nullable final String str) {
        Handler handler;
        if (TextUtils.isEmpty(str) || (handler = this.f78905d) == null) {
            return;
        }
        this.f = true;
        Intrinsics.checkNotNull(handler);
        handler.post(new CaughtRunnable() { // from class: com.govee.base_h71xx.sku_base.chart.readData.CmdCacheDataManager$parseJson$1
            @Override // com.ihoment.base2app.util.CaughtRunnable
            protected void runSafe() {
                this.f78908c.a(str);
            }
        });
        Handler handler2 = this.f78905d;
        Intrinsics.checkNotNull(handler2);
        handler2.removeCallbacks(this.f78907g);
        Handler handler3 = this.f78905d;
        Intrinsics.checkNotNull(handler3);
        handler3.postDelayed(this.f78907g, 3000L);
    }

    public final void h() {
        this.f = false;
        Handler handler = this.f78905d;
        if (handler != null) {
            Intrinsics.checkNotNull(handler);
            handler.removeCallbacksAndMessages(null);
            this.f78905d = null;
        }
        HandlerThread handlerThread = this.f78904c;
        if (handlerThread != null) {
            Intrinsics.checkNotNull(handlerThread);
            handlerThread.quitSafely();
            this.f78904c = null;
        }
    }

    private CmdCacheDataManager(String str, String str2) {
        this.f78902a = str;
        this.f78903b = str2;
        this.f78906e = R2.layout.lY;
        this.f78907g = new CaughtRunnable() { // from class: com.govee.base_h71xx.sku_base.chart.readData.CmdCacheDataManager$runnableOvertime$1
            @Override // com.ihoment.base2app.util.CaughtRunnable
            protected void runSafe() {
                this.f78910c.h();
            }
        };
        HandlerThread handlerThread = new HandlerThread(f78900i);
        this.f78904c = handlerThread;
        Intrinsics.checkNotNull(handlerThread);
        handlerThread.start();
        HandlerThread handlerThread2 = this.f78904c;
        Intrinsics.checkNotNull(handlerThread2);
        this.f78905d = new Handler(handlerThread2.getLooper());
    }
}