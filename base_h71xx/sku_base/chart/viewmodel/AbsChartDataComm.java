package com.govee.base_h71xx.sku_base.chart.viewmodel;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.govee.base2home.util.CaughtRunnable;
import com.govee.base2home.util.TimeFormatM;
import com.govee.base2kt.utils.BleUtils;
import com.govee.base2light.ble.comm.AbsBleComm;
import com.govee.base2light.ble.comm.ControllerComm4Custom;
import com.govee.base2light.ble.comm.INotify;
import com.govee.base2light.ble.controller.AbsControllerEvent;
import com.govee.base2newth.chart.BleUtil;
import com.govee.base2newth.data.DataTimeSet;
import com.govee.base2newth.data.EventDataProgress;
import com.govee.base2newth.data.EventDataResult;
import com.govee.base2newth.data.IBleOpData;
import com.govee.base2newth.db.DbController;
import com.govee.base2newth.db.TemHum;
import com.govee.base_h71xx.sku_base.adjust.component.ServiceChartDataConfig;
import com.govee.base_h71xx.sku_base.ble.controller.ReportChartController;
import com.govee.base_h71xx.sku_base.ble.controller.ReportChartEvent;
import com.govee.base_h71xx.sku_base.chart.H71xxChartCons;
import com.govee.base_h71xx.sku_base.chart.event.ChartReadReqEvent;
import com.govee.base_h71xx.sku_base.chart.event.ChartStopReqEvent;
import com.govee.base_h71xx.sku_base.chart.readData.ble.ChartNotifyParser;
import com.govee.base_h71xx.sku_base.chart.readData.ble.ChartPrepareController;
import com.govee.base_h71xx.sku_base.chart.readData.ble.ChartTimeRangeController;
import com.govee.base_h71xx.sku_base.chart.readData.ble.EventDataOver;
import com.govee.base_h71xx.sku_base.chart.readData.ble.EventDataQuerying;
import com.govee.base_h71xx.sku_base.chart.readData.ble.EventReadDataPrepare;
import com.govee.base_h71xx.sku_base.chart.readData.ble.EventThDataReadTimeRange;
import com.govee.db.table.H71xxModeChartTable;
import com.govee.home.R2;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nAbsChartDataComm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsChartDataComm.kt\ncom/govee/base_h71xx/sku_base/chart/viewmodel/AbsChartDataComm\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,607:1\n18#2,4:608\n18#2,4:612\n18#2,4:616\n32#2,4:620\n32#2,4:624\n18#2,4:628\n18#2,4:632\n32#2,4:636\n18#2,4:640\n18#2,4:644\n32#2,4:648\n32#2,4:652\n63#2,4:656\n18#2,4:660\n18#2,4:664\n32#2,4:668\n32#2,4:672\n32#2,4:676\n32#2,4:680\n32#2,4:684\n32#2,4:688\n32#2,4:692\n32#2,4:696\n18#2,4:700\n18#2,4:704\n18#2,4:708\n32#2,4:712\n*S KotlinDebug\n*F\n+ 1 AbsChartDataComm.kt\ncom/govee/base_h71xx/sku_base/chart/viewmodel/AbsChartDataComm\n*L\n92#1:608,4\n103#1:612,4\n136#1:616,4\n137#1:620,4\n152#1:624,4\n153#1:628,4\n160#1:632,4\n161#1:636,4\n174#1:640,4\n180#1:644,4\n186#1:648,4\n196#1:652,4\n201#1:656,4\n214#1:660,4\n215#1:664,4\n270#1:668,4\n280#1:672,4\n293#1:676,4\n311#1:680,4\n320#1:684,4\n357#1:688,4\n378#1:692,4\n383#1:696,4\n409#1:700,4\n421#1:704,4\n429#1:708,4\n452#1:712,4\n*E\n"})
/* loaded from: classes9.dex */
public abstract class AbsChartDataComm extends AbsBleComm implements IChartComm, IBleOpData {

    @NotNull
    public static final Companion m1 = new Companion(null);
    private static boolean n1;
    private int Q;
    private int R;
    private int S;
    private long T;
    private int V;
    private String V0;

    @Nullable
    private DataTimeSet W;

    @Nullable
    private HandlerThread X;

    @Nullable
    private Handler Y;
    private boolean Z;

    @Nullable
    private Job j1;

    /* renamed from: k0, reason: collision with root package name */
    private String f78952k0;

    @NotNull
    private final Handler l1;

    @NotNull
    private final String L = ChartNotifyParser.f78939b;
    private final long M = 10000;
    private final int N = 100;
    private final int P = R2.layout.kY;

    @NotNull
    private final Handler k1 = new Handler(Looper.getMainLooper());

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a() {
            return AbsChartDataComm.n1;
        }

        public final void b(boolean z2) {
            AbsChartDataComm.n1 = z2;
        }

        private Companion() {
        }
    }

    @SourceDebugExtension({"SMAP\nAbsChartDataComm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsChartDataComm.kt\ncom/govee/base_h71xx/sku_base/chart/viewmodel/AbsChartDataComm$FinishRunnable\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,607:1\n18#2,4:608\n*S KotlinDebug\n*F\n+ 1 AbsChartDataComm.kt\ncom/govee/base_h71xx/sku_base/chart/viewmodel/AbsChartDataComm$FinishRunnable\n*L\n443#1:608,4\n*E\n"})
    private final class FinishRunnable extends CaughtRunnable {

        /* renamed from: c, reason: collision with root package name */
        private final boolean f78953c;

        public FinishRunnable(boolean z2) {
            this.f78953c = z2;
        }

        @Override // com.govee.base2home.util.CaughtRunnable
        protected void a() {
            SafeLog.Companion companion = SafeLog.Companion;
            String strM = AbsChartDataComm.this.M();
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(strM, "FinishRunnable readOver = " + this.f78953c + "  通知数据读取结果，释放资源");
            }
            EventDataResult.sendEventDataResult(this.f78953c);
            AbsChartDataComm.this.release();
        }
    }

    private final class ReceiveTemHumRunnable extends CaughtRunnable {

        /* renamed from: c, reason: collision with root package name */
        private int f78955c;

        /* renamed from: d, reason: collision with root package name */
        private int f78956d;
        private int f;

        /* renamed from: g, reason: collision with root package name */
        @NotNull
        private byte[] f78957g;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ AbsChartDataComm f78958p;

        public ReceiveTemHumRunnable(AbsChartDataComm absChartDataComm, int i2, int i3, @NotNull int i5, byte[] value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.f78958p = absChartDataComm;
            this.f78955c = i2;
            this.f78956d = i3;
            this.f = i5;
            this.f78957g = value;
        }

        @Override // com.govee.base2home.util.CaughtRunnable
        protected void a() {
            this.f78958p.F(this.f78955c, this.f78956d, this.f, this.f78957g);
        }

        public final int b() {
            return this.f78955c;
        }

        public final int c() {
            return this.f;
        }

        public final int d() {
            return this.f78956d;
        }

        @NotNull
        public final byte[] e() {
            return this.f78957g;
        }

        public final void f(int i2) {
            this.f78955c = i2;
        }

        public final void g(int i2) {
            this.f = i2;
        }

        public final void h(int i2) {
            this.f78956d = i2;
        }

        public final void i(@NotNull byte[] bArr) {
            Intrinsics.checkNotNullParameter(bArr, "<set-?>");
            this.f78957g = bArr;
        }
    }

    public AbsChartDataComm() {
        final Looper mainLooper = Looper.getMainLooper();
        this.l1 = new Handler(mainLooper) { // from class: com.govee.base_h71xx.sku_base.chart.viewmodel.AbsChartDataComm$mainHandler$1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                this.f78959a.H(msg.what);
            }
        };
    }

    private final void D(AbsControllerEvent absControllerEvent) {
        if (absControllerEvent.d()) {
            g(absControllerEvent);
        } else {
            f(absControllerEvent);
        }
    }

    private final void E(int i2, long j2) {
        this.l1.removeMessages(i2);
        this.l1.sendEmptyMessageDelayed(i2, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F(int i2, int i3, int i5, byte[] bArr) {
        boolean z2;
        char c2;
        int i6;
        int i7;
        int i8;
        ArrayList arrayList;
        int i9;
        int i10;
        boolean z5;
        byte[][] bArr2;
        int i11;
        int i12;
        int i13;
        int i14;
        String str;
        boolean z6;
        int i15;
        String str2;
        SafeLog.Companion companion = SafeLog.Companion;
        String str3 = this.L;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(str3, "解析数据时间 = " + TimeFormatM.getInstance().r(BleUtil.getValidTimeStamp(i3)) + " ； 读取截止时间 = " + TimeFormatM.getInstance().r(BleUtil.getValidTimeStamp(i5)) + " ； 当前时间 = " + TimeFormatM.getInstance().r(BleUtil.getValidTimeStamp(i2)));
        }
        char c3 = 2;
        byte[] bArr3 = new byte[2];
        boolean z7 = false;
        System.arraycopy(bArr, 0, bArr3, 0, 2);
        BleUtils.Companion companion2 = BleUtils.f35496a;
        int iH = companion2.H(bArr[2]);
        boolean z8 = true;
        int iE = companion2.E(bArr3, true);
        String str4 = this.L;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(str4, "解析挡位包： modeGear = " + iH + "  time:" + TimeFormatM.getInstance().r(BleUtil.getValidTimeStamp(i5 - iE)) + "  timeOffsetMinutes:" + iE + "---小时偏移： " + (iE / 60));
        }
        byte[][] bArrL = L(bArr);
        H71xxChartCons h71xxChartCons = H71xxChartCons.f78777a;
        String str5 = this.f78952k0;
        if (str5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sku");
            str5 = null;
        }
        boolean zM = h71xxChartCons.m(str5);
        int i16 = -1;
        if (zM) {
            ArrayList arrayList2 = new ArrayList();
            String str6 = this.f78952k0;
            if (str6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sku");
                str6 = null;
            }
            String str7 = this.V0;
            if (str7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("device");
                str7 = null;
            }
            DbController.insertDeviceModeGearData(str6, str7, iH, BleUtil.getValidTimeStamp(i5 - iE));
            for (byte[] bArr4 : bArrL) {
                int i17 = i5 - iE;
                iE--;
                if (O(bArr4)) {
                    SafeLog.Companion companion3 = SafeLog.Companion;
                    String str8 = this.L;
                    if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                        LogInfra.Log.w(str8, "-----异常数据包");
                    }
                } else if (i17 <= i5 && i17 >= i3) {
                    int[] thValue = com.govee.base2home.pact.BleUtil.parseThValue(bArr4);
                    arrayList2.add(new TemHum(thValue[0], thValue[1], BleUtil.getValidTimeStamp(i17), 2));
                    this.Q++;
                }
            }
            if (!arrayList2.isEmpty()) {
                String str9 = this.f78952k0;
                if (str9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sku");
                    str9 = null;
                }
                String str10 = this.V0;
                if (str10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("device");
                    str10 = null;
                }
                DbController.insertDeviceData(str9, str10, arrayList2);
            }
            z2 = true;
        } else {
            ServiceChartDataConfig serviceChartDataConfig = ServiceChartDataConfig.f78086a;
            String str11 = this.f78952k0;
            if (str11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sku");
                str11 = null;
            }
            boolean zB = serviceChartDataConfig.b(str11);
            String str12 = "新数据：";
            if (zB) {
                String str13 = this.L;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.w(str13, "开始解析空气净化器蓝牙图表数据");
                }
                ArrayList arrayList3 = new ArrayList();
                byte[][] bArrK = K(bArr);
                int length = bArrK.length;
                int i18 = 0;
                while (i18 < length) {
                    byte[] bArr5 = bArrK[i18];
                    int i19 = i5 - iE;
                    int i20 = iE + i16;
                    if (N(bArr5)) {
                        SafeLog.Companion companion4 = SafeLog.Companion;
                        String str14 = this.L;
                        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                            LogInfra.Log.w(str14, "-----异常pm 2.5数据包：无效数据");
                        }
                        bArr2 = bArrK;
                        i11 = i20;
                        z5 = z7;
                        i12 = length;
                        i13 = iH;
                        z6 = z8;
                        i14 = i18;
                        i15 = i16;
                        str = str12;
                    } else {
                        z5 = z7;
                        SafeLog.Companion companion5 = SafeLog.Companion;
                        boolean z9 = z8;
                        String str15 = this.L;
                        BleUtils.Companion companion6 = BleUtils.f35496a;
                        String strK = companion6.k(bArr5);
                        bArr2 = bArrK;
                        StringBuilder sb = new StringBuilder();
                        i11 = i20;
                        sb.append("---------解析pm2.5数据包：");
                        sb.append(strK);
                        companion5.i(str15, sb.toString());
                        if (i19 > i5 || i19 < i3) {
                            i12 = length;
                            i13 = iH;
                            i14 = i18;
                            str = str12;
                            z6 = z9 ? 1 : 0;
                            i15 = -1;
                        } else {
                            i12 = length;
                            int iC = (int) C(bArr5[z5 ? 1 : 0], bArr5[z9 ? 1 : 0]);
                            companion5.i(this.L, "-------解析pm2.5结果：" + companion6.k(bArr5));
                            i13 = iH;
                            long validTimeStamp = BleUtil.getValidTimeStamp(i19);
                            String str16 = this.f78952k0;
                            if (str16 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("sku");
                                str2 = null;
                            } else {
                                str2 = str16;
                            }
                            String str17 = this.V0;
                            if (str17 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("device");
                                str17 = null;
                            }
                            z6 = z9 ? 1 : 0;
                            i15 = -1;
                            i14 = i18;
                            str = str12;
                            H71xxModeChartTable h71xxModeChartTable = new H71xxModeChartTable(validTimeStamp, str2, str17, 2, 10000, 5000, i13, iC);
                            companion5.i(this.L, str + h71xxModeChartTable);
                            arrayList3.add(h71xxModeChartTable);
                            this.Q = this.Q + 1;
                        }
                    }
                    i18 = i14 + 1;
                    z7 = z5;
                    bArrK = bArr2;
                    i16 = i15;
                    str12 = str;
                    iH = i13;
                    iE = i11;
                    length = i12;
                    z8 = z6;
                }
                z2 = z8;
                if (!arrayList3.isEmpty()) {
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AbsChartDataComm$doParse$6(arrayList3, null), 3, null);
                }
            } else {
                z2 = true;
                int i21 = -1;
                ArrayList arrayList4 = new ArrayList();
                int length2 = bArrL.length;
                int i22 = 0;
                while (i22 < length2) {
                    byte[] bArr6 = bArrL[i22];
                    int i23 = i5 - iE;
                    int i24 = iE + i21;
                    if (P(bArr6)) {
                        SafeLog.Companion companion7 = SafeLog.Companion;
                        String str18 = this.L;
                        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                            LogInfra.Log.w(str18, "-----异常数据包：无效数据");
                        }
                        c2 = c3;
                        i6 = i24;
                    } else {
                        SafeLog.Companion companion8 = SafeLog.Companion;
                        String str19 = this.L;
                        c2 = c3;
                        BleUtils.Companion companion9 = BleUtils.f35496a;
                        String strK2 = companion9.k(bArr6);
                        StringBuilder sb2 = new StringBuilder();
                        i6 = i24;
                        sb2.append("---------解析字节：");
                        sb2.append(strK2);
                        companion8.i(str19, sb2.toString());
                        if (i23 <= i5 && i23 >= i3) {
                            if (bArr6[0] == Byte.MAX_VALUE && bArr6[1] == -1 && bArr6[c2] == -1) {
                                i8 = 32767;
                                i7 = 32767;
                            } else {
                                int[] thValue2 = com.govee.base2home.pact.BleUtil.parseThValue(bArr6);
                                i7 = thValue2[0];
                                i8 = thValue2[1];
                            }
                            companion8.i(this.L, "-------解析结果：" + companion9.k(bArr6) + ", " + i7 + ", " + i8);
                            if (i7 != 32767 && i8 != 32767) {
                                H71xxChartCons h71xxChartCons2 = H71xxChartCons.f78777a;
                                String str20 = this.f78952k0;
                                if (str20 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("sku");
                                    str20 = null;
                                }
                                if ((!h71xxChartCons2.k(str20) || i8 > 0) && i8 < 9990) {
                                    String str21 = this.f78952k0;
                                    if (str21 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("sku");
                                        str21 = null;
                                    }
                                    if (h71xxChartCons2.l(str21) && (i7 >= 10000 || i7 <= -10000)) {
                                        String str22 = this.L;
                                        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                                            LogInfra.Log.w(str22, "-----异常数据包：温度超过正常范围值 time: " + i23 + " ; tem = " + i7);
                                        }
                                    }
                                } else {
                                    String str23 = this.L;
                                    if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                                        LogInfra.Log.w(str23, "-----异常数据包：H71xxChartCons time: " + i23 + " ; hum = " + i8);
                                    }
                                }
                            }
                            arrayList = arrayList4;
                            long validTimeStamp2 = BleUtil.getValidTimeStamp(i23);
                            String str24 = this.f78952k0;
                            if (str24 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("sku");
                                str24 = null;
                            }
                            String str25 = this.V0;
                            if (str25 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("device");
                                str25 = null;
                            }
                            int i25 = i8;
                            i9 = length2;
                            i10 = i22;
                            H71xxModeChartTable h71xxModeChartTable2 = new H71xxModeChartTable(validTimeStamp2, str24, str25, 2, i7, i25, iH, 0, 128, null);
                            companion8.i(this.L, "新数据：" + h71xxModeChartTable2);
                            arrayList.add(h71xxModeChartTable2);
                            this.Q = this.Q + 1;
                        }
                        i22 = i10 + 1;
                        length2 = i9;
                        arrayList4 = arrayList;
                        c3 = c2;
                        iE = i6;
                        i21 = -1;
                    }
                    arrayList = arrayList4;
                    i9 = length2;
                    i10 = i22;
                    i22 = i10 + 1;
                    length2 = i9;
                    arrayList4 = arrayList;
                    c3 = c2;
                    iE = i6;
                    i21 = -1;
                }
                ArrayList arrayList5 = arrayList4;
                if (!arrayList5.isEmpty()) {
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AbsChartDataComm$doParse$10(arrayList5, null), 3, null);
                }
            }
        }
        SafeLog.Companion companion10 = SafeLog.Companion;
        String str26 = this.L;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str26, "解析数据 all = " + this.R + " ; progress = " + this.Q);
        }
        EventDataProgress.sendEventDataProgress(this.R, this.Q);
        n1 = z2;
        this.k1.removeCallbacksAndMessages(null);
        this.k1.postDelayed(new Runnable() { // from class: com.govee.base_h71xx.sku_base.chart.viewmodel.a
            @Override // java.lang.Runnable
            public final void run() {
                AbsChartDataComm.G();
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G() {
        n1 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H(int i2) {
        Handler handler;
        if (i2 != this.N || (handler = this.Y) == null) {
            return;
        }
        handler.post(new FinishRunnable(false));
    }

    private final byte[][] K(byte[] bArr) {
        byte[][] bArr2 = new byte[8][];
        for (int i2 = 0; i2 < 8; i2++) {
            bArr2[i2] = new byte[2];
        }
        int i3 = 3;
        for (int i5 = 0; i5 < 8; i5++) {
            byte[] bArr3 = bArr2[i5];
            System.arraycopy(bArr, i3, bArr3, 0, bArr3.length);
            i3 += 2;
        }
        return bArr2;
    }

    private final byte[][] L(byte[] bArr) {
        byte[][] bArr2 = new byte[5][];
        for (int i2 = 0; i2 < 5; i2++) {
            bArr2[i2] = new byte[3];
        }
        int i3 = 3;
        for (int i5 = 0; i5 < 5; i5++) {
            byte[] bArr3 = bArr2[i5];
            System.arraycopy(bArr, i3, bArr3, 0, bArr3.length);
            i3 += 3;
        }
        return bArr2;
    }

    private final boolean N(byte[] bArr) {
        return bArr.length == 2 && bArr[0] == -1 && bArr[1] == -1;
    }

    private final boolean O(byte[] bArr) {
        byte b3;
        return bArr.length == 3 && ((b3 = bArr[0]) == Byte.MAX_VALUE || b3 == -1) && bArr[1] == -1 && bArr[2] == -1;
    }

    private final boolean P(byte[] bArr) {
        return bArr.length == 3 && bArr[0] == -1 && bArr[1] == -1 && bArr[2] == -1;
    }

    private final void R() {
        SafeLog.Companion companion = SafeLog.Companion;
        String str = this.L;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(str, "--------------通知设备准备读取数据--------------");
        }
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(H71xxChartCons.f78778b, "发送ChartPrepareController指令");
        }
        H71xxChartCons h71xxChartCons = H71xxChartCons.f78777a;
        String str2 = this.f78952k0;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sku");
            str2 = null;
        }
        startController(new ChartPrepareController(h71xxChartCons.b(str2)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object S(java.lang.String r14, java.lang.String r15, long r16, int r18, kotlin.coroutines.Continuation<? super com.govee.base2newth.data.DataTimeSet> r19) {
        /*
            r13 = this;
            r0 = r19
            boolean r1 = r0 instanceof com.govee.base_h71xx.sku_base.chart.viewmodel.AbsChartDataComm$queryDataTimeSet$1
            if (r1 == 0) goto L16
            r1 = r0
            com.govee.base_h71xx.sku_base.chart.viewmodel.AbsChartDataComm$queryDataTimeSet$1 r1 = (com.govee.base_h71xx.sku_base.chart.viewmodel.AbsChartDataComm$queryDataTimeSet$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.label = r2
        L14:
            r9 = r1
            goto L1c
        L16:
            com.govee.base_h71xx.sku_base.chart.viewmodel.AbsChartDataComm$queryDataTimeSet$1 r1 = new com.govee.base_h71xx.sku_base.chart.viewmodel.AbsChartDataComm$queryDataTimeSet$1
            r1.<init>(r13, r0)
            goto L14
        L1c:
            java.lang.Object r0 = r9.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r9.label
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            long r1 = r9.J$0
            int r14 = r9.I$0
            java.lang.Object r3 = r9.L$0
            com.govee.base2newth.data.DataTimeSet r3 = (com.govee.base2newth.data.DataTimeSet) r3
            kotlin.ResultKt.throwOnFailure(r0)
            goto L8d
        L35:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L3d:
            kotlin.ResultKt.throwOnFailure(r0)
            long r4 = java.lang.System.currentTimeMillis()
            int r0 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r0 < 0) goto L4c
            r4 = -1
            r10 = r4
            goto L4e
        L4c:
            r10 = r16
        L4e:
            com.govee.base2newth.data.DataTimeSet r0 = new com.govee.base2newth.data.DataTimeSet
            r0.<init>()
            long r4 = java.lang.System.currentTimeMillis()
            long r6 = com.govee.base2newth.chart.TimeUtil.getMills(r18)
            long r4 = r4 - r6
            long r5 = kotlin.ranges.RangesKt.coerceAtLeast(r10, r4)
            com.govee.db.dao.AccountDatabase$Companion r2 = com.govee.db.dao.AccountDatabase.f86342b
            com.govee.home.account.config.AccountConfig r4 = com.govee.home.account.config.AccountConfig.read()
            int r4 = r4.getAccountId()
            com.govee.db.dao.AccountDatabase r2 = r2.c(r4)
            com.govee.db.dao.H71xxModeChartDao r2 = r2.l()
            long r7 = java.lang.System.currentTimeMillis()
            r9.L$0 = r0
            r12 = r18
            r9.I$0 = r12
            r9.J$0 = r10
            r9.label = r3
            r3 = r14
            r4 = r15
            java.lang.Object r14 = r2.getEntitiesInTimeRange(r3, r4, r5, r7, r9)
            if (r14 != r1) goto L89
            return r1
        L89:
            r3 = r0
            r1 = r10
            r0 = r14
            r14 = r12
        L8d:
            java.util.List r0 = (java.util.List) r0
            r3.o(r0, r1, r14)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.chart.viewmodel.AbsChartDataComm.S(java.lang.String, java.lang.String, long, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void T(int i2) {
        this.l1.removeMessages(i2);
    }

    private final void U() {
        SafeLog.Companion companion = SafeLog.Companion;
        String str = this.L;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(str, "--------------开始数据传输--------------");
        }
        DataTimeSet dataTimeSet = this.W;
        String str2 = null;
        DataTimeSet.Time timeU = dataTimeSet != null ? dataTimeSet.u() : null;
        if (timeU == null) {
            Handler handler = this.Y;
            if (handler != null) {
                handler.post(new FinishRunnable(true));
                return;
            }
            return;
        }
        this.S = timeU.f74666a;
        this.V = timeU.f74667b;
        String str3 = this.L;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(str3, "开始数据传输 = " + TimeFormatM.getInstance().r(BleUtil.getValidTimeStamp(timeU.f74666a)) + " ； 读取截止时间 = " + TimeFormatM.getInstance().r(BleUtil.getValidTimeStamp(timeU.f74667b)));
        }
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(H71xxChartCons.f78778b, "第二步发送ChartTimeRangeController指令，读取范围" + timeU.f74666a + " " + timeU.f74667b + "的数据");
        }
        H71xxChartCons h71xxChartCons = H71xxChartCons.f78777a;
        String str4 = this.f78952k0;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sku");
        } else {
            str2 = str4;
        }
        long j2 = 1000;
        startController(new ChartTimeRangeController(h71xxChartCons.b(str2), BleUtil.getValidTimeStamp(timeU.f74666a) / j2, BleUtil.getValidTimeStamp(timeU.f74667b) / j2));
    }

    public final long C(byte b3, byte b5) {
        return (b5 & 255) | ((b3 & 255) << 8);
    }

    @Override // com.govee.base2light.ble.comm.AbsBleComm
    @Nullable
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public ControllerComm4Custom j(@NotNull Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        return new ControllerComm4Custom(handler, getServiceUuid(), getCharacteristicUuid());
    }

    @NotNull
    public INotify J() {
        return new BleNotifyComm4Chart();
    }

    @NotNull
    public final String M() {
        return this.L;
    }

    public boolean Q(@NotNull byte[] values) {
        Intrinsics.checkNotNullParameter(values, "values");
        if ((values.length == 0) || values[0] != -18) {
            return false;
        }
        J().parse(values);
        return true;
    }

    @Override // com.govee.base_h71xx.sku_base.chart.viewmodel.IChartComm
    public boolean inDataComm() {
        return this.Z;
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public final void onChartReadReqEvent(@NotNull ChartReadReqEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(H71xxChartCons.f78778b, "接收到读取操作的EventBus");
        }
        if (H71xxChartCons.f78777a.m(event.g())) {
            String strG = event.g();
            String strE = event.e();
            DataTimeSet dataTimeSetQueryDataTimeSet = DbController.queryDataTimeSet(event.g(), event.e(), event.f(), this.P);
            Intrinsics.checkNotNullExpressionValue(dataTimeSetQueryDataTimeSet, "queryDataTimeSet(...)");
            startDataOp(strG, strE, dataTimeSetQueryDataTimeSet);
        } else {
            this.j1 = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AbsChartDataComm$onChartReadReqEvent$2$1(this, event, null), 3, null);
        }
        String str = this.L;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str, "读取操作 开始,从数据库捞取时间戳");
        }
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public final void onChartStopReqEvent(@NotNull ChartStopReqEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onEventDataOver(@NotNull EventDataOver event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int iA = event.a();
        SafeLog.Companion companion = SafeLog.Companion;
        String str = this.L;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str, "设备端读数据完成 packageNums = " + iA);
        }
        T(this.N);
        U();
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onEventDataQuerying(@NotNull EventDataQuerying event) {
        Intrinsics.checkNotNullParameter(event, "event");
        SafeLog.Companion companion = SafeLog.Companion;
        String str = this.L;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str, "onEventDataQuerying 数据查询中");
        }
        E(this.N, this.M);
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onEventHeartPrepare(@NotNull EventReadDataPrepare event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zD = event.d();
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(H71xxChartCons.f78778b, "ChartPrepareController指令结果：" + zD);
        }
        String str = this.L;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(str, "---蓝牙读取准备指令写结果 = " + zD + " ");
        }
        D(event);
        if (zD) {
            this.Z = true;
            U();
        } else {
            Handler handler = this.Y;
            if (handler != null) {
                handler.post(new FinishRunnable(false));
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onEventHeartTimeRange(@NotNull EventThDataReadTimeRange event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zD = event.d();
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(H71xxChartCons.f78778b, "ChartTimeRangeController指令结果：" + zD);
        }
        String str = this.L;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str, "蓝牙读取时间段指令发送结果 result = " + zD);
        }
        D(event);
        if (zD) {
            E(this.N, this.M);
            return;
        }
        T(this.N);
        Handler handler = this.Y;
        if (handler != null) {
            handler.post(new FinishRunnable(false));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onReportChartEvent(@NotNull ChartReadReqEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f45513c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "发送0x30蓝牙上报指令");
        }
        startController(new ReportChartController());
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onReportChartEventFinish(@NotNull ReportChartEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f45513c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "发送0x30蓝牙上报指令成功");
        }
        D(event);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0066  */
    @Override // com.govee.base2light.ble.comm.AbsBleComm, com.govee.base2light.ble.comm.IBleComm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void parse(@org.jetbrains.annotations.Nullable byte[] r8, @org.jetbrains.annotations.NotNull java.lang.String r9, @org.jetbrains.annotations.NotNull java.lang.String r10) {
        /*
            r7 = this;
            java.lang.String r0 = "heartServiceUUID"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "heartCharUUID"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            if (r8 != 0) goto Ld
            goto L77
        Ld:
            boolean r0 = r7.isSelfComm(r9, r10, r8)
            if (r0 == 0) goto L7c
            r7.Q(r8)
            int r0 = r7.N
            long r1 = r7.M
            r7.E(r0, r1)
            boolean r0 = r7.isChartData(r9, r10, r8)
            if (r0 == 0) goto L66
            com.ihoment.base2app.infra.SafeLog$Companion r0 = com.ihoment.base2app.infra.SafeLog.Companion
            java.lang.String r1 = r7.L
            com.govee.base2kt.utils.BleUtils$Companion r2 = com.govee.base2kt.utils.BleUtils.f35496a
            java.lang.String r2 = r2.k(r8)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "--------isChartData: "
            r3.append(r4)
            r3.append(r10)
            java.lang.String r4 = ", "
            r3.append(r4)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r0.i(r1, r2)
            boolean r0 = r7.Z
            if (r0 == 0) goto L66
            android.os.Handler r0 = r7.Y
            if (r0 == 0) goto L66
            com.govee.base_h71xx.sku_base.chart.viewmodel.AbsChartDataComm$ReceiveTemHumRunnable r1 = new com.govee.base_h71xx.sku_base.chart.viewmodel.AbsChartDataComm$ReceiveTemHumRunnable
            long r2 = r7.T
            int r3 = com.govee.base2newth.chart.BleUtil.getTimeStamp(r2)
            int r4 = r7.S
            int r5 = r7.V
            r2 = r7
            r6 = r8
            r1.<init>(r2, r3, r4, r5, r6)
            r0.post(r1)
            goto L67
        L66:
            r6 = r8
        L67:
            int r8 = r6.length
            r0 = 2
            if (r8 <= r0) goto L78
            r8 = 0
            r8 = r6[r8]
            r0 = -86
            if (r8 != r0) goto L78
            r8 = 1
            r0 = r6[r8]
            if (r0 != r8) goto L78
        L77:
            return
        L78:
            super.parse(r6, r9, r10)
            return
        L7c:
            r6 = r8
            super.parse(r6, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.chart.viewmodel.AbsChartDataComm.parse(byte[], java.lang.String, java.lang.String):void");
    }

    @Override // com.govee.base_h71xx.sku_base.chart.viewmodel.IChartComm
    public int parsePriority() {
        return 4;
    }

    @Override // com.govee.base2light.ble.comm.AbsBleComm, com.govee.base2light.ble.comm.IBleComm
    public void release() {
        SafeLog.Companion companion = SafeLog.Companion;
        String str = this.L;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(str, "-----------release");
        }
        this.Z = false;
        Handler handler = this.Y;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        HandlerThread handlerThread = this.X;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        this.l1.removeCallbacksAndMessages(null);
        Job job = this.j1;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    @Override // com.govee.base2newth.data.IBleOpData
    public void startDataOp(@NotNull String sku, @NotNull String device, @NotNull DataTimeSet dataTimeSet) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(dataTimeSet, "dataTimeSet");
        if (TextUtils.isEmpty(sku) || TextUtils.isEmpty(device)) {
            return;
        }
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(H71xxChartCons.f78778b, "startDataOp");
        }
        String str = this.L;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(str, "--------------启动数据读取操作--------------");
        }
        this.f78952k0 = sku;
        this.V0 = device;
        this.Q = 0;
        this.W = dataTimeSet;
        this.R = dataTimeSet.f74662a;
        HandlerThread handlerThread = new HandlerThread("ThDataCommBleWifiV1", 10);
        this.X = handlerThread;
        Intrinsics.checkNotNull(handlerThread);
        handlerThread.start();
        HandlerThread handlerThread2 = this.X;
        Intrinsics.checkNotNull(handlerThread2);
        this.Y = new Handler(handlerThread2.getLooper());
        this.T = System.currentTimeMillis();
        R();
    }
}