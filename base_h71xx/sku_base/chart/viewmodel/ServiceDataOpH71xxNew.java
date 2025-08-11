package com.govee.base_h71xx.sku_base.chart.viewmodel;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.lifecycle.MutableLiveData;
import com.govee.base2home.iot.share.ShareController;
import com.govee.base2newth.data.DataConfig;
import com.govee.base2newth.data.IServiceDataOp;
import com.govee.base2newth.data.IServiceDataOpResult;
import com.govee.base_h71xx.network.ChartTaskReq;
import com.govee.base_h71xx.network.ChartTaskResp;
import com.govee.base_h71xx.network.TaskTimeRange;
import com.govee.db.dao.AccountDatabase;
import com.govee.db.dao.H71xxModeChartDao;
import com.govee.home.account.config.AccountConfig;
import com.govee.mvvm.network.AppException;
import com.govee.mvvm.network.BaseResponse;
import com.govee.mvvm.state.ResultState;
import com.ihoment.base2app.ext.ExtKt;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nServiceDataOpH71xxNew.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServiceDataOpH71xxNew.kt\ncom/govee/base_h71xx/sku_base/chart/viewmodel/ServiceDataOpH71xxNew\n+ 2 ReadWrite.kt\nkotlin/io/TextStreamsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,406:1\n57#2:407\n1#3:408\n1321#4:409\n1322#4:412\n1869#5,2:410\n18#6,4:413\n32#6,4:417\n*S KotlinDebug\n*F\n+ 1 ServiceDataOpH71xxNew.kt\ncom/govee/base_h71xx/sku_base/chart/viewmodel/ServiceDataOpH71xxNew\n*L\n247#1:407\n247#1:408\n248#1:409\n248#1:412\n252#1:410,2\n323#1:413,4\n325#1:417,4\n*E\n"})
/* loaded from: classes9.dex */
public final class ServiceDataOpH71xxNew implements IServiceDataOp {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public static final Companion f79027p = new Companion(null);

    /* renamed from: q, reason: collision with root package name */
    public static final int f79028q = 12;

    /* renamed from: r, reason: collision with root package name */
    public static final int f79029r = 1;

    /* renamed from: s, reason: collision with root package name */
    public static final int f79030s = 2;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f79031a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f79032b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private final H71xxChartViewModel f79033c;

    /* renamed from: d, reason: collision with root package name */
    private final long f79034d;

    /* renamed from: e, reason: collision with root package name */
    private final String f79035e;

    @Nullable
    private IServiceDataOpResult f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f79036g;

    /* renamed from: h, reason: collision with root package name */
    @Nullable
    private CoroutineScope f79037h;

    /* renamed from: i, reason: collision with root package name */
    private int f79038i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    private final List<String> f79039j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    private final Set<Integer> f79040k;

    /* renamed from: l, reason: collision with root package name */
    private long f79041l;

    /* renamed from: m, reason: collision with root package name */
    @Nullable
    private Boolean f79042m;

    /* renamed from: n, reason: collision with root package name */
    @NotNull
    private final Lazy f79043n;

    /* renamed from: o, reason: collision with root package name */
    @NotNull
    private final ServiceDataOpH71xxNew$handler$1 f79044o;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xxNew$handler$1] */
    public ServiceDataOpH71xxNew(@NotNull String sku, @NotNull String device, @NotNull H71xxChartViewModel h71xxChartViewModel, long j2) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(h71xxChartViewModel, "h71xxChartViewModel");
        this.f79031a = sku;
        this.f79032b = device;
        this.f79033c = h71xxChartViewModel;
        this.f79034d = j2;
        this.f79035e = ServiceDataOpH71xxNew.class.getSimpleName();
        this.f79039j = new ArrayList();
        this.f79040k = new LinkedHashSet();
        this.f79043n = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sku_base.chart.viewmodel.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ServiceDataOpH71xxNew.f();
            }
        });
        final Looper mainLooper = Looper.getMainLooper();
        this.f79044o = new Handler(mainLooper) { // from class: com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xxNew$handler$1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                int i2 = msg.what;
                if (i2 != 1) {
                    if (i2 != 2) {
                        return;
                    }
                    if (this.f79047a.f79039j.isEmpty()) {
                        this.f79047a.o();
                        return;
                    } else {
                        ServiceDataOpH71xxNew serviceDataOpH71xxNew = this.f79047a;
                        serviceDataOpH71xxNew.g(serviceDataOpH71xxNew.f79039j);
                        return;
                    }
                }
                this.f79047a.f79038i++;
                if (this.f79047a.f79038i < 12 && !this.f79047a.f79040k.isEmpty()) {
                    ServiceDataOpH71xxNew serviceDataOpH71xxNew2 = this.f79047a;
                    serviceDataOpH71xxNew2.n(CollectionsKt.toList(serviceDataOpH71xxNew2.f79040k));
                    return;
                }
                this.f79047a.f79040k.clear();
                if (this.f79047a.f79039j.isEmpty()) {
                    this.f79047a.o();
                } else {
                    ServiceDataOpH71xxNew serviceDataOpH71xxNew3 = this.f79047a;
                    serviceDataOpH71xxNew3.g(serviceDataOpH71xxNew3.f79039j);
                }
            }
        };
        this.f79037h = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(boolean z2) {
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H71xxModeChartDao f() {
        return AccountDatabase.f86342b.c(AccountConfig.read().getAccountId()).l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(List<String> list) {
        CoroutineScope coroutineScope;
        List<String> list2 = list;
        if (list2 == null || list2.isEmpty() || (coroutineScope = this.f79037h) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getIO(), null, new ServiceDataOpH71xxNew$downloadFile$1(list, this, null), 2, null);
    }

    private final H71xxModeChartDao h() {
        return (H71xxModeChartDao) this.f79043n.getValue();
    }

    private final void k() {
        this.f79040k.clear();
        this.f79039j.clear();
        long lastDataClearTime = DataConfig.read().getLastDataClearTime(this.f79031a, this.f79032b);
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f79035e;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        companion.i(TAG, "chart loadChartData, sp里的开始时间：" + lastDataClearTime);
        if (lastDataClearTime <= 0) {
            lastDataClearTime = this.f79034d;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String TAG2 = this.f79035e;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        companion.i(TAG2, "chart loadChartData, 开始时间和结束时间：" + lastDataClearTime + ", " + jCurrentTimeMillis);
        if (this.f79042m == null) {
            this.f79042m = Boolean.valueOf(ShareController.f32975a.i(this.f79031a, this.f79032b));
        }
        ChartTaskReq chartTaskReq = new ChartTaskReq(this.f79031a, this.f79032b, ExtKt.isTrue(this.f79042m) ? 1 : 0, new TaskTimeRange(lastDataClearTime, jCurrentTimeMillis));
        this.f79039j.clear();
        this.f79040k.clear();
        CoroutineScope coroutineScope = this.f79037h;
        if (coroutineScope != null) {
            request$default(this, coroutineScope, new ServiceDataOpH71xxNew$loadChartData$1(chartTaskReq, null), null, new Function1() { // from class: com.govee.base_h71xx.sku_base.chart.viewmodel.r
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ServiceDataOpH71xxNew.l(this.f79061c, (ChartTaskResp) obj);
                }
            }, new Function1() { // from class: com.govee.base_h71xx.sku_base.chart.viewmodel.s
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ServiceDataOpH71xxNew.m(this.f79062c, (AppException) obj);
                }
            }, false, null, null, null, null, 498, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(ServiceDataOpH71xxNew serviceDataOpH71xxNew, ChartTaskResp chartTaskResp) {
        List<Integer> taskIds;
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = serviceDataOpH71xxNew.f79035e;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        companion.i(TAG, "chart loadServiceChartDataTask(), success: " + chartTaskResp);
        if (chartTaskResp == null || (taskIds = chartTaskResp.getTaskIds()) == null || taskIds.isEmpty()) {
            serviceDataOpH71xxNew.o();
        } else {
            serviceDataOpH71xxNew.f79041l = chartTaskResp.getDataClearTime();
            DataConfig.read().updateLastDataClearTime(serviceDataOpH71xxNew.f79031a, serviceDataOpH71xxNew.f79032b, chartTaskResp.getDataClearTime());
            serviceDataOpH71xxNew.n(chartTaskResp.getTaskIds());
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(ServiceDataOpH71xxNew serviceDataOpH71xxNew, AppException err) {
        Intrinsics.checkNotNullParameter(err, "err");
        serviceDataOpH71xxNew.o();
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = serviceDataOpH71xxNew.f79035e;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        companion.i(TAG, "chart loadServiceChartDataTask(), error: " + err.getErrorMsg());
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n(List<Integer> list) {
        CoroutineScope coroutineScope = this.f79037h;
        if (coroutineScope != null) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getIO(), null, new ServiceDataOpH71xxNew$loadChartDownloadLink$1(this, list, null), 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f79035e;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        companion.i(TAG, "loadServiceDataOver, 服务端数据加载完成, " + this.f);
        this.f79036g = false;
        IServiceDataOpResult iServiceDataOpResult = this.f;
        if (iServiceDataOpResult != null) {
            iServiceDataOpResult.loadOver(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0097 A[Catch: all -> 0x01a8, TryCatch #6 {all -> 0x01a8, blocks: (B:22:0x0091, B:24:0x0097, B:25:0x00d3), top: B:81:0x0091 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01ab A[Catch: all -> 0x01a1, TRY_LEAVE, TryCatch #1 {all -> 0x01a1, blocks: (B:45:0x0183, B:52:0x01ab), top: B:71:0x0183 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.io.Closeable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x017a -> B:77:0x017d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object p(java.lang.String r30, kotlin.coroutines.Continuation<? super kotlin.Unit> r31) {
        /*
            Method dump skipped, instructions count: 499
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xxNew.p(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Job request$default(ServiceDataOpH71xxNew serviceDataOpH71xxNew, CoroutineScope coroutineScope, Function1 function1, MutableLiveData mutableLiveData, Function1 function12, Function1 function13, boolean z2, String str, Function1 function14, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            mutableLiveData = null;
        }
        if ((i2 & 4) != 0) {
            function12 = null;
        }
        if ((i2 & 8) != 0) {
            function13 = null;
        }
        if ((i2 & 16) != 0) {
            z2 = false;
        }
        if ((i2 & 32) != 0) {
            str = "";
        }
        if ((i2 & 64) != 0) {
            function14 = null;
        }
        if ((i2 & 128) != 0) {
            coroutineContext = Dispatchers.getMain();
        }
        if ((i2 & 256) != 0) {
            coroutineContext2 = Dispatchers.getMain();
        }
        return serviceDataOpH71xxNew.y(coroutineScope, function1, mutableLiveData, function12, function13, z2, str, function14, coroutineContext, coroutineContext2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(ServiceDataOpH71xxNew serviceDataOpH71xxNew, boolean z2) {
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = serviceDataOpH71xxNew.f79035e;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "uploadData 是否分享设备，isShared:" + z2);
        }
        if (!z2) {
            String TAG2 = serviceDataOpH71xxNew.f79035e;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.w(TAG2, "-----uploadData  ");
            }
            serviceDataOpH71xxNew.f79033c.B(serviceDataOpH71xxNew.f79031a, serviceDataOpH71xxNew.f79032b, new Function1() { // from class: com.govee.base_h71xx.sku_base.chart.viewmodel.p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ServiceDataOpH71xxNew.A(((Boolean) obj).booleanValue());
                }
            });
        }
        return Unit.f141676a;
    }

    @Override // com.govee.base2newth.data.IServiceDataOp
    public void destroy() {
        CoroutineScope coroutineScope = this.f79037h;
        if (coroutineScope != null) {
            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        }
        removeCallbacksAndMessages(null);
    }

    @Override // com.govee.base2newth.data.IServiceDataOp
    @NotNull
    public String getKey() {
        return this.f79031a + "_" + this.f79032b;
    }

    @Override // com.govee.base2newth.data.IServiceDataOp
    public long getLoadEndTime() {
        return 0L;
    }

    @NotNull
    public final String i() {
        return this.f79032b;
    }

    @Override // com.govee.base2newth.data.IServiceDataOp
    public boolean inServicing() {
        return this.f79036g;
    }

    @NotNull
    public final String j() {
        return this.f79031a;
    }

    @Override // com.govee.base2newth.data.IServiceDataOp
    public void loadServiceData() {
        if (!AccountConfig.read().isHadToken()) {
            o();
        } else {
            this.f79036g = true;
            k();
        }
    }

    @Override // com.govee.base2newth.data.IServiceDataOp
    public void loadServiceData4Compare(@NotNull Pair<Long, Long> timeRange4Compare) {
        Intrinsics.checkNotNullParameter(timeRange4Compare, "timeRange4Compare");
    }

    @JvmOverloads
    @NotNull
    public final <T> Job q(@NotNull CoroutineScope coroutineScope, @NotNull Function1<? super Continuation<? super BaseResponse<T>>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        return request$default(this, coroutineScope, block, null, null, null, false, null, null, null, null, 510, null);
    }

    @JvmOverloads
    @NotNull
    public final <T> Job r(@NotNull CoroutineScope coroutineScope, @NotNull Function1<? super Continuation<? super BaseResponse<T>>, ? extends Object> block, @Nullable MutableLiveData<ResultState<T>> mutableLiveData) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        return request$default(this, coroutineScope, block, mutableLiveData, null, null, false, null, null, null, null, 508, null);
    }

    @JvmOverloads
    @NotNull
    public final <T> Job s(@NotNull CoroutineScope coroutineScope, @NotNull Function1<? super Continuation<? super BaseResponse<T>>, ? extends Object> block, @Nullable MutableLiveData<ResultState<T>> mutableLiveData, @Nullable Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        return request$default(this, coroutineScope, block, mutableLiveData, function1, null, false, null, null, null, null, 504, null);
    }

    @Override // com.govee.base2newth.data.IServiceDataOp
    public void setLoadFromType(int i2) {
    }

    @Override // com.govee.base2newth.data.IServiceDataOp
    public void setOpResult(@Nullable IServiceDataOpResult iServiceDataOpResult) {
        this.f = iServiceDataOpResult;
    }

    @JvmOverloads
    @NotNull
    public final <T> Job t(@NotNull CoroutineScope coroutineScope, @NotNull Function1<? super Continuation<? super BaseResponse<T>>, ? extends Object> block, @Nullable MutableLiveData<ResultState<T>> mutableLiveData, @Nullable Function1<? super T, Unit> function1, @Nullable Function1<? super AppException, Unit> function12) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        return request$default(this, coroutineScope, block, mutableLiveData, function1, function12, false, null, null, null, null, 496, null);
    }

    @JvmOverloads
    @NotNull
    public final <T> Job u(@NotNull CoroutineScope coroutineScope, @NotNull Function1<? super Continuation<? super BaseResponse<T>>, ? extends Object> block, @Nullable MutableLiveData<ResultState<T>> mutableLiveData, @Nullable Function1<? super T, Unit> function1, @Nullable Function1<? super AppException, Unit> function12, boolean z2) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        return request$default(this, coroutineScope, block, mutableLiveData, function1, function12, z2, null, null, null, null, 480, null);
    }

    @Override // com.govee.base2newth.data.IServiceDataOp
    public void uploadData() {
        if (AccountConfig.read().isHadToken()) {
            ShareController.f32975a.k(this.f79031a, this.f79032b, new Function1() { // from class: com.govee.base_h71xx.sku_base.chart.viewmodel.q
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ServiceDataOpH71xxNew.z(this.f79060c, ((Boolean) obj).booleanValue());
                }
            });
        }
    }

    @Override // com.govee.base2newth.data.IServiceDataOp
    public void uploadDataWithSubDevice() {
    }

    @JvmOverloads
    @NotNull
    public final <T> Job v(@NotNull CoroutineScope coroutineScope, @NotNull Function1<? super Continuation<? super BaseResponse<T>>, ? extends Object> block, @Nullable MutableLiveData<ResultState<T>> mutableLiveData, @Nullable Function1<? super T, Unit> function1, @Nullable Function1<? super AppException, Unit> function12, boolean z2, @NotNull String loadingMessage) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(loadingMessage, "loadingMessage");
        return request$default(this, coroutineScope, block, mutableLiveData, function1, function12, z2, loadingMessage, null, null, null, 448, null);
    }

    @JvmOverloads
    @NotNull
    public final <T> Job w(@NotNull CoroutineScope coroutineScope, @NotNull Function1<? super Continuation<? super BaseResponse<T>>, ? extends Object> block, @Nullable MutableLiveData<ResultState<T>> mutableLiveData, @Nullable Function1<? super T, Unit> function1, @Nullable Function1<? super AppException, Unit> function12, boolean z2, @NotNull String loadingMessage, @Nullable Function1<? super String, Unit> function13) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(loadingMessage, "loadingMessage");
        return request$default(this, coroutineScope, block, mutableLiveData, function1, function12, z2, loadingMessage, function13, null, null, 384, null);
    }

    @JvmOverloads
    @NotNull
    public final <T> Job x(@NotNull CoroutineScope coroutineScope, @NotNull Function1<? super Continuation<? super BaseResponse<T>>, ? extends Object> block, @Nullable MutableLiveData<ResultState<T>> mutableLiveData, @Nullable Function1<? super T, Unit> function1, @Nullable Function1<? super AppException, Unit> function12, boolean z2, @NotNull String loadingMessage, @Nullable Function1<? super String, Unit> function13, @NotNull CoroutineContext sucDispatcher) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(loadingMessage, "loadingMessage");
        Intrinsics.checkNotNullParameter(sucDispatcher, "sucDispatcher");
        return request$default(this, coroutineScope, block, mutableLiveData, function1, function12, z2, loadingMessage, function13, sucDispatcher, null, 256, null);
    }

    @JvmOverloads
    @NotNull
    public final <T> Job y(@NotNull CoroutineScope coroutineScope, @NotNull Function1<? super Continuation<? super BaseResponse<T>>, ? extends Object> block, @Nullable MutableLiveData<ResultState<T>> mutableLiveData, @Nullable Function1<? super T, Unit> function1, @Nullable Function1<? super AppException, Unit> function12, boolean z2, @NotNull String loadingMessage, @Nullable Function1<? super String, Unit> function13, @NotNull CoroutineContext sucDispatcher, @NotNull CoroutineContext errorDispatcher) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(loadingMessage, "loadingMessage");
        Intrinsics.checkNotNullParameter(sucDispatcher, "sucDispatcher");
        Intrinsics.checkNotNullParameter(errorDispatcher, "errorDispatcher");
        return BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getIO(), null, new ServiceDataOpH71xxNew$request$1(z2, mutableLiveData, loadingMessage, block, function1, sucDispatcher, function13, this, errorDispatcher, function12, null), 2, null);
    }
}