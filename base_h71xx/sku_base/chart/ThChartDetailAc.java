package com.govee.base_h71xx.sku_base.chart;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.govee.base2home.BaseRPNetActivity;
import com.govee.base2home.ac.AbsBaseActivity;
import com.govee.base2home.analytics.AnalyticsRecorder;
import com.govee.base2home.analytics.ParamFixedValue;
import com.govee.base2home.analytics.ParamKey;
import com.govee.base2home.main.hint.HintLabel;
import com.govee.base2home.util.Ex4RecordKt;
import com.govee.base2home.util.TimeFormatM;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2newth.ThConsV1;
import com.govee.base2newth.bbq.ConsV1;
import com.govee.base2newth.chart.ChartVisibleConfig;
import com.govee.base2newth.chart.DataGroup;
import com.govee.base2newth.chart.IntervalType;
import com.govee.base2newth.chart.ThDetailSTView;
import com.govee.base2newth.chart.ThTrendChart4Mode;
import com.govee.base2newth.chart.TimeUtil;
import com.govee.base2newth.config.WarnConfig;
import com.govee.base2newth.config.WarnRange;
import com.govee.base2newth.data.EventDataProgress;
import com.govee.base2newth.data.EventDataResult;
import com.govee.base2newth.data.EventSyncOverInBackground;
import com.govee.base2newth.data.IBleOp4DetailResult;
import com.govee.base2newth.data.IServiceDataOp;
import com.govee.base2newth.data.IServiceDataOpResult;
import com.govee.base2newth.data.THMemoryUtil;
import com.govee.base2newth.databinding.H71xxThActivityDeviceDetailBinding;
import com.govee.base2newth.databinding.ThDewPointContainer4modeBinding;
import com.govee.base2newth.databinding.ThVpdContainer4modeBinding;
import com.govee.base2newth.db.DbController;
import com.govee.base2newth.db.DbDataViewMode;
import com.govee.base2newth.db.TemHum;
import com.govee.base2newth.net.IThNet;
import com.govee.base2newth.net.RequestUpdateLatestData;
import com.govee.base_h71xx.sku_base.BaseConsV1;
import com.govee.base_h71xx.sku_base.chart.ChartController4Mode;
import com.govee.base_h71xx.sku_base.chart.ExportDataAcH7xx;
import com.govee.base_h71xx.sku_base.chart.adapter.ChartModeAdapter;
import com.govee.base_h71xx.sku_base.chart.readData.ble.ChartNotifyParser;
import com.govee.base_h71xx.sku_base.chart.viewmodel.Chart4BleViewModel;
import com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH7151;
import com.govee.ble.BleController;
import com.govee.ble.event.BTStatusEvent;
import com.govee.home.R2;
import com.govee.home.account.config.AccountConfig;
import com.govee.ui.R;
import com.govee.ui.component.NotifyHintView;
import com.govee.ui.dialog.HintDialog1;
import com.ihoment.base2app.BaseApplication;
import com.ihoment.base2app.Cache;
import com.ihoment.base2app.ext.ExtKt;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.network.Network;
import com.ihoment.base2app.util.AppUtil;
import com.ihoment.base2app.util.CaughtRunnable;
import com.ihoment.base2app.util.ResUtil;
import com.ihoment.base2app.util.ThreadPoolUtil;
import com.zhy.android.percent.support.PercentLayoutHelper;
import com.zhy.android.percent.support.PercentRelativeLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nThChartDetailAc.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThChartDetailAc.kt\ncom/govee/base_h71xx/sku_base/chart/ThChartDetailAc\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,878:1\n1869#2,2:879\n18#3,4:881\n18#3,4:885\n18#3,4:889\n18#3,4:893\n63#3,4:897\n63#3,4:901\n18#3,4:905\n18#3,4:909\n18#3,4:913\n63#3,4:917\n18#3,4:921\n18#3,4:925\n18#3,4:929\n18#3,4:933\n18#3,4:937\n*S KotlinDebug\n*F\n+ 1 ThChartDetailAc.kt\ncom/govee/base_h71xx/sku_base/chart/ThChartDetailAc\n*L\n172#1:879,2\n337#1:881,4\n340#1:885,4\n452#1:889,4\n479#1:893,4\n493#1:897,4\n505#1:901,4\n512#1:905,4\n516#1:909,4\n520#1:913,4\n526#1:917,4\n563#1:921,4\n609#1:925,4\n612#1:929,4\n614#1:933,4\n219#1:937,4\n*E\n"})
/* loaded from: classes9.dex */
public final class ThChartDetailAc extends BaseRPNetActivity {

    @NotNull
    public static final Companion u1 = new Companion(null);

    /* renamed from: v1, reason: collision with root package name */
    private static final int f78828v1 = 120;

    /* renamed from: w1, reason: collision with root package name */
    private static final float f78829w1 = 0.137f;
    private static final int x1 = 100;
    private static final int y1 = 101;
    private static final int z1 = 102;
    private DbDataViewMode A;
    private H71xxThActivityDeviceDetailBinding B;
    private String G;
    private String H;
    private int L;
    private String M;

    @Nullable
    private String N;
    private int P;
    private int Q;
    private boolean R;
    private boolean S;
    private boolean V;

    @Nullable
    private HandlerThread V0;

    @Nullable
    private IServiceDataOp W;
    private Chart4BleViewModel X;
    private boolean Y;

    @Nullable
    private Handler j1;

    /* renamed from: k0, reason: collision with root package name */
    private ChartController4Mode f78830k0;
    private long k1;
    private long l1;
    private long m1;
    private boolean n1;
    private int o1;
    private int p1;

    /* renamed from: q1, reason: collision with root package name */
    private boolean f78831q1;

    /* renamed from: s1, reason: collision with root package name */
    @NotNull
    private final Handler f78833s1;

    /* renamed from: t1, reason: collision with root package name */
    @NotNull
    private final Runnable f78834t1;

    @NotNull
    private final List<TemHum> T = new ArrayList();

    @Nullable
    private DataGroup Z = DataGroup.hour;

    /* renamed from: r1, reason: collision with root package name */
    private int f78832r1 = 1;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ class WhenMappings {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f78835a;

        static {
            int[] iArr = new int[DataGroup.values().length];
            try {
                iArr[DataGroup.week.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DataGroup.day.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DataGroup.hour.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f78835a = iArr;
        }
    }

    public ThChartDetailAc() {
        final Looper mainLooper = Looper.getMainLooper();
        this.f78833s1 = new Handler(mainLooper) { // from class: com.govee.base_h71xx.sku_base.chart.ThChartDetailAc$mainHandler$1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                this.f78845a.O2(msg.what);
            }
        };
        this.f78834t1 = new ThChartDetailAc$chartRunnable$1(this);
    }

    private final void I2() {
        IServiceDataOp iServiceDataOp = this.W;
        Chart4BleViewModel chart4BleViewModel = null;
        Boolean boolValueOf = iServiceDataOp != null ? Boolean.valueOf(iServiceDataOp.inServicing()) : null;
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "开始加载蓝牙数据， inServicing = " + boolValueOf);
        }
        if (ExtKt.isFalse(boolValueOf)) {
            Chart4BleViewModel chart4BleViewModel2 = this.X;
            if (chart4BleViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bleOp4Detail");
            } else {
                chart4BleViewModel = chart4BleViewModel2;
            }
            chart4BleViewModel.checkBleLoadData();
        }
    }

    private final void J2() {
        if (h1()) {
            return;
        }
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "图表数据准备中 = " + this.R + " ; ");
        }
        if (this.R) {
            return;
        }
        Chart4BleViewModel chart4BleViewModel = this.X;
        if (chart4BleViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bleOp4Detail");
            chart4BleViewModel = null;
        }
        boolean zInBleing = chart4BleViewModel.inBleing();
        String TAG2 = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG2, "蓝牙是否连接 = " + zInBleing);
        }
        IServiceDataOp iServiceDataOp = this.W;
        Intrinsics.checkNotNull(iServiceDataOp);
        boolean zInServicing = iServiceDataOp.inServicing();
        String TAG3 = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG3, "服务器数据是否加载中 = " + zInServicing);
        }
        if (zInBleing || zInServicing) {
            return;
        }
        s3(false);
    }

    private final void K2() {
        if (h1()) {
            return;
        }
        int screenWidth = (int) (AppUtil.getScreenWidth() * 0.137f);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding = this.B;
        if (h71xxThActivityDeviceDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding = null;
        }
        ViewGroup.LayoutParams layoutParams = h71xxThActivityDeviceDetailBinding.f74990w.getLayoutParams();
        Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
        s3(layoutParams.height >= screenWidth);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L2(boolean z2, boolean z5) {
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(TAG, "dataOver() readOver = " + z5);
        }
        this.f78831q1 = false;
        THMemoryUtil.getInstance().i(false);
        IServiceDataOp iServiceDataOp = this.W;
        Intrinsics.checkNotNull(iServiceDataOp);
        iServiceDataOp.uploadData();
        p3();
        AnalyticsRecorder analyticsRecorder = AnalyticsRecorder.getInstance();
        String str = this.G;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sku");
            str = null;
        }
        analyticsRecorder.f("use_count", str, z5 ? ParamFixedValue.G0 : ParamFixedValue.H0);
        if (z5) {
            w3(100);
            ThreadPoolUtil.getThreadPool().execute(new CaughtRunnable() { // from class: com.govee.base_h71xx.sku_base.chart.ThChartDetailAc$dataOver$2
                @Override // com.ihoment.base2app.util.CaughtRunnable
                protected void runSafe() {
                    String str2 = this.f78837c.G;
                    String str3 = null;
                    if (str2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sku");
                        str2 = null;
                    }
                    String str4 = this.f78837c.H;
                    if (str4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("device");
                        str4 = null;
                    }
                    long jQueryValidDataLength = DbController.queryValidDataLength(str2, str4);
                    String str5 = this.f78837c.G;
                    if (str5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sku");
                        str5 = null;
                    }
                    String str6 = this.f78837c.H;
                    if (str6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("device");
                    } else {
                        str3 = str6;
                    }
                    this.f78837c.A1((DbController.queryLastValidTime(str5, str3) > this.f78837c.m1 || jQueryValidDataLength > this.f78837c.l1) ? R.string.hint_fresh_done : R.string.temhum_data_sync_suc_no_new);
                }
            });
        } else if (z2) {
            y1(R.string.h5072_read_ble_data_fail);
        }
    }

    private final void M2() {
        if (this.V) {
            return;
        }
        this.V = true;
        ChartController4Mode chartController4Mode = this.f78830k0;
        if (chartController4Mode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chartOp");
            chartController4Mode = null;
        }
        chartController4Mode.destroy();
        Handler handler = this.j1;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        H1();
        this.f78833s1.removeCallbacksAndMessages(null);
        HandlerThread handlerThread = this.V0;
        Intrinsics.checkNotNull(handlerThread);
        boolean zQuitSafely = handlerThread.quitSafely();
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(TAG, "destroy() quitSafely = " + zQuitSafely);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N2() {
        IServiceDataOp iServiceDataOp = this.W;
        Intrinsics.checkNotNull(iServiceDataOp);
        boolean zInServicing = iServiceDataOp.inServicing();
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "doCheckDataStep() inServicing = " + zInServicing + "  fullFreshShow：" + this.f78831q1);
        }
        if (!this.f78831q1 || zInServicing) {
            return;
        }
        String TAG2 = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG2, "若当前处于蓝牙数据加载中，则提示加载失败");
        }
        L2(false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O2(int i2) {
        switch (i2) {
            case 100:
                x3();
                break;
            case 101:
                J2();
                break;
            case 102:
                I2();
                break;
        }
    }

    private final IntervalType P2(DataGroup dataGroup) {
        IntervalType intervalType = IntervalType.hour_15_min;
        int i2 = WhenMappings.f78835a[dataGroup.ordinal()];
        return i2 != 1 ? i2 != 2 ? intervalType : IntervalType.day_8_hour : IntervalType.week_1_day;
    }

    private final void Q2() {
        Chart4BleViewModel chart4BleViewModel;
        String str;
        String str2;
        String str3;
        Chart4BleViewModel chart4BleViewModel2 = (Chart4BleViewModel) new ViewModelProvider(this).get(Chart4BleViewModel.class);
        this.X = chart4BleViewModel2;
        if (chart4BleViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bleOp4Detail");
            chart4BleViewModel = null;
        } else {
            chart4BleViewModel = chart4BleViewModel2;
        }
        String str4 = this.G;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sku");
            str = null;
        } else {
            str = str4;
        }
        String str5 = this.H;
        if (str5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("device");
            str2 = null;
        } else {
            str2 = str5;
        }
        String str6 = this.M;
        if (str6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bleAddress");
            str3 = null;
        } else {
            str3 = str6;
        }
        chart4BleViewModel.p(str, str2, str3, new IBleOp4DetailResult() { // from class: com.govee.base_h71xx.sku_base.chart.ThChartDetailAc$initBleOp$1
            @Override // com.govee.base2newth.data.IBleOp4DetailResult
            public void bleDisconnect() {
                SafeLog.Companion companion = SafeLog.Companion;
                String str7 = ((AbsBaseActivity) this.f78838a).f26536c;
                Intrinsics.checkNotNullExpressionValue(str7, "access$getTAG$p$s1863107613(...)");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.w(str7, "-------------bleDisconnect");
                }
                THMemoryUtil.getInstance().i(false);
                this.f78838a.N2();
            }

            @Override // com.govee.base2newth.data.IBleOp4DetailResult
            public void bleUnable() {
                SafeLog.Companion companion = SafeLog.Companion;
                String str7 = ((AbsBaseActivity) this.f78838a).f26536c;
                Intrinsics.checkNotNullExpressionValue(str7, "access$getTAG$p$s1863107613(...)");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.w(str7, "-------------bleUnable");
                }
                THMemoryUtil.getInstance().i(false);
                this.f78838a.r3(false);
                this.f78838a.N2();
            }

            @Override // com.govee.base2newth.data.IBleOp4DetailResult
            public void dataLoading() {
                SafeLog.Companion companion = SafeLog.Companion;
                String str7 = ((AbsBaseActivity) this.f78838a).f26536c;
                Intrinsics.checkNotNullExpressionValue(str7, "access$getTAG$p$s1863107613(...)");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.w(str7, "-------------dataLoading");
                }
                this.f78838a.f78833s1.sendEmptyMessage(101);
            }

            @Override // com.govee.base2newth.data.IBleOp4DetailResult
            public void inBleComming() {
                SafeLog.Companion companion = SafeLog.Companion;
                String str7 = ((AbsBaseActivity) this.f78838a).f26536c;
                Intrinsics.checkNotNullExpressionValue(str7, "access$getTAG$p$s1863107613(...)");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.w(str7, "-------------inBleComming");
                }
                this.f78838a.r3(BleController.getInstance().v());
            }

            @Override // com.govee.base2newth.data.IBleOp4DetailResult
            public void infoOver() {
                SafeLog.Companion companion = SafeLog.Companion;
                String str7 = ((AbsBaseActivity) this.f78838a).f26536c;
                Intrinsics.checkNotNullExpressionValue(str7, "access$getTAG$p$s1863107613(...)");
                ThChartDetailAc thChartDetailAc = this.f78838a;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.d(str7, "infoOver() fullFreshShow = " + thChartDetailAc.f78831q1);
                }
                if (this.f78838a.f78831q1) {
                    this.f78838a.f78833s1.sendEmptyMessage(102);
                }
            }

            @Override // com.govee.base2newth.data.IBleOp4DetailResult
            public void showChart() {
                SafeLog.Companion companion = SafeLog.Companion;
                String str7 = ((AbsBaseActivity) this.f78838a).f26536c;
                Intrinsics.checkNotNullExpressionValue(str7, "access$getTAG$p$s1863107613(...)");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.d(str7, " bleOp showChart");
                }
                this.f78838a.L2(false, false);
            }
        }, new IBleOpOver() { // from class: com.govee.base_h71xx.sku_base.chart.ThChartDetailAc$initBleOp$2
            @Override // com.govee.base_h71xx.sku_base.chart.IBleOpOver
            public void bleOpOver() {
                SafeLog.Companion companion = SafeLog.Companion;
                String str7 = ((AbsBaseActivity) this.f78839a).f26536c;
                Intrinsics.checkNotNullExpressionValue(str7, "access$getTAG$p$s1863107613(...)");
                ThChartDetailAc thChartDetailAc = this.f78839a;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.d(str7, "----蓝牙加载结束 fullFreshShow:" + thChartDetailAc.f78831q1);
                }
                THMemoryUtil.getInstance().i(false);
                if (this.f78839a.f78831q1) {
                    this.f78839a.f78833s1.sendEmptyMessage(102);
                }
            }

            @Override // com.govee.base_h71xx.sku_base.chart.IBleOpOver
            public void ignoreBleReadData() {
                SafeLog.Companion companion = SafeLog.Companion;
                String str7 = ((AbsBaseActivity) this.f78839a).f26536c;
                Intrinsics.checkNotNullExpressionValue(str7, "access$getTAG$p$s1863107613(...)");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.d(str7, "ignoreBleReadData");
                }
                THMemoryUtil.getInstance().i(false);
                this.f78839a.N2();
                this.f78839a.f78833s1.sendEmptyMessage(101);
            }
        });
    }

    private final void R2() {
        View viewFindViewById = findViewById(com.govee.base2newth.R.id.dpContainer);
        View viewFindViewById2 = findViewById(com.govee.base2newth.R.id.vpdContainer);
        q3(com.govee.base2newth.R.id.group_hour);
        ChartController4Mode chartController4Mode = this.f78830k0;
        DbDataViewMode dbDataViewMode = null;
        if (chartController4Mode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chartOp");
            chartController4Mode = null;
        }
        chartController4Mode.x(new ChartController4Mode.ChartListener() { // from class: com.govee.base_h71xx.sku_base.chart.ThChartDetailAc$initChart$1
            @Override // com.govee.base_h71xx.sku_base.chart.ChartController4Mode.ChartListener
            public void beScale() {
                this.f78840a.Z = null;
                this.f78840a.q3(-1);
            }

            @Override // com.govee.base_h71xx.sku_base.chart.ChartController4Mode.ChartListener
            public void timeChange(final long j2, final long j3, final IntervalType intervalType) {
                final ThChartDetailAc thChartDetailAc = this.f78840a;
                thChartDetailAc.runOnUiThread(new CaughtRunnable() { // from class: com.govee.base_h71xx.sku_base.chart.ThChartDetailAc$initChart$1$timeChange$1
                    @Override // com.ihoment.base2app.util.CaughtRunnable
                    protected void runSafe() {
                        thChartDetailAc.z3(j2, j3, intervalType);
                    }
                });
            }
        });
        Intrinsics.checkNotNull(viewFindViewById);
        Ext4ViewKt.visibleByBoolean(viewFindViewById, this.f78832r1 == 1);
        Intrinsics.checkNotNull(viewFindViewById2);
        Ext4ViewKt.visibleByBoolean(viewFindViewById2, this.f78832r1 == 1);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding = this.B;
        if (h71xxThActivityDeviceDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding = null;
        }
        ThTrendChart4Mode thTrendChart4Mode = h71xxThActivityDeviceDetailBinding.l1;
        ChartController4Mode chartController4Mode2 = this.f78830k0;
        if (chartController4Mode2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chartOp");
            chartController4Mode2 = null;
        }
        thTrendChart4Mode.setChart(chartController4Mode2);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding2 = this.B;
        if (h71xxThActivityDeviceDetailBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding2 = null;
        }
        ThTrendChart4Mode thTrendChart4Mode2 = h71xxThActivityDeviceDetailBinding2.P;
        ChartController4Mode chartController4Mode3 = this.f78830k0;
        if (chartController4Mode3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chartOp");
            chartController4Mode3 = null;
        }
        thTrendChart4Mode2.setChart(chartController4Mode3);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding3 = this.B;
        if (h71xxThActivityDeviceDetailBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding3 = null;
        }
        ThTrendChart4Mode thTrendChart4Mode3 = h71xxThActivityDeviceDetailBinding3.f74985p.f;
        ChartController4Mode chartController4Mode4 = this.f78830k0;
        if (chartController4Mode4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chartOp");
            chartController4Mode4 = null;
        }
        thTrendChart4Mode3.setChart(chartController4Mode4);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding4 = this.B;
        if (h71xxThActivityDeviceDetailBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding4 = null;
        }
        ThTrendChart4Mode thTrendChart4Mode4 = h71xxThActivityDeviceDetailBinding4.f74988s1.f75241y;
        ChartController4Mode chartController4Mode5 = this.f78830k0;
        if (chartController4Mode5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chartOp");
            chartController4Mode5 = null;
        }
        thTrendChart4Mode4.setChart(chartController4Mode5);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding5 = this.B;
        if (h71xxThActivityDeviceDetailBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding5 = null;
        }
        h71xxThActivityDeviceDetailBinding5.l1.setPointValue(1);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding6 = this.B;
        if (h71xxThActivityDeviceDetailBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding6 = null;
        }
        h71xxThActivityDeviceDetailBinding6.P.setPointValue(1);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding7 = this.B;
        if (h71xxThActivityDeviceDetailBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding7 = null;
        }
        h71xxThActivityDeviceDetailBinding7.f74985p.f.setPointValue(1);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding8 = this.B;
        if (h71xxThActivityDeviceDetailBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding8 = null;
        }
        h71xxThActivityDeviceDetailBinding8.f74988s1.f75241y.setPointValue(2);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding9 = this.B;
        if (h71xxThActivityDeviceDetailBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding9 = null;
        }
        h71xxThActivityDeviceDetailBinding9.l1.s(-2000, 6000);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding10 = this.B;
        if (h71xxThActivityDeviceDetailBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding10 = null;
        }
        h71xxThActivityDeviceDetailBinding10.P.s(0, 10000);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding11 = this.B;
        if (h71xxThActivityDeviceDetailBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding11 = null;
        }
        h71xxThActivityDeviceDetailBinding11.l1.r(this.P);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding12 = this.B;
        if (h71xxThActivityDeviceDetailBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding12 = null;
        }
        h71xxThActivityDeviceDetailBinding12.P.r(this.Q);
        DbDataViewMode dbDataViewMode2 = this.A;
        if (dbDataViewMode2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewMode");
        } else {
            dbDataViewMode = dbDataViewMode2;
        }
        dbDataViewMode.x(this.P, this.Q);
    }

    private final void S2() {
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding = this.B;
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding2 = null;
        if (h71xxThActivityDeviceDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding = null;
        }
        Ext4ViewKt.clickWithTrigger$default(h71xxThActivityDeviceDetailBinding.f74989v, 0L, new Function1() { // from class: com.govee.base_h71xx.sku_base.chart.v
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ThChartDetailAc.T2(this.f78951c, (TextView) obj);
            }
        }, 1, null);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding3 = this.B;
        if (h71xxThActivityDeviceDetailBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding3 = null;
        }
        Ext4ViewKt.clickWithTrigger$default(h71xxThActivityDeviceDetailBinding3.R, 0L, new Function1() { // from class: com.govee.base_h71xx.sku_base.chart.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ThChartDetailAc.U2(this.f79065c, (ImageView) obj);
            }
        }, 1, null);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding4 = this.B;
        if (h71xxThActivityDeviceDetailBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding4 = null;
        }
        Ext4ViewKt.clickWithTrigger$default(h71xxThActivityDeviceDetailBinding4.f74983g, 0L, new Function1() { // from class: com.govee.base_h71xx.sku_base.chart.x
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ThChartDetailAc.V2(this.f79066c, (ImageView) obj);
            }
        }, 1, null);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding5 = this.B;
        if (h71xxThActivityDeviceDetailBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding5 = null;
        }
        Ext4ViewKt.clickWithTrigger$default(h71xxThActivityDeviceDetailBinding5.f74985p.f75184v, 0L, new Function1() { // from class: com.govee.base_h71xx.sku_base.chart.y
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ThChartDetailAc.W2(this.f79067c, (ImageView) obj);
            }
        }, 1, null);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding6 = this.B;
        if (h71xxThActivityDeviceDetailBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding6 = null;
        }
        Ext4ViewKt.clickWithTrigger$default(h71xxThActivityDeviceDetailBinding6.f74988s1.f, 0L, new Function1() { // from class: com.govee.base_h71xx.sku_base.chart.z
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ThChartDetailAc.X2(this.f79068c, (ImageView) obj);
            }
        }, 1, null);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding7 = this.B;
        if (h71xxThActivityDeviceDetailBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding7 = null;
        }
        Ext4ViewKt.clickWithTrigger$default(h71xxThActivityDeviceDetailBinding7.G, 0L, new Function1() { // from class: com.govee.base_h71xx.sku_base.chart.a0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ThChartDetailAc.Y2(this.f78865c, (View) obj);
            }
        }, 1, null);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding8 = this.B;
        if (h71xxThActivityDeviceDetailBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding8 = null;
        }
        Ext4ViewKt.clickWithTrigger$default(h71xxThActivityDeviceDetailBinding8.A, 0L, new Function1() { // from class: com.govee.base_h71xx.sku_base.chart.b0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ThChartDetailAc.Z2(this.f78867c, (View) obj);
            }
        }, 1, null);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding9 = this.B;
        if (h71xxThActivityDeviceDetailBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding9 = null;
        }
        Ext4ViewKt.clickWithTrigger$default(h71xxThActivityDeviceDetailBinding9.B, 0L, new Function1() { // from class: com.govee.base_h71xx.sku_base.chart.c0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ThChartDetailAc.a3(this.f78869c, (View) obj);
            }
        }, 1, null);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding10 = this.B;
        if (h71xxThActivityDeviceDetailBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
        } else {
            h71xxThActivityDeviceDetailBinding2 = h71xxThActivityDeviceDetailBinding10;
        }
        h71xxThActivityDeviceDetailBinding2.m1.setOnSwitchTimeListener(new ThDetailSTView.OnSwitchTimeListener() { // from class: com.govee.base_h71xx.sku_base.chart.t
            @Override // com.govee.base2newth.chart.ThDetailSTView.OnSwitchTimeListener
            public final void onSwitchTime(boolean z2) {
                ThChartDetailAc.b3(this.f78949a, z2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T2(ThChartDetailAc thChartDetailAc, TextView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        ExportDataAcH7xx.Companion companion = ExportDataAcH7xx.Q;
        String str = thChartDetailAc.G;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sku");
            str = null;
        }
        String str3 = thChartDetailAc.H;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("device");
        } else {
            str2 = str3;
        }
        companion.a(thChartDetailAc, str, str2);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U2(ThChartDetailAc thChartDetailAc, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        HintDialog1.showHintDialog1(thChartDetailAc, ResUtil.getString(R.string.h71xx_chart_remind_day21), ResUtil.getString(R.string.hint_done_got_it));
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V2(ThChartDetailAc thChartDetailAc, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        thChartDetailAc.onBackPressed();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W2(ThChartDetailAc thChartDetailAc, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        thChartDetailAc.k3();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X2(ThChartDetailAc thChartDetailAc, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        thChartDetailAc.m3();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y2(ThChartDetailAc thChartDetailAc, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        thChartDetailAc.l3(view);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z2(ThChartDetailAc thChartDetailAc, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        thChartDetailAc.l3(view);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a3(ThChartDetailAc thChartDetailAc, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        thChartDetailAc.l3(view);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b3(ThChartDetailAc thChartDetailAc, boolean z2) {
        ChartController4Mode chartController4Mode = thChartDetailAc.f78830k0;
        if (chartController4Mode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chartOp");
            chartController4Mode = null;
        }
        chartController4Mode.B(z2);
    }

    private final void c3() {
        Intent intent = getIntent();
        this.Q = intent.getIntExtra("intent_ac_hum_cali", 0);
        this.P = intent.getIntExtra("intent_ac_tem_cali", 0);
        String stringExtra = intent.getStringExtra("intent_ac_sku");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.G = stringExtra;
        String stringExtra2 = intent.getStringExtra("intent_ac_key_device");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.H = stringExtra2;
        this.L = intent.getIntExtra(ConsV1.f73401d, 0);
        String stringExtra3 = intent.getStringExtra("intent_ac_key_device_bluetooth_address");
        this.M = stringExtra3 != null ? stringExtra3 : "";
        this.N = intent.getStringExtra("intent_ac_key_device_name");
        this.S = intent.getBooleanExtra("intent_ac_key_unit_type", true);
        this.f78832r1 = intent.getIntExtra(BaseConsV1.f77948v, 1);
    }

    private final void d3() {
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding = this.B;
        if (h71xxThActivityDeviceDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding = null;
        }
        RecyclerView recyclerView = h71xxThActivityDeviceDetailBinding.T;
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding2 = this.B;
        if (h71xxThActivityDeviceDetailBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding2 = null;
        }
        RecyclerView recyclerView2 = h71xxThActivityDeviceDetailBinding2.W;
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding3 = this.B;
        if (h71xxThActivityDeviceDetailBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding3 = null;
        }
        RecyclerView recyclerView3 = h71xxThActivityDeviceDetailBinding3.f74985p.f75185w;
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding4 = this.B;
        if (h71xxThActivityDeviceDetailBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding4 = null;
        }
        ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(recyclerView, recyclerView2, recyclerView3, h71xxThActivityDeviceDetailBinding4.f74988s1.f75236g);
        int size = arrayListArrayListOf.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListArrayListOf.get(i2);
            i2++;
            RecyclerView recyclerView4 = (RecyclerView) obj;
            recyclerView4.setLayoutManager(new LinearLayoutManager(this, 0, false));
            H71xxChartCons h71xxChartCons = H71xxChartCons.f78777a;
            String str = this.G;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sku");
                str = null;
            }
            recyclerView4.setAdapter(new ChartModeAdapter(h71xxChartCons.c(str)));
        }
    }

    private final void e3() {
        DbDataViewMode dbDataViewMode = this.A;
        if (dbDataViewMode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewMode");
            dbDataViewMode = null;
        }
        dbDataViewMode.t().observe(this, new ThChartDetailAc$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.sku_base.chart.s
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ThChartDetailAc.f3(this.f78948c, (List) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f3(ThChartDetailAc thChartDetailAc, List temHums) {
        Intrinsics.checkNotNullParameter(temHums, "temHums");
        if (!temHums.isEmpty()) {
            TemHum temHum = (TemHum) temHums.get(temHums.size() - 1);
            thChartDetailAc.k1 = temHum.getTime();
            thChartDetailAc.u3(temHum);
            thChartDetailAc.f78833s1.sendEmptyMessage(100);
            ChartController4Mode chartController4Mode = thChartDetailAc.f78830k0;
            if (chartController4Mode == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chartOp");
                chartController4Mode = null;
            }
            chartController4Mode.updateRealData(temHums);
        }
        thChartDetailAc.R = false;
        thChartDetailAc.f78833s1.sendEmptyMessage(101);
        return Unit.f141676a;
    }

    private final void h3() {
        this.A = (DbDataViewMode) new ViewModelProvider(this).get(DbDataViewMode.class);
        Lifecycle lifecycle = getLifecycle();
        DbDataViewMode dbDataViewMode = this.A;
        String str = null;
        if (dbDataViewMode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewMode");
            dbDataViewMode = null;
        }
        lifecycle.addObserver(dbDataViewMode);
        THMemoryUtil tHMemoryUtil = THMemoryUtil.getInstance();
        String str2 = this.M;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bleAddress");
            str2 = null;
        }
        tHMemoryUtil.f(str2);
        Q2();
        String str3 = this.G;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sku");
            str3 = null;
        }
        String str4 = this.H;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("device");
        } else {
            str = str4;
        }
        ServiceDataOpH7151 serviceDataOpH7151 = new ServiceDataOpH7151(str3, str, System.currentTimeMillis() - ThConsV1.I);
        this.W = serviceDataOpH7151;
        serviceDataOpH7151.setOpResult(new IServiceDataOpResult() { // from class: com.govee.base_h71xx.sku_base.chart.u
            @Override // com.govee.base2newth.data.IServiceDataOpResult
            public final void loadOver(boolean z2) {
                ThChartDetailAc.i3(this.f78950a, z2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i3(ThChartDetailAc thChartDetailAc, boolean z2) {
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = thChartDetailAc.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "服务器数据加载结束 allOver = " + z2);
        }
        thChartDetailAc.f78833s1.sendEmptyMessage(102);
    }

    private final void j3() {
        ThreadPoolUtil.getThreadPool().execute(new CaughtRunnable() { // from class: com.govee.base_h71xx.sku_base.chart.ThChartDetailAc$loadDataFromService$1
            @Override // com.ihoment.base2app.util.CaughtRunnable
            protected void runSafe() {
                ThChartDetailAc thChartDetailAc = this.f78844c;
                String str = thChartDetailAc.G;
                String str2 = null;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sku");
                    str = null;
                }
                String str3 = this.f78844c.H;
                if (str3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("device");
                    str3 = null;
                }
                thChartDetailAc.l1 = DbController.queryValidDataLength(str, str3);
                ThChartDetailAc thChartDetailAc2 = this.f78844c;
                String str4 = thChartDetailAc2.G;
                if (str4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sku");
                    str4 = null;
                }
                String str5 = this.f78844c.H;
                if (str5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("device");
                } else {
                    str2 = str5;
                }
                thChartDetailAc2.m1 = DbController.queryLastValidTime(str4, str2);
                SafeLog.Companion companion = SafeLog.Companion;
                String str6 = ((AbsBaseActivity) this.f78844c).f26536c;
                Intrinsics.checkNotNullExpressionValue(str6, "access$getTAG$p$s1863107613(...)");
                ThChartDetailAc thChartDetailAc3 = this.f78844c;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.d(str6, "lastValidDataLength = " + thChartDetailAc3.l1 + " ; lastDataTime = " + TimeFormatM.getInstance().E(thChartDetailAc3.m1) + " ");
                }
            }
        });
        IServiceDataOp iServiceDataOp = this.W;
        if (iServiceDataOp != null) {
            iServiceDataOp.loadServiceData();
        }
    }

    private final void k3() {
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding = this.B;
        String str = null;
        if (h71xxThActivityDeviceDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding = null;
        }
        boolean z2 = !h71xxThActivityDeviceDetailBinding.f74985p.f75184v.isSelected();
        ChartVisibleConfig chartVisibleConfig = ChartVisibleConfig.read();
        String str2 = this.G;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sku");
        } else {
            str = str2;
        }
        chartVisibleConfig.setVisible(str, 1, z2);
        n3();
    }

    private final void l3(View view) {
        int id = view.getId();
        ChartController4Mode chartController4Mode = null;
        DataGroup dataGroup = id == com.govee.base2newth.R.id.group_hour ? DataGroup.hour : id == com.govee.base2newth.R.id.group_day ? DataGroup.day : id == com.govee.base2newth.R.id.group_week ? DataGroup.week : null;
        if (dataGroup == null || this.Z == dataGroup) {
            return;
        }
        this.Z = dataGroup;
        q3(id);
        IntervalType intervalTypeP2 = P2(dataGroup);
        ChartController4Mode chartController4Mode2 = this.f78830k0;
        if (chartController4Mode2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chartOp");
        } else {
            chartController4Mode = chartController4Mode2;
        }
        chartController4Mode.setIntervalType(intervalTypeP2);
    }

    private final void m3() {
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding = this.B;
        String str = null;
        if (h71xxThActivityDeviceDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding = null;
        }
        boolean z2 = !h71xxThActivityDeviceDetailBinding.f74988s1.f.isSelected();
        ChartVisibleConfig chartVisibleConfig = ChartVisibleConfig.read();
        String str2 = this.G;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sku");
        } else {
            str = str2;
        }
        chartVisibleConfig.setVisible(str, 2, z2);
        o3();
    }

    private final void n3() {
        ChartVisibleConfig chartVisibleConfig = ChartVisibleConfig.read();
        String str = this.G;
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sku");
            str = null;
        }
        boolean visible = chartVisibleConfig.getVisible(str, 1);
        int i2 = visible ? 0 : 8;
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding2 = this.B;
        if (h71xxThActivityDeviceDetailBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
        } else {
            h71xxThActivityDeviceDetailBinding = h71xxThActivityDeviceDetailBinding2;
        }
        ThDewPointContainer4modeBinding thDewPointContainer4modeBinding = h71xxThActivityDeviceDetailBinding.f74985p;
        thDewPointContainer4modeBinding.f.setVisibility(i2);
        thDewPointContainer4modeBinding.f75187y.setVisibility(i2);
        thDewPointContainer4modeBinding.f75181d.setVisibility(i2);
        thDewPointContainer4modeBinding.f75180c.setVisibility(i2);
        thDewPointContainer4modeBinding.f75184v.setSelected(visible);
        thDewPointContainer4modeBinding.f75183p.setVisibility(!visible ? 0 : 8);
        thDewPointContainer4modeBinding.f75186x.setVisibility(!visible ? 0 : 8);
        thDewPointContainer4modeBinding.f75185w.setVisibility(visible ? 0 : 8);
        thDewPointContainer4modeBinding.f75182g.setVisibility(visible ? 0 : 8);
    }

    private final void o3() {
        ChartVisibleConfig chartVisibleConfig = ChartVisibleConfig.read();
        String str = this.G;
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sku");
            str = null;
        }
        boolean visible = chartVisibleConfig.getVisible(str, 2);
        int i2 = visible ? 0 : 8;
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding2 = this.B;
        if (h71xxThActivityDeviceDetailBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
        } else {
            h71xxThActivityDeviceDetailBinding = h71xxThActivityDeviceDetailBinding2;
        }
        ThVpdContainer4modeBinding thVpdContainer4modeBinding = h71xxThActivityDeviceDetailBinding.f74988s1;
        thVpdContainer4modeBinding.f75241y.setVisibility(i2);
        thVpdContainer4modeBinding.f75240x.setVisibility(i2);
        thVpdContainer4modeBinding.f75238v.setVisibility(i2);
        thVpdContainer4modeBinding.f75237p.setVisibility(i2);
        thVpdContainer4modeBinding.f.setSelected(visible);
        thVpdContainer4modeBinding.f75235d.setVisibility(!visible ? 0 : 8);
        thVpdContainer4modeBinding.f75239w.setVisibility(!visible ? 0 : 8);
        thVpdContainer4modeBinding.f75236g.setVisibility(visible ? 0 : 8);
        thVpdContainer4modeBinding.f75234c.setVisibility(visible ? 0 : 8);
    }

    private final void p3() {
        if (h1()) {
            return;
        }
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "---------showChart");
        }
        Handler handler = this.j1;
        if (handler != null) {
            handler.removeCallbacks(this.f78834t1);
        }
        Handler handler2 = this.j1;
        if (handler2 != null) {
            handler2.postDelayed(this.f78834t1, 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q3(int i2) {
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding = this.B;
        String str = null;
        if (h71xxThActivityDeviceDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding = null;
        }
        TextView textView = h71xxThActivityDeviceDetailBinding.B;
        int i3 = com.govee.base2newth.R.id.group_hour;
        textView.setSelected(i2 == i3);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding2 = this.B;
        if (h71xxThActivityDeviceDetailBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding2 = null;
        }
        TextView textView2 = h71xxThActivityDeviceDetailBinding2.A;
        int i5 = com.govee.base2newth.R.id.group_day;
        textView2.setSelected(i2 == i5);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding3 = this.B;
        if (h71xxThActivityDeviceDetailBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding3 = null;
        }
        TextView textView3 = h71xxThActivityDeviceDetailBinding3.G;
        int i6 = com.govee.base2newth.R.id.group_week;
        textView3.setSelected(i2 == i6);
        String str2 = i2 == i3 ? ParamFixedValue.f27056f1 : i2 == i5 ? ParamFixedValue.f27060g1 : i2 == i6 ? ParamFixedValue.f27063h1 : null;
        if (str2 != null) {
            String str3 = this.G;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sku");
            } else {
                str = str3;
            }
            Ex4RecordKt.recordUseCnt(ParamKey.B0, str + "_" + str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r3(boolean z2) {
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding = this.B;
        if (h71xxThActivityDeviceDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding = null;
        }
        NotifyHintView notifyHint = h71xxThActivityDeviceDetailBinding.S;
        Intrinsics.checkNotNullExpressionValue(notifyHint, "notifyHint");
        Ext4ViewKt.visibleByBoolean(notifyHint, !z2);
    }

    private final void s3(boolean z2) {
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "更ui状态到下拉刷新 = " + z2);
        }
        if (h1()) {
            return;
        }
        THMemoryUtil.getInstance().i(false);
        this.f78831q1 = z2;
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding = this.B;
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding2 = null;
        if (h71xxThActivityDeviceDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding = null;
        }
        ViewGroup.LayoutParams layoutParams = h71xxThActivityDeviceDetailBinding.f74990w.getLayoutParams();
        Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
        if (z2) {
            layoutParams.height = (int) (AppUtil.getScreenWidth() * 0.137f);
        } else {
            layoutParams.height = 0;
        }
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding3 = this.B;
        if (h71xxThActivityDeviceDetailBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
        } else {
            h71xxThActivityDeviceDetailBinding2 = h71xxThActivityDeviceDetailBinding3;
        }
        h71xxThActivityDeviceDetailBinding2.f74990w.setLayoutParams(layoutParams);
        if (!z2) {
            v3();
            this.R = false;
            return;
        }
        j3();
        if (this.Y) {
            return;
        }
        this.Y = true;
        p3();
    }

    private final void t3(int i2) {
        if (h1()) {
            return;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(0, i2 - this.o1);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding = this.B;
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding2 = null;
        if (h71xxThActivityDeviceDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding = null;
        }
        ViewGroup.LayoutParams layoutParams = h71xxThActivityDeviceDetailBinding.f74990w.getLayoutParams();
        Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
        layoutParams.height = iCoerceAtLeast;
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding3 = this.B;
        if (h71xxThActivityDeviceDetailBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
        } else {
            h71xxThActivityDeviceDetailBinding2 = h71xxThActivityDeviceDetailBinding3;
        }
        h71xxThActivityDeviceDetailBinding2.f74990w.setLayoutParams(layoutParams);
    }

    private final void u3(TemHum temHum) {
        if (AccountConfig.read().isHadToken()) {
            String str = temHum.getTem() + "," + temHum.getHum() + "," + temHum.getTime();
            String strCreateTransaction = this.f25754x.createTransaction();
            String str2 = this.G;
            String str3 = null;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sku");
                str2 = null;
            }
            String str4 = this.H;
            if (str4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("device");
            } else {
                str3 = str4;
            }
            RequestUpdateLatestData requestUpdateLatestData = new RequestUpdateLatestData(strCreateTransaction, str2, str3, str);
            ((IThNet) Cache.get(IThNet.class)).updateLatesData(requestUpdateLatestData).enqueue(new Network.IHCallBack(requestUpdateLatestData));
        }
    }

    private final void v3() {
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding = this.B;
        if (h71xxThActivityDeviceDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding = null;
        }
        h71xxThActivityDeviceDetailBinding.f74992y.setText(R.string.fresh_des_loading);
    }

    private final void w3(int i2) {
        String str = i2 + PercentLayoutHelper.PercentLayoutInfo.BASEMODE.PERCENT;
        StringCompanionObject stringCompanionObject = StringCompanionObject.f142101a;
        String string = getString(R.string.h5072_fresh_des_syncing);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str2 = String.format(string, Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding = this.B;
        if (h71xxThActivityDeviceDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding = null;
        }
        h71xxThActivityDeviceDetailBinding.f74992y.setText(str2);
    }

    private final void x3() {
        String str;
        if (h1()) {
            return;
        }
        if (this.k1 > 0) {
            String strR = TimeFormatM.getInstance().r(this.k1);
            StringCompanionObject stringCompanionObject = StringCompanionObject.f142101a;
            String string = ResUtil.getString(R.string.h5072_last_sync_time);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            str = String.format(string, Arrays.copyOf(new Object[]{strR}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            str = "";
        }
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding = this.B;
        if (h71xxThActivityDeviceDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding = null;
        }
        h71xxThActivityDeviceDetailBinding.Z.setText(str);
    }

    private final void y3(boolean z2) {
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding = this.B;
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding2 = null;
        if (h71xxThActivityDeviceDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding = null;
        }
        h71xxThActivityDeviceDetailBinding.l1.q(z2, z2 ? getString(R.string.tem_unit_fah) : getString(R.string.tem_unit_cel));
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding3 = this.B;
        if (h71xxThActivityDeviceDetailBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
        } else {
            h71xxThActivityDeviceDetailBinding2 = h71xxThActivityDeviceDetailBinding3;
        }
        h71xxThActivityDeviceDetailBinding2.f74985p.f.q(z2, z2 ? getString(R.string.tem_unit_fah) : getString(R.string.tem_unit_cel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z3(long j2, long j3, IntervalType intervalType) {
        String strO;
        String strO2;
        if (isDestroyed()) {
            return;
        }
        DataGroup dataGroup = this.Z;
        if (dataGroup != null) {
            long[] jArrCalibration = TimeUtil.calibration(j2, j3, dataGroup);
            long j5 = jArrCalibration[0];
            long j6 = jArrCalibration[1];
            j2 = j5;
            j3 = j6;
        }
        if (IntervalType.year_1_month == intervalType) {
            strO = TimeFormatM.getInstance().E(j2);
            strO2 = TimeFormatM.getInstance().E(j3);
        } else {
            strO = TimeFormatM.getInstance().o(j2);
            strO2 = TimeFormatM.getInstance().o(j3);
        }
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding = this.B;
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding2 = null;
        if (h71xxThActivityDeviceDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding = null;
        }
        h71xxThActivityDeviceDetailBinding.k1.setText(strO);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding3 = this.B;
        if (h71xxThActivityDeviceDetailBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding3 = null;
        }
        h71xxThActivityDeviceDetailBinding3.N.setText(strO);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding4 = this.B;
        if (h71xxThActivityDeviceDetailBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding4 = null;
        }
        h71xxThActivityDeviceDetailBinding4.V0.setText(strO2);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding5 = this.B;
        if (h71xxThActivityDeviceDetailBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding5 = null;
        }
        h71xxThActivityDeviceDetailBinding5.L.setText(strO2);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding6 = this.B;
        if (h71xxThActivityDeviceDetailBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding6 = null;
        }
        h71xxThActivityDeviceDetailBinding6.f74985p.f75181d.setText(strO);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding7 = this.B;
        if (h71xxThActivityDeviceDetailBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding7 = null;
        }
        h71xxThActivityDeviceDetailBinding7.f74988s1.f75240x.setText(strO);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding8 = this.B;
        if (h71xxThActivityDeviceDetailBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding8 = null;
        }
        h71xxThActivityDeviceDetailBinding8.f74985p.f75180c.setText(strO2);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding9 = this.B;
        if (h71xxThActivityDeviceDetailBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
        } else {
            h71xxThActivityDeviceDetailBinding2 = h71xxThActivityDeviceDetailBinding9;
        }
        h71xxThActivityDeviceDetailBinding2.f74988s1.f75237p.setText(strO2);
    }

    @Override // com.govee.base2home.ac.AbsBaseActivity
    public boolean R0(int i2) {
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding = (H71xxThActivityDeviceDetailBinding) DataBindingUtil.setContentView(this, i2);
        this.B = h71xxThActivityDeviceDetailBinding;
        if (h71xxThActivityDeviceDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding = null;
        }
        h71xxThActivityDeviceDetailBinding.setLifecycleOwner(this);
        return true;
    }

    @Override // com.govee.base2home.ac.AbsBaseActivity
    protected int Z0() {
        return com.govee.base_h71xx.R.id.ac_container;
    }

    @Override // com.govee.base2home.ac.AbsBaseActivity
    protected int d1() {
        return com.govee.base2newth.R.layout.h71xx_th_activity_device_detail;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(@NotNull MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.f78831q1 || h1()) {
            return super.dispatchTouchEvent(ev);
        }
        int action = ev.getAction();
        if (action == 0) {
            this.p1 = (int) ev.getRawY();
        } else {
            if (2 == action) {
                H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding = this.B;
                if (h71xxThActivityDeviceDetailBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBind");
                    h71xxThActivityDeviceDetailBinding = null;
                }
                int scrollY = h71xxThActivityDeviceDetailBinding.Y.getScrollY();
                int rawY = (int) ev.getRawY();
                boolean z2 = rawY - this.p1 > 120;
                if (scrollY == 0 && !this.n1 && z2) {
                    this.o1 = rawY;
                    this.n1 = true;
                }
                if (this.n1) {
                    t3(rawY);
                    return true;
                }
            } else if ((1 == action || 3 == action) && this.n1) {
                K2();
                this.n1 = false;
                this.p1 = 0;
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    public final void g3() {
        int i2 = this.f78832r1;
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding = null;
        if (i2 == 2) {
            H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding2 = this.B;
            if (h71xxThActivityDeviceDetailBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBind");
                h71xxThActivityDeviceDetailBinding2 = null;
            }
            PercentRelativeLayout humContainer = h71xxThActivityDeviceDetailBinding2.H;
            Intrinsics.checkNotNullExpressionValue(humContainer, "humContainer");
            Ext4ViewKt.visible(humContainer);
            H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding3 = this.B;
            if (h71xxThActivityDeviceDetailBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBind");
                h71xxThActivityDeviceDetailBinding3 = null;
            }
            PercentRelativeLayout temContainer = h71xxThActivityDeviceDetailBinding3.f74984k0;
            Intrinsics.checkNotNullExpressionValue(temContainer, "temContainer");
            Ext4ViewKt.gone(temContainer);
        } else if (i2 != 3) {
            H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding4 = this.B;
            if (h71xxThActivityDeviceDetailBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBind");
                h71xxThActivityDeviceDetailBinding4 = null;
            }
            PercentRelativeLayout humContainer2 = h71xxThActivityDeviceDetailBinding4.H;
            Intrinsics.checkNotNullExpressionValue(humContainer2, "humContainer");
            Ext4ViewKt.visible(humContainer2);
            H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding5 = this.B;
            if (h71xxThActivityDeviceDetailBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBind");
                h71xxThActivityDeviceDetailBinding5 = null;
            }
            PercentRelativeLayout temContainer2 = h71xxThActivityDeviceDetailBinding5.f74984k0;
            Intrinsics.checkNotNullExpressionValue(temContainer2, "temContainer");
            Ext4ViewKt.visible(temContainer2);
        } else {
            H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding6 = this.B;
            if (h71xxThActivityDeviceDetailBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBind");
                h71xxThActivityDeviceDetailBinding6 = null;
            }
            PercentRelativeLayout humContainer3 = h71xxThActivityDeviceDetailBinding6.H;
            Intrinsics.checkNotNullExpressionValue(humContainer3, "humContainer");
            Ext4ViewKt.gone(humContainer3);
            H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding7 = this.B;
            if (h71xxThActivityDeviceDetailBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBind");
                h71xxThActivityDeviceDetailBinding7 = null;
            }
            PercentRelativeLayout temContainer3 = h71xxThActivityDeviceDetailBinding7.f74984k0;
            Intrinsics.checkNotNullExpressionValue(temContainer3, "temContainer");
            Ext4ViewKt.visible(temContainer3);
        }
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding8 = this.B;
        if (h71xxThActivityDeviceDetailBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding8 = null;
        }
        h71xxThActivityDeviceDetailBinding8.n1.setText(this.N);
        y3(this.S);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding9 = this.B;
        if (h71xxThActivityDeviceDetailBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
        } else {
            h71xxThActivityDeviceDetailBinding = h71xxThActivityDeviceDetailBinding9;
        }
        h71xxThActivityDeviceDetailBinding.S.f(new HintLabel(ResUtil.getString(R.string.h5072_bluetooth_unable_detail_main_des), 1));
        d3();
        S2();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.govee.base2home.ac.AbsBaseActivity
    public boolean h1() {
        return super.h1() || this.V;
    }

    @Override // com.govee.base2home.BaseRPNetActivity
    protected void l2() {
        super.l2();
        s3(true);
        r3(BleController.getInstance().v());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        M2();
        super.onBackPressed();
    }

    @Override // com.govee.base2home.ui.AbsEventActivity, com.govee.base2home.ac.AbsBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f26536c = ChartNotifyParser.f78939b;
        K0(com.govee.base_h71xx.R.id.top_flag, (AppUtil.getScreenWidth() * 61) / 750);
        c3();
        String str = this.G;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sku");
            str = null;
        }
        this.f78830k0 = new ChartController4Mode(this, str, this.L);
        DbController dbController = DbController.f75243b;
        String str3 = this.G;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sku");
            str3 = null;
        }
        String str4 = this.H;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("device");
        } else {
            str2 = str4;
        }
        dbController.e(str3, str2);
        HandlerThread handlerThread = new HandlerThread("AdjustAc");
        this.V0 = handlerThread;
        Intrinsics.checkNotNull(handlerThread);
        handlerThread.start();
        HandlerThread handlerThread2 = this.V0;
        Intrinsics.checkNotNull(handlerThread2);
        this.j1 = new Handler(handlerThread2.getLooper());
        g3();
        h3();
        e3();
        R2();
        n3();
        o3();
        p2();
    }

    @Override // com.govee.base2home.BaseRPNetActivity, com.govee.base2home.AbsNetActivity, com.govee.base2home.ui.AbsEventActivity, com.govee.base2home.ac.AbsBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        M2();
        super.onDestroy();
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onEventBTStatus(@NotNull BTStatusEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        r3(event.a());
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onEventDataProgress(@NotNull EventDataProgress event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int iMax = Math.max(1, event.f74670a);
        int iMin = Math.min(Math.max(0, event.f74671b), iMax);
        int i2 = (iMin * 100) / iMax;
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(TAG, "onEventDataProgress() all = " + iMax + " ; progress = " + iMin + " ; percent = " + i2);
        }
        w3(i2);
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onEventDataResult(@NotNull EventDataResult event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z2 = event.f74672a;
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "onEventDataResult() readOver = " + z2);
        }
        Chart4BleViewModel chart4BleViewModel = this.X;
        if (chart4BleViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bleOp4Detail");
            chart4BleViewModel = null;
        }
        chart4BleViewModel.bleDataOver();
        L2(true, z2);
        if (BaseApplication.getBaseApplication().isInBackground()) {
            String TAG2 = this.f26536c;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(TAG2, "onEventDataResult() 通知后台加载数据完成");
            }
            EventSyncOverInBackground.sendEventSyncOverInBackground();
        }
        if (z2) {
            return;
        }
        String TAG3 = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG3, "--------what_check_fresh_full_showing_type");
        }
        this.f78833s1.sendEmptyMessage(101);
    }

    @Override // com.govee.base2home.BaseRPNetActivity, com.govee.base2home.ac.AbsBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        n3();
        o3();
        r3(BleController.getInstance().v());
        Chart4BleViewModel chart4BleViewModel = this.X;
        DbDataViewMode dbDataViewMode = null;
        if (chart4BleViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bleOp4Detail");
            chart4BleViewModel = null;
        }
        chart4BleViewModel.inComm(true);
        WarnConfig warnConfig = WarnConfig.read();
        String str = this.G;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sku");
            str = null;
        }
        String str2 = this.H;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("device");
            str2 = null;
        }
        WarnRange warnRangeQueryWarningRangeByKey = warnConfig.queryWarningRangeByKey(str, str2);
        if (warnRangeQueryWarningRangeByKey != null) {
            this.Q = warnRangeQueryWarningRangeByKey.f74548h;
            this.P = warnRangeQueryWarningRangeByKey.f74545d;
            H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding = this.B;
            if (h71xxThActivityDeviceDetailBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBind");
                h71xxThActivityDeviceDetailBinding = null;
            }
            h71xxThActivityDeviceDetailBinding.l1.s(warnRangeQueryWarningRangeByKey.f74542a, warnRangeQueryWarningRangeByKey.f74543b);
            H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding2 = this.B;
            if (h71xxThActivityDeviceDetailBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBind");
                h71xxThActivityDeviceDetailBinding2 = null;
            }
            h71xxThActivityDeviceDetailBinding2.P.s(warnRangeQueryWarningRangeByKey.f74546e, warnRangeQueryWarningRangeByKey.f);
        } else {
            H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding3 = this.B;
            if (h71xxThActivityDeviceDetailBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBind");
                h71xxThActivityDeviceDetailBinding3 = null;
            }
            h71xxThActivityDeviceDetailBinding3.l1.s(0, R2.layout.ET);
        }
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding4 = this.B;
        if (h71xxThActivityDeviceDetailBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding4 = null;
        }
        h71xxThActivityDeviceDetailBinding4.l1.r(this.P);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding5 = this.B;
        if (h71xxThActivityDeviceDetailBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding5 = null;
        }
        h71xxThActivityDeviceDetailBinding5.P.r(this.Q);
        DbDataViewMode dbDataViewMode2 = this.A;
        if (dbDataViewMode2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewMode");
        } else {
            dbDataViewMode = dbDataViewMode2;
        }
        dbDataViewMode.x(this.P, this.Q);
    }

    @Override // com.govee.base2home.ac.AbsBaseActivity
    protected boolean w1() {
        return false;
    }
}