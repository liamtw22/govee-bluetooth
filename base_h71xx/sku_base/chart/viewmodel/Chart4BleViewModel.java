package com.govee.base_h71xx.sku_base.chart.viewmodel;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.lifecycle.Observer;
import com.govee.base2newth.data.DataConfig;
import com.govee.base2newth.data.IBleOp4DetailResult;
import com.govee.base2newth.data.THMemoryUtil;
import com.govee.base_h71xx.base.vm.BaseViewModel71xx;
import com.govee.base_h71xx.sku_base.chart.H71xxChartCons;
import com.govee.base_h71xx.sku_base.chart.IBleOp4Chart;
import com.govee.base_h71xx.sku_base.chart.IBleOpOver;
import com.govee.base_h71xx.sku_base.chart.event.ChartReadReqEvent;
import com.govee.base_h71xx.sku_base.chart.readData.ble.ChartNotifyParser;
import com.govee.base_h71xx.sku_base.constant.BusKey;
import com.govee.ble.BleController;
import com.ihoment.base2app.ext.ExtKt;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.CaughtRunnable;
import com.ihoment.base2app.util.ThreadPoolUtil;
import com.liveeventbus.LiveEventBus;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nChart4BleViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Chart4BleViewModel.kt\ncom/govee/base_h71xx/sku_base/chart/viewmodel/Chart4BleViewModel\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,195:1\n32#2,4:196\n70#2,4:200\n18#2,4:204\n70#2,4:208\n32#2,4:212\n63#2,4:216\n18#2,4:220\n18#2,4:224\n18#2,4:228\n18#2,4:232\n32#2,4:236\n*S KotlinDebug\n*F\n+ 1 Chart4BleViewModel.kt\ncom/govee/base_h71xx/sku_base/chart/viewmodel/Chart4BleViewModel\n*L\n72#1:196,4\n114#1:200,4\n126#1:204,4\n130#1:208,4\n148#1:212,4\n157#1:216,4\n162#1:220,4\n169#1:224,4\n176#1:228,4\n183#1:232,4\n48#1:236,4\n*E\n"})
/* loaded from: classes9.dex */
public final class Chart4BleViewModel extends BaseViewModel71xx implements IBleOp4Chart {
    private String A;
    private String B;
    private boolean G;

    @Nullable
    private IBleOp4DetailResult H;

    @Nullable
    private IBleOpOver L;

    @NotNull
    private final Handler P;

    /* renamed from: z, reason: collision with root package name */
    private String f78966z;

    /* renamed from: g, reason: collision with root package name */
    private final int f78960g = 1000;

    /* renamed from: p, reason: collision with root package name */
    private final int f78961p = -1;

    /* renamed from: v, reason: collision with root package name */
    private final int f78962v = 2;

    /* renamed from: w, reason: collision with root package name */
    private final int f78963w = 3;

    /* renamed from: x, reason: collision with root package name */
    private final int f78964x = 5;

    /* renamed from: y, reason: collision with root package name */
    private final int f78965y = 6;
    private int M = -1;

    @NotNull
    private final Lazy N = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sku_base.chart.viewmodel.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Chart4BleViewModel.k(this.f79049c);
        }
    });

    public Chart4BleViewModel() {
        final Looper mainLooper = Looper.getMainLooper();
        this.P = new Handler(mainLooper) { // from class: com.govee.base_h71xx.sku_base.chart.viewmodel.Chart4BleViewModel$handler$1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                this.f78968a.m(msg.what);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observer k(final Chart4BleViewModel chart4BleViewModel) {
        return new Observer() { // from class: com.govee.base_h71xx.sku_base.chart.viewmodel.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                Chart4BleViewModel.l(this.f79048c, ((Boolean) obj).booleanValue());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(Chart4BleViewModel chart4BleViewModel, boolean z2) {
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = chart4BleViewModel.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(TAG, "蓝牙连接状态刷新connectBle：" + ExtKt.isTrue(z2) + "  step:" + chart4BleViewModel.M);
        }
        if (ExtKt.isFalse(Boolean.valueOf(z2))) {
            int i2 = chart4BleViewModel.M;
            int i3 = chart4BleViewModel.f78962v;
            if (i2 != i3) {
                chart4BleViewModel.r(i3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(int i2) {
        if (i2 == this.f78960g) {
            int i3 = this.M;
            if (i3 == this.f78962v) {
                IBleOp4DetailResult iBleOp4DetailResult = this.H;
                if (iBleOp4DetailResult != null) {
                    iBleOp4DetailResult.bleDisconnect();
                    return;
                }
                return;
            }
            if (i3 == this.f78963w) {
                IBleOp4DetailResult iBleOp4DetailResult2 = this.H;
                if (iBleOp4DetailResult2 != null) {
                    iBleOp4DetailResult2.bleUnable();
                    return;
                }
                return;
            }
            if (i3 == this.f78964x) {
                IBleOp4DetailResult iBleOp4DetailResult3 = this.H;
                if (iBleOp4DetailResult3 != null) {
                    iBleOp4DetailResult3.infoOver();
                    return;
                }
                return;
            }
            if (i3 == this.f78965y) {
                IBleOp4DetailResult iBleOp4DetailResult4 = this.H;
                if (iBleOp4DetailResult4 != null) {
                    iBleOp4DetailResult4.dataLoading();
                    return;
                }
                return;
            }
            IBleOp4DetailResult iBleOp4DetailResult5 = this.H;
            if (iBleOp4DetailResult5 != null) {
                iBleOp4DetailResult5.inBleComming();
            }
        }
    }

    private final Observer<Boolean> n() {
        return (Observer) this.N.getValue();
    }

    private final void o() {
        LiveEventBus.get(BusKey.f79072d).l(n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q() {
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(TAG, "---------启动蓝牙读数据");
        }
        THMemoryUtil.getInstance().i(true);
        DataConfig dataConfig = DataConfig.read();
        String str = this.f78966z;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sku");
            str = null;
        }
        String str3 = this.A;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("device");
            str3 = null;
        }
        long lastDataClearTime = dataConfig.getLastDataClearTime(str, str3);
        if (lastDataClearTime >= System.currentTimeMillis()) {
            lastDataClearTime = -1;
        }
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(H71xxChartCons.f78778b, "第一步，准备读取数据");
        }
        String str4 = this.f78966z;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sku");
            str4 = null;
        }
        String str5 = this.A;
        if (str5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("device");
        } else {
            str2 = str5;
        }
        new ChartReadReqEvent(str4, str2, lastDataClearTime).h();
    }

    private final void r(int i2) {
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "更新步骤step = " + i2);
        }
        this.M = i2;
        this.P.sendEmptyMessage(this.f78960g);
    }

    @Override // com.govee.base_h71xx.sku_base.chart.IBleOp4Chart
    public void bleDataOver() {
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "bleDataOver() step = " + this.M);
        }
        if (this.M == this.f78965y) {
            this.M = this.f78964x;
        }
    }

    @Override // com.govee.base_h71xx.sku_base.chart.IBleOp4Chart
    public void checkBleLoadData() {
        boolean zW = BleController.getInstance().w();
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "加载设备数据 step = " + this.M + " ; inComm = " + this.G + " ; connected = " + zW);
        }
        if (!zW) {
            IBleOpOver iBleOpOver = this.L;
            if (iBleOpOver != null) {
                iBleOpOver.ignoreBleReadData();
                return;
            }
            return;
        }
        int i2 = this.M;
        int i3 = this.f78965y;
        if (i2 != i3) {
            r(i3);
            ThreadPoolUtil.getThreadPool().execute(new CaughtRunnable() { // from class: com.govee.base_h71xx.sku_base.chart.viewmodel.Chart4BleViewModel.checkBleLoadData.3
                @Override // com.ihoment.base2app.util.CaughtRunnable
                protected void runSafe() {
                    Chart4BleViewModel.this.q();
                }
            });
            return;
        }
        String TAG2 = this.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.e(TAG2, "当前正处于数据加载中....");
        }
    }

    @Override // com.govee.base_h71xx.sku_base.chart.IBleOp4Chart
    public boolean inBleing() {
        int i2;
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "inBleing() step = " + this.M);
        }
        return (!this.G || (i2 = this.M) == this.f78962v || i2 == this.f78963w || i2 == this.f78964x || i2 == this.f78961p) ? false : true;
    }

    @Override // com.govee.base_h71xx.sku_base.chart.IBleOp4Chart
    public void inComm(boolean z2) {
        IBleOpOver iBleOpOver;
        this.G = z2;
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.e(TAG, "inComm蓝牙未连接，刷新结束状态， step = " + this.M + " canComm:" + z2);
        }
        if (z2 || (iBleOpOver = this.L) == null) {
            return;
        }
        iBleOpOver.bleOpOver();
    }

    @Override // com.govee.base2home.BaseViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        e();
        LiveEventBus.get(BusKey.f79072d).f(n());
        this.H = null;
        this.L = null;
    }

    public final void p(@NotNull String sku, @NotNull String device, @NotNull String bleAddress, @NotNull IBleOp4DetailResult op4DetailResult, @NotNull IBleOpOver iBleOpOver) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(bleAddress, "bleAddress");
        Intrinsics.checkNotNullParameter(op4DetailResult, "op4DetailResult");
        Intrinsics.checkNotNullParameter(iBleOpOver, "iBleOpOver");
        this.f78966z = sku;
        this.A = device;
        this.B = bleAddress;
        this.L = iBleOpOver;
        this.H = op4DetailResult;
        this.f25844c = ChartNotifyParser.f78939b;
        b();
        o();
        boolean zW = BleController.getInstance().w();
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(TAG, "初始化chart vm, 蓝牙是否已连接：" + ExtKt.isTrue(zW));
        }
        inComm(ExtKt.isTrue(zW));
    }

    public final void s() {
        this.M = this.f78965y;
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "更新步骤step = " + this.M);
        }
        this.P.sendEmptyMessage(this.f78960g);
    }
}