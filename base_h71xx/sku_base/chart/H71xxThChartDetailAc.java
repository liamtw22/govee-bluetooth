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
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.govee.base2home.BaseRPNetActivity;
import com.govee.base2home.ac.AbsBaseActivity;
import com.govee.base2home.analytics.AnalyticsRecorder;
import com.govee.base2home.analytics.ParamFixedValue;
import com.govee.base2home.analytics.ParamKey;
import com.govee.base2home.util.Ex4RecordKt;
import com.govee.base2home.util.TimeFormatM;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2kt.ext.KtExtKt;
import com.govee.base2newth.ThConsV1;
import com.govee.base2newth.bbq.ConsV1;
import com.govee.base2newth.chart.ChartVisibleConfig;
import com.govee.base2newth.chart.DataGroup;
import com.govee.base2newth.chart.H71xxMergeBarChartView;
import com.govee.base2newth.chart.IChart;
import com.govee.base2newth.chart.IntervalType;
import com.govee.base2newth.chart.ThDetailSTView;
import com.govee.base2newth.chart.ThTrendChart4Mode;
import com.govee.base2newth.chart.TimeUtil;
import com.govee.base2newth.config.WarnConfig;
import com.govee.base2newth.config.WarnRange;
import com.govee.base2newth.data.DataConfig;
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
import com.govee.base2newth.db.DbDataViewMode;
import com.govee.base2newth.db.TemHum;
import com.govee.base2newth.net.IThNet;
import com.govee.base2newth.net.RequestUpdateLatestData;
import com.govee.base_h71xx.sku_base.BaseConsV1;
import com.govee.base_h71xx.sku_base.adjust.component.ServiceChartDataConfig;
import com.govee.base_h71xx.sku_base.chart.ChartController4Mode;
import com.govee.base_h71xx.sku_base.chart.ChartControllerOnlyHum4Mode;
import com.govee.base_h71xx.sku_base.chart.ExportDataAcH7xx;
import com.govee.base_h71xx.sku_base.chart.adapter.ChartModeAdapter;
import com.govee.base_h71xx.sku_base.chart.bean.ChartModeBean;
import com.govee.base_h71xx.sku_base.chart.event.ChartReadReqEvent;
import com.govee.base_h71xx.sku_base.chart.event.ReportChartReqEvent;
import com.govee.base_h71xx.sku_base.chart.readData.ble.ChartNotifyParser;
import com.govee.base_h71xx.sku_base.chart.viewmodel.AbsChartDataComm;
import com.govee.base_h71xx.sku_base.chart.viewmodel.Chart4BleViewModel;
import com.govee.base_h71xx.sku_base.chart.viewmodel.H71xxChartViewModel;
import com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xx;
import com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xxNew;
import com.govee.ble.event.BTStatusEvent;
import com.govee.db.table.H7129ChartViewInfo;
import com.govee.db.table.H71xxModeChartTable;
import com.govee.home.R2;
import com.govee.home.account.config.AccountConfig;
import com.govee.ui.R;
import com.govee.ui.dialog.HintDialog2;
import com.ihoment.base2app.BaseApplication;
import com.ihoment.base2app.Cache;
import com.ihoment.base2app.ext.ExtKt;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.network.ErrorResponse;
import com.ihoment.base2app.network.Network;
import com.ihoment.base2app.util.AppUtil;
import com.ihoment.base2app.util.CaughtRunnable;
import com.ihoment.base2app.util.ResUtil;
import com.zhy.android.percent.support.PercentLayoutHelper;
import com.zhy.android.percent.support.PercentRelativeLayout;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nH71xxThChartDetailAc.kt\nKotlin\n*S Kotlin\n*F\n+ 1 H71xxThChartDetailAc.kt\ncom/govee/base_h71xx/sku_base/chart/H71xxThChartDetailAc\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,1326:1\n18#2,4:1327\n18#2,4:1331\n18#2,4:1335\n18#2,4:1339\n18#2,4:1348\n18#2,4:1355\n18#2,4:1376\n18#2,4:1386\n18#2,4:1407\n18#2,4:1415\n18#2,4:1423\n18#2,4:1446\n18#2,4:1450\n18#2,4:1454\n32#2,4:1458\n63#2,4:1462\n63#2,4:1466\n18#2,4:1470\n18#2,4:1474\n18#2,4:1478\n63#2,4:1482\n18#2,4:1486\n18#2,4:1490\n63#2,4:1494\n18#2,4:1498\n18#2,4:1502\n18#2,4:1506\n1869#3,2:1343\n774#3:1345\n865#3,2:1346\n774#3:1352\n865#3,2:1353\n1491#3:1359\n1516#3,3:1360\n1519#3,3:1370\n1068#3:1375\n774#3:1380\n865#3,2:1381\n774#3:1383\n865#3,2:1384\n1491#3:1390\n1516#3,3:1391\n1519#3,3:1401\n1068#3:1406\n774#3:1411\n865#3,2:1412\n1869#3:1414\n1870#3:1419\n774#3:1420\n865#3,2:1421\n1491#3:1427\n1516#3,3:1428\n1519#3,3:1438\n1068#3:1443\n1869#3,2:1444\n384#4,7:1363\n384#4,7:1394\n384#4,7:1431\n216#5,2:1373\n216#5,2:1404\n216#5,2:1441\n*S KotlinDebug\n*F\n+ 1 H71xxThChartDetailAc.kt\ncom/govee/base_h71xx/sku_base/chart/H71xxThChartDetailAc\n*L\n179#1:1327,4\n180#1:1331,4\n182#1:1335,4\n186#1:1339,4\n462#1:1348,4\n470#1:1355,4\n506#1:1376,4\n522#1:1386,4\n566#1:1407,4\n576#1:1415,4\n585#1:1423,4\n686#1:1446,4\n689#1:1450,4\n833#1:1454,4\n847#1:1458,4\n870#1:1462,4\n882#1:1466,4\n889#1:1470,4\n893#1:1474,4\n897#1:1478,4\n903#1:1482,4\n950#1:1486,4\n996#1:1490,4\n999#1:1494,4\n1003#1:1498,4\n1005#1:1502,4\n293#1:1506,4\n217#1:1343,2\n454#1:1345\n454#1:1346,2\n467#1:1352\n467#1:1353,2\n475#1:1359\n475#1:1360,3\n475#1:1370,3\n491#1:1375\n507#1:1380\n507#1:1381,2\n519#1:1383\n519#1:1384,2\n529#1:1390\n529#1:1391,3\n529#1:1401,3\n551#1:1406\n567#1:1411\n567#1:1412,2\n575#1:1414\n575#1:1419\n582#1:1420\n582#1:1421,2\n590#1:1427\n590#1:1428,3\n590#1:1438,3\n607#1:1443\n640#1:1444,2\n475#1:1363,7\n529#1:1394,7\n590#1:1431,7\n476#1:1373,2\n530#1:1404,2\n591#1:1441,2\n*E\n"})
/* loaded from: classes9.dex */
public final class H71xxThChartDetailAc extends BaseRPNetActivity {
    private static final float A1 = 0.137f;
    private static final int B1 = 100;
    private static final int C1 = 101;
    private static final int D1 = 102;
    private static long F1 = 0;

    @NotNull
    public static final String G1 = "test_chart";
    private static final int z1 = 120;
    private DbDataViewMode A;
    private H71xxThActivityDeviceDetailBinding B;
    private String G;
    private String H;
    private String L;
    private int M;

    @Nullable
    private String N;
    private int P;
    private int Q;
    private boolean R;
    private boolean S;
    private boolean V;
    private ChartController4Mode V0;

    @Nullable
    private IServiceDataOp W;
    private Chart4BleViewModel X;
    private H71xxChartViewModel Y;
    private boolean Z;

    @Nullable
    private ChartControllerOnlyHum4Mode j1;

    @Nullable
    private HandlerThread k1;

    @Nullable
    private Handler l1;
    private long m1;
    private long n1;
    private long o1;

    /* renamed from: r1, reason: collision with root package name */
    private boolean f78805r1;

    /* renamed from: s1, reason: collision with root package name */
    private int f78806s1;

    /* renamed from: t1, reason: collision with root package name */
    private int f78807t1;
    private boolean u1;

    /* renamed from: v1, reason: collision with root package name */
    @NotNull
    private final Handler f78808v1;

    /* renamed from: w1, reason: collision with root package name */
    private boolean f78809w1;

    @NotNull
    private final Runnable x1;

    @NotNull
    public static final Companion y1 = new Companion(null);
    private static int E1 = 60000;

    @NotNull
    private final List<H71xxModeChartTable> T = new ArrayList();

    /* renamed from: k0, reason: collision with root package name */
    @Nullable
    private DataGroup f78803k0 = DataGroup.hour;
    private int p1 = 1;

    /* renamed from: q1, reason: collision with root package name */
    @NotNull
    private List<? extends TemHum> f78804q1 = new ArrayList();

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return H71xxThChartDetailAc.E1;
        }

        public final long b() {
            return H71xxThChartDetailAc.F1;
        }

        public final void c(int i2) {
            H71xxThChartDetailAc.E1 = i2;
        }

        public final void d(long j2) {
            H71xxThChartDetailAc.F1 = j2;
        }

        private Companion() {
        }
    }

    public /* synthetic */ class WhenMappings {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f78810a;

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
            f78810a = iArr;
        }
    }

    public H71xxThChartDetailAc() {
        final Looper mainLooper = Looper.getMainLooper();
        this.f78808v1 = new Handler(mainLooper) { // from class: com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc$mainHandler$1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                this.f78826a.P2(msg.what);
            }
        };
        this.x1 = new H71xxThChartDetailAc$chartRunnable$1(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A3() {
        String str;
        String str2;
        int i2;
        ArrayList arrayList;
        String str3;
        String str4;
        if (ServiceChartDataConfig.f78086a.d(Integer.valueOf(this.M))) {
            long jT2 = T2();
            List<? extends TemHum> list = this.f78804q1;
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it2 = list.iterator();
            while (true) {
                str = "sku";
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                TemHum temHum = (TemHum) next;
                H71xxChartCons h71xxChartCons = H71xxChartCons.f78777a;
                Integer numH = h71xxChartCons.h(this.M, temHum.getModeGear());
                if (numH == null) {
                    String str5 = this.G;
                    if (str5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sku");
                        str4 = null;
                    } else {
                        str4 = str5;
                    }
                    numH = Integer.valueOf(h71xxChartCons.g(str4, temHum.getModeGear()));
                }
                if (temHum.getTime() >= jT2 && temHum.getModeGear() > 0) {
                    if (numH.intValue() != ResUtil.getColor(R.color.ui_color_block_style_53_6_color)) {
                        arrayList2.add(next);
                    }
                }
            }
            SafeLog.Companion companion = SafeLog.Companion;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(G1, "有效数据 size = " + arrayList2.size());
            }
            ArrayList arrayList3 = new ArrayList();
            int i3 = 0;
            while (i3 < 6) {
                ArrayList arrayList4 = new ArrayList();
                int size = arrayList2.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList2.get(i5);
                    i5++;
                    TemHum temHum2 = (TemHum) obj;
                    int i6 = i3;
                    if ((i3 * 600000) + jT2 <= temHum2.getTime()) {
                        long time = temHum2.getTime();
                        str3 = str;
                        if (time < ((i6 + 1) * 600000) + jT2) {
                            arrayList4.add(obj);
                        }
                    } else {
                        str3 = str;
                    }
                    str = str3;
                    i3 = i6;
                }
                String str6 = str;
                int i7 = i3;
                SafeLog.Companion companion2 = SafeLog.Companion;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    int size2 = arrayList4.size();
                    StringBuilder sb = new StringBuilder();
                    i2 = i7;
                    sb.append(i2);
                    sb.append("小时数据量=");
                    sb.append(size2);
                    LogInfra.Log.d(G1, sb.toString());
                } else {
                    i2 = i7;
                }
                long j2 = jT2 + (i2 * 600000);
                String chartTimeByHM = TimeUtil.getChartTimeByHM(j2);
                int size3 = arrayList4.size();
                ArrayList arrayList5 = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int size4 = arrayList4.size();
                int i8 = 0;
                while (i8 < size4) {
                    Object obj2 = arrayList4.get(i8);
                    i8++;
                    Integer numValueOf = Integer.valueOf(((TemHum) obj2).getModeGear());
                    Object obj3 = linkedHashMap.get(numValueOf);
                    if (obj3 == null) {
                        arrayList = arrayList2;
                        ArrayList arrayList6 = new ArrayList();
                        linkedHashMap.put(numValueOf, arrayList6);
                        obj3 = arrayList6;
                    } else {
                        arrayList = arrayList2;
                    }
                    ((List) obj3).add(obj2);
                    arrayList2 = arrayList;
                }
                ArrayList arrayList7 = arrayList2;
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    int iIntValue = ((Number) entry.getKey()).intValue();
                    List list2 = (List) entry.getValue();
                    H71xxChartCons h71xxChartCons2 = H71xxChartCons.f78777a;
                    Integer numH2 = h71xxChartCons2.h(this.M, iIntValue);
                    if (numH2 == null) {
                        String str7 = this.G;
                        if (str7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(str6);
                            str7 = null;
                        }
                        numH2 = Integer.valueOf(h71xxChartCons2.g(str7, iIntValue));
                    }
                    arrayList5.add(new H7129ChartViewInfo.SubSection(numH2.intValue(), iIntValue, list2.size(), 0L, 8, null));
                }
                Intrinsics.checkNotNull(chartTimeByHM);
                arrayList3.add(new H7129ChartViewInfo(chartTimeByHM, size3, j2, CollectionsKt.sortedWith(arrayList5, new Comparator() { // from class: com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc$showHourBarChartView$$inlined$sortedByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t2, T t3) {
                        return ComparisonsKt.compareValues(Long.valueOf(((H7129ChartViewInfo.SubSection) t3).c()), Long.valueOf(((H7129ChartViewInfo.SubSection) t2).c()));
                    }
                })));
                i3 = i2 + 1;
                str = str6;
                arrayList2 = arrayList7;
            }
            String str8 = str;
            H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding = this.B;
            if (h71xxThActivityDeviceDetailBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBind");
                h71xxThActivityDeviceDetailBinding = null;
            }
            H71xxMergeBarChartView h71xxMergeBarChartView = h71xxThActivityDeviceDetailBinding.f74982d;
            String str9 = this.G;
            if (str9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str8);
                str2 = null;
            } else {
                str2 = str9;
            }
            h71xxMergeBarChartView.i(str2, arrayList3, 3, S2());
            B3(jT2, 3600000 + jT2);
        }
    }

    private final void B3(long j2, long j3) {
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding = this.B;
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding2 = null;
        if (h71xxThActivityDeviceDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding = null;
        }
        h71xxThActivityDeviceDetailBinding.f74987r1.setText(TimeFormatM.getInstance().o(j2));
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding3 = this.B;
        if (h71xxThActivityDeviceDetailBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
        } else {
            h71xxThActivityDeviceDetailBinding2 = h71xxThActivityDeviceDetailBinding3;
        }
        h71xxThActivityDeviceDetailBinding2.f74986q1.setText(TimeFormatM.getInstance().o(j3 - 1));
    }

    private final void C3() {
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(TAG, "---------启动蓝牙读数据");
        }
        THMemoryUtil.getInstance().i(true);
        DataConfig dataConfig = DataConfig.read();
        String str = this.G;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sku");
            str = null;
        }
        String str3 = this.H;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("device");
            str3 = null;
        }
        long lastDataClearTime = dataConfig.getLastDataClearTime(str, str3);
        if (lastDataClearTime >= System.currentTimeMillis()) {
            lastDataClearTime = -1;
        }
        String TAG2 = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        companion.i(TAG2, "startReadData(), 上一次的结束时间：" + lastDataClearTime);
        Chart4BleViewModel chart4BleViewModel = this.X;
        if (chart4BleViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bleOp4Detail");
            chart4BleViewModel = null;
        }
        chart4BleViewModel.s();
        String str4 = this.G;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sku");
            str4 = null;
        }
        String str5 = this.H;
        if (str5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("device");
        } else {
            str2 = str5;
        }
        new ChartReadReqEvent(str4, str2, lastDataClearTime).h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D3(int i2) {
        String str;
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding = this.B;
        String str2 = null;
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
        if (i2 == i3) {
            A3();
            str = ParamFixedValue.f27056f1;
        } else if (i2 == i5) {
            y3();
            str = ParamFixedValue.f27060g1;
        } else if (i2 == i6) {
            w3();
            str = ParamFixedValue.f27063h1;
        } else {
            str = null;
        }
        if (str != null) {
            String str3 = this.G;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sku");
            } else {
                str2 = str3;
            }
            Ex4RecordKt.recordUseCnt(ParamKey.B0, str2 + "_" + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E3() {
    }

    private final void F3(boolean z2) {
        if (h1()) {
            return;
        }
        THMemoryUtil.getInstance().i(false);
        this.u1 = z2;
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
            I3();
            this.R = false;
            return;
        }
        this.R = true;
        p3();
        v3();
        if (this.Z) {
            return;
        }
        this.Z = true;
        x3();
    }

    private final void G3(int i2) {
        if (h1()) {
            return;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(0, i2 - this.f78806s1);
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

    private final void H3(TemHum temHum) {
        String str;
        if (AccountConfig.read().isHadToken()) {
            if (ServiceChartDataConfig.f78086a.c(this.M)) {
                str = temHum.getModeGear() + "," + temHum.getTem() + "," + temHum.getHum() + "," + temHum.getTime();
            } else {
                str = temHum.getTem() + "," + temHum.getHum() + "," + temHum.getTime();
            }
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

    private final void I3() {
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding = this.B;
        if (h71xxThActivityDeviceDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding = null;
        }
        h71xxThActivityDeviceDetailBinding.f74992y.setText(R.string.fresh_des_loading);
    }

    private final void J2() {
        IServiceDataOp iServiceDataOp = this.W;
        Chart4BleViewModel chart4BleViewModel = null;
        Boolean boolValueOf = iServiceDataOp != null ? Boolean.valueOf(iServiceDataOp.inServicing()) : null;
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "开始加载蓝牙数据， inServicing = " + boolValueOf);
        }
        if (!AbsChartDataComm.m1.a() && ExtKt.isFalse(boolValueOf)) {
            if (this.f78809w1) {
                C3();
                return;
            }
            Chart4BleViewModel chart4BleViewModel2 = this.X;
            if (chart4BleViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bleOp4Detail");
            } else {
                chart4BleViewModel = chart4BleViewModel2;
            }
            chart4BleViewModel.checkBleLoadData();
        }
    }

    private final void J3(int i2) {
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

    private final void K2() {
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
            String TAG2 = this.f26536c;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.i(TAG2, "checkFreshFull()图表数据准备中；不隐藏刷新 ");
                return;
            }
            return;
        }
        Chart4BleViewModel chart4BleViewModel = this.X;
        if (chart4BleViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bleOp4Detail");
            chart4BleViewModel = null;
        }
        boolean zInBleing = chart4BleViewModel.inBleing();
        String TAG3 = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG3, "蓝牙是否连接 = " + zInBleing);
        }
        IServiceDataOp iServiceDataOp = this.W;
        Intrinsics.checkNotNull(iServiceDataOp);
        boolean zInServicing = iServiceDataOp.inServicing();
        String TAG4 = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG4, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG4, "服务器数据是否加载中 = " + zInServicing);
        }
        if (zInBleing || zInServicing) {
            return;
        }
        F3(false);
    }

    private final void K3() {
        String str;
        if (h1()) {
            return;
        }
        if (this.m1 > 0) {
            String strR = TimeFormatM.getInstance().r(this.m1);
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

    private final void L2() {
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
        F3(layoutParams.height >= screenWidth);
    }

    private final void L3(boolean z2) {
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
    public final void M2(boolean z2, boolean z5) {
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(TAG, "dataOver() readOver = " + z5);
        }
        THMemoryUtil.getInstance().i(false);
        IServiceDataOp iServiceDataOp = this.W;
        Intrinsics.checkNotNull(iServiceDataOp);
        iServiceDataOp.uploadData();
        x3();
        AnalyticsRecorder analyticsRecorder = AnalyticsRecorder.getInstance();
        String str = this.G;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sku");
            str = null;
        }
        analyticsRecorder.f("use_count", str, z5 ? ParamFixedValue.G0 : ParamFixedValue.H0);
        if (z5) {
            J3(100);
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new H71xxThChartDetailAc$dataOver$2(this, null), 2, null);
        } else {
            if (!z2 || AbsChartDataComm.m1.a()) {
                return;
            }
            y1(R.string.h5072_read_ble_data_fail);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M3(long j2, long j3, IntervalType intervalType) {
        String strO;
        String strO2;
        if (isDestroyed()) {
            return;
        }
        DataGroup dataGroup = this.f78803k0;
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

    private final void N2() {
        if (this.V) {
            return;
        }
        this.V = true;
        ChartController4Mode chartController4Mode = this.V0;
        if (chartController4Mode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chartOp");
            chartController4Mode = null;
        }
        chartController4Mode.destroy();
        ChartControllerOnlyHum4Mode chartControllerOnlyHum4Mode = this.j1;
        if (chartControllerOnlyHum4Mode != null) {
            chartControllerOnlyHum4Mode.destroy();
        }
        Handler handler = this.l1;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        H1();
        this.f78808v1.removeCallbacksAndMessages(null);
        HandlerThread handlerThread = this.k1;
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
    public final void O2() {
        IServiceDataOp iServiceDataOp = this.W;
        Intrinsics.checkNotNull(iServiceDataOp);
        boolean zInServicing = iServiceDataOp.inServicing();
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "doCheckDataStep() inServicing = " + zInServicing + "  fullFreshShow：" + this.u1);
        }
        if (!this.u1 || zInServicing) {
            return;
        }
        String TAG2 = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG2, "若当前处于蓝牙数据加载中，则提示加载失败");
        }
        M2(false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P2(int i2) {
        switch (i2) {
            case 100:
                K3();
                break;
            case 101:
                K2();
                break;
            case 102:
                J2();
                break;
        }
    }

    private final IChart Q2() {
        if (ServiceChartDataConfig.f78086a.f(Integer.valueOf(this.M))) {
            return this.j1;
        }
        ChartController4Mode chartController4Mode = this.V0;
        if (chartController4Mode != null) {
            return chartController4Mode;
        }
        Intrinsics.throwUninitializedPropertyAccessException("chartOp");
        return null;
    }

    private final IntervalType R2(DataGroup dataGroup) {
        IntervalType intervalType = IntervalType.hour_15_min;
        int i2 = WhenMappings.f78810a[dataGroup.ordinal()];
        return i2 != 1 ? i2 != 2 ? intervalType : IntervalType.day_8_hour : IntervalType.week_1_day;
    }

    private final List<Triple<String, Integer, Integer>> S2() {
        ArrayList arrayList = new ArrayList();
        H71xxChartCons h71xxChartCons = H71xxChartCons.f78777a;
        String str = this.G;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sku");
            str = null;
        }
        List<ChartModeBean> listC = h71xxChartCons.c(str);
        if (listC.size() == 0) {
            listC = h71xxChartCons.d(this.M);
        }
        for (ChartModeBean chartModeBean : listC) {
            arrayList.add(new Triple(chartModeBean.getName(), Integer.valueOf(chartModeBean.getColorResId()), Integer.valueOf(chartModeBean.getModeValue())));
        }
        return arrayList;
    }

    private final long T2() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long j2 = 1000;
        return (calendar.getTimeInMillis() / j2) * j2;
    }

    private final long U2() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long j2 = 1000;
        return (calendar.getTimeInMillis() / j2) * j2;
    }

    private final long V2() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long j2 = 1000;
        return (calendar.getTimeInMillis() / j2) * j2;
    }

    private final void W2() {
        Chart4BleViewModel chart4BleViewModel;
        String str;
        String str2;
        String str3;
        this.X = (Chart4BleViewModel) new ViewModelProvider(this).get(Chart4BleViewModel.class);
        this.Y = (H71xxChartViewModel) new ViewModelProvider(this).get(H71xxChartViewModel.class);
        Chart4BleViewModel chart4BleViewModel2 = this.X;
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
        String str6 = this.L;
        if (str6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bleAddress");
            str3 = null;
        } else {
            str3 = str6;
        }
        chart4BleViewModel.p(str, str2, str3, new IBleOp4DetailResult() { // from class: com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc$initBleOp$1
            @Override // com.govee.base2newth.data.IBleOp4DetailResult
            public void bleDisconnect() {
                SafeLog.Companion companion = SafeLog.Companion;
                String str7 = ((AbsBaseActivity) this.f78812a).f26536c;
                Intrinsics.checkNotNullExpressionValue(str7, "access$getTAG$p$s-266835909(...)");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.w(str7, "-------------bleDisconnect");
                }
                THMemoryUtil.getInstance().i(false);
                this.f78812a.O2();
            }

            @Override // com.govee.base2newth.data.IBleOp4DetailResult
            public void bleUnable() {
                SafeLog.Companion companion = SafeLog.Companion;
                String str7 = ((AbsBaseActivity) this.f78812a).f26536c;
                Intrinsics.checkNotNullExpressionValue(str7, "access$getTAG$p$s-266835909(...)");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.w(str7, "-------------bleUnable");
                }
                THMemoryUtil.getInstance().i(false);
                this.f78812a.E3();
                this.f78812a.O2();
            }

            @Override // com.govee.base2newth.data.IBleOp4DetailResult
            public void dataLoading() {
                SafeLog.Companion companion = SafeLog.Companion;
                String str7 = ((AbsBaseActivity) this.f78812a).f26536c;
                Intrinsics.checkNotNullExpressionValue(str7, "access$getTAG$p$s-266835909(...)");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.w(str7, "-------------dataLoading");
                }
                this.f78812a.f78808v1.sendEmptyMessage(101);
            }

            @Override // com.govee.base2newth.data.IBleOp4DetailResult
            public void inBleComming() {
                SafeLog.Companion companion = SafeLog.Companion;
                String str7 = ((AbsBaseActivity) this.f78812a).f26536c;
                Intrinsics.checkNotNullExpressionValue(str7, "access$getTAG$p$s-266835909(...)");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.w(str7, "-------------inBleComming");
                }
                this.f78812a.E3();
            }

            @Override // com.govee.base2newth.data.IBleOp4DetailResult
            public void infoOver() {
                SafeLog.Companion companion = SafeLog.Companion;
                String str7 = ((AbsBaseActivity) this.f78812a).f26536c;
                Intrinsics.checkNotNullExpressionValue(str7, "access$getTAG$p$s-266835909(...)");
                H71xxThChartDetailAc h71xxThChartDetailAc = this.f78812a;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.d(str7, "infoOver() fullFreshShow = " + h71xxThChartDetailAc.u1);
                }
                if (this.f78812a.u1) {
                    this.f78812a.f78808v1.sendEmptyMessage(102);
                }
            }

            @Override // com.govee.base2newth.data.IBleOp4DetailResult
            public void showChart() {
                SafeLog.Companion companion = SafeLog.Companion;
                String str7 = ((AbsBaseActivity) this.f78812a).f26536c;
                Intrinsics.checkNotNullExpressionValue(str7, "access$getTAG$p$s-266835909(...)");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.d(str7, " bleOp showChart");
                }
                this.f78812a.M2(false, false);
            }
        }, new IBleOpOver() { // from class: com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc$initBleOp$2
            @Override // com.govee.base_h71xx.sku_base.chart.IBleOpOver
            public void bleOpOver() {
                SafeLog.Companion companion = SafeLog.Companion;
                String str7 = ((AbsBaseActivity) this.f78813a).f26536c;
                Intrinsics.checkNotNullExpressionValue(str7, "access$getTAG$p$s-266835909(...)");
                H71xxThChartDetailAc h71xxThChartDetailAc = this.f78813a;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.d(str7, "----蓝牙加载结束 fullFreshShow:" + h71xxThChartDetailAc.u1);
                }
                THMemoryUtil.getInstance().i(false);
                if (this.f78813a.u1) {
                    this.f78813a.f78808v1.sendEmptyMessage(102);
                }
            }

            @Override // com.govee.base_h71xx.sku_base.chart.IBleOpOver
            public void ignoreBleReadData() {
                SafeLog.Companion companion = SafeLog.Companion;
                String str7 = ((AbsBaseActivity) this.f78813a).f26536c;
                Intrinsics.checkNotNullExpressionValue(str7, "access$getTAG$p$s-266835909(...)");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.d(str7, "ignoreBleReadData");
                }
                THMemoryUtil.getInstance().i(false);
                this.f78813a.O2();
                this.f78813a.f78808v1.sendEmptyMessage(101);
            }
        });
    }

    private final void X2() {
        View viewFindViewById = findViewById(com.govee.base2newth.R.id.dpContainer);
        View viewFindViewById2 = findViewById(com.govee.base2newth.R.id.vpdContainer);
        D3(com.govee.base2newth.R.id.group_hour);
        ChartController4Mode chartController4Mode = this.V0;
        ChartController4Mode chartController4Mode2 = null;
        if (chartController4Mode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chartOp");
            chartController4Mode = null;
        }
        chartController4Mode.x(new ChartController4Mode.ChartListener() { // from class: com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc$initChart$1
            @Override // com.govee.base_h71xx.sku_base.chart.ChartController4Mode.ChartListener
            public void beScale() {
                this.f78814a.f78803k0 = null;
                this.f78814a.D3(-1);
            }

            @Override // com.govee.base_h71xx.sku_base.chart.ChartController4Mode.ChartListener
            public void timeChange(final long j2, final long j3, final IntervalType intervalType) {
                final H71xxThChartDetailAc h71xxThChartDetailAc = this.f78814a;
                h71xxThChartDetailAc.runOnUiThread(new CaughtRunnable() { // from class: com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc$initChart$1$timeChange$1
                    @Override // com.ihoment.base2app.util.CaughtRunnable
                    protected void runSafe() {
                        h71xxThChartDetailAc.M3(j2, j3, intervalType);
                    }
                });
            }
        });
        ChartControllerOnlyHum4Mode chartControllerOnlyHum4Mode = this.j1;
        if (chartControllerOnlyHum4Mode != null) {
            chartControllerOnlyHum4Mode.x(new ChartControllerOnlyHum4Mode.ChartListener() { // from class: com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc$initChart$2
                @Override // com.govee.base_h71xx.sku_base.chart.ChartControllerOnlyHum4Mode.ChartListener
                public void beScale() {
                    this.f78818a.f78803k0 = null;
                    this.f78818a.D3(-1);
                }

                @Override // com.govee.base_h71xx.sku_base.chart.ChartControllerOnlyHum4Mode.ChartListener
                public void timeChange(final long j2, final long j3, final IntervalType intervalType) {
                    final H71xxThChartDetailAc h71xxThChartDetailAc = this.f78818a;
                    h71xxThChartDetailAc.runOnUiThread(new CaughtRunnable() { // from class: com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc$initChart$2$timeChange$1
                        @Override // com.ihoment.base2app.util.CaughtRunnable
                        protected void runSafe() {
                            h71xxThChartDetailAc.M3(j2, j3, intervalType);
                        }
                    });
                }
            });
        }
        Intrinsics.checkNotNull(viewFindViewById);
        Ext4ViewKt.visibleByBoolean(viewFindViewById, this.p1 == 1);
        Intrinsics.checkNotNull(viewFindViewById2);
        Ext4ViewKt.visibleByBoolean(viewFindViewById2, this.p1 == 1);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding = this.B;
        if (h71xxThActivityDeviceDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding = null;
        }
        ThTrendChart4Mode thTrendChart4Mode = h71xxThActivityDeviceDetailBinding.P;
        ChartController4Mode chartController4Mode3 = this.V0;
        if (chartController4Mode3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chartOp");
            chartController4Mode3 = null;
        }
        thTrendChart4Mode.setChart(chartController4Mode3);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding2 = this.B;
        if (h71xxThActivityDeviceDetailBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding2 = null;
        }
        h71xxThActivityDeviceDetailBinding2.l1.setChart(Q2());
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding3 = this.B;
        if (h71xxThActivityDeviceDetailBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding3 = null;
        }
        h71xxThActivityDeviceDetailBinding3.f74985p.f.setChart(Q2());
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding4 = this.B;
        if (h71xxThActivityDeviceDetailBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding4 = null;
        }
        h71xxThActivityDeviceDetailBinding4.f74988s1.f75241y.setChart(Q2());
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
        DbDataViewMode dbDataViewMode = this.A;
        if (dbDataViewMode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewMode");
            dbDataViewMode = null;
        }
        dbDataViewMode.x(this.P, this.Q);
        ChartController4Mode chartController4Mode4 = this.V0;
        if (chartController4Mode4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chartOp");
        } else {
            chartController4Mode2 = chartController4Mode4;
        }
        chartController4Mode2.D(new ChartController4Mode.UpdateDataListener() { // from class: com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc$initChart$3

            public /* synthetic */ class WhenMappings {

                /* renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f78823a;

                static {
                    int[] iArr = new int[DataGroup.values().length];
                    try {
                        iArr[DataGroup.hour.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[DataGroup.week.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f78823a = iArr;
                }
            }

            @Override // com.govee.base_h71xx.sku_base.chart.ChartController4Mode.UpdateDataListener
            public void update() {
                DataGroup dataGroup = this.f78822a.f78803k0;
                int i2 = dataGroup == null ? -1 : WhenMappings.f78823a[dataGroup.ordinal()];
                if (i2 == 1) {
                    this.f78822a.A3();
                } else if (i2 != 2) {
                    this.f78822a.y3();
                } else {
                    this.f78822a.w3();
                }
            }
        });
        ChartControllerOnlyHum4Mode chartControllerOnlyHum4Mode2 = this.j1;
        if (chartControllerOnlyHum4Mode2 != null) {
            chartControllerOnlyHum4Mode2.D(new ChartControllerOnlyHum4Mode.UpdateDataListener() { // from class: com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc$initChart$4

                public /* synthetic */ class WhenMappings {

                    /* renamed from: a, reason: collision with root package name */
                    public static final /* synthetic */ int[] f78825a;

                    static {
                        int[] iArr = new int[DataGroup.values().length];
                        try {
                            iArr[DataGroup.hour.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[DataGroup.week.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        f78825a = iArr;
                    }
                }

                @Override // com.govee.base_h71xx.sku_base.chart.ChartControllerOnlyHum4Mode.UpdateDataListener
                public void update() {
                    DataGroup dataGroup = this.f78824a.f78803k0;
                    int i2 = dataGroup == null ? -1 : WhenMappings.f78825a[dataGroup.ordinal()];
                    if (i2 == 1) {
                        this.f78824a.A3();
                    } else if (i2 != 2) {
                        this.f78824a.y3();
                    } else {
                        this.f78824a.w3();
                    }
                }
            });
        }
    }

    private final void Y2() {
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding = this.B;
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding2 = null;
        if (h71xxThActivityDeviceDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding = null;
        }
        Ext4ViewKt.clickWithTrigger$default(h71xxThActivityDeviceDetailBinding.f74989v, 0L, new Function1() { // from class: com.govee.base_h71xx.sku_base.chart.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return H71xxThChartDetailAc.Z2(this.f78889c, (TextView) obj);
            }
        }, 1, null);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding3 = this.B;
        if (h71xxThActivityDeviceDetailBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding3 = null;
        }
        Ext4ViewKt.clickWithTrigger$default(h71xxThActivityDeviceDetailBinding3.R, 0L, new Function1() { // from class: com.govee.base_h71xx.sku_base.chart.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return H71xxThChartDetailAc.a3(this.f78890c, (ImageView) obj);
            }
        }, 1, null);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding4 = this.B;
        if (h71xxThActivityDeviceDetailBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding4 = null;
        }
        Ext4ViewKt.clickWithTrigger$default(h71xxThActivityDeviceDetailBinding4.f74983g, 0L, new Function1() { // from class: com.govee.base_h71xx.sku_base.chart.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return H71xxThChartDetailAc.b3(this.f78891c, (ImageView) obj);
            }
        }, 1, null);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding5 = this.B;
        if (h71xxThActivityDeviceDetailBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding5 = null;
        }
        Ext4ViewKt.clickWithTrigger$default(h71xxThActivityDeviceDetailBinding5.f74985p.f75184v, 0L, new Function1() { // from class: com.govee.base_h71xx.sku_base.chart.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return H71xxThChartDetailAc.c3(this.f78892c, (ImageView) obj);
            }
        }, 1, null);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding6 = this.B;
        if (h71xxThActivityDeviceDetailBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding6 = null;
        }
        Ext4ViewKt.clickWithTrigger$default(h71xxThActivityDeviceDetailBinding6.f74988s1.f, 0L, new Function1() { // from class: com.govee.base_h71xx.sku_base.chart.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return H71xxThChartDetailAc.d3(this.f78893c, (ImageView) obj);
            }
        }, 1, null);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding7 = this.B;
        if (h71xxThActivityDeviceDetailBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding7 = null;
        }
        Ext4ViewKt.clickWithTrigger$default(h71xxThActivityDeviceDetailBinding7.G, 0L, new Function1() { // from class: com.govee.base_h71xx.sku_base.chart.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return H71xxThChartDetailAc.e3(this.f78894c, (View) obj);
            }
        }, 1, null);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding8 = this.B;
        if (h71xxThActivityDeviceDetailBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding8 = null;
        }
        Ext4ViewKt.clickWithTrigger$default(h71xxThActivityDeviceDetailBinding8.A, 0L, new Function1() { // from class: com.govee.base_h71xx.sku_base.chart.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return H71xxThChartDetailAc.f3(this.f78895c, (View) obj);
            }
        }, 1, null);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding9 = this.B;
        if (h71xxThActivityDeviceDetailBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding9 = null;
        }
        Ext4ViewKt.clickWithTrigger$default(h71xxThActivityDeviceDetailBinding9.B, 0L, new Function1() { // from class: com.govee.base_h71xx.sku_base.chart.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return H71xxThChartDetailAc.g3(this.f78881c, (View) obj);
            }
        }, 1, null);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding10 = this.B;
        if (h71xxThActivityDeviceDetailBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
        } else {
            h71xxThActivityDeviceDetailBinding2 = h71xxThActivityDeviceDetailBinding10;
        }
        h71xxThActivityDeviceDetailBinding2.m1.setOnSwitchTimeListener(new ThDetailSTView.OnSwitchTimeListener() { // from class: com.govee.base_h71xx.sku_base.chart.g
            @Override // com.govee.base2newth.chart.ThDetailSTView.OnSwitchTimeListener
            public final void onSwitchTime(boolean z2) {
                H71xxThChartDetailAc.h3(this.f78884a, z2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z2(H71xxThChartDetailAc h71xxThChartDetailAc, TextView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        ExportDataAcH7xx.Companion companion = ExportDataAcH7xx.Q;
        String str = h71xxThChartDetailAc.G;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sku");
            str = null;
        }
        String str3 = h71xxThChartDetailAc.H;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("device");
        } else {
            str2 = str3;
        }
        companion.a(h71xxThChartDetailAc, str, str2);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a3(H71xxThChartDetailAc h71xxThChartDetailAc, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        HintDialog2.showHintDialog2(h71xxThChartDetailAc, ResUtil.getString(R.string.humidity_4_h7141_unbind_dialog_title), ResUtil.getString(R.string.h71xx_chart_remind_day21), ResUtil.getString(R.string.hint_done_got_it));
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b3(H71xxThChartDetailAc h71xxThChartDetailAc, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        h71xxThChartDetailAc.onBackPressed();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c3(H71xxThChartDetailAc h71xxThChartDetailAc, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        h71xxThChartDetailAc.q3();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d3(H71xxThChartDetailAc h71xxThChartDetailAc, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        h71xxThChartDetailAc.s3();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e3(H71xxThChartDetailAc h71xxThChartDetailAc, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        h71xxThChartDetailAc.r3(view);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f3(H71xxThChartDetailAc h71xxThChartDetailAc, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        h71xxThChartDetailAc.r3(view);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g3(H71xxThChartDetailAc h71xxThChartDetailAc, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        h71xxThChartDetailAc.r3(view);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h3(H71xxThChartDetailAc h71xxThChartDetailAc, boolean z2) {
        ChartController4Mode chartController4Mode = h71xxThChartDetailAc.V0;
        if (chartController4Mode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chartOp");
            chartController4Mode = null;
        }
        chartController4Mode.B(z2);
        ChartControllerOnlyHum4Mode chartControllerOnlyHum4Mode = h71xxThChartDetailAc.j1;
        if (chartControllerOnlyHum4Mode != null) {
            chartControllerOnlyHum4Mode.B(z2);
        }
    }

    private final void i3() {
        Intent intent = getIntent();
        this.Q = intent.getIntExtra("intent_ac_hum_cali", 0);
        this.P = intent.getIntExtra("intent_ac_tem_cali", 0);
        String stringExtra = intent.getStringExtra("intent_ac_sku");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.G = stringExtra;
        this.M = intent.getIntExtra(ConsV1.f73401d, 0);
        String stringExtra2 = intent.getStringExtra("intent_ac_key_device");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.H = stringExtra2;
        String stringExtra3 = intent.getStringExtra("intent_ac_key_device_bluetooth_address");
        this.L = stringExtra3 != null ? stringExtra3 : "";
        this.N = intent.getStringExtra("intent_ac_key_device_name");
        this.S = intent.getBooleanExtra("intent_ac_key_unit_type", true);
        this.p1 = intent.getIntExtra(BaseConsV1.f77948v, 1);
        this.M = intent.getIntExtra(ConsV1.f73401d, 0);
    }

    private final void j3() {
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding = this.B;
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding2 = null;
        if (h71xxThActivityDeviceDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding = null;
        }
        RecyclerView recyclerView = h71xxThActivityDeviceDetailBinding.T;
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding3 = this.B;
        if (h71xxThActivityDeviceDetailBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding3 = null;
        }
        RecyclerView recyclerView2 = h71xxThActivityDeviceDetailBinding3.W;
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding4 = this.B;
        if (h71xxThActivityDeviceDetailBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding4 = null;
        }
        RecyclerView recyclerView3 = h71xxThActivityDeviceDetailBinding4.f74985p.f75185w;
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding5 = this.B;
        if (h71xxThActivityDeviceDetailBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding5 = null;
        }
        ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(recyclerView, recyclerView2, recyclerView3, h71xxThActivityDeviceDetailBinding5.f74988s1.f75236g);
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
            List<ChartModeBean> listC = h71xxChartCons.c(str);
            if (listC.size() == 0) {
                listC = h71xxChartCons.d(this.M);
            }
            recyclerView4.setAdapter(new ChartModeAdapter(listC));
        }
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding6 = this.B;
        if (h71xxThActivityDeviceDetailBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding6 = null;
        }
        PercentRelativeLayout runTimeContainer = h71xxThActivityDeviceDetailBinding6.X;
        Intrinsics.checkNotNullExpressionValue(runTimeContainer, "runTimeContainer");
        if (Ext4ViewKt.isVisible(runTimeContainer)) {
            try {
                H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding7 = this.B;
                if (h71xxThActivityDeviceDetailBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBind");
                    h71xxThActivityDeviceDetailBinding7 = null;
                }
                h71xxThActivityDeviceDetailBinding7.V.setLayoutManager(new LinearLayoutManager(this, 0, false));
                H71xxChartCons h71xxChartCons2 = H71xxChartCons.f78777a;
                String str2 = this.G;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sku");
                    str2 = null;
                }
                List<ChartModeBean> listC2 = h71xxChartCons2.c(str2);
                if (listC2.size() == 0) {
                    listC2 = h71xxChartCons2.d(this.M);
                }
                H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding8 = this.B;
                if (h71xxThActivityDeviceDetailBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBind");
                } else {
                    h71xxThActivityDeviceDetailBinding2 = h71xxThActivityDeviceDetailBinding8;
                }
                h71xxThActivityDeviceDetailBinding2.V.setAdapter(new ChartModeAdapter(CollectionsKt.toMutableList((Collection) CollectionsKt.dropLast(listC2, 1))));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private final void k3() {
        DbDataViewMode dbDataViewMode = this.A;
        if (dbDataViewMode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewMode");
            dbDataViewMode = null;
        }
        dbDataViewMode.t().observe(this, new H71xxThChartDetailAc$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.sku_base.chart.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return H71xxThChartDetailAc.l3(this.f78873c, (List) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l3(H71xxThChartDetailAc h71xxThChartDetailAc, List temHums) {
        Intrinsics.checkNotNullParameter(temHums, "temHums");
        if (!temHums.isEmpty()) {
            h71xxThChartDetailAc.f78804q1 = temHums;
            TemHum temHum = (TemHum) temHums.get(temHums.size() - 1);
            h71xxThChartDetailAc.m1 = temHum.getTime();
            h71xxThChartDetailAc.H3(temHum);
            h71xxThChartDetailAc.f78808v1.sendEmptyMessage(100);
            ChartController4Mode chartController4Mode = h71xxThChartDetailAc.V0;
            if (chartController4Mode == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chartOp");
                chartController4Mode = null;
            }
            chartController4Mode.updateRealData(temHums);
            ChartControllerOnlyHum4Mode chartControllerOnlyHum4Mode = h71xxThChartDetailAc.j1;
            if (chartControllerOnlyHum4Mode != null) {
                chartControllerOnlyHum4Mode.updateRealData(temHums);
            }
        }
        h71xxThChartDetailAc.R = false;
        h71xxThChartDetailAc.f78808v1.sendEmptyMessage(101);
        return Unit.f141676a;
    }

    private final void n3() {
        H71xxChartViewModel h71xxChartViewModel;
        IServiceDataOp serviceDataOpH71xx;
        String str;
        String str2;
        H71xxChartViewModel h71xxChartViewModel2;
        this.A = (DbDataViewMode) new ViewModelProvider(this).get(DbDataViewMode.class);
        Lifecycle lifecycle = getLifecycle();
        DbDataViewMode dbDataViewMode = this.A;
        String str3 = null;
        if (dbDataViewMode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewMode");
            dbDataViewMode = null;
        }
        lifecycle.addObserver(dbDataViewMode);
        THMemoryUtil tHMemoryUtil = THMemoryUtil.getInstance();
        String str4 = this.L;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bleAddress");
            str4 = null;
        }
        tHMemoryUtil.f(str4);
        W2();
        boolean booleanExtra = getIntent().getBooleanExtra(BaseConsV1.D, false);
        this.f78809w1 = booleanExtra;
        if (booleanExtra) {
            String str5 = this.G;
            if (str5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sku");
                str = null;
            } else {
                str = str5;
            }
            String str6 = this.H;
            if (str6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("device");
                str2 = null;
            } else {
                str2 = str6;
            }
            H71xxChartViewModel h71xxChartViewModel3 = this.Y;
            if (h71xxChartViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("h71xxChartViewModel");
                h71xxChartViewModel2 = null;
            } else {
                h71xxChartViewModel2 = h71xxChartViewModel3;
            }
            serviceDataOpH71xx = new ServiceDataOpH71xxNew(str, str2, h71xxChartViewModel2, System.currentTimeMillis() - ThConsV1.I);
        } else {
            H71xxChartViewModel h71xxChartViewModel4 = this.Y;
            if (h71xxChartViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("h71xxChartViewModel");
                h71xxChartViewModel = null;
            } else {
                h71xxChartViewModel = h71xxChartViewModel4;
            }
            String str7 = this.G;
            if (str7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sku");
                str7 = null;
            }
            String str8 = this.H;
            if (str8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("device");
            } else {
                str3 = str8;
            }
            serviceDataOpH71xx = new ServiceDataOpH71xx(h71xxChartViewModel, str7, str3, this.M, System.currentTimeMillis() - ThConsV1.I);
        }
        this.W = serviceDataOpH71xx;
        serviceDataOpH71xx.setOpResult(new IServiceDataOpResult() { // from class: com.govee.base_h71xx.sku_base.chart.h
            @Override // com.govee.base2newth.data.IServiceDataOpResult
            public final void loadOver(boolean z2) {
                H71xxThChartDetailAc.o3(this.f78887a, z2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o3(H71xxThChartDetailAc h71xxThChartDetailAc, boolean z2) {
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = h71xxThChartDetailAc.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "服务器数据加载结束 allOver = " + z2);
        }
        h71xxThChartDetailAc.f78808v1.sendEmptyMessage(102);
    }

    private final void p3() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new H71xxThChartDetailAc$loadDataFromService$1(this, null), 2, null);
        IServiceDataOp iServiceDataOp = this.W;
        if (iServiceDataOp != null) {
            iServiceDataOp.loadServiceData();
        }
    }

    private final void q3() {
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
        t3();
    }

    private final void r3(View view) {
        int id = view.getId();
        ChartController4Mode chartController4Mode = null;
        DataGroup dataGroup = id == com.govee.base2newth.R.id.group_hour ? DataGroup.hour : id == com.govee.base2newth.R.id.group_day ? DataGroup.day : id == com.govee.base2newth.R.id.group_week ? DataGroup.week : null;
        if (dataGroup == null || this.f78803k0 == dataGroup) {
            return;
        }
        this.f78803k0 = dataGroup;
        D3(id);
        IntervalType intervalTypeR2 = R2(dataGroup);
        ChartController4Mode chartController4Mode2 = this.V0;
        if (chartController4Mode2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chartOp");
        } else {
            chartController4Mode = chartController4Mode2;
        }
        chartController4Mode.setIntervalType(intervalTypeR2);
        ChartControllerOnlyHum4Mode chartControllerOnlyHum4Mode = this.j1;
        if (chartControllerOnlyHum4Mode != null) {
            chartControllerOnlyHum4Mode.setIntervalType(intervalTypeR2);
        }
    }

    private final void s3() {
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
        u3();
    }

    private final void t3() {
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

    private final void u3() {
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

    private final void v3() {
        Chart4BleViewModel chart4BleViewModel = this.X;
        String str = null;
        if (chart4BleViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bleOp4Detail");
            chart4BleViewModel = null;
        }
        boolean zInBleing = chart4BleViewModel.inBleing();
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "蓝牙是否连接 = " + zInBleing);
        }
        String TAG2 = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            String str2 = this.G;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sku");
            } else {
                str = str2;
            }
            LogInfra.Log.d(TAG2, str + "是否需要上报图表数据：" + ServiceChartDataConfig.f78086a.e(Integer.valueOf(this.M)));
        }
        if (System.currentTimeMillis() - F1 < E1) {
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(H71xxChartCons.f78778b, "间隔小于一分钟，1");
                return;
            }
            return;
        }
        if (ServiceChartDataConfig.f78086a.e(Integer.valueOf(this.M))) {
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(H71xxChartCons.f78778b, "蓝牙未连接，发送指令触发设备上报图表数据到服务器1");
            }
            EventBus.getDefault().n(new ReportChartReqEvent());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w3() {
        String str;
        String str2;
        int i2;
        int i3;
        ArrayList arrayList;
        String str3;
        if (ServiceChartDataConfig.f78086a.d(Integer.valueOf(this.M))) {
            long jU2 = U2() - 518400000;
            SafeLog.Companion companion = SafeLog.Companion;
            boolean zOpenLog = LogInfra.openLog();
            String str4 = G1;
            if (zOpenLog || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(G1, "一周前 startTime=" + jU2);
            }
            List<? extends TemHum> list = this.f78804q1;
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it2 = list.iterator();
            while (true) {
                str = "sku";
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                TemHum temHum = (TemHum) next;
                H71xxChartCons h71xxChartCons = H71xxChartCons.f78777a;
                Integer numH = h71xxChartCons.h(this.M, temHum.getModeGear());
                if (numH == null) {
                    String str5 = this.G;
                    if (str5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sku");
                        str3 = null;
                    } else {
                        str3 = str5;
                    }
                    numH = Integer.valueOf(h71xxChartCons.g(str3, temHum.getModeGear()));
                }
                if (temHum.getTime() >= jU2 && temHum.getModeGear() > 0) {
                    if (numH.intValue() != ResUtil.getColor(R.color.ui_color_block_style_53_6_color)) {
                        arrayList2.add(next);
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            int i5 = 0;
            while (i5 < 7) {
                ArrayList arrayList4 = new ArrayList();
                int size = arrayList2.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList2.get(i6);
                    i6++;
                    TemHum temHum2 = (TemHum) obj;
                    int i7 = i5;
                    if ((i5 * 86400000) + jU2 <= temHum2.getTime()) {
                        long time = temHum2.getTime();
                        arrayList = arrayList2;
                        if (time < ((i7 + 1) * 86400000) + jU2) {
                            arrayList4.add(obj);
                        }
                    } else {
                        arrayList = arrayList2;
                    }
                    arrayList2 = arrayList;
                    i5 = i7;
                }
                ArrayList arrayList5 = arrayList2;
                int i8 = i5;
                SafeLog.Companion companion2 = SafeLog.Companion;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    int size2 = arrayList4.size();
                    StringBuilder sb = new StringBuilder();
                    i2 = i8;
                    sb.append(i2);
                    sb.append("天=数据量=");
                    sb.append(size2);
                    LogInfra.Log.d(str4, sb.toString());
                } else {
                    i2 = i8;
                }
                long j2 = (i2 * 86400000) + jU2;
                String str6 = new SimpleDateFormat("MM.dd", Locale.getDefault()).format(new Date(j2));
                Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
                String strRemovePrefix = StringsKt.removePrefix(str6, (CharSequence) "0");
                int size3 = arrayList4.size();
                ArrayList arrayList6 = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int size4 = arrayList4.size();
                int i9 = 0;
                while (i9 < size4) {
                    String str7 = str4;
                    Object obj2 = arrayList4.get(i9);
                    i9++;
                    String str8 = str;
                    Integer numValueOf = Integer.valueOf(((TemHum) obj2).getModeGear());
                    Object obj3 = linkedHashMap.get(numValueOf);
                    if (obj3 == null) {
                        i3 = i2;
                        ArrayList arrayList7 = new ArrayList();
                        linkedHashMap.put(numValueOf, arrayList7);
                        obj3 = arrayList7;
                    } else {
                        i3 = i2;
                    }
                    ((List) obj3).add(obj2);
                    str4 = str7;
                    str = str8;
                    i2 = i3;
                }
                String str9 = str4;
                String str10 = str;
                int i10 = i2;
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    int iIntValue = ((Number) entry.getKey()).intValue();
                    List list2 = (List) entry.getValue();
                    H71xxChartCons h71xxChartCons2 = H71xxChartCons.f78777a;
                    Integer numH2 = h71xxChartCons2.h(this.M, iIntValue);
                    if (numH2 == null) {
                        String str11 = this.G;
                        if (str11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(str10);
                            str11 = null;
                        }
                        numH2 = Integer.valueOf(h71xxChartCons2.g(str11, iIntValue));
                    }
                    arrayList6.add(new H7129ChartViewInfo.SubSection(numH2.intValue(), iIntValue, list2.size(), 0L, 8, null));
                }
                arrayList3.add(new H7129ChartViewInfo(strRemovePrefix, size3, j2, CollectionsKt.sortedWith(arrayList6, new Comparator() { // from class: com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc$show7DayBarChartView$$inlined$sortedByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t2, T t3) {
                        return ComparisonsKt.compareValues(Long.valueOf(((H7129ChartViewInfo.SubSection) t3).c()), Long.valueOf(((H7129ChartViewInfo.SubSection) t2).c()));
                    }
                })));
                i5 = i10 + 1;
                arrayList2 = arrayList5;
                str4 = str9;
                str = str10;
            }
            String str12 = str;
            H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding = this.B;
            if (h71xxThActivityDeviceDetailBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBind");
                h71xxThActivityDeviceDetailBinding = null;
            }
            H71xxMergeBarChartView h71xxMergeBarChartView = h71xxThActivityDeviceDetailBinding.f74982d;
            String str13 = this.G;
            if (str13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str12);
                str2 = null;
            } else {
                str2 = str13;
            }
            h71xxMergeBarChartView.i(str2, arrayList3, 2, S2());
            B3(jU2, 604800000 + jU2);
        }
    }

    private final void x3() {
        if (h1()) {
            return;
        }
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "---------showChart");
        }
        Handler handler = this.l1;
        if (handler != null) {
            handler.removeCallbacks(this.x1);
        }
        Handler handler2 = this.l1;
        if (handler2 != null) {
            handler2.postDelayed(this.x1, 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y3() {
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding;
        int i2;
        String str;
        ArrayList arrayList;
        String str2;
        if (ServiceChartDataConfig.f78086a.d(Integer.valueOf(this.M))) {
            long jV2 = V2();
            SafeLog.Companion companion = SafeLog.Companion;
            boolean zOpenLog = LogInfra.openLog();
            String str3 = G1;
            if (zOpenLog || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(G1, "当天 startTime=" + jV2);
            }
            List<? extends TemHum> list = this.f78804q1;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                TemHum temHum = (TemHum) obj;
                H71xxChartCons h71xxChartCons = H71xxChartCons.f78777a;
                Integer numH = h71xxChartCons.h(this.M, temHum.getModeGear());
                if (numH == null) {
                    String str4 = this.G;
                    if (str4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sku");
                        str2 = null;
                    } else {
                        str2 = str4;
                    }
                    numH = Integer.valueOf(h71xxChartCons.g(str2, temHum.getModeGear()));
                }
                if (temHum.getTime() >= jV2 && temHum.getModeGear() > 0) {
                    if (numH.intValue() != ResUtil.getColor(R.color.ui_color_block_style_53_6_color)) {
                        arrayList2.add(obj);
                    }
                }
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                TemHum temHum2 = (TemHum) obj2;
                SafeLog.Companion companion2 = SafeLog.Companion;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.d(G1, KtExtKt.toJson(temHum2));
                }
            }
            ArrayList arrayList3 = new ArrayList();
            int i5 = 0;
            while (i5 < 24) {
                ArrayList arrayList4 = new ArrayList();
                int size2 = arrayList2.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj3 = arrayList2.get(i6);
                    i6++;
                    TemHum temHum3 = (TemHum) obj3;
                    int i7 = i5;
                    if ((i5 * 3600000) + jV2 <= temHum3.getTime()) {
                        long time = temHum3.getTime();
                        arrayList = arrayList2;
                        if (time < ((i7 + 1) * 3600000) + jV2) {
                            arrayList4.add(obj3);
                        }
                    } else {
                        arrayList = arrayList2;
                    }
                    arrayList2 = arrayList;
                    i5 = i7;
                }
                ArrayList arrayList5 = arrayList2;
                int i8 = i5;
                SafeLog.Companion companion3 = SafeLog.Companion;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    int size3 = arrayList4.size();
                    StringBuilder sb = new StringBuilder();
                    i2 = i8;
                    sb.append(i2);
                    sb.append("小时=数据量=");
                    sb.append(size3);
                    LogInfra.Log.d(str3, sb.toString());
                } else {
                    i2 = i8;
                }
                long j2 = jV2 + (i2 * 3600000);
                String chartTimeByHM = TimeUtil.getChartTimeByHM(j2);
                int size4 = arrayList4.size();
                ArrayList arrayList6 = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int size5 = arrayList4.size();
                int i9 = 0;
                while (i9 < size5) {
                    Object obj4 = arrayList4.get(i9);
                    i9++;
                    Integer numValueOf = Integer.valueOf(((TemHum) obj4).getModeGear());
                    Object obj5 = linkedHashMap.get(numValueOf);
                    if (obj5 == null) {
                        str = str3;
                        ArrayList arrayList7 = new ArrayList();
                        linkedHashMap.put(numValueOf, arrayList7);
                        obj5 = arrayList7;
                    } else {
                        str = str3;
                    }
                    ((List) obj5).add(obj4);
                    str3 = str;
                }
                String str5 = str3;
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    int iIntValue = ((Number) entry.getKey()).intValue();
                    List list2 = (List) entry.getValue();
                    H71xxChartCons h71xxChartCons2 = H71xxChartCons.f78777a;
                    Integer numH2 = h71xxChartCons2.h(this.M, iIntValue);
                    if (numH2 == null) {
                        String str6 = this.G;
                        if (str6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("sku");
                            str6 = null;
                        }
                        numH2 = Integer.valueOf(h71xxChartCons2.g(str6, iIntValue));
                    }
                    arrayList6.add(new H7129ChartViewInfo.SubSection(numH2.intValue(), iIntValue, list2.size(), 0L, 8, null));
                }
                Intrinsics.checkNotNull(chartTimeByHM);
                arrayList3.add(new H7129ChartViewInfo(chartTimeByHM, size4, j2, CollectionsKt.sortedWith(arrayList6, new Comparator() { // from class: com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc$showCurrentDayBarChartView$$inlined$sortedByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t2, T t3) {
                        return ComparisonsKt.compareValues(Long.valueOf(((H7129ChartViewInfo.SubSection) t3).c()), Long.valueOf(((H7129ChartViewInfo.SubSection) t2).c()));
                    }
                })));
                i5 = i2 + 1;
                arrayList2 = arrayList5;
                str3 = str5;
            }
            H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding2 = this.B;
            if (h71xxThActivityDeviceDetailBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBind");
                h71xxThActivityDeviceDetailBinding2 = null;
            }
            H71xxMergeBarChartView h71xxMergeBarChartView = h71xxThActivityDeviceDetailBinding2.f74982d;
            String str7 = this.G;
            if (str7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sku");
                str7 = null;
            }
            h71xxMergeBarChartView.i(str7, arrayList3, 1, S2());
            B3(jV2, 86400000 + jV2);
            H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding3 = this.B;
            if (h71xxThActivityDeviceDetailBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBind");
                h71xxThActivityDeviceDetailBinding = null;
            } else {
                h71xxThActivityDeviceDetailBinding = h71xxThActivityDeviceDetailBinding3;
            }
            h71xxThActivityDeviceDetailBinding.f74982d.post(new Runnable() { // from class: com.govee.base_h71xx.sku_base.chart.i
                @Override // java.lang.Runnable
                public final void run() {
                    H71xxThChartDetailAc.z3(this.f78888c);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z3(H71xxThChartDetailAc h71xxThChartDetailAc) {
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding = h71xxThChartDetailAc.B;
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding2 = null;
        if (h71xxThActivityDeviceDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding = null;
        }
        int maxOffset = h71xxThActivityDeviceDetailBinding.f74982d.getMaxOffset();
        int i2 = Calendar.getInstance().get(11);
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding3 = h71xxThChartDetailAc.B;
        if (h71xxThActivityDeviceDetailBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
            h71xxThActivityDeviceDetailBinding3 = null;
        }
        int oneItemWidth = h71xxThActivityDeviceDetailBinding3.f74982d.getOneItemWidth();
        if (i2 < 5) {
            H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding4 = h71xxThChartDetailAc.B;
            if (h71xxThActivityDeviceDetailBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBind");
            } else {
                h71xxThActivityDeviceDetailBinding2 = h71xxThActivityDeviceDetailBinding4;
            }
            h71xxThActivityDeviceDetailBinding2.f74982d.setScrollX(0);
            return;
        }
        H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding5 = h71xxThChartDetailAc.B;
        if (h71xxThActivityDeviceDetailBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBind");
        } else {
            h71xxThActivityDeviceDetailBinding2 = h71xxThActivityDeviceDetailBinding5;
        }
        h71xxThActivityDeviceDetailBinding2.f74982d.setScrollX((-maxOffset) + ((23 - i2) * oneItemWidth));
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
        if (this.u1 || h1()) {
            return super.dispatchTouchEvent(ev);
        }
        int action = ev.getAction();
        if (action == 0) {
            this.f78807t1 = (int) ev.getRawY();
        } else {
            if (2 == action) {
                H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding = this.B;
                if (h71xxThActivityDeviceDetailBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBind");
                    h71xxThActivityDeviceDetailBinding = null;
                }
                int scrollY = h71xxThActivityDeviceDetailBinding.Y.getScrollY();
                int rawY = (int) ev.getRawY();
                boolean z2 = rawY - this.f78807t1 > 120;
                if (scrollY == 0 && !this.f78805r1 && z2) {
                    this.f78806s1 = rawY;
                    this.f78805r1 = true;
                }
                if (this.f78805r1) {
                    G3(rawY);
                    return true;
                }
            } else if ((1 == action || 3 == action) && this.f78805r1) {
                L2();
                this.f78805r1 = false;
                this.f78807t1 = 0;
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // android.app.Activity
    public void finish() {
        setResult(-1);
        super.finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.govee.base2home.ac.AbsBaseActivity
    public boolean h1() {
        return super.h1() || this.V;
    }

    @Override // com.govee.base2home.BaseRPNetActivity
    protected void l2() {
        super.l2();
        F3(true);
        E3();
    }

    public final void m3() {
        int i2 = this.p1;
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
        L3(this.S);
        if (ServiceChartDataConfig.f78086a.d(Integer.valueOf(this.M))) {
            H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding9 = this.B;
            if (h71xxThActivityDeviceDetailBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBind");
            } else {
                h71xxThActivityDeviceDetailBinding = h71xxThActivityDeviceDetailBinding9;
            }
            PercentRelativeLayout runTimeContainer = h71xxThActivityDeviceDetailBinding.X;
            Intrinsics.checkNotNullExpressionValue(runTimeContainer, "runTimeContainer");
            Ext4ViewKt.visible(runTimeContainer);
        } else {
            H71xxThActivityDeviceDetailBinding h71xxThActivityDeviceDetailBinding10 = this.B;
            if (h71xxThActivityDeviceDetailBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBind");
            } else {
                h71xxThActivityDeviceDetailBinding = h71xxThActivityDeviceDetailBinding10;
            }
            PercentRelativeLayout runTimeContainer2 = h71xxThActivityDeviceDetailBinding.X;
            Intrinsics.checkNotNullExpressionValue(runTimeContainer2, "runTimeContainer");
            Ext4ViewKt.gone(runTimeContainer2);
        }
        j3();
        Y2();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        N2();
        super.onBackPressed();
    }

    @Override // com.govee.base2home.ui.AbsEventActivity, com.govee.base2home.ac.AbsBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f26536c = ChartNotifyParser.f78939b;
        K0(com.govee.base_h71xx.R.id.top_flag, (AppUtil.getScreenWidth() * 61) / 750);
        i3();
        String str = this.G;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sku");
            str = null;
        }
        this.V0 = new ChartController4Mode(this, str, this.M);
        if (ServiceChartDataConfig.f78086a.f(Integer.valueOf(this.M))) {
            String str3 = this.G;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sku");
            } else {
                str2 = str3;
            }
            this.j1 = new ChartControllerOnlyHum4Mode(this, str2, this.M);
        }
        HandlerThread handlerThread = new HandlerThread("AdjustAc");
        this.k1 = handlerThread;
        Intrinsics.checkNotNull(handlerThread);
        handlerThread.start();
        HandlerThread handlerThread2 = this.k1;
        Intrinsics.checkNotNull(handlerThread2);
        this.l1 = new Handler(handlerThread2.getLooper());
        m3();
        n3();
        k3();
        X2();
        t3();
        u3();
        p2();
        if (AbsChartDataComm.m1.a()) {
            F3(true);
        }
    }

    @Override // com.govee.base2home.BaseRPNetActivity, com.govee.base2home.AbsNetActivity, com.govee.base2home.ui.AbsEventActivity, com.govee.base2home.ac.AbsBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        N2();
        super.onDestroy();
    }

    @Override // com.govee.base2home.AbsNetActivity
    protected void onErrorResponse(@Nullable ErrorResponse errorResponse) {
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onEventBTStatus(@NotNull BTStatusEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.a();
        E3();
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
        J3(i2);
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
        M2(false, z2);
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
        this.f78808v1.sendEmptyMessage(101);
    }

    @Override // com.govee.base2home.BaseRPNetActivity, com.govee.base2home.ac.AbsBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        t3();
        u3();
        E3();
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