package com.govee.base_h71xx.sku_base.air_chart;

import android.content.Context;
import android.content.Intent;
import android.icu.util.Calendar;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.govee.base2home.BaseRPNetActivity;
import com.govee.base2home.analytics.AnalyticsRecorder;
import com.govee.base2home.analytics.ParamFixedValue;
import com.govee.base2home.analytics.ParamKey;
import com.govee.base2home.event.NameUpdateEvent;
import com.govee.base2home.util.Ex4RecordKt;
import com.govee.base2home.util.TimeFormatM;
import com.govee.base2kt.ext.Ext4NumberKt;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2kt.ext.KtExtKt;
import com.govee.base2light.pact.BleIotInfo;
import com.govee.base2light.widget.HeadBarLayout;
import com.govee.base2newth.ThConsV1;
import com.govee.base2newth.bbq.ConsV1;
import com.govee.base2newth.chart.DataGroup;
import com.govee.base2newth.chart.IntervalType;
import com.govee.base2newth.chart.TimeUtil;
import com.govee.base2newth.data.DataConfig;
import com.govee.base2newth.data.EventDataProgress;
import com.govee.base2newth.data.EventDataResult;
import com.govee.base2newth.data.EventSyncOverInBackground;
import com.govee.base2newth.data.IBleOp4DetailResult;
import com.govee.base2newth.data.IServiceDataOp;
import com.govee.base2newth.data.IServiceDataOpResult;
import com.govee.base2newth.data.THMemoryUtil;
import com.govee.base2newth.db.DbDataViewMode;
import com.govee.base2newth.db.TemHum;
import com.govee.base2newth.net.IThNet;
import com.govee.base2newth.net.RequestUpdateLatestData;
import com.govee.base_h71xx.databinding.H71xxActivityAirChartsBinding;
import com.govee.base_h71xx.sku_base.BaseConsV1;
import com.govee.base_h71xx.sku_base.adjust.component.ServiceChartDataConfig;
import com.govee.base_h71xx.sku_base.air_chart.ChartController4PmMode;
import com.govee.base_h71xx.sku_base.chart.H71xxChartCons;
import com.govee.base_h71xx.sku_base.chart.IBleOpOver;
import com.govee.base_h71xx.sku_base.chart.adapter.ChartModeAdapter;
import com.govee.base_h71xx.sku_base.chart.bean.SensorBean;
import com.govee.base_h71xx.sku_base.chart.event.ChartReadReqEvent;
import com.govee.base_h71xx.sku_base.chart.event.ReportChartReqEvent;
import com.govee.base_h71xx.sku_base.chart.viewmodel.Chart4BleViewModel;
import com.govee.base_h71xx.sku_base.chart.viewmodel.H71xxChartViewModel;
import com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xx;
import com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xxNew;
import com.govee.base_h71xx.utils.RecordUtilsKt;
import com.govee.ble.event.BTStatusEvent;
import com.govee.db.table.H7129ChartViewInfo;
import com.govee.db.table.H71xxModeChartTable;
import com.govee.home.account.config.AccountConfig;
import com.govee.mvvm.ScopeConfigKt;
import com.govee.ui.R;
import com.govee.ui.component.refresh.header.ClassicsProgressHeader;
import com.govee.ui.dialog.ConfirmDialogV5;
import com.ihoment.base2app.BaseApplication;
import com.ihoment.base2app.Cache;
import com.ihoment.base2app.ext.ExtKt;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.infra.SharedPreManager;
import com.ihoment.base2app.network.ErrorResponse;
import com.ihoment.base2app.network.Network;
import com.ihoment.base2app.util.AppUtil;
import com.ihoment.base2app.util.CaughtRunnable;
import com.ihoment.base2app.util.ResUtil;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.zhy.android.percent.support.PercentLayoutHelper;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import me.jessyan.autosize.utils.ScreenUtils;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nAirChartsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AirChartsActivity.kt\ncom/govee/base_h71xx/sku_base/air_chart/AirChartsActivity\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1196:1\n18#2,4:1197\n18#2,4:1201\n18#2,4:1205\n18#2,4:1209\n18#2,4:1238\n18#2,4:1242\n18#2,4:1249\n18#2,4:1272\n18#2,4:1276\n18#2,4:1283\n18#2,4:1306\n18#2,4:1320\n18#2,4:1324\n18#2,4:1328\n18#2,4:1332\n18#2,4:1336\n32#2,4:1340\n63#2,4:1344\n63#2,4:1348\n18#2,4:1352\n18#2,4:1356\n18#2,4:1360\n18#2,4:1364\n18#2,4:1368\n18#2,4:1372\n18#2,4:1376\n18#2,4:1380\n18#2,4:1384\n18#2,4:1394\n63#2,4:1398\n18#2,4:1402\n18#2,4:1409\n1878#3,3:1213\n774#3:1216\n865#3,2:1217\n1491#3:1219\n1516#3,3:1220\n1519#3,3:1230\n1068#3:1235\n1011#3,2:1236\n774#3:1246\n865#3,2:1247\n1491#3:1253\n1516#3,3:1254\n1519#3,3:1264\n1068#3:1269\n1011#3,2:1270\n774#3:1280\n865#3,2:1281\n1491#3:1287\n1516#3,3:1288\n1519#3,3:1298\n1068#3:1303\n1011#3,2:1304\n774#3:1310\n865#3,2:1311\n774#3:1313\n865#3,2:1314\n1878#3,2:1316\n1880#3:1319\n774#3:1388\n865#3,2:1389\n774#3:1391\n865#3,2:1392\n774#3:1406\n865#3,2:1407\n543#3,6:1413\n384#4,7:1223\n384#4,7:1257\n384#4,7:1291\n216#5,2:1233\n216#5,2:1267\n216#5,2:1301\n1#6:1318\n*S KotlinDebug\n*F\n+ 1 AirChartsActivity.kt\ncom/govee/base_h71xx/sku_base/air_chart/AirChartsActivity\n*L\n211#1:1197,4\n212#1:1201,4\n214#1:1205,4\n218#1:1209,4\n307#1:1238,4\n312#1:1242,4\n321#1:1249,4\n347#1:1272,4\n352#1:1276,4\n361#1:1283,4\n387#1:1306,4\n656#1:1320,4\n659#1:1324,4\n665#1:1328,4\n668#1:1332,4\n687#1:1336,4\n698#1:1340,4\n720#1:1344,4\n732#1:1348,4\n741#1:1352,4\n749#1:1356,4\n753#1:1360,4\n757#1:1364,4\n763#1:1368,4\n813#1:1372,4\n822#1:1376,4\n824#1:1380,4\n969#1:1384,4\n226#1:1394,4\n240#1:1398,4\n513#1:1402,4\n1011#1:1409,4\n259#1:1213,3\n280#1:1216\n280#1:1217,2\n288#1:1219\n288#1:1220,3\n288#1:1230,3\n301#1:1235\n306#1:1236,2\n317#1:1246\n317#1:1247,2\n328#1:1253\n328#1:1254,3\n328#1:1264,3\n341#1:1269\n346#1:1270,2\n357#1:1280\n357#1:1281,2\n368#1:1287\n368#1:1288,3\n368#1:1298,3\n381#1:1303\n386#1:1304,2\n395#1:1310\n395#1:1311,2\n397#1:1313\n397#1:1314,2\n398#1:1316,2\n398#1:1319\n1110#1:1388\n1110#1:1389,2\n225#1:1391\n225#1:1392,2\n518#1:1406\n518#1:1407,2\n1080#1:1413,6\n288#1:1223,7\n328#1:1257,7\n368#1:1291,7\n289#1:1233,2\n329#1:1267,2\n369#1:1301,2\n*E\n"})
/* loaded from: classes9.dex */
public final class AirChartsActivity extends BaseRPNetActivity {

    @NotNull
    private static final String G1 = "test_chart";
    private static final int H1 = 120;
    private static final float I1 = 0.137f;
    private static final int J1 = 100;
    private static final int K1 = 101;
    private static final int L1 = 102;

    @NotNull
    private static final String N1 = "common_air_chart";

    @NotNull
    private static final String O1 = "show_guide";

    @NotNull
    private static final String P1 = "show_item_type";
    private static long Q1;
    private DbDataViewMode A;

    @NotNull
    private final Handler A1;
    private H71xxActivityAirChartsBinding B;
    private boolean B1;
    private boolean C1;

    @NotNull
    private final Runnable D1;

    @NotNull
    private final Lazy E1;
    private boolean Q;
    private boolean S;

    @Nullable
    private IServiceDataOp T;
    private Chart4BleViewModel V;

    @Nullable
    private HandlerThread V0;
    private H71xxChartViewModel W;
    private boolean X;

    @Nullable
    private DataGroup Y;
    private int Z;

    @Nullable
    private Handler j1;

    /* renamed from: k0, reason: collision with root package name */
    private ChartController4PmMode f78419k0;
    private long k1;
    private long l1;
    private long m1;
    private boolean o1;
    private int p1;

    /* renamed from: q1, reason: collision with root package name */
    private int f78420q1;

    /* renamed from: r1, reason: collision with root package name */
    private boolean f78421r1;
    private boolean x1;
    private long z1;

    @NotNull
    public static final Companion F1 = new Companion(null);
    private static int M1 = 60000;

    @NotNull
    private final Lazy G = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sku_base.air_chart.f
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AirChartsActivity.t3(this.f78519c);
        }
    });

    @NotNull
    private final Lazy H = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sku_base.air_chart.g
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AirChartsActivity.Z3(this.f78520c);
        }
    });

    @NotNull
    private final Lazy L = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sku_base.air_chart.h
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AirChartsActivity.b3(this.f78521c);
        }
    });

    @NotNull
    private final Lazy M = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sku_base.air_chart.i
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(AirChartsActivity.s3(this.f78522c));
        }
    });

    @NotNull
    private final Lazy N = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sku_base.air_chart.j
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AirChartsActivity.T2(this.f78523c);
        }
    });

    @NotNull
    private final Lazy P = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sku_base.air_chart.k
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AirChartsActivity.a3(this.f78524c);
        }
    });

    @NotNull
    private final List<H71xxModeChartTable> R = new ArrayList();
    private int n1 = 1;

    /* renamed from: s1, reason: collision with root package name */
    @NotNull
    private CopyOnWriteArrayList<H7129ChartViewInfo> f78422s1 = new CopyOnWriteArrayList<>();

    /* renamed from: t1, reason: collision with root package name */
    @NotNull
    private CopyOnWriteArrayList<H7129ChartViewInfo> f78423t1 = new CopyOnWriteArrayList<>();

    @NotNull
    private CopyOnWriteArrayList<H7129ChartViewInfo> u1 = new CopyOnWriteArrayList<>();

    /* renamed from: v1, reason: collision with root package name */
    @NotNull
    private final Lazy f78424v1 = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sku_base.air_chart.m
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AirChartsActivity.W3(this.f78526c);
        }
    });

    /* renamed from: w1, reason: collision with root package name */
    private boolean f78425w1 = true;
    private boolean y1 = true;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull Context context, @NotNull BleIotInfo info) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(info, "info");
            Intent intent = new Intent(context, (Class<?>) AirChartsActivity.class);
            intent.putExtra(ConsV1.f73400c, info);
            context.startActivity(intent);
            AnalyticsRecorder.getInstance().g(info.sku, ParamFixedValue.pc);
        }

        public final int b() {
            return AirChartsActivity.M1;
        }

        public final long c() {
            return AirChartsActivity.Q1;
        }

        public final void d(int i2) {
            AirChartsActivity.M1 = i2;
        }

        public final void e(long j2) {
            AirChartsActivity.Q1 = j2;
        }

        private Companion() {
        }
    }

    public /* synthetic */ class WhenMappings {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f78426a;

        static {
            int[] iArr = new int[DataGroup.values().length];
            try {
                iArr[DataGroup.year.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DataGroup.month.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DataGroup.week.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DataGroup.day.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DataGroup.hour.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f78426a = iArr;
        }
    }

    public AirChartsActivity() {
        final Looper mainLooper = Looper.getMainLooper();
        this.A1 = new Handler(mainLooper) { // from class: com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity$mainHandler$1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                this.f78434a.d3(msg.what);
            }
        };
        this.D1 = new AirChartsActivity$chartRunnable$1(this);
        this.E1 = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sku_base.air_chart.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AirChartsActivity.V3(this.f78527c);
            }
        });
    }

    private final void A3() {
        H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding = this.B;
        if (h71xxActivityAirChartsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxActivityAirChartsBinding = null;
        }
        h71xxActivityAirChartsBinding.P.setLayoutManager(new LinearLayoutManager(this, 0, false));
        RecyclerView recyclerView = h71xxActivityAirChartsBinding.P;
        H71xxChartCons h71xxChartCons = H71xxChartCons.f78777a;
        recyclerView.setAdapter(new ChartModeAdapter(h71xxChartCons.d(i3())));
        h71xxActivityAirChartsBinding.Q.setLayoutManager(new LinearLayoutManager(this, 0, false));
        h71xxActivityAirChartsBinding.Q.setAdapter(new ChartModeAdapter(h71xxChartCons.e(i3())));
    }

    private final void B3() {
        DbDataViewMode dbDataViewMode = this.A;
        if (dbDataViewMode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewMode");
            dbDataViewMode = null;
        }
        dbDataViewMode.t().observe(this, new AirChartsActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.sku_base.air_chart.u
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AirChartsActivity.C3(this.f78531c, (List) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C3(AirChartsActivity airChartsActivity, List temHums) {
        ChartController4PmMode chartController4PmMode;
        Intrinsics.checkNotNullParameter(temHums, "temHums");
        ArrayList arrayList = new ArrayList();
        for (Object obj : temHums) {
            if (((TemHum) obj).getPm25() >= 0) {
                arrayList.add(obj);
            }
        }
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(H71xxChartCons.f78778b, "接收到数据更新的监听：temHums size=" + temHums.size());
        }
        if (!temHums.isEmpty()) {
            TemHum temHum = (TemHum) temHums.get(temHums.size() - 1);
            airChartsActivity.k1 = temHum.getTime();
            airChartsActivity.g4(temHum);
            airChartsActivity.A1.sendEmptyMessage(100);
            long time = ((TemHum) CollectionsKt.first(temHums)).getTime();
            new ArrayMap();
            ArrayMap<Long, SensorBean> arrayMapD4 = airChartsActivity.d4(temHums);
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.i(H71xxChartCons.f78778b, "---------------->获取数据刷新UI 3");
            }
            ChartController4PmMode chartController4PmMode2 = airChartsActivity.f78419k0;
            if (chartController4PmMode2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chartOp");
                chartController4PmMode = null;
            } else {
                chartController4PmMode = chartController4PmMode2;
            }
            chartController4PmMode.updateRealData(arrayMapD4, time, airChartsActivity.l3());
            ScopeConfigKt.globalLaunch(Dispatchers.getIO(), new AirChartsActivity$initObserver$1$4(airChartsActivity, temHums, null));
        }
        airChartsActivity.A1.sendEmptyMessage(101);
        return Unit.f141676a;
    }

    private final void D3() {
        DataGroup dataGroup;
        int i2 = SharedPreManager.getInstance().getInt(N1, P1 + i3(), 0);
        H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding = null;
        if (i2 == 1) {
            H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding2 = this.B;
            if (h71xxActivityAirChartsBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBind");
            } else {
                h71xxActivityAirChartsBinding = h71xxActivityAirChartsBinding2;
            }
            TextView tvNear7Day = h71xxActivityAirChartsBinding.f76929k0;
            Intrinsics.checkNotNullExpressionValue(tvNear7Day, "tvNear7Day");
            T3(tvNear7Day);
            dataGroup = DataGroup.week;
        } else if (i2 != 2) {
            H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding3 = this.B;
            if (h71xxActivityAirChartsBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBind");
            } else {
                h71xxActivityAirChartsBinding = h71xxActivityAirChartsBinding3;
            }
            TextView tvCurDay = h71xxActivityAirChartsBinding.W;
            Intrinsics.checkNotNullExpressionValue(tvCurDay, "tvCurDay");
            T3(tvCurDay);
            dataGroup = DataGroup.day;
        } else {
            H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding4 = this.B;
            if (h71xxActivityAirChartsBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBind");
            } else {
                h71xxActivityAirChartsBinding = h71xxActivityAirChartsBinding4;
            }
            TextView tvNear30Day = h71xxActivityAirChartsBinding.Z;
            Intrinsics.checkNotNullExpressionValue(tvNear30Day, "tvNear30Day");
            T3(tvNear30Day);
            dataGroup = DataGroup.month;
        }
        this.Y = dataGroup;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F3(AirChartsActivity airChartsActivity, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        String strQ3 = airChartsActivity.q3();
        Intrinsics.checkNotNullExpressionValue(strQ3, "<get-sku>(...)");
        Ex4RecordKt.recordUseCnt(strQ3, ParamKey.Nb);
        ConfirmDialogV5.showConfirmDialog(airChartsActivity, ResUtil.getString(R.string.b2light_hint_title), ResUtil.getString(R.string.h7129_air_chart_level_hint), ResUtil.getString(R.string.dbgw_i_know), new ConfirmDialogV5.DoneListener() { // from class: com.govee.base_h71xx.sku_base.air_chart.t
            @Override // com.govee.ui.dialog.ConfirmDialogV5.DoneListener
            public final void doDone() {
                AirChartsActivity.G3();
            }
        });
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G3() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H3(H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding) {
        h71xxActivityAirChartsBinding.A.getLocationOnScreen(new int[2]);
        float dp = r0[1] - Ext4NumberKt.getDp(2.5f);
        ViewGroup.LayoutParams layoutParams = h71xxActivityAirChartsBinding.f76931v.getLayoutParams();
        layoutParams.height = (int) dp;
        h71xxActivityAirChartsBinding.f76931v.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I3(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J3(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K3(AirChartsActivity airChartsActivity, TextView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding = airChartsActivity.B;
        H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding2 = null;
        if (h71xxActivityAirChartsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxActivityAirChartsBinding = null;
        }
        ConstraintLayout clsGuideStep1 = h71xxActivityAirChartsBinding.f;
        Intrinsics.checkNotNullExpressionValue(clsGuideStep1, "clsGuideStep1");
        Ext4ViewKt.gone(clsGuideStep1);
        int[] iArr = new int[2];
        H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding3 = airChartsActivity.B;
        if (h71xxActivityAirChartsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxActivityAirChartsBinding3 = null;
        }
        h71xxActivityAirChartsBinding3.V.getLocationOnScreen(iArr);
        int iAbs = Math.abs((ScreenUtils.getScreenSize(BaseApplication.getContext())[1] / 2) - iArr[1]);
        H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding4 = airChartsActivity.B;
        if (h71xxActivityAirChartsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxActivityAirChartsBinding4 = null;
        }
        h71xxActivityAirChartsBinding4.R.smoothScrollTo(0, iAbs);
        float dp = (iArr[1] + Ext4NumberKt.getDp(10.5f)) - iAbs;
        H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding5 = airChartsActivity.B;
        if (h71xxActivityAirChartsBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxActivityAirChartsBinding5 = null;
        }
        ViewGroup.LayoutParams layoutParams = h71xxActivityAirChartsBinding5.f76933x.getLayoutParams();
        layoutParams.height = (int) dp;
        H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding6 = airChartsActivity.B;
        if (h71xxActivityAirChartsBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxActivityAirChartsBinding6 = null;
        }
        h71xxActivityAirChartsBinding6.f76933x.setLayoutParams(layoutParams);
        H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding7 = airChartsActivity.B;
        if (h71xxActivityAirChartsBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
        } else {
            h71xxActivityAirChartsBinding2 = h71xxActivityAirChartsBinding7;
        }
        ConstraintLayout clsGuideStep2 = h71xxActivityAirChartsBinding2.f76928g;
        Intrinsics.checkNotNullExpressionValue(clsGuideStep2, "clsGuideStep2");
        Ext4ViewKt.visible(clsGuideStep2);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L3(AirChartsActivity airChartsActivity, TextView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding = airChartsActivity.B;
        H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding2 = null;
        if (h71xxActivityAirChartsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxActivityAirChartsBinding = null;
        }
        ConstraintLayout clsGuideStep1 = h71xxActivityAirChartsBinding.f;
        Intrinsics.checkNotNullExpressionValue(clsGuideStep1, "clsGuideStep1");
        Ext4ViewKt.gone(clsGuideStep1);
        H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding3 = airChartsActivity.B;
        if (h71xxActivityAirChartsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxActivityAirChartsBinding3 = null;
        }
        ConstraintLayout clsGuideStep2 = h71xxActivityAirChartsBinding3.f76928g;
        Intrinsics.checkNotNullExpressionValue(clsGuideStep2, "clsGuideStep2");
        Ext4ViewKt.gone(clsGuideStep2);
        H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding4 = airChartsActivity.B;
        if (h71xxActivityAirChartsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
        } else {
            h71xxActivityAirChartsBinding2 = h71xxActivityAirChartsBinding4;
        }
        h71xxActivityAirChartsBinding2.R.smoothScrollTo(0, 0);
        SharedPreManager.getInstance().saveBoolean(N1, O1 + airChartsActivity.i3() + airChartsActivity.g3(), true);
        airChartsActivity.x1 = true;
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(H71xxChartCons.f78778b, "开始刷新----->1111");
        }
        airChartsActivity.p3().O();
        airChartsActivity.X2();
        return Unit.f141676a;
    }

    private final void M3() {
        H71xxChartViewModel h71xxChartViewModel;
        IServiceDataOp serviceDataOpH71xx;
        H71xxChartViewModel h71xxChartViewModel2;
        this.A = (DbDataViewMode) new ViewModelProvider(this).get(DbDataViewMode.class);
        Lifecycle lifecycle = getLifecycle();
        DbDataViewMode dbDataViewMode = this.A;
        if (dbDataViewMode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewMode");
            dbDataViewMode = null;
        }
        lifecycle.addObserver(dbDataViewMode);
        THMemoryUtil.getInstance().f(e3());
        u3();
        boolean booleanExtra = getIntent().getBooleanExtra(BaseConsV1.D, false);
        this.B1 = booleanExtra;
        if (booleanExtra) {
            String strQ3 = q3();
            Intrinsics.checkNotNullExpressionValue(strQ3, "<get-sku>(...)");
            String strG3 = g3();
            Intrinsics.checkNotNullExpressionValue(strG3, "<get-device>(...)");
            H71xxChartViewModel h71xxChartViewModel3 = this.W;
            if (h71xxChartViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("h71xxChartViewModel");
                h71xxChartViewModel2 = null;
            } else {
                h71xxChartViewModel2 = h71xxChartViewModel3;
            }
            serviceDataOpH71xx = new ServiceDataOpH71xxNew(strQ3, strG3, h71xxChartViewModel2, System.currentTimeMillis() - ThConsV1.I);
        } else {
            H71xxChartViewModel h71xxChartViewModel4 = this.W;
            if (h71xxChartViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("h71xxChartViewModel");
                h71xxChartViewModel = null;
            } else {
                h71xxChartViewModel = h71xxChartViewModel4;
            }
            String strQ32 = q3();
            Intrinsics.checkNotNullExpressionValue(strQ32, "<get-sku>(...)");
            String strG32 = g3();
            Intrinsics.checkNotNullExpressionValue(strG32, "<get-device>(...)");
            serviceDataOpH71xx = new ServiceDataOpH71xx(h71xxChartViewModel, strQ32, strG32, i3(), System.currentTimeMillis() - ThConsV1.I);
        }
        this.T = serviceDataOpH71xx;
        serviceDataOpH71xx.setOpResult(new IServiceDataOpResult() { // from class: com.govee.base_h71xx.sku_base.air_chart.s
            @Override // com.govee.base2newth.data.IServiceDataOpResult
            public final void loadOver(boolean z2) {
                AirChartsActivity.N3(this.f78530a, z2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N3(final AirChartsActivity airChartsActivity, boolean z2) {
        ChartController4PmMode chartController4PmMode;
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(H71xxChartCons.f78778b, "服务器数据加载结束 allOver = " + z2 + "，" + Thread.currentThread().getName());
        }
        airChartsActivity.A1.post(new Runnable() { // from class: com.govee.base_h71xx.sku_base.air_chart.b
            @Override // java.lang.Runnable
            public final void run() {
                AirChartsActivity.O3(this.f78510c);
            }
        });
        DbDataViewMode dbDataViewMode = airChartsActivity.A;
        if (dbDataViewMode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewMode");
            dbDataViewMode = null;
        }
        List<TemHum> value = dbDataViewMode.t().getValue();
        if (value != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : value) {
                if (((TemHum) obj).getPm25() >= 0) {
                    arrayList.add(obj);
                }
            }
            ArrayMap<Long, SensorBean> arrayMapD4 = airChartsActivity.d4(arrayList);
            long time = ((TemHum) CollectionsKt.first((List) value)).getTime();
            ChartController4PmMode chartController4PmMode2 = airChartsActivity.f78419k0;
            if (chartController4PmMode2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chartOp");
                chartController4PmMode = null;
            } else {
                chartController4PmMode = chartController4PmMode2;
            }
            chartController4PmMode.updateRealData(arrayMapD4, time, airChartsActivity.l3());
        }
        airChartsActivity.f78425w1 = true;
        airChartsActivity.A1.sendEmptyMessage(102);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O3(AirChartsActivity airChartsActivity) {
        airChartsActivity.Y3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P3(List<? extends TemHum> list) {
        long jM3 = m3();
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d("test_chart", "30天前 startTime=" + jM3);
        }
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < 30) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                TemHum temHum = (TemHum) obj;
                if ((i2 * 86400000) + jM3 <= temHum.getTime() && temHum.getTime() < ((i2 + 1) * 86400000) + jM3 && AirChartUtils.f78418a.a(temHum.getModeGear()) != 0) {
                    arrayList2.add(obj);
                }
            }
            SafeLog.Companion companion2 = SafeLog.Companion;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d("test_chart", i2 + "天=数据量=" + arrayList2.size());
            }
            long j2 = (i2 * 86400000) + jM3;
            String str = new SimpleDateFormat("MM.dd", Locale.getDefault()).format(new Date(j2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            String strRemovePrefix = StringsKt.removePrefix(str, (CharSequence) "0");
            int size = arrayList2.size();
            ArrayList arrayList3 = new ArrayList();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                long j3 = jM3;
                Integer numValueOf = Integer.valueOf(AirChartUtils.f78418a.a(((TemHum) obj2).getModeGear()));
                Object arrayList4 = linkedHashMap.get(numValueOf);
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                    linkedHashMap.put(numValueOf, arrayList4);
                }
                ((List) arrayList4).add(obj2);
                jM3 = j3;
            }
            long j5 = jM3;
            Iterator it2 = linkedHashMap.entrySet().iterator();
            while (it2.hasNext()) {
                int iIntValue = ((Number) ((Map.Entry) it2.next()).getKey()).intValue();
                arrayList3.add(new H7129ChartViewInfo.SubSection(H71xxChartCons.f78777a.a(i3(), iIntValue), iIntValue, ((List) r2.getValue()).size(), 0L, 8, null));
            }
            arrayList.add(new H7129ChartViewInfo(strRemovePrefix, size, j2, CollectionsKt.sortedWith(a4(arrayList3), new Comparator() { // from class: com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity$load30DaysCharBarData$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt.compareValues(Long.valueOf(((H7129ChartViewInfo.SubSection) t3).a()), Long.valueOf(((H7129ChartViewInfo.SubSection) t2).a()));
                }
            })));
            i2++;
            jM3 = j5;
        }
        this.u1.clear();
        this.u1.addAll(arrayList);
        CopyOnWriteArrayList<H7129ChartViewInfo> copyOnWriteArrayList = this.u1;
        if (copyOnWriteArrayList.size() > 1) {
            CollectionsKt.sortWith(copyOnWriteArrayList, new Comparator() { // from class: com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity$load30DaysCharBarData$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt.compareValues(Long.valueOf(((H7129ChartViewInfo) t2).g()), Long.valueOf(((H7129ChartViewInfo) t3).g()));
                }
            });
        }
        SafeLog.Companion companion3 = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d("test_chart", "30天数据=" + KtExtKt.toJson(this.u1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q3(List<? extends TemHum> list) {
        long jN3 = n3();
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d("test_chart", "一周前 startTime=" + jN3);
        }
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < 7) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                TemHum temHum = (TemHum) obj;
                if ((i2 * 86400000) + jN3 <= temHum.getTime() && temHum.getTime() < ((i2 + 1) * 86400000) + jN3 && AirChartUtils.f78418a.a(temHum.getModeGear()) != 0) {
                    arrayList2.add(obj);
                }
            }
            SafeLog.Companion companion2 = SafeLog.Companion;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d("test_chart", i2 + "天=数据量=" + arrayList2.size());
            }
            long j2 = (i2 * 86400000) + jN3;
            String str = new SimpleDateFormat("MM.dd", Locale.getDefault()).format(new Date(j2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            String strRemovePrefix = StringsKt.removePrefix(str, (CharSequence) "0");
            int size = arrayList2.size();
            ArrayList arrayList3 = new ArrayList();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                long j3 = jN3;
                Integer numValueOf = Integer.valueOf(AirChartUtils.f78418a.a(((TemHum) obj2).getModeGear()));
                Object arrayList4 = linkedHashMap.get(numValueOf);
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                    linkedHashMap.put(numValueOf, arrayList4);
                }
                ((List) arrayList4).add(obj2);
                jN3 = j3;
            }
            long j5 = jN3;
            Iterator it2 = linkedHashMap.entrySet().iterator();
            while (it2.hasNext()) {
                int iIntValue = ((Number) ((Map.Entry) it2.next()).getKey()).intValue();
                arrayList3.add(new H7129ChartViewInfo.SubSection(H71xxChartCons.f78777a.a(i3(), iIntValue), iIntValue, ((List) r2.getValue()).size(), 0L, 8, null));
            }
            arrayList.add(new H7129ChartViewInfo(strRemovePrefix, size, j2, CollectionsKt.sortedWith(a4(arrayList3), new Comparator() { // from class: com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity$load7DaysCharBarData$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt.compareValues(Long.valueOf(((H7129ChartViewInfo.SubSection) t3).a()), Long.valueOf(((H7129ChartViewInfo.SubSection) t2).a()));
                }
            })));
            i2++;
            jN3 = j5;
        }
        this.f78423t1.clear();
        this.f78423t1.addAll(arrayList);
        CopyOnWriteArrayList<H7129ChartViewInfo> copyOnWriteArrayList = this.f78423t1;
        if (copyOnWriteArrayList.size() > 1) {
            CollectionsKt.sortWith(copyOnWriteArrayList, new Comparator() { // from class: com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity$load7DaysCharBarData$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt.compareValues(Long.valueOf(((H7129ChartViewInfo) t2).g()), Long.valueOf(((H7129ChartViewInfo) t3).g()));
                }
            });
        }
        SafeLog.Companion companion3 = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d("test_chart", "7天数据=" + KtExtKt.toJson(this.f78423t1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R3(List<? extends TemHum> list) {
        long jF3 = f3();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < 24) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                TemHum temHum = (TemHum) obj;
                if ((i2 * 3600000) + jF3 <= temHum.getTime() && temHum.getTime() < ((i2 + 1) * 3600000) + jF3 && AirChartUtils.f78418a.a(temHum.getModeGear()) != 0) {
                    arrayList2.add(obj);
                }
            }
            long j2 = jF3 + (3600000 * i2);
            String chartTimeByHM = TimeUtil.getChartTimeByHM(j2);
            int size = arrayList2.size();
            ArrayList arrayList3 = new ArrayList();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                long j3 = jF3;
                Integer numValueOf = Integer.valueOf(AirChartUtils.f78418a.a(((TemHum) obj2).getModeGear()));
                Object arrayList4 = linkedHashMap.get(numValueOf);
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                    linkedHashMap.put(numValueOf, arrayList4);
                }
                ((List) arrayList4).add(obj2);
                jF3 = j3;
            }
            long j5 = jF3;
            Iterator it2 = linkedHashMap.entrySet().iterator();
            while (it2.hasNext()) {
                int iIntValue = ((Number) ((Map.Entry) it2.next()).getKey()).intValue();
                arrayList3.add(new H7129ChartViewInfo.SubSection(H71xxChartCons.f78777a.a(i3(), iIntValue), iIntValue, ((List) r2.getValue()).size(), 0L, 8, null));
            }
            List<H7129ChartViewInfo.SubSection> listA4 = a4(arrayList3);
            Intrinsics.checkNotNull(chartTimeByHM);
            arrayList.add(new H7129ChartViewInfo(chartTimeByHM, size, j2, CollectionsKt.sortedWith(listA4, new Comparator() { // from class: com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity$loadCurDaysCharBarData$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt.compareValues(Long.valueOf(((H7129ChartViewInfo.SubSection) t3).a()), Long.valueOf(((H7129ChartViewInfo.SubSection) t2).a()));
                }
            })));
            i2++;
            jF3 = j5;
        }
        this.f78422s1.clear();
        this.f78422s1.addAll(arrayList);
        CopyOnWriteArrayList<H7129ChartViewInfo> copyOnWriteArrayList = this.f78422s1;
        if (copyOnWriteArrayList.size() > 1) {
            CollectionsKt.sortWith(copyOnWriteArrayList, new Comparator() { // from class: com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity$loadCurDaysCharBarData$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt.compareValues(Long.valueOf(((H7129ChartViewInfo) t2).g()), Long.valueOf(((H7129ChartViewInfo) t3).g()));
                }
            });
        }
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d("test_chart", "当天数据=" + KtExtKt.toJson(arrayList));
        }
    }

    private final void S3() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new AirChartsActivity$loadDataFromService$1(this, null), 2, null);
        IServiceDataOp iServiceDataOp = this.T;
        if (iServiceDataOp != null) {
            iServiceDataOp.loadServiceData();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String T2(AirChartsActivity airChartsActivity) {
        return airChartsActivity.j3().bleAddress;
    }

    private final void T3(View view) {
        int i2;
        int id = view.getId();
        if (id == com.govee.base_h71xx.R.id.tvNear7Day) {
            String strQ3 = q3();
            Intrinsics.checkNotNullExpressionValue(strQ3, "<get-sku>(...)");
            RecordUtilsKt.recordUseCount(strQ3, ParamFixedValue.Wc);
            this.Y = DataGroup.week;
            i2 = 1;
            SharedPreManager.getInstance().saveInt(N1, P1 + i3(), 1);
        } else if (id == com.govee.base_h71xx.R.id.tvNear30Day) {
            String strQ32 = q3();
            Intrinsics.checkNotNullExpressionValue(strQ32, "<get-sku>(...)");
            RecordUtilsKt.recordUseCount(strQ32, ParamFixedValue.Xc);
            this.Y = DataGroup.month;
            i2 = 2;
            SharedPreManager.getInstance().saveInt(N1, P1 + i3(), 2);
        } else {
            String strQ33 = q3();
            Intrinsics.checkNotNullExpressionValue(strQ33, "<get-sku>(...)");
            RecordUtilsKt.recordUseCount(strQ33, ParamFixedValue.Vc);
            this.Y = DataGroup.day;
            i2 = 0;
            SharedPreManager.getInstance().saveInt(N1, P1 + i3(), 0);
        }
        c4(view.getId());
        ChartController4PmMode chartController4PmMode = this.f78419k0;
        if (chartController4PmMode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chartOp");
            chartController4PmMode = null;
        }
        DataGroup dataGroup = this.Y;
        Intrinsics.checkNotNull(dataGroup);
        chartController4PmMode.setIntervalType(k3(dataGroup));
        this.Z = i2;
        U2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U2() {
        ChartController4PmMode chartController4PmMode;
        H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding = this.B;
        if (h71xxActivityAirChartsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxActivityAirChartsBinding = null;
        }
        int i2 = this.Z;
        if (i2 == 0) {
            h71xxActivityAirChartsBinding.f76926c.i(i3(), this.f78422s1, 1);
            H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding2 = this.B;
            if (h71xxActivityAirChartsBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBind");
                h71xxActivityAirChartsBinding2 = null;
            }
            h71xxActivityAirChartsBinding2.f76926c.post(new Runnable() { // from class: com.govee.base_h71xx.sku_base.air_chart.v
                @Override // java.lang.Runnable
                public final void run() {
                    AirChartsActivity.V2(this.f78532c);
                }
            });
        } else if (i2 == 1) {
            h71xxActivityAirChartsBinding.f76926c.i(i3(), this.f78423t1, 2);
        } else if (i2 == 2) {
            h71xxActivityAirChartsBinding.f76926c.i(i3(), this.u1, 2);
        }
        U3(this.Z);
        DbDataViewMode dbDataViewMode = this.A;
        if (dbDataViewMode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewMode");
            dbDataViewMode = null;
        }
        List<TemHum> value = dbDataViewMode.t().getValue();
        if (value != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : value) {
                if (((TemHum) obj).getPm25() >= 0) {
                    arrayList.add(obj);
                }
            }
            ArrayMap<Long, SensorBean> arrayMapD4 = d4(arrayList);
            long time = ((TemHum) CollectionsKt.first((List) value)).getTime();
            ChartController4PmMode chartController4PmMode2 = this.f78419k0;
            if (chartController4PmMode2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chartOp");
                chartController4PmMode = null;
            } else {
                chartController4PmMode = chartController4PmMode2;
            }
            chartController4PmMode.updateRealData(arrayMapD4, time, l3());
        }
    }

    private final void U3(int i2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strE = TimeFormatM.getInstance().e(i2 != 1 ? i2 != 2 ? f3() : m3() : n3());
        String strE2 = TimeFormatM.getInstance().e(jCurrentTimeMillis);
        H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding = this.B;
        H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding2 = null;
        if (h71xxActivityAirChartsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxActivityAirChartsBinding = null;
        }
        h71xxActivityAirChartsBinding.l1.setText(strE);
        H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding3 = this.B;
        if (h71xxActivityAirChartsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
        } else {
            h71xxActivityAirChartsBinding2 = h71xxActivityAirChartsBinding3;
        }
        h71xxActivityAirChartsBinding2.Y.setText(strE2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V2(AirChartsActivity airChartsActivity) {
        H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding;
        H7129ChartViewInfo h7129ChartViewInfoPrevious;
        CopyOnWriteArrayList<H7129ChartViewInfo> copyOnWriteArrayList = airChartsActivity.f78422s1;
        ListIterator<H7129ChartViewInfo> listIterator = copyOnWriteArrayList.listIterator(copyOnWriteArrayList.size());
        while (true) {
            h71xxActivityAirChartsBinding = null;
            if (!listIterator.hasPrevious()) {
                h7129ChartViewInfoPrevious = null;
                break;
            } else {
                h7129ChartViewInfoPrevious = listIterator.previous();
                if (h7129ChartViewInfoPrevious.i() > 0) {
                    break;
                }
            }
        }
        H7129ChartViewInfo h7129ChartViewInfo = h7129ChartViewInfoPrevious;
        int iR3 = airChartsActivity.r3(h7129ChartViewInfo != null ? h7129ChartViewInfo.g() : System.currentTimeMillis());
        if (iR3 < 5) {
            iR3 = 0;
        }
        H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding2 = airChartsActivity.B;
        if (h71xxActivityAirChartsBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxActivityAirChartsBinding2 = null;
        }
        int oneItemWidth = h71xxActivityAirChartsBinding2.f76926c.getOneItemWidth();
        H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding3 = airChartsActivity.B;
        if (h71xxActivityAirChartsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
        } else {
            h71xxActivityAirChartsBinding = h71xxActivityAirChartsBinding3;
        }
        h71xxActivityAirChartsBinding.f76926c.setScrollX((-(iR3 - 5)) * oneItemWidth);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ClassicsProgressHeader V3(AirChartsActivity airChartsActivity) {
        return new ClassicsProgressHeader(airChartsActivity, null, 0, false, false, 30, null);
    }

    private final void W2() {
        IServiceDataOp iServiceDataOp = this.T;
        Chart4BleViewModel chart4BleViewModel = null;
        Boolean boolValueOf = iServiceDataOp != null ? Boolean.valueOf(iServiceDataOp.inServicing()) : null;
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(H71xxChartCons.f78778b, "开始加载蓝牙数据， inServicing = " + boolValueOf);
        }
        if (ExtKt.isFalse(boolValueOf)) {
            if (this.B1) {
                b4();
                return;
            }
            Chart4BleViewModel chart4BleViewModel2 = this.V;
            if (chart4BleViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bleOp4Detail");
            } else {
                chart4BleViewModel = chart4BleViewModel2;
            }
            chart4BleViewModel.checkBleLoadData();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SmartRefreshLayout W3(AirChartsActivity airChartsActivity) {
        return (SmartRefreshLayout) airChartsActivity.findViewById(com.govee.base_h71xx.R.id.refreshLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void X2() {
        if (h1()) {
            return;
        }
        Chart4BleViewModel chart4BleViewModel = this.V;
        if (chart4BleViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bleOp4Detail");
            chart4BleViewModel = null;
        }
        boolean zInBleing = chart4BleViewModel.inBleing();
        IServiceDataOp iServiceDataOp = this.T;
        Intrinsics.checkNotNull(iServiceDataOp);
        boolean zInServicing = iServiceDataOp.inServicing();
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(H71xxChartCons.f78778b, "蓝牙数据加载中 = " + zInBleing + "，服务器数据加载中=" + zInServicing);
        }
        if (!zInBleing && !zInServicing) {
            f4();
        } else if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(H71xxChartCons.f78778b, "正在加载蓝牙或者服务器数据，不隐藏刷新头");
        }
    }

    private final void X3() {
        Chart4BleViewModel chart4BleViewModel = this.V;
        if (chart4BleViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bleOp4Detail");
            chart4BleViewModel = null;
        }
        boolean zInBleing = chart4BleViewModel.inBleing();
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(H71xxChartCons.f78778b, "蓝牙是否连接 = " + zInBleing);
        }
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(H71xxChartCons.f78778b, q3() + "是否需要上报图表数据：" + ServiceChartDataConfig.f78086a.e(Integer.valueOf(i3())));
        }
        if (System.currentTimeMillis() - Q1 < M1) {
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(H71xxChartCons.f78778b, "间隔小于一分钟，1");
                return;
            }
            return;
        }
        if (ServiceChartDataConfig.f78086a.e(Integer.valueOf(i3()))) {
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(H71xxChartCons.f78778b, "蓝牙未连接，发送指令触发设备上报图表数据到服务器1");
            }
            EventBus.getDefault().n(new ReportChartReqEvent());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Y2(boolean z2, boolean z5) {
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(H71xxChartCons.f78778b, "数据读取结束");
        }
        this.f78425w1 = true;
        this.f78421r1 = false;
        THMemoryUtil.getInstance().i(false);
        p3().W();
        IServiceDataOp iServiceDataOp = this.T;
        Intrinsics.checkNotNull(iServiceDataOp);
        iServiceDataOp.uploadData();
        Y3();
        AnalyticsRecorder.getInstance().f("use_count", q3(), z5 ? ParamFixedValue.G0 : ParamFixedValue.H0);
        if (z5) {
            h4(100);
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new AirChartsActivity$dataOver$2(this, null), 2, null);
        } else if (z2) {
            y1(R.string.h5072_read_ble_data_fail);
        }
    }

    private final void Y3() {
        if (h1()) {
            return;
        }
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(H71xxChartCons.f78778b, "---------showChart");
        }
        Handler handler = this.j1;
        if (handler != null) {
            handler.removeCallbacks(this.D1);
        }
        Handler handler2 = this.j1;
        if (handler2 != null) {
            handler2.postDelayed(this.D1, 500L);
        }
    }

    private final void Z2() {
        if (this.S) {
            return;
        }
        this.S = true;
        ChartController4PmMode chartController4PmMode = this.f78419k0;
        if (chartController4PmMode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chartOp");
            chartController4PmMode = null;
        }
        chartController4PmMode.destroy();
        Handler handler = this.j1;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        H1();
        this.A1.removeCallbacksAndMessages(null);
        HandlerThread handlerThread = this.V0;
        Intrinsics.checkNotNull(handlerThread);
        boolean zQuitSafely = handlerThread.quitSafely();
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(H71xxChartCons.f78778b, "destroy() quitSafely = " + zQuitSafely);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String Z3(AirChartsActivity airChartsActivity) {
        return airChartsActivity.j3().sku;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String a3(AirChartsActivity airChartsActivity) {
        return airChartsActivity.j3().deviceName;
    }

    private final List<H7129ChartViewInfo.SubSection> a4(List<H7129ChartViewInfo.SubSection> list) {
        List<H7129ChartViewInfo.SubSection> list2 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            H7129ChartViewInfo.SubSection subSection = (H7129ChartViewInfo.SubSection) obj;
            if (subSection.d() >= 3000 && subSection.d() <= 3600) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            H7129ChartViewInfo.SubSection subSection2 = (H7129ChartViewInfo.SubSection) obj2;
            if (subSection2.d() >= 4100 && subSection2.d() <= 4600) {
                arrayList2.add(obj2);
            }
        }
        int i2 = 0;
        for (Object obj3 : list2) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            H7129ChartViewInfo.SubSection subSection3 = (H7129ChartViewInfo.SubSection) obj3;
            long jC = 0;
            if (subSection3.d() >= 3000 && subSection3.d() <= 3600) {
                H7129ChartViewInfo.SubSection subSection4 = list.get(i2);
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj4 = arrayList.get(i5);
                    i5++;
                    jC += ((H7129ChartViewInfo.SubSection) obj4).c();
                }
                subSection4.e(jC);
            } else if (subSection3.d() < 4100 || subSection3.d() > 4600) {
                list.get(i2).e(subSection3.c());
            } else {
                H7129ChartViewInfo.SubSection subSection5 = list.get(i2);
                int size2 = arrayList2.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj5 = arrayList2.get(i6);
                    i6++;
                    jC += ((H7129ChartViewInfo.SubSection) obj5).c();
                }
                subSection5.e(jC);
            }
            i2 = i3;
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String b3(AirChartsActivity airChartsActivity) {
        return airChartsActivity.j3().device;
    }

    private final void b4() {
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(H71xxChartCons.f78778b, "---------启动蓝牙读数据");
        }
        THMemoryUtil.getInstance().i(true);
        long lastDataClearTime = DataConfig.read().getLastDataClearTime(q3(), g3());
        if (lastDataClearTime >= System.currentTimeMillis()) {
            lastDataClearTime = -1;
        }
        String TAG = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        companion.i(TAG, "startReadData(), 上一次的结束时间：" + lastDataClearTime);
        Chart4BleViewModel chart4BleViewModel = this.V;
        if (chart4BleViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bleOp4Detail");
            chart4BleViewModel = null;
        }
        chart4BleViewModel.s();
        String strQ3 = q3();
        Intrinsics.checkNotNullExpressionValue(strQ3, "<get-sku>(...)");
        String strG3 = g3();
        Intrinsics.checkNotNullExpressionValue(strG3, "<get-device>(...)");
        new ChartReadReqEvent(strQ3, strG3, lastDataClearTime).h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c3() {
        IServiceDataOp iServiceDataOp = this.T;
        Intrinsics.checkNotNull(iServiceDataOp);
        boolean zInServicing = iServiceDataOp.inServicing();
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(H71xxChartCons.f78778b, "doCheckDataStep() inServicing = " + zInServicing + "  fullFreshShow：" + this.f78421r1);
        }
        if (!this.f78421r1 || zInServicing) {
            return;
        }
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(H71xxChartCons.f78778b, "若当前处于蓝牙数据加载中，则提示加载失败");
        }
        Y2(false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c4(int i2) {
        H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding = this.B;
        if (h71xxActivityAirChartsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxActivityAirChartsBinding = null;
        }
        h71xxActivityAirChartsBinding.W.setSelected(i2 == com.govee.base_h71xx.R.id.tvCurDay);
        h71xxActivityAirChartsBinding.f76929k0.setSelected(i2 == com.govee.base_h71xx.R.id.tvNear7Day);
        h71xxActivityAirChartsBinding.Z.setSelected(i2 == com.govee.base_h71xx.R.id.tvNear30Day);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d3(int i2) {
        if (i2 != 102) {
            return;
        }
        W2();
    }

    private final ArrayMap<Long, SensorBean> d4(List<? extends TemHum> list) {
        ArrayMap<Long, SensorBean> arrayMap = new ArrayMap<>();
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TemHum temHum = (TemHum) obj;
            long time = temHum.getTime() / 1000;
            SensorBean sensorBean = new SensorBean();
            sensorBean.setTime(temHum.getTime());
            sensorBean.setFrom(temHum.getFrom());
            sensorBean.setModeGear(temHum.getModeGear());
            sensorBean.setPm25(temHum.getPm25());
            arrayMap.put(Long.valueOf(time), sensorBean);
            i2 = i3;
        }
        return arrayMap;
    }

    private final String e3() {
        return (String) this.N.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e4() {
    }

    private final long f3() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(6, calendar.get(6));
        long j2 = 1000;
        return (calendar.getTimeInMillis() / j2) * j2;
    }

    private final void f4() {
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(H71xxChartCons.f78778b, "更ui状态到下拉刷新 = " + this.f78421r1);
        }
        if (h1()) {
            return;
        }
        THMemoryUtil.getInstance().i(false);
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(H71xxChartCons.f78778b, "开始刷新----->autoRefresh=" + this.x1 + ",showGuideOnce=" + this.y1);
        }
        if (!this.x1 && this.y1) {
            this.x1 = true;
            p3().O();
        }
        this.f78425w1 = false;
        S3();
        X3();
        if (this.X) {
            return;
        }
        this.X = true;
        Y3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String g3() {
        return (String) this.L.getValue();
    }

    private final void g4(TemHum temHum) {
        if (AccountConfig.read().isHadToken()) {
            RequestUpdateLatestData requestUpdateLatestData = new RequestUpdateLatestData(this.f25754x.createTransaction(), q3(), g3(), temHum.getModeGear() + "," + temHum.getPm25() + "," + temHum.getTime());
            ((IThNet) Cache.get(IThNet.class)).updateLatesData(requestUpdateLatestData).enqueue(new Network.IHCallBack(requestUpdateLatestData));
        }
    }

    private final String h3() {
        return (String) this.P.getValue();
    }

    private final void h4(int i2) {
        String str = i2 + PercentLayoutHelper.PercentLayoutInfo.BASEMODE.PERCENT;
        StringCompanionObject stringCompanionObject = StringCompanionObject.f142101a;
        String string = getString(R.string.h5072_fresh_des_syncing);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str2 = String.format(string, Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        o3().setFreshText(str2);
        if (i2 >= 100) {
            SafeLog.Companion companion = SafeLog.Companion;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(H71xxChartCons.f78778b, "加载结束,停止刷新：" + i2);
            }
            p3().W();
        }
    }

    private final int i3() {
        return ((Number) this.M.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i4(long j2, long j3) {
        if (j2 <= 0 || j3 <= 0 || isDestroyed()) {
            return;
        }
        DataGroup dataGroup = this.Y;
        if (dataGroup != null) {
            long[] jArrCalibration = TimeUtil.calibration(j2, j3, dataGroup);
            long j5 = jArrCalibration[0];
            long j6 = jArrCalibration[1];
            j2 = j5;
            j3 = j6;
        }
        String strB = TimeFormatM.getInstance().b(j2);
        Intrinsics.checkNotNullExpressionValue(strB, "formatChartTimeToHMMDNoZoneOffset(...)");
        String strB2 = TimeFormatM.getInstance().b(j3);
        Intrinsics.checkNotNullExpressionValue(strB2, "formatChartTimeToHMMDNoZoneOffset(...)");
        H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding = this.B;
        if (h71xxActivityAirChartsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxActivityAirChartsBinding = null;
        }
        h71xxActivityAirChartsBinding.k1.setText(strB);
        h71xxActivityAirChartsBinding.X.setText(strB2);
    }

    private final BleIotInfo j3() {
        return (BleIotInfo) this.G.getValue();
    }

    private final IntervalType k3(DataGroup dataGroup) {
        IntervalType intervalType = IntervalType.hour_1_hour;
        int i2 = WhenMappings.f78426a[dataGroup.ordinal()];
        return i2 != 1 ? i2 != 2 ? i2 != 3 ? intervalType : IntervalType.week_1_day : IntervalType.month_7_day : IntervalType.year_1_month;
    }

    private final long l3() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(11, 1);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long j2 = 1000;
        return (calendar.getTimeInMillis() / j2) * j2;
    }

    private final long m3() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(6, calendar.get(6) - 29);
        long j2 = 1000;
        return (calendar.getTimeInMillis() / j2) * j2;
    }

    private final long n3() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(6, calendar.get(6) - 6);
        long j2 = 1000;
        return (calendar.getTimeInMillis() / j2) * j2;
    }

    private final ClassicsProgressHeader o3() {
        return (ClassicsProgressHeader) this.E1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SmartRefreshLayout p3() {
        return (SmartRefreshLayout) this.f78424v1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String q3() {
        return (String) this.H.getValue();
    }

    private final int r3(long j2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j2);
        return calendar.get(11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int s3(AirChartsActivity airChartsActivity) {
        return airChartsActivity.j3().goodsType;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BleIotInfo t3(AirChartsActivity airChartsActivity) {
        Serializable serializableExtra = airChartsActivity.getIntent().getSerializableExtra(ConsV1.f73400c);
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.govee.base2light.pact.BleIotInfo");
        return (BleIotInfo) serializableExtra;
    }

    private final void u3() {
        this.V = (Chart4BleViewModel) new ViewModelProvider(this).get(Chart4BleViewModel.class);
        this.W = (H71xxChartViewModel) new ViewModelProvider(this).get(H71xxChartViewModel.class);
        Chart4BleViewModel chart4BleViewModel = this.V;
        if (chart4BleViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bleOp4Detail");
            chart4BleViewModel = null;
        }
        String strQ3 = q3();
        Intrinsics.checkNotNullExpressionValue(strQ3, "<get-sku>(...)");
        String strG3 = g3();
        Intrinsics.checkNotNullExpressionValue(strG3, "<get-device>(...)");
        String strE3 = e3();
        Intrinsics.checkNotNullExpressionValue(strE3, "<get-bleAddress>(...)");
        chart4BleViewModel.p(strQ3, strG3, strE3, new IBleOp4DetailResult() { // from class: com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity$initBleOp$1
            @Override // com.govee.base2newth.data.IBleOp4DetailResult
            public void bleDisconnect() {
                SafeLog.Companion companion = SafeLog.Companion;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.w(H71xxChartCons.f78778b, "-------------bleDisconnect");
                }
                THMemoryUtil.getInstance().i(false);
                this.f78428a.c3();
            }

            @Override // com.govee.base2newth.data.IBleOp4DetailResult
            public void bleUnable() {
                SafeLog.Companion companion = SafeLog.Companion;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.w(H71xxChartCons.f78778b, "-------------bleUnable");
                }
                THMemoryUtil.getInstance().i(false);
                this.f78428a.e4();
                this.f78428a.c3();
            }

            @Override // com.govee.base2newth.data.IBleOp4DetailResult
            public void dataLoading() {
                SafeLog.Companion companion = SafeLog.Companion;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.w(H71xxChartCons.f78778b, "-------------dataLoading");
                }
                this.f78428a.A1.sendEmptyMessage(101);
            }

            @Override // com.govee.base2newth.data.IBleOp4DetailResult
            public void inBleComming() {
                SafeLog.Companion companion = SafeLog.Companion;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.w(H71xxChartCons.f78778b, "-------------inBleComming");
                }
                this.f78428a.e4();
            }

            @Override // com.govee.base2newth.data.IBleOp4DetailResult
            public void infoOver() {
                SafeLog.Companion companion = SafeLog.Companion;
                AirChartsActivity airChartsActivity = this.f78428a;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.d(H71xxChartCons.f78778b, "infoOver() fullFreshShow = " + airChartsActivity.f78421r1);
                }
                if (this.f78428a.f78421r1) {
                    this.f78428a.A1.sendEmptyMessage(102);
                }
            }

            @Override // com.govee.base2newth.data.IBleOp4DetailResult
            public void showChart() {
                SafeLog.Companion companion = SafeLog.Companion;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.d(H71xxChartCons.f78778b, " bleOp showChart");
                }
                this.f78428a.Y2(false, false);
            }
        }, new IBleOpOver() { // from class: com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity$initBleOp$2
            @Override // com.govee.base_h71xx.sku_base.chart.IBleOpOver
            public void bleOpOver() {
                SafeLog.Companion companion = SafeLog.Companion;
                AirChartsActivity airChartsActivity = this.f78429a;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.d(H71xxChartCons.f78778b, "----蓝牙加载结束 fullFreshShow:" + airChartsActivity.f78421r1);
                }
                THMemoryUtil.getInstance().i(false);
                if (this.f78429a.f78421r1) {
                    this.f78429a.A1.sendEmptyMessage(102);
                }
            }

            @Override // com.govee.base_h71xx.sku_base.chart.IBleOpOver
            public void ignoreBleReadData() {
                SafeLog.Companion companion = SafeLog.Companion;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.d(H71xxChartCons.f78778b, "ignoreBleReadData");
                }
                THMemoryUtil.getInstance().i(false);
                this.f78429a.c3();
                this.f78429a.A1.sendEmptyMessage(101);
                this.f78429a.p3().W();
            }
        });
    }

    private final void v3() {
        ChartController4PmMode chartController4PmMode = this.f78419k0;
        ChartController4PmMode chartController4PmMode2 = null;
        if (chartController4PmMode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chartOp");
            chartController4PmMode = null;
        }
        chartController4PmMode.r(new ChartController4PmMode.ChartListener() { // from class: com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity$initChart$1
            @Override // com.govee.base_h71xx.sku_base.air_chart.ChartController4PmMode.ChartListener
            public void beScale() {
                this.f78430a.Y = null;
                this.f78430a.c4(-1);
            }

            @Override // com.govee.base_h71xx.sku_base.air_chart.ChartController4PmMode.ChartListener
            public void timeChange(final long j2, final long j3, IntervalType intervalType) {
                final AirChartsActivity airChartsActivity = this.f78430a;
                airChartsActivity.runOnUiThread(new CaughtRunnable() { // from class: com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity$initChart$1$timeChange$1
                    @Override // com.ihoment.base2app.util.CaughtRunnable
                    protected void runSafe() {
                        airChartsActivity.i4(j2, j3);
                    }
                });
            }
        });
        H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding = this.B;
        if (h71xxActivityAirChartsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxActivityAirChartsBinding = null;
        }
        PmChart4Mode pmChart4Mode = h71xxActivityAirChartsBinding.S;
        ChartController4PmMode chartController4PmMode3 = this.f78419k0;
        if (chartController4PmMode3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chartOp");
        } else {
            chartController4PmMode2 = chartController4PmMode3;
        }
        pmChart4Mode.setChart(chartController4PmMode2);
    }

    private final void w3() {
        H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding = this.B;
        if (h71xxActivityAirChartsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxActivityAirChartsBinding = null;
        }
        Ext4ViewKt.clickWithTrigger$default(h71xxActivityAirChartsBinding.W, 0L, new Function1() { // from class: com.govee.base_h71xx.sku_base.air_chart.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AirChartsActivity.x3(this.f78514c, (View) obj);
            }
        }, 1, null);
        Ext4ViewKt.clickWithTrigger$default(h71xxActivityAirChartsBinding.f76929k0, 0L, new Function1() { // from class: com.govee.base_h71xx.sku_base.air_chart.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AirChartsActivity.y3(this.f78516c, (View) obj);
            }
        }, 1, null);
        Ext4ViewKt.clickWithTrigger$default(h71xxActivityAirChartsBinding.Z, 0L, new Function1() { // from class: com.govee.base_h71xx.sku_base.air_chart.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AirChartsActivity.z3(this.f78518c, (View) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x3(AirChartsActivity airChartsActivity, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        airChartsActivity.T3(view);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y3(AirChartsActivity airChartsActivity, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        airChartsActivity.T3(view);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z3(AirChartsActivity airChartsActivity, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        airChartsActivity.T3(view);
        return Unit.f141676a;
    }

    public final void E3() {
        final H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding = this.B;
        H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding2 = null;
        if (h71xxActivityAirChartsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxActivityAirChartsBinding = null;
        }
        Ext4ViewKt.clickWithTrigger$default(h71xxActivityAirChartsBinding.A, 0L, new Function1() { // from class: com.govee.base_h71xx.sku_base.air_chart.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AirChartsActivity.F3(this.f78508c, (ImageView) obj);
            }
        }, 1, null);
        h71xxActivityAirChartsBinding.A.post(new Runnable() { // from class: com.govee.base_h71xx.sku_base.air_chart.l
            @Override // java.lang.Runnable
            public final void run() {
                AirChartsActivity.H3(h71xxActivityAirChartsBinding);
            }
        });
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d("test_chart", "deviceInfo=" + KtExtKt.toJson(j3()));
        }
        HeadBarLayout headBarLayout = h71xxActivityAirChartsBinding.f76935z;
        String strH3 = h3();
        Intrinsics.checkNotNullExpressionValue(strH3, "<get-deviceName>(...)");
        headBarLayout.n(strH3);
        h71xxActivityAirChartsBinding.f76935z.q(false);
        o3().setBackColor(ResUtil.getColor(R.color.ui_bg_color_style_1));
        p3().t(o3());
        p3().s(new OnRefreshListener() { // from class: com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity$initView$2
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public void q(RefreshLayout refreshLayout) {
                Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
                Log.e(H71xxChartCons.f78778b, "--------->onRefresh hasLoadComplete=" + this.f78433c.f78425w1);
                if (this.f78433c.f78425w1) {
                    this.f78433c.X2();
                }
            }
        });
        p3().n0(true);
        boolean z2 = SharedPreManager.getInstance().getBoolean(N1, O1 + i3() + g3(), false);
        this.y1 = z2;
        if (!z2) {
            H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding3 = this.B;
            if (h71xxActivityAirChartsBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBind");
                h71xxActivityAirChartsBinding3 = null;
            }
            ConstraintLayout clsGuideStep1 = h71xxActivityAirChartsBinding3.f;
            Intrinsics.checkNotNullExpressionValue(clsGuideStep1, "clsGuideStep1");
            Ext4ViewKt.visible(clsGuideStep1);
        }
        H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding4 = this.B;
        if (h71xxActivityAirChartsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxActivityAirChartsBinding4 = null;
        }
        h71xxActivityAirChartsBinding4.f.setOnClickListener(new View.OnClickListener() { // from class: com.govee.base_h71xx.sku_base.air_chart.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AirChartsActivity.I3(view);
            }
        });
        H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding5 = this.B;
        if (h71xxActivityAirChartsBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxActivityAirChartsBinding5 = null;
        }
        h71xxActivityAirChartsBinding5.f76928g.setOnClickListener(new View.OnClickListener() { // from class: com.govee.base_h71xx.sku_base.air_chart.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AirChartsActivity.J3(view);
            }
        });
        H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding6 = this.B;
        if (h71xxActivityAirChartsBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxActivityAirChartsBinding6 = null;
        }
        Ext4ViewKt.clickWithTrigger$default(h71xxActivityAirChartsBinding6.V0, 0L, new Function1() { // from class: com.govee.base_h71xx.sku_base.air_chart.q
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AirChartsActivity.K3(this.f78528c, (TextView) obj);
            }
        }, 1, null);
        H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding7 = this.B;
        if (h71xxActivityAirChartsBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
        } else {
            h71xxActivityAirChartsBinding2 = h71xxActivityAirChartsBinding7;
        }
        Ext4ViewKt.clickWithTrigger$default(h71xxActivityAirChartsBinding2.j1, 0L, new Function1() { // from class: com.govee.base_h71xx.sku_base.air_chart.r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AirChartsActivity.L3(this.f78529c, (TextView) obj);
            }
        }, 1, null);
    }

    @Override // com.govee.base2home.ac.AbsBaseActivity
    public boolean R0(int i2) {
        H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding = (H71xxActivityAirChartsBinding) DataBindingUtil.setContentView(this, i2);
        this.B = h71xxActivityAirChartsBinding;
        if (h71xxActivityAirChartsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxActivityAirChartsBinding = null;
        }
        h71xxActivityAirChartsBinding.setLifecycleOwner(this);
        return true;
    }

    @Override // com.govee.base2home.ac.AbsBaseActivity
    protected int Z0() {
        return com.govee.base_h71xx.R.id.cl_container;
    }

    @Override // com.govee.base2home.ac.AbsBaseActivity
    protected int d1() {
        return com.govee.base_h71xx.R.layout.h71xx_activity_air_charts;
    }

    @Override // android.app.Activity
    public void finish() {
        setResult(-1);
        super.finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.govee.base2home.ac.AbsBaseActivity
    public boolean h1() {
        return super.h1() || this.S;
    }

    @Override // com.govee.base2home.BaseRPNetActivity
    protected void l2() {
        super.l2();
        e4();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        Z2();
        super.onBackPressed();
    }

    @Override // com.govee.base2home.ui.AbsEventActivity, com.govee.base2home.ac.AbsBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f26536c = "71xxAirChart";
        K0(com.govee.base_h71xx.R.id.top_flag, (AppUtil.getScreenWidth() * 61) / 750);
        ChartController4PmMode chartController4PmMode = new ChartController4PmMode(this, i3());
        this.f78419k0 = chartController4PmMode;
        chartController4PmMode.setIntervalType(IntervalType.day_8_hour);
        HandlerThread handlerThread = new HandlerThread("AdjustAc");
        this.V0 = handlerThread;
        Intrinsics.checkNotNull(handlerThread);
        handlerThread.start();
        HandlerThread handlerThread2 = this.V0;
        Intrinsics.checkNotNull(handlerThread2);
        this.j1 = new Handler(handlerThread2.getLooper());
        E3();
        A3();
        w3();
        M3();
        B3();
        v3();
        p2();
        D3();
        X2();
    }

    @Override // com.govee.base2home.BaseRPNetActivity, com.govee.base2home.AbsNetActivity, com.govee.base2home.ui.AbsEventActivity, com.govee.base2home.ac.AbsBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        Z2();
        super.onDestroy();
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onDeviceNameUpdate(@NotNull NameUpdateEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (TextUtils.isEmpty(event.a())) {
            return;
        }
        H71xxActivityAirChartsBinding h71xxActivityAirChartsBinding = this.B;
        if (h71xxActivityAirChartsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxActivityAirChartsBinding = null;
        }
        HeadBarLayout headBarLayout = h71xxActivityAirChartsBinding.f76935z;
        String strA = event.a();
        Intrinsics.checkNotNullExpressionValue(strA, "getNewDeviceName(...)");
        headBarLayout.n(strA);
    }

    @Override // com.govee.base2home.AbsNetActivity
    protected void onErrorResponse(@Nullable ErrorResponse errorResponse) {
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onEventBTStatus(@NotNull BTStatusEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.a();
        e4();
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onEventDataProgress(@NotNull EventDataProgress event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int iMax = Math.max(1, event.f74670a);
        int iMin = Math.min(Math.max(0, event.f74671b), iMax);
        int i2 = (iMin * 100) / iMax;
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(H71xxChartCons.f78778b, "onEventDataProgress() all = " + iMax + " ; progress = " + iMin + " ; percent = " + i2);
        }
        h4(i2);
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onEventDataResult(@NotNull EventDataResult event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z2 = event.f74672a;
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(H71xxChartCons.f78778b, "onEventDataResult() readOver = " + z2);
        }
        Chart4BleViewModel chart4BleViewModel = this.V;
        if (chart4BleViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bleOp4Detail");
            chart4BleViewModel = null;
        }
        chart4BleViewModel.bleDataOver();
        Y2(true, z2);
        if (BaseApplication.getBaseApplication().isInBackground()) {
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(H71xxChartCons.f78778b, "onEventDataResult() 通知后台加载数据完成");
            }
            EventSyncOverInBackground.sendEventSyncOverInBackground();
        }
        if (z2) {
            return;
        }
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(H71xxChartCons.f78778b, "--------what_check_fresh_full_showing_type");
        }
        this.A1.sendEmptyMessage(101);
    }

    @Override // com.govee.base2home.BaseRPNetActivity, com.govee.base2home.ac.AbsBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        e4();
        Chart4BleViewModel chart4BleViewModel = this.V;
        if (chart4BleViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bleOp4Detail");
            chart4BleViewModel = null;
        }
        chart4BleViewModel.inComm(true);
    }

    @Override // com.govee.base2home.ac.AbsBaseActivity
    protected boolean w1() {
        return false;
    }
}