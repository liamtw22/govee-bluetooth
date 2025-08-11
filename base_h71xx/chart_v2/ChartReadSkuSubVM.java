package com.govee.base_h71xx.chart_v2;

import android.icu.util.Calendar;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.govee.base2home.pact.BleUtil;
import com.govee.base2home.util.CaughtRunnable;
import com.govee.base2home.util.TimeFormatM;
import com.govee.base2kt.utils.BleUtils;
import com.govee.base2newth.data.EventDataProgress;
import com.govee.base_h71xx.sku_base.chart.readData.ble.ChartPrepareController;
import com.govee.base_h71xx.sku_base.chart.readData.ble.ChartTimeRangeController;
import com.govee.base_h71xx.sku_base.chart.viewmodel.IChartComm;
import com.govee.ctlchannel.core.SourceType;
import com.govee.ctlchannel.message.GMessage;
import com.govee.ctlchannel.message.GMessageBuilder;
import com.govee.ctlchannel.req.IReq;
import com.govee.ctlchannel.resp.ApiResponse;
import com.govee.mvvm.base.viewmodel.BaseViewModel;
import com.govee.skubusiness.repo.EmptySkuSubRepo;
import com.govee.skubusiness.viewmodel.BaseSkuSharedViewModel;
import com.govee.skubusiness.viewmodel.BaseSkuSubViewModel;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nChartReadSkuSubVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChartReadSkuSubVM.kt\ncom/govee/base_h71xx/chart_v2/ChartReadSkuSubVM\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,366:1\n18#2,4:367\n18#2,4:371\n63#2,4:375\n46#2,4:379\n63#2,4:383\n63#2,4:387\n32#2,4:391\n63#2,4:395\n*S KotlinDebug\n*F\n+ 1 ChartReadSkuSubVM.kt\ncom/govee/base_h71xx/chart_v2/ChartReadSkuSubVM\n*L\n76#1:367,4\n92#1:371,4\n157#1:375,4\n202#1:379,4\n274#1:383,4\n277#1:387,4\n311#1:391,4\n169#1:395,4\n*E\n"})
/* loaded from: classes9.dex */
public final class ChartReadSkuSubVM extends BaseSkuSubViewModel<EmptySkuSubRepo> implements IChartComm {

    @NotNull
    public static final Companion Y = new Companion(null);
    public static final int Z = 1001;

    @Nullable
    private Function1<? super Boolean, Unit> B;

    @Nullable
    private Handler G;

    @Nullable
    private HandlerThread H;
    private boolean L;

    @Nullable
    private ChartTimeList M;
    private long N;
    private long P;
    private long Q;
    private int R;
    private int S;
    private boolean T;

    @Nullable
    private IChartBleConfig V;

    @Nullable
    private IDbBehavior W;

    @NotNull
    private final Handler X;

    @SourceDebugExtension({"SMAP\nChartReadSkuSubVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChartReadSkuSubVM.kt\ncom/govee/base_h71xx/chart_v2/ChartReadSkuSubVM$Companion\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,366:1\n18#2,4:367\n*S KotlinDebug\n*F\n+ 1 ChartReadSkuSubVM.kt\ncom/govee/base_h71xx/chart_v2/ChartReadSkuSubVM$Companion\n*L\n63#1:367,4\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ChartReadSkuSubVM a(@Nullable BaseSkuSharedViewModel<?, ?> baseSkuSharedViewModel, @NotNull ComponentActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            ChartReadSkuSubVM chartReadSkuSubVM = (ChartReadSkuSubVM) new ViewModelProvider(activity).get(ChartReadSkuSubVM.class);
            chartReadSkuSubVM.A(baseSkuSharedViewModel);
            SafeLog.Companion companion = SafeLog.Companion;
            if (!LogInfra.openLog() && !SafeLog.BLE_BROADCAST_LOG_OPEN) {
                return chartReadSkuSubVM;
            }
            LogInfra.Log.d("NlCtrShareVmNew", "注册NlCtrShareVmNew到共享vm");
            return chartReadSkuSubVM;
        }

        private Companion() {
        }
    }

    private final class FinishRunnable extends CaughtRunnable {

        /* renamed from: c, reason: collision with root package name */
        private final boolean f76880c;

        public FinishRunnable(boolean z2) {
            this.f76880c = z2;
        }

        @Override // com.govee.base2home.util.CaughtRunnable
        protected void a() {
            SafeLog.Companion companion = SafeLog.Companion;
            String strG = ChartReadSkuSubVM.this.g();
            Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
            companion.i(strG, "FinishRunnable readOver = " + this.f76880c + ", 通知数据读取结果");
            Function1 function1 = ChartReadSkuSubVM.this.B;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(this.f76880c));
            }
            ChartReadSkuSubVM.this.release();
        }
    }

    private final class ReceiveRunnable extends CaughtRunnable {

        /* renamed from: c, reason: collision with root package name */
        private final long f76882c;

        /* renamed from: d, reason: collision with root package name */
        private final long f76883d;
        private final long f;

        /* renamed from: g, reason: collision with root package name */
        @NotNull
        private final byte[] f76884g;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ ChartReadSkuSubVM f76885p;

        public ReceiveRunnable(ChartReadSkuSubVM chartReadSkuSubVM, long j2, long j3, @NotNull long j5, byte[] value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.f76885p = chartReadSkuSubVM;
            this.f76882c = j2;
            this.f76883d = j3;
            this.f = j5;
            this.f76884g = value;
        }

        @Override // com.govee.base2home.util.CaughtRunnable
        protected void a() {
            this.f76885p.L(this.f76883d, this.f, this.f76884g);
        }

        public final long b() {
            return this.f76882c;
        }

        public final long c() {
            return this.f;
        }

        public final long d() {
            return this.f76883d;
        }

        @NotNull
        public final byte[] e() {
            return this.f76884g;
        }
    }

    public ChartReadSkuSubVM() {
        final Looper mainLooper = Looper.getMainLooper();
        this.X = new Handler(mainLooper) { // from class: com.govee.base_h71xx.chart_v2.ChartReadSkuSubVM$mainHandler$1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                this.f76887a.M(msg.what);
            }
        };
    }

    private final void K(int i2, long j2) {
        this.X.removeMessages(i2);
        this.X.sendEmptyMessageDelayed(i2, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L(long j2, long j3, byte[] bArr) {
        BleUtils.Companion companion = BleUtils.f35496a;
        int iE = companion.E(new byte[]{bArr[0], bArr[1]}, true);
        SafeLog.Companion companion2 = SafeLog.Companion;
        String strG = g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            long j5 = 1000;
            String strR = TimeFormatM.getInstance().r(j2 * j5);
            long j6 = j5 * j3;
            LogInfra.Log.v(strG, StringsKt.trimIndent("\n                        parseSegmentedData: \n                        startTime-endTime: " + strR + "-" + TimeFormatM.getInstance().r(j6) + "\n                        timeOffset:" + iE + "  " + TimeFormatM.getInstance().r(j6 - ((iE * 60) * 1000)) + "\n                        ptBytes:" + companion.k(bArr) + "\n                    "));
        }
        IDbBehavior iDbBehavior = this.W;
        if (iDbBehavior != null) {
            iDbBehavior.parseSegmentedData(j2, j3, iE, bArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M(int i2) {
        Handler handler;
        if (i2 != 1001 || (handler = this.G) == null) {
            return;
        }
        handler.post(new FinishRunnable(false));
    }

    private final long N(long j2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j2);
        calendar.set(12, 0);
        calendar.set(13, 0);
        return calendar.getTimeInMillis() / 1000;
    }

    private final void P() {
        U(1001);
        Z();
    }

    private final void R(byte[] bArr) {
        if (bArr[0] == -18) {
            byte b3 = bArr[1];
            if (b3 != 1) {
                if (b3 == 2) {
                    SafeLog.Companion companion = SafeLog.Companion;
                    String strG = g();
                    Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
                    if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                        LogInfra.Log.i(strG, "设备端 chart 数据查询中");
                    }
                    IChartBleConfig iChartBleConfig = this.V;
                    K(1001, iChartBleConfig != null ? iChartBleConfig.readIntervalOvertimeMillis() : 10000L);
                    return;
                }
                return;
            }
            int signedInt = BleUtil.getSignedInt(new byte[]{bArr[2], bArr[3]}, true);
            SafeLog.Companion companion2 = SafeLog.Companion;
            String strG2 = g();
            Intrinsics.checkNotNullExpressionValue(strG2, "<get-TAG>(...)");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.i(strG2, "设备端 chart 数据读取完成,总包数:" + signedInt);
            }
            P();
        }
    }

    private final void S() {
        IChartBleConfig iChartBleConfig = this.V;
        if (iChartBleConfig == null) {
            return;
        }
        Intrinsics.checkNotNull(iChartBleConfig);
        String string = iChartBleConfig.getCharacteristicUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        BaseSkuSubViewModel.sendController$default(this, new ChartPrepareController(string), false, null, null, new Function2() { // from class: com.govee.base_h71xx.chart_v2.b
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ChartReadSkuSubVM.T(this.f76895c, ((Boolean) obj).booleanValue(), (ApiResponse) obj2);
            }
        }, 14, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T(ChartReadSkuSubVM chartReadSkuSubVM, boolean z2, ApiResponse apiResponse) {
        Intrinsics.checkNotNullParameter(apiResponse, "<unused var>");
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = chartReadSkuSubVM.g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        companion.i(strG, "prepareReadData(), 蓝牙准备读取数据指令结果：" + z2 + ", " + Thread.currentThread().getName());
        if (z2) {
            chartReadSkuSubVM.L = true;
            chartReadSkuSubVM.Z();
        } else {
            Handler handler = chartReadSkuSubVM.G;
            if (handler != null) {
                handler.post(chartReadSkuSubVM.new FinishRunnable(false));
            }
        }
        return Unit.f141676a;
    }

    private final void U(int i2) {
        this.X.removeMessages(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object X(kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.chart_v2.ChartReadSkuSubVM.X(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void Z() {
        if (this.V == null) {
            return;
        }
        ChartTimeList chartTimeList = this.M;
        TimeRange timeRangeE = chartTimeList != null ? chartTimeList.e() : null;
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        String strD = timeRangeE != null ? timeRangeE.d() : null;
        companion.i(strG, "----------chart read nextTimeRange: " + strD + ", " + this.G);
        if (timeRangeE == null) {
            Handler handler = this.G;
            if (handler != null) {
                handler.post(new FinishRunnable(true));
                return;
            }
            return;
        }
        this.P = timeRangeE.c();
        this.Q = timeRangeE.a();
        String strG2 = g();
        Intrinsics.checkNotNullExpressionValue(strG2, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strG2, "开始数据传输 = " + TimeFormatM.getInstance().r(timeRangeE.c() * 1000) + " ； 读取截止时间 = " + TimeFormatM.getInstance().r(timeRangeE.a() * 1000));
        }
        IChartBleConfig iChartBleConfig = this.V;
        Intrinsics.checkNotNull(iChartBleConfig);
        String string = iChartBleConfig.getCharacteristicUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        BaseSkuSubViewModel.sendController$default(this, new ChartTimeRangeController(string, timeRangeE.c(), timeRangeE.a()), false, null, null, new Function2() { // from class: com.govee.base_h71xx.chart_v2.a
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ChartReadSkuSubVM.a0(this.f76894c, ((Boolean) obj).booleanValue(), (ApiResponse) obj2);
            }
        }, 14, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a0(ChartReadSkuSubVM chartReadSkuSubVM, boolean z2, ApiResponse apiResponse) {
        Intrinsics.checkNotNullParameter(apiResponse, "<unused var>");
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = chartReadSkuSubVM.g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strG, "蓝牙读取时间段指令发送结果 result = " + z2);
        }
        if (z2) {
            IChartBleConfig iChartBleConfig = chartReadSkuSubVM.V;
            Intrinsics.checkNotNull(iChartBleConfig);
            chartReadSkuSubVM.K(1001, iChartBleConfig.readIntervalOvertimeMillis());
        } else {
            chartReadSkuSubVM.U(1001);
            Handler handler = chartReadSkuSubVM.G;
            if (handler != null) {
                handler.post(chartReadSkuSubVM.new FinishRunnable(false));
            }
        }
        return Unit.f141676a;
    }

    public final boolean O() {
        return this.T;
    }

    public final void Q(@NotNull byte[] bytes, @Nullable String str, @Nullable String str2) {
        Handler handler;
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (isSelfComm(str, str2, bytes)) {
            R(bytes);
            IChartBleConfig iChartBleConfig = this.V;
            K(1001, iChartBleConfig != null ? iChartBleConfig.readIntervalOvertimeMillis() : 10000L);
            if (isChartData(str, str2, bytes) && this.L && (handler = this.G) != null) {
                handler.post(new ReceiveRunnable(this, this.N, this.P, this.Q, bytes));
            }
        }
    }

    public final void V() {
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(strG, "当前进度 all = " + this.S + " ; progress = " + this.R);
        }
        EventDataProgress.sendEventDataProgress(this.S, this.R);
    }

    public final void W(boolean z2) {
        this.T = z2;
    }

    public final void Y(@NotNull IChartBleConfig iChartBleConfig, @NotNull IDbBehavior iDbBehavior, @NotNull Function1<? super Boolean, Unit> listenerChartFinish) {
        Intrinsics.checkNotNullParameter(iChartBleConfig, "iChartBleConfig");
        Intrinsics.checkNotNullParameter(iDbBehavior, "iDbBehavior");
        Intrinsics.checkNotNullParameter(listenerChartFinish, "listenerChartFinish");
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(strG, "-------开始ble读取设备图表数据");
        }
        this.W = iDbBehavior;
        this.V = iChartBleConfig;
        this.B = listenerChartFinish;
        if (this.T) {
            return;
        }
        this.T = true;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new ChartReadSkuSubVM$startReadChartData$2(this, null), 2, null);
    }

    public final void b0() {
        this.R++;
    }

    @Override // com.govee.base_h71xx.sku_base.chart.viewmodel.IChartComm
    public boolean inDataComm() {
        return this.L;
    }

    @Override // com.govee.base_h71xx.sku_base.chart.viewmodel.IChartComm
    public boolean isChartData(@Nullable String str, @Nullable String str2, @Nullable byte[] bArr) {
        IChartBleConfig iChartBleConfig = this.V;
        if (iChartBleConfig != null) {
            return iChartBleConfig.isChartData(str, str2, bArr);
        }
        return false;
    }

    @Override // com.govee.base_h71xx.sku_base.chart.viewmodel.IChartComm
    public boolean isSelfComm(@Nullable String str, @Nullable String str2, @Nullable byte[] bArr) {
        IChartBleConfig iChartBleConfig = this.V;
        if (iChartBleConfig != null) {
            return iChartBleConfig.isSelfComm(str, str2, bArr);
        }
        return false;
    }

    @Override // com.govee.mvvm.base.viewmodel.BaseViewModel, androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        release();
    }

    @Override // com.govee.base_h71xx.sku_base.chart.viewmodel.IChartComm
    public int parsePriority() {
        return 4;
    }

    @Override // com.govee.base_h71xx.sku_base.chart.viewmodel.IChartComm
    public void release() {
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(strG, "-----------chart read view model onCleared");
        }
        IChartBleConfig iChartBleConfig = this.V;
        if (iChartBleConfig != null && v().isConnect(SourceType.BLE)) {
            GMessage gMessageBuildSingleWrite33$default = GMessageBuilder.Companion.buildSingleWrite33$default(GMessageBuilder.f85716q, (byte) 3, new byte[0], null, 4, null);
            gMessageBuildSingleWrite33$default.D(iChartBleConfig.getCharacteristicUUID());
            gMessageBuildSingleWrite33$default.E(iChartBleConfig.getServiceUUID());
            gMessageBuildSingleWrite33$default.K(IReq.SendType.ONLYBLE);
            v().send(gMessageBuildSingleWrite33$default.Y(new ChartReadSkuSubVM$release$2$1(this, null)));
        }
        this.B = null;
        this.L = false;
        this.T = false;
        Handler handler = this.G;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.G = null;
        HandlerThread handlerThread = this.H;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        this.X.removeCallbacksAndMessages(null);
    }

    @Override // com.govee.skubusiness.viewmodel.BaseSkuSubViewModel
    public void z() {
        super.z();
        BaseViewModel.scopeLaunch$default(this, null, new ChartReadSkuSubVM$initObserver$1(this, null), 1, null);
    }
}