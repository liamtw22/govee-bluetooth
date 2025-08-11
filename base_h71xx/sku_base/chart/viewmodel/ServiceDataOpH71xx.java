package com.govee.base_h71xx.sku_base.chart.viewmodel;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.lifecycle.ViewModelKt;
import com.govee.base2home.iot.share.ShareController;
import com.govee.base2home.util.TimeFormatM;
import com.govee.base2kt.ext.KtExtKt;
import com.govee.base2newth.data.AbsDownloadOp;
import com.govee.base2newth.data.DataConfig;
import com.govee.base2newth.data.IDownloadOp;
import com.govee.base2newth.data.IDownloadOpResult;
import com.govee.base2newth.data.IServiceDataOp;
import com.govee.base2newth.data.IServiceDataOpResult;
import com.govee.base2newth.data.TaskLinkConfig;
import com.govee.base2newth.net.IThNet;
import com.govee.base2newth.net.ModeData;
import com.govee.base2newth.net.RequestDataLinks;
import com.govee.base2newth.net.RequestGetModeInfo;
import com.govee.base2newth.net.RequestSubmitDataTask;
import com.govee.base2newth.net.ResponseDataLinks;
import com.govee.base2newth.net.ResponseGetUploadModeInfo;
import com.govee.base2newth.net.ResponseSubmitDataTask;
import com.govee.base_h71xx.sku_base.adjust.component.ServiceChartDataConfig;
import com.govee.base_h71xx.sku_base.chart.H71xxChartCons;
import com.govee.base_h71xx.sku_base.chart.readData.ble.ChartNotifyParser;
import com.govee.db.table.H71xxModeChartTable;
import com.govee.home.account.config.AccountConfig;
import com.ihoment.base2app.Cache;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.network.BaseRequest;
import com.ihoment.base2app.network.ErrorResponse;
import com.ihoment.base2app.network.Network;
import com.ihoment.base2app.network.Transactions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nServiceDataOpH71xx.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServiceDataOpH71xx.kt\ncom/govee/base_h71xx/sku_base/chart/viewmodel/ServiceDataOpH71xx\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,563:1\n18#2,4:564\n18#2,4:568\n18#2,4:572\n32#2,4:576\n70#2,4:580\n70#2,4:584\n70#2,4:590\n70#2,4:594\n70#2,4:598\n18#2,4:602\n18#2,4:608\n46#2,4:612\n18#2,4:616\n46#2,4:620\n18#2,4:624\n18#2,4:628\n46#2,4:632\n32#2,4:636\n18#2,4:640\n32#2,4:644\n1869#3,2:588\n1869#3,2:606\n*S KotlinDebug\n*F\n+ 1 ServiceDataOpH71xx.kt\ncom/govee/base_h71xx/sku_base/chart/viewmodel/ServiceDataOpH71xx\n*L\n165#1:564,4\n173#1:568,4\n201#1:572,4\n217#1:576,4\n231#1:580,4\n238#1:584,4\n246#1:590,4\n251#1:594,4\n260#1:598,4\n287#1:602,4\n336#1:608,4\n350#1:612,4\n372#1:616,4\n407#1:620,4\n410#1:624,4\n420#1:628,4\n442#1:632,4\n485#1:636,4\n469#1:640,4\n471#1:644,4\n240#1:588,2\n306#1:606,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ServiceDataOpH71xx implements IServiceDataOp {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private final H71xxChartViewModel f79002a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f79003b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private final String f79004c;

    /* renamed from: d, reason: collision with root package name */
    private final int f79005d;

    /* renamed from: e, reason: collision with root package name */
    private final long f79006e;

    @NotNull
    private final String f;

    /* renamed from: g, reason: collision with root package name */
    private final long f79007g;

    /* renamed from: h, reason: collision with root package name */
    private final int f79008h;

    /* renamed from: i, reason: collision with root package name */
    private final int f79009i;

    /* renamed from: j, reason: collision with root package name */
    private final int f79010j;

    /* renamed from: k, reason: collision with root package name */
    private final int f79011k;

    /* renamed from: l, reason: collision with root package name */
    private final int f79012l;

    /* renamed from: m, reason: collision with root package name */
    @Nullable
    private CountDownLatch f79013m;

    /* renamed from: n, reason: collision with root package name */
    @NotNull
    private AtomicBoolean f79014n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f79015o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f79016p;

    /* renamed from: q, reason: collision with root package name */
    private int f79017q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    private Transactions f79018r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    private List<ModeData> f79019s;

    /* renamed from: t, reason: collision with root package name */
    @Nullable
    private IServiceDataOpResult f79020t;

    /* renamed from: u, reason: collision with root package name */
    @NotNull
    private final Lazy f79021u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    private IDownloadOp f79022v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    private final Lazy f79023w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private final Handler f79024x;

    public ServiceDataOpH71xx(@NotNull H71xxChartViewModel h71xxChartViewModel, @NotNull String sku, @NotNull String device, int i2, long j2) {
        Intrinsics.checkNotNullParameter(h71xxChartViewModel, "h71xxChartViewModel");
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        this.f79002a = h71xxChartViewModel;
        this.f79003b = sku;
        this.f79004c = device;
        this.f79005d = i2;
        this.f79006e = j2;
        this.f = ChartNotifyParser.f78939b;
        this.f79007g = 5000L;
        this.f79008h = 12;
        this.f79009i = 100;
        this.f79010j = 101;
        this.f79011k = 102;
        this.f79012l = 103;
        this.f79014n = new AtomicBoolean(false);
        this.f79018r = new Transactions();
        this.f79019s = new ArrayList();
        this.f79021u = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sku_base.chart.viewmodel.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ServiceDataOpH71xx.h(this.f79054c);
            }
        });
        this.f79023w = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sku_base.chart.viewmodel.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ServiceDataOpH71xx.s(this.f79055c));
            }
        });
        final Looper mainLooper = Looper.getMainLooper();
        this.f79024x = new Handler(mainLooper) { // from class: com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xx$handler$1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                this.f79026a.j(msg.what);
            }
        };
        AbsDownloadOp absDownloadOpM = m();
        this.f79022v = absDownloadOpM;
        absDownloadOpM.setOpResult(new IDownloadOpResult() { // from class: com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xx.1
            @Override // com.govee.base2newth.data.IDownloadOpResult
            public void downloadOpOver(ConcurrentHashMap<Long, List<String>> sucTaskUrls) {
                Intrinsics.checkNotNullParameter(sucTaskUrls, "sucTaskUrls");
                SafeLog.Companion companion = SafeLog.Companion;
                String str = ServiceDataOpH71xx.this.f;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.d(str, "downloadOpOver() sucTaskUrls.size = " + sucTaskUrls.size());
                }
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.d(H71xxChartCons.f78778b, "2数据下载完成：" + sucTaskUrls.size());
                }
                ServiceDataOpH71xx.this.f79022v.cancelAll();
                ServiceDataOpH71xx.this.k().removeWaitingDownloadLink(sucTaskUrls);
                ServiceDataOpH71xx.this.g(false);
            }

            @Override // com.govee.base2newth.data.IDownloadOpResult
            public void oneTaskSuc(long j3, String linkUrl) {
                Intrinsics.checkNotNullParameter(linkUrl, "linkUrl");
                ServiceDataOpH71xx.this.k().removeWaitingDownloadLink(j3, linkUrl);
            }
        });
    }

    private final void A() {
        this.f79002a.C(this.f79003b, this.f79004c, new Function1() { // from class: com.govee.base_h71xx.sku_base.chart.viewmodel.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ServiceDataOpH71xx.B(this.f79057c, ((Boolean) obj).booleanValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(ServiceDataOpH71xx serviceDataOpH71xx, boolean z2) {
        if (z2) {
            serviceDataOpH71xx.A();
        }
        return Unit.f141676a;
    }

    private final void C() {
        SafeLog.Companion companion = SafeLog.Companion;
        String str = this.f;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(str, "-----构建本地未上报数据请求 isMergeSku: " + r() + " ");
        }
        if (r()) {
            this.f79002a.A(this.f79003b, this.f79004c, new Function1() { // from class: com.govee.base_h71xx.sku_base.chart.viewmodel.n
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ServiceDataOpH71xx.D(this.f79058c, ((Boolean) obj).booleanValue());
                }
            });
        } else {
            this.f79002a.z(this.f79003b, this.f79004c, new Function1() { // from class: com.govee.base_h71xx.sku_base.chart.viewmodel.o
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ServiceDataOpH71xx.E(this.f79059c, ((Boolean) obj).booleanValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(ServiceDataOpH71xx serviceDataOpH71xx, boolean z2) {
        if (z2) {
            serviceDataOpH71xx.C();
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(ServiceDataOpH71xx serviceDataOpH71xx, boolean z2) {
        if (z2) {
            serviceDataOpH71xx.C();
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(boolean z2) {
        SafeLog.Companion companion = SafeLog.Companion;
        String str = this.f;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.v(str, "检测下载任务 download = " + z2 + " ; retryGetLinkTimes = " + this.f79017q);
        }
        ConcurrentLinkedQueue<Long> concurrentLinkedQueueQueryWaitingGetLinkTaskSet = k().queryWaitingGetLinkTaskSet();
        ConcurrentHashMap<Long, List<String>> waitingDownloadLinkMap = k().getWaitingDownloadLinkMap();
        String str2 = this.f;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str2, "checkDownload() waitingGetLinkTaskSet.size = " + concurrentLinkedQueueQueryWaitingGetLinkTaskSet.size() + " ; waitingDownloadLinkMap.size = " + waitingDownloadLinkMap.size());
        }
        if (!waitingDownloadLinkMap.isEmpty()) {
            if (z2) {
                this.f79022v.checkDownload(waitingDownloadLinkMap);
            }
            if (z2 || !concurrentLinkedQueueQueryWaitingGetLinkTaskSet.isEmpty()) {
                return;
            }
            i(this.f79011k, 0L);
            return;
        }
        if (concurrentLinkedQueueQueryWaitingGetLinkTaskSet.isEmpty()) {
            i(this.f79010j, 0L);
            return;
        }
        boolean zT = t();
        String str3 = this.f;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str3, "checkDownload retryQueryOverMax = " + zT);
        }
        if (zT) {
            i(this.f79011k, 0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TaskLinkConfig h(ServiceDataOpH71xx serviceDataOpH71xx) {
        return TaskLinkConfig.read(serviceDataOpH71xx.f79003b, serviceDataOpH71xx.f79004c);
    }

    private final void i(int i2, long j2) {
        this.f79024x.removeMessages(i2);
        this.f79024x.sendEmptyMessageDelayed(i2, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(int i2) {
        if (i2 == this.f79009i) {
            u();
            return;
        }
        if (i2 == this.f79010j) {
            x(true);
        } else if (i2 == this.f79011k) {
            x(false);
        } else if (i2 == this.f79012l) {
            g(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TaskLinkConfig k() {
        return (TaskLinkConfig) this.f79021u.getValue();
    }

    private final AbsDownloadOp m() {
        String str = this.f79003b;
        return new H71xxChartDownloadOp(str, this.f79004c, this.f79005d, this.f79006e, H71xxChartCons.f78777a.k(str));
    }

    private final void p() {
        i(this.f79009i, 0L);
        i(this.f79012l, 500L);
    }

    private final void q(ResponseSubmitDataTask responseSubmitDataTask) {
        RequestSubmitDataTask.TimeRange timeRange = responseSubmitDataTask.getRequest().timeRange;
        long lastDataClearTime = responseSubmitDataTask.getLastDataClearTime();
        SafeLog.Companion companion = SafeLog.Companion;
        String str = this.f;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str, "onResponseSubmitDataTask lastDataClearTime = " + TimeFormatM.getInstance().E(lastDataClearTime) + " ");
        }
        DataConfig.read().updateLastDataClearTime(this.f79003b, this.f79004c, lastDataClearTime);
        k().setLastLoadDataTimeMills(timeRange.end);
        ArrayList arrayList = new ArrayList();
        for (ModeData modeData : this.f79019s) {
            arrayList.add(new H71xxModeChartTable(modeData.getTime(), this.f79003b, this.f79004c, 4, 0, 0, modeData.getMode(), 0, 176, null));
        }
        if (!arrayList.isEmpty()) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this.f79002a), Dispatchers.getIO(), null, new ServiceDataOpH71xx$handlerSubmitTaskResult$3(arrayList, null), 2, null);
        }
        List<Long> taskIds = responseSubmitDataTask.getTaskIds();
        SafeLog.Companion companion2 = SafeLog.Companion;
        String str2 = this.f;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            Intrinsics.checkNotNull(taskIds);
            LogInfra.Log.d(str2, "将任务id加入待查询列表 taskIds= " + KtExtKt.toJson(taskIds) + " ");
        }
        k().updateWaitingGetLinkTask(taskIds);
        this.f79017q = 0;
        i(this.f79009i, 0L);
    }

    private final boolean r() {
        return ((Boolean) this.f79023w.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean s(ServiceDataOpH71xx serviceDataOpH71xx) {
        return ServiceChartDataConfig.f78086a.c(serviceDataOpH71xx.f79005d);
    }

    private final boolean t() {
        return this.f79017q >= this.f79008h;
    }

    private final void u() {
        ConcurrentLinkedQueue<Long> concurrentLinkedQueueQueryWaitingGetLinkTaskSet = k().queryWaitingGetLinkTaskSet();
        SafeLog.Companion companion = SafeLog.Companion;
        String str = this.f;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.v(str, "请求下载链接taskIds：" + concurrentLinkedQueueQueryWaitingGetLinkTaskSet);
        }
        if (concurrentLinkedQueueQueryWaitingGetLinkTaskSet == null || concurrentLinkedQueueQueryWaitingGetLinkTaskSet.isEmpty()) {
            i(this.f79012l, 0L);
            return;
        }
        HashSet<Long> hashSetQueryInErrorGetLinkTaskSet = k().queryInErrorGetLinkTaskSet();
        if (hashSetQueryInErrorGetLinkTaskSet != null && !hashSetQueryInErrorGetLinkTaskSet.isEmpty()) {
            concurrentLinkedQueueQueryWaitingGetLinkTaskSet.addAll(hashSetQueryInErrorGetLinkTaskSet);
        }
        RequestDataLinks requestDataLinks = new RequestDataLinks(this.f79018r.createTransaction(), concurrentLinkedQueueQueryWaitingGetLinkTaskSet);
        ((IThNet) Cache.get(IThNet.class)).queryDataLinks(requestDataLinks.taskIds, this.f79003b, this.f79004c).enqueue(new Network.IHCallBack(requestDataLinks));
    }

    private final void v(boolean z2) {
        if (z2) {
            if (EventBus.getDefault().l(this)) {
                return;
            }
            EventBus.getDefault().s(this);
        } else if (EventBus.getDefault().l(this)) {
            EventBus.getDefault().x(this);
        }
    }

    private final void w() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long lastLoadDataTimeMills = k().getLastLoadDataTimeMills();
        SafeLog.Companion companion = SafeLog.Companion;
        String str = this.f;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str, "requestData() lastLoadDataTimeMills = " + lastLoadDataTimeMills);
        }
        if (lastLoadDataTimeMills == -1) {
            lastLoadDataTimeMills = y();
        }
        long j2 = lastLoadDataTimeMills;
        this.f79014n.set(false);
        this.f79013m = new CountDownLatch(1);
        String str2 = this.f;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str2, "-----请求模式信息");
        }
        long j3 = j2 != -1 ? j2 / 1000 : j2;
        boolean zL = ShareController.f32975a.l(this.f79003b, this.f79004c);
        if (!r()) {
            String strCreateTransaction = this.f79018r.createTransaction();
            Intrinsics.checkNotNullExpressionValue(strCreateTransaction, "createTransaction(...)");
            RequestGetModeInfo requestGetModeInfo = new RequestGetModeInfo(strCreateTransaction, this.f79003b, this.f79004c, j3, zL ? 1 : 0);
            ((IThNet) Cache.get(IThNet.class)).getUploadModeInfo(requestGetModeInfo).enqueue(new Network.IHCallBack(requestGetModeInfo));
        }
        RequestSubmitDataTask requestSubmitDataTask = new RequestSubmitDataTask(this.f79018r.createTransaction(), this.f79003b, this.f79004c, j2, jCurrentTimeMillis, zL ? 1 : 0);
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(H71xxChartCons.f78778b, "开始时间=" + TimeFormatM.getInstance().r(j2) + "，结束时间=" + TimeFormatM.getInstance().r(jCurrentTimeMillis));
        }
        ((IThNet) Cache.get(IThNet.class)).submitDataTask(requestSubmitDataTask).enqueue(new Network.IHCallBack(requestSubmitDataTask));
    }

    private final void x(boolean z2) {
        SafeLog.Companion companion = SafeLog.Companion;
        String str = this.f;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.v(str, "服务器获取数据完成allOver xx：" + z2);
        }
        this.f79017q = 0;
        this.f79015o = false;
        IServiceDataOpResult iServiceDataOpResult = this.f79020t;
        if (iServiceDataOpResult != null) {
            iServiceDataOpResult.loadOver(z2);
        }
    }

    private final long y() {
        return -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(ServiceDataOpH71xx serviceDataOpH71xx, boolean z2) {
        SafeLog.Companion companion = SafeLog.Companion;
        String str = serviceDataOpH71xx.f;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str, "uploadData 是否分享设备，isShared:" + z2);
        }
        if (!z2) {
            String str2 = serviceDataOpH71xx.f;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.w(str2, "-----uploadData goodsType=" + serviceDataOpH71xx.f79005d);
            }
            if (ServiceChartDataConfig.f78086a.a(serviceDataOpH71xx.f79005d)) {
                serviceDataOpH71xx.A();
            } else {
                serviceDataOpH71xx.C();
            }
        }
        return Unit.f141676a;
    }

    @Override // com.govee.base2newth.data.IServiceDataOp
    public void destroy() {
        if (this.f79016p) {
            return;
        }
        this.f79019s.clear();
        this.f79015o = false;
        this.f79016p = true;
        this.f79017q = 0;
        v(false);
        setOpResult(null);
        this.f79022v.setOpResult(null);
        this.f79022v.onDestroy();
        this.f79018r.clear();
    }

    @Override // com.govee.base2newth.data.IServiceDataOp
    @NotNull
    public String getKey() {
        return this.f79003b + "_" + this.f79004c;
    }

    @Override // com.govee.base2newth.data.IServiceDataOp
    public long getLoadEndTime() {
        return 0L;
    }

    @Override // com.govee.base2newth.data.IServiceDataOp
    public boolean inServicing() {
        return this.f79015o;
    }

    @NotNull
    public final String l() {
        return this.f79004c;
    }

    @Override // com.govee.base2newth.data.IServiceDataOp
    public void loadServiceData() {
        if (!AccountConfig.read().isHadToken()) {
            i(this.f79010j, 0L);
            return;
        }
        this.f79015o = true;
        v(true);
        w();
    }

    @Override // com.govee.base2newth.data.IServiceDataOp
    public void loadServiceData4Compare(@NotNull Pair<Long, Long> timeRange4Compare) {
        Intrinsics.checkNotNullParameter(timeRange4Compare, "timeRange4Compare");
    }

    public final int n() {
        return this.f79005d;
    }

    @NotNull
    public final String o() {
        return this.f79003b;
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onErrorResponse(@NotNull ErrorResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (this.f79018r.isMyTransaction(response)) {
            BaseRequest baseRequest = response.request;
            SafeLog.Companion companion = SafeLog.Companion;
            String str = this.f;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.e(str, "onErrorResponse() request = " + baseRequest);
            }
            if (baseRequest instanceof RequestSubmitDataTask) {
                p();
                return;
            }
            if (baseRequest instanceof RequestDataLinks) {
                this.f79017q = this.f79008h;
                i(this.f79012l, 500L);
            } else if (baseRequest instanceof RequestGetModeInfo) {
                this.f79019s.clear();
                this.f79014n.set(false);
                CountDownLatch countDownLatch = this.f79013m;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public final void onResponseDataLinks(@NotNull ResponseDataLinks response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (this.f79018r.isMyTransaction(response)) {
            SafeLog.Companion companion = SafeLog.Companion;
            String str = this.f;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(str, "下载链接返回 retryGetLinkTimes = " + this.f79017q);
            }
            List<ResponseDataLinks.Data> list = response.data;
            List<ResponseDataLinks.Data> list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                for (ResponseDataLinks.Data data : list) {
                    if (data.noData()) {
                        k().removeWaitingGetLinkTask(data.taskId);
                    } else if (data.inError()) {
                        k().addInErrorGetLinkMap(data.taskId);
                    } else if (data.dataSuc()) {
                        List<String> list3 = data.links;
                        if (list3 == null || list3.isEmpty()) {
                            k().removeWaitingGetLinkTask(data.taskId);
                        } else {
                            k().addWaitingDownloadLinkMap(data.taskId, list3);
                        }
                    }
                }
            }
            i(this.f79012l, 1000L);
            int i2 = this.f79017q + 1;
            this.f79017q = i2;
            if (i2 < this.f79008h) {
                i(this.f79009i, this.f79007g);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.ASYNC)
    public final void onResponseGetUploadModeInfo(@NotNull ResponseGetUploadModeInfo response) {
        List<ModeData> relDTOList;
        List<ModeData> listEmptyList;
        Intrinsics.checkNotNullParameter(response, "response");
        if (this.f79018r.isMyTransaction(response)) {
            SafeLog.Companion companion = SafeLog.Companion;
            String str = this.f;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                ResponseGetUploadModeInfo.ModeInfoData data = response.getData();
                LogInfra.Log.w(str, "-----请求模式信息成功 modeDatas： " + ((data == null || (relDTOList = data.getRelDTOList()) == null) ? null : Integer.valueOf(relDTOList.size())));
            }
            this.f79019s.clear();
            List<ModeData> list = this.f79019s;
            ResponseGetUploadModeInfo.ModeInfoData data2 = response.getData();
            if (data2 == null || (listEmptyList = data2.getRelDTOList()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            list.addAll(listEmptyList);
            this.f79014n.set(true);
            CountDownLatch countDownLatch = this.f79013m;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public final void onResponseSubmitDataTask(@NotNull ResponseSubmitDataTask response) throws InterruptedException {
        Intrinsics.checkNotNullParameter(response, "response");
        if (this.f79018r.isMyTransaction(response)) {
            try {
                SafeLog.Companion companion = SafeLog.Companion;
                String str = this.f;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    CountDownLatch countDownLatch = this.f79013m;
                    Long lValueOf = countDownLatch != null ? Long.valueOf(countDownLatch.getCount()) : null;
                    LogInfra.Log.e(str, "loadDataTaskCDT ，loadDataTaskCDT:" + lValueOf + "  --" + this.f79014n.get());
                }
                if (r()) {
                    q(response);
                    return;
                }
                CountDownLatch countDownLatch2 = this.f79013m;
                if (countDownLatch2 != null) {
                    countDownLatch2.await(20L, TimeUnit.SECONDS);
                }
                if (!this.f79014n.get()) {
                    String str2 = this.f;
                    if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                        LogInfra.Log.e(str2, "-------请求档位失败" + this.f79014n.get());
                    }
                    p();
                    return;
                }
                String str3 = this.f;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.e(str3, "-------请求档位与数据成功，请求下载链接");
                }
                IDownloadOp iDownloadOp = this.f79022v;
                Intrinsics.checkNotNull(iDownloadOp, "null cannot be cast to non-null type com.govee.base_h71xx.sku_base.chart.viewmodel.H71xxChartDownloadOp");
                H71xxChartDownloadOp h71xxChartDownloadOp = (H71xxChartDownloadOp) iDownloadOp;
                HashMap<Long, Integer> map = new HashMap<>();
                for (ModeData modeData : this.f79019s) {
                    map.put(Long.valueOf(modeData.getTime()), Integer.valueOf(modeData.getMode()));
                }
                h71xxChartDownloadOp.A(map);
                q(response);
            } catch (Exception e2) {
                SafeLog.Companion companion2 = SafeLog.Companion;
                String str4 = this.f;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.e(str4, "请求档位接口超时，" + e2);
                }
                p();
            }
        }
    }

    @Override // com.govee.base2newth.data.IServiceDataOp
    public void setLoadFromType(int i2) {
    }

    @Override // com.govee.base2newth.data.IServiceDataOp
    public void setOpResult(@Nullable IServiceDataOpResult iServiceDataOpResult) {
        this.f79020t = iServiceDataOpResult;
    }

    @Override // com.govee.base2newth.data.IServiceDataOp
    public void uploadData() {
        if (AccountConfig.read().isHadToken()) {
            ShareController.f32975a.k(this.f79003b, this.f79004c, new Function1() { // from class: com.govee.base_h71xx.sku_base.chart.viewmodel.l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ServiceDataOpH71xx.z(this.f79056c, ((Boolean) obj).booleanValue());
                }
            });
        }
    }

    @Override // com.govee.base2newth.data.IServiceDataOp
    public void uploadDataWithSubDevice() {
    }
}