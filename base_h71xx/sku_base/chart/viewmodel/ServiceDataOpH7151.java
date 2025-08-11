package com.govee.base_h71xx.sku_base.chart.viewmodel;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.govee.base2home.iot.share.ShareController;
import com.govee.base2home.util.TimeFormatM;
import com.govee.base2newth.data.AbsDownloadOp;
import com.govee.base2newth.data.DataConfig;
import com.govee.base2newth.data.DownloadOp;
import com.govee.base2newth.data.IDownloadOp;
import com.govee.base2newth.data.IDownloadOpResult;
import com.govee.base2newth.data.IServiceDataOp;
import com.govee.base2newth.data.IServiceDataOpResult;
import com.govee.base2newth.data.TaskLinkConfig;
import com.govee.base2newth.db.DbController;
import com.govee.base2newth.db.ModeGearEntity;
import com.govee.base2newth.db.TemHum;
import com.govee.base2newth.net.IThNet;
import com.govee.base2newth.net.ModeData;
import com.govee.base2newth.net.RequestDataLinks;
import com.govee.base2newth.net.RequestGetModeInfo;
import com.govee.base2newth.net.RequestSubmitDataTask;
import com.govee.base2newth.net.RequestUploadData;
import com.govee.base2newth.net.RequestUploadModeInfo;
import com.govee.base2newth.net.ResponseDataLinks;
import com.govee.base2newth.net.ResponseGetUploadModeInfo;
import com.govee.base2newth.net.ResponseSubmitDataTask;
import com.govee.base2newth.net.ResponseUploadData;
import com.govee.base2newth.net.ResponseUploadModeInfo;
import com.govee.base_h71xx.base.utils.KtExKt;
import com.govee.base_h71xx.sku_base.chart.readData.ble.ChartNotifyParser;
import com.govee.home.account.config.AccountConfig;
import com.ihoment.base2app.Cache;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.network.BaseRequest;
import com.ihoment.base2app.network.ErrorResponse;
import com.ihoment.base2app.network.Network;
import com.ihoment.base2app.network.Transactions;
import com.ihoment.base2app.util.CaughtRunnable;
import com.ihoment.base2app.util.StreamUtil;
import com.ihoment.base2app.util.ThreadPoolUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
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
import kotlin.text.Charsets;
import okhttp3.internal.connection.RealConnection;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nServiceDataOpH7151.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServiceDataOpH7151.kt\ncom/govee/base_h71xx/sku_base/chart/viewmodel/ServiceDataOpH7151\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,550:1\n18#2,4:551\n18#2,4:555\n32#2,4:559\n70#2,4:563\n70#2,4:567\n70#2,4:571\n70#2,4:575\n70#2,4:579\n18#2,4:583\n18#2,4:589\n46#2,4:593\n18#2,4:597\n46#2,4:601\n18#2,4:605\n18#2,4:609\n46#2,4:613\n32#2,4:617\n32#2,4:621\n32#2,4:627\n32#2,4:631\n18#2,4:635\n46#2,4:639\n18#2,4:643\n32#2,4:647\n1869#3,2:587\n1869#3,2:625\n*S KotlinDebug\n*F\n+ 1 ServiceDataOpH7151.kt\ncom/govee/base_h71xx/sku_base/chart/viewmodel/ServiceDataOpH7151\n*L\n159#1:551,4\n167#1:555,4\n186#1:559,4\n197#1:563,4\n200#1:567,4\n203#1:571,4\n207#1:575,4\n216#1:579,4\n239#1:583,4\n277#1:589,4\n287#1:593,4\n304#1:597,4\n340#1:601,4\n343#1:605,4\n353#1:609,4\n371#1:613,4\n428#1:617,4\n438#1:621,4\n450#1:627,4\n455#1:631,4\n499#1:635,4\n252#1:639,4\n395#1:643,4\n397#1:647,4\n259#1:587,2\n443#1:625,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ServiceDataOpH7151 implements IServiceDataOp {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f78976a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f78977b;

    /* renamed from: c, reason: collision with root package name */
    private final long f78978c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private final String f78979d;

    /* renamed from: e, reason: collision with root package name */
    private final long f78980e;
    private final int f;

    /* renamed from: g, reason: collision with root package name */
    private final int f78981g;

    /* renamed from: h, reason: collision with root package name */
    private final int f78982h;

    /* renamed from: i, reason: collision with root package name */
    private final int f78983i;

    /* renamed from: j, reason: collision with root package name */
    private final int f78984j;

    /* renamed from: k, reason: collision with root package name */
    @Nullable
    private CountDownLatch f78985k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    private AtomicBoolean f78986l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f78987m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f78988n;

    /* renamed from: o, reason: collision with root package name */
    private int f78989o;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    private Transactions f78990p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    private ConcurrentHashMap<String, List<TemHum>> f78991q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    private List<ModeGearEntity> f78992r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    private List<ModeData> f78993s;

    /* renamed from: t, reason: collision with root package name */
    @Nullable
    private IServiceDataOpResult f78994t;

    /* renamed from: u, reason: collision with root package name */
    @NotNull
    private final Lazy f78995u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    private IDownloadOp f78996v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    private final Handler f78997w;

    public ServiceDataOpH7151(@NotNull String sku, @NotNull String device, long j2) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        this.f78976a = sku;
        this.f78977b = device;
        this.f78978c = j2;
        this.f78979d = ChartNotifyParser.f78939b;
        this.f78980e = 5000L;
        this.f = 12;
        this.f78981g = 100;
        this.f78982h = 101;
        this.f78983i = 102;
        this.f78984j = 103;
        this.f78986l = new AtomicBoolean(false);
        this.f78990p = new Transactions();
        this.f78991q = new ConcurrentHashMap<>();
        this.f78992r = new ArrayList();
        this.f78993s = new ArrayList();
        this.f78995u = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sku_base.chart.viewmodel.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ServiceDataOpH7151.g(this.f79053c);
            }
        });
        final Looper mainLooper = Looper.getMainLooper();
        this.f78997w = new Handler(mainLooper) { // from class: com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH7151$handler$1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                this.f78999a.i(msg.what);
            }
        };
        AbsDownloadOp absDownloadOpL = l();
        this.f78996v = absDownloadOpL;
        absDownloadOpL.setOpResult(new IDownloadOpResult() { // from class: com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH7151.1
            @Override // com.govee.base2newth.data.IDownloadOpResult
            public void downloadOpOver(ConcurrentHashMap<Long, List<String>> sucTaskUrls) {
                Intrinsics.checkNotNullParameter(sucTaskUrls, "sucTaskUrls");
                SafeLog.Companion companion = SafeLog.Companion;
                String str = ServiceDataOpH7151.this.f78979d;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.d(str, "downloadOpOver() sucTaskUrls.size = " + sucTaskUrls.size());
                }
                ServiceDataOpH7151.this.f78996v.cancelAll();
                ServiceDataOpH7151.this.j().removeWaitingDownloadLink(sucTaskUrls);
                ServiceDataOpH7151.this.d(false);
            }

            @Override // com.govee.base2newth.data.IDownloadOpResult
            public void oneTaskSuc(long j3, String linkUrl) {
                Intrinsics.checkNotNullParameter(linkUrl, "linkUrl");
                ServiceDataOpH7151.this.j().removeWaitingDownloadLink(j3, linkUrl);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(boolean z2) {
        SafeLog.Companion companion = SafeLog.Companion;
        String str = this.f78979d;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.v(str, "检测下载任务 download = " + z2 + " ; retryGetLinkTimes = " + this.f78989o);
        }
        ConcurrentLinkedQueue<Long> concurrentLinkedQueueQueryWaitingGetLinkTaskSet = j().queryWaitingGetLinkTaskSet();
        ConcurrentHashMap<Long, List<String>> waitingDownloadLinkMap = j().getWaitingDownloadLinkMap();
        String str2 = this.f78979d;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str2, "checkDownload() waitingGetLinkTaskSet.size = " + concurrentLinkedQueueQueryWaitingGetLinkTaskSet.size() + " ; waitingDownloadLinkMap.size = " + waitingDownloadLinkMap.size());
        }
        if (!waitingDownloadLinkMap.isEmpty()) {
            if (z2) {
                this.f78996v.checkDownload(waitingDownloadLinkMap);
            }
            if (z2 || !concurrentLinkedQueueQueryWaitingGetLinkTaskSet.isEmpty()) {
                return;
            }
            h(this.f78983i, 0L);
            return;
        }
        if (concurrentLinkedQueueQueryWaitingGetLinkTaskSet.isEmpty()) {
            h(this.f78982h, 0L);
            return;
        }
        boolean zR = r();
        String str3 = this.f78979d;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str3, "checkDownload retryQueryOverMax = " + zR);
        }
        if (zR) {
            h(this.f78983i, 0L);
        }
    }

    private final void e(RequestUploadModeInfo requestUploadModeInfo) {
        String uploadThDataKey = requestUploadModeInfo.getUploadThDataKey();
        String sku = requestUploadModeInfo.getSku();
        String device = requestUploadModeInfo.getDevice();
        SafeLog.Companion companion = SafeLog.Companion;
        String str = this.f78979d;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(str, "checkModeUpload() uploadModeDataKey = " + uploadThDataKey);
        }
        DbController.updateModeGearFromType2upload(sku, device, this.f78992r);
        z(sku, device);
    }

    private final void f(RequestUploadData requestUploadData) throws IOException {
        String uploadThDataKey = requestUploadData.getUploadThDataKey();
        String str = requestUploadData.sku;
        String str2 = requestUploadData.device;
        SafeLog.Companion companion = SafeLog.Companion;
        String str3 = this.f78979d;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str3, "onResponseUploadData() uploadThDataKey = " + uploadThDataKey);
        }
        List<TemHum> listRemove = this.f78991q.remove(uploadThDataKey);
        Intrinsics.checkNotNull(listRemove);
        DbController.updateFromType2upload(str, str2, listRemove);
        y(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TaskLinkConfig g(ServiceDataOpH7151 serviceDataOpH7151) {
        return TaskLinkConfig.read(serviceDataOpH7151.f78976a, serviceDataOpH7151.f78977b);
    }

    private final void h(int i2, long j2) {
        this.f78997w.removeMessages(i2);
        this.f78997w.sendEmptyMessageDelayed(i2, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i(int i2) {
        if (i2 == this.f78981g) {
            s();
            return;
        }
        if (i2 == this.f78982h) {
            v(true);
        } else if (i2 == this.f78983i) {
            v(false);
        } else if (i2 == this.f78984j) {
            d(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TaskLinkConfig j() {
        return (TaskLinkConfig) this.f78995u.getValue();
    }

    private final AbsDownloadOp l() {
        return new DownloadOp(this.f78976a, this.f78977b, this.f78978c, true);
    }

    private final void o() {
        h(this.f78981g, 0L);
        h(this.f78984j, 500L);
    }

    private final void p(ResponseSubmitDataTask responseSubmitDataTask) {
        final RequestSubmitDataTask.TimeRange timeRange = responseSubmitDataTask.getRequest().timeRange;
        long lastDataClearTime = responseSubmitDataTask.getLastDataClearTime();
        SafeLog.Companion companion = SafeLog.Companion;
        String str = this.f78979d;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str, "onResponseSubmitDataTask lastDataClearTime = " + TimeFormatM.getInstance().E(lastDataClearTime) + " ");
        }
        DataConfig.read().updateLastDataClearTime(this.f78976a, this.f78977b, lastDataClearTime);
        j().setLastLoadDataTimeMills(timeRange.end);
        CollectionsKt.removeAll((List) this.f78993s, new Function1() { // from class: com.govee.base_h71xx.sku_base.chart.viewmodel.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ServiceDataOpH7151.q(this.f79050c, timeRange, (ModeData) obj));
            }
        });
        ArrayList arrayList = new ArrayList();
        for (ModeData modeData : this.f78993s) {
            arrayList.add(new ModeGearEntity(modeData.getMode(), modeData.getBeginTime() < RealConnection.IDLE_CONNECTION_HEALTHY_NS ? modeData.getBeginTime() * 1000 : modeData.getBeginTime()));
        }
        DbController.updateModeGearByPull(this.f78976a, this.f78977b, arrayList);
        List<Long> taskIds = responseSubmitDataTask.getTaskIds();
        SafeLog.Companion companion2 = SafeLog.Companion;
        String str2 = this.f78979d;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            Intrinsics.checkNotNull(taskIds);
            LogInfra.Log.d(str2, "将任务id加入待查询列表 taskIds= " + KtExKt.toJson(taskIds) + " ");
        }
        j().updateWaitingGetLinkTask(taskIds);
        this.f78989o = 0;
        h(this.f78981g, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean q(ServiceDataOpH7151 serviceDataOpH7151, RequestSubmitDataTask.TimeRange timeRange, ModeData it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        long beginTime = it2.getBeginTime() < RealConnection.IDLE_CONNECTION_HEALTHY_NS ? it2.getBeginTime() * 1000 : it2.getBeginTime();
        SafeLog.Companion companion = SafeLog.Companion;
        String str = serviceDataOpH7151.f78979d;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.v(str, "beginTime:" + beginTime + "  timeRange:" + timeRange.end + "  " + it2.getMode());
        }
        return beginTime > timeRange.end || beginTime < timeRange.start;
    }

    private final boolean r() {
        return this.f78989o >= this.f;
    }

    private final void s() {
        ConcurrentLinkedQueue<Long> concurrentLinkedQueueQueryWaitingGetLinkTaskSet = j().queryWaitingGetLinkTaskSet();
        SafeLog.Companion companion = SafeLog.Companion;
        String str = this.f78979d;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.v(str, "请求下载链接taskIds：" + concurrentLinkedQueueQueryWaitingGetLinkTaskSet);
        }
        if (concurrentLinkedQueueQueryWaitingGetLinkTaskSet == null || concurrentLinkedQueueQueryWaitingGetLinkTaskSet.isEmpty()) {
            h(this.f78984j, 0L);
            return;
        }
        HashSet<Long> hashSetQueryInErrorGetLinkTaskSet = j().queryInErrorGetLinkTaskSet();
        if (hashSetQueryInErrorGetLinkTaskSet != null && !hashSetQueryInErrorGetLinkTaskSet.isEmpty()) {
            concurrentLinkedQueueQueryWaitingGetLinkTaskSet.addAll(hashSetQueryInErrorGetLinkTaskSet);
        }
        RequestDataLinks requestDataLinks = new RequestDataLinks(this.f78990p.createTransaction(), concurrentLinkedQueueQueryWaitingGetLinkTaskSet);
        ((IThNet) Cache.get(IThNet.class)).queryDataLinks(requestDataLinks.taskIds, this.f78976a, this.f78977b).enqueue(new Network.IHCallBack(requestDataLinks));
    }

    private final void t(boolean z2) {
        if (z2) {
            if (EventBus.getDefault().l(this)) {
                return;
            }
            EventBus.getDefault().s(this);
        } else if (EventBus.getDefault().l(this)) {
            EventBus.getDefault().x(this);
        }
    }

    private final void u() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long lastLoadDataTimeMills = j().getLastLoadDataTimeMills();
        SafeLog.Companion companion = SafeLog.Companion;
        String str = this.f78979d;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str, "requestData() lastLoadDataTimeMills = " + lastLoadDataTimeMills);
        }
        if (lastLoadDataTimeMills == -1) {
            lastLoadDataTimeMills = w();
        }
        long j2 = lastLoadDataTimeMills;
        this.f78986l.set(false);
        this.f78985k = new CountDownLatch(1);
        String str2 = this.f78979d;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str2, "-----请求模式信息");
        }
        long j3 = j2 != -1 ? j2 / 1000 : j2;
        boolean zL = ShareController.f32975a.l(this.f78976a, this.f78977b);
        String strCreateTransaction = this.f78990p.createTransaction();
        Intrinsics.checkNotNullExpressionValue(strCreateTransaction, "createTransaction(...)");
        RequestGetModeInfo requestGetModeInfo = new RequestGetModeInfo(strCreateTransaction, this.f78976a, this.f78977b, j3, zL ? 1 : 0);
        ((IThNet) Cache.get(IThNet.class)).getUploadModeInfo(requestGetModeInfo).enqueue(new Network.IHCallBack(requestGetModeInfo));
        RequestSubmitDataTask requestSubmitDataTask = new RequestSubmitDataTask(this.f78990p.createTransaction(), this.f78976a, this.f78977b, j2, jCurrentTimeMillis, zL ? 1 : 0);
        ((IThNet) Cache.get(IThNet.class)).submitDataTask(requestSubmitDataTask).enqueue(new Network.IHCallBack(requestSubmitDataTask));
    }

    private final void v(boolean z2) {
        SafeLog.Companion companion = SafeLog.Companion;
        String str = this.f78979d;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.v(str, "服务器获取数据完成allOver：" + z2);
        }
        this.f78989o = 0;
        this.f78987m = false;
        IServiceDataOpResult iServiceDataOpResult = this.f78994t;
        if (iServiceDataOpResult != null) {
            Intrinsics.checkNotNull(iServiceDataOpResult);
            iServiceDataOpResult.loadOver(z2);
        }
    }

    private final long w() {
        return -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(final ServiceDataOpH7151 serviceDataOpH7151, boolean z2) {
        SafeLog.Companion companion = SafeLog.Companion;
        String str = serviceDataOpH7151.f78979d;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str, "uploadData 是否分享设备，isShared:" + z2);
        }
        if (!z2) {
            String str2 = serviceDataOpH7151.f78979d;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.w(str2, "-----uploadData  ");
            }
            ThreadPoolUtil.getThreadPool().execute(new CaughtRunnable() { // from class: com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH7151$uploadData$1$3
                @Override // com.ihoment.base2app.util.CaughtRunnable
                protected void runSafe() throws IOException {
                    SafeLog.Companion companion2 = SafeLog.Companion;
                    String str3 = this.f79000c.f78979d;
                    if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                        LogInfra.Log.w(str3, "-----uploadDataInThread  ");
                    }
                    ServiceDataOpH7151 serviceDataOpH71512 = this.f79000c;
                    serviceDataOpH71512.y(serviceDataOpH71512.m(), this.f79000c.k());
                }
            });
            ThreadPoolUtil.getThreadPool().execute(new CaughtRunnable() { // from class: com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH7151$uploadData$1$4
                @Override // com.ihoment.base2app.util.CaughtRunnable
                protected void runSafe() {
                    SafeLog.Companion companion2 = SafeLog.Companion;
                    String str3 = this.f79001c.f78979d;
                    if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                        LogInfra.Log.w(str3, "-----uploadModeDataInThread  ");
                    }
                    ServiceDataOpH7151 serviceDataOpH71512 = this.f79001c;
                    serviceDataOpH71512.z(serviceDataOpH71512.m(), this.f79001c.k());
                }
            });
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z(String str, String str2) {
        this.f78992r = DbController.getModeGear4List(str, str2, 7200);
        SafeLog.Companion companion = SafeLog.Companion;
        String str3 = this.f78979d;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            List<ModeGearEntity> list = this.f78992r;
            LogInfra.Log.w(str3, "-----上传模式信息DbController " + (list == null || list.isEmpty()) + " ");
        }
        List<ModeGearEntity> list2 = this.f78992r;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Integer numValueOf = null;
        for (ModeGearEntity modeGearEntity : this.f78992r) {
            int modeGear = modeGearEntity.getModeGear();
            if (numValueOf == null || numValueOf.intValue() != modeGear) {
                numValueOf = Integer.valueOf(modeGearEntity.getModeGear());
                arrayList.add(new ModeData(modeGearEntity.getModeGear(), modeGearEntity.getTime()));
            }
        }
        String strCreateTransaction = this.f78990p.createTransaction();
        Intrinsics.checkNotNullExpressionValue(strCreateTransaction, "createTransaction(...)");
        RequestUploadModeInfo requestUploadModeInfo = new RequestUploadModeInfo(strCreateTransaction, str, str2, arrayList);
        SafeLog.Companion companion2 = SafeLog.Companion;
        String str4 = this.f78979d;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(str4, "-----上传模式信息 " + KtExKt.toJson(requestUploadModeInfo) + " ");
        }
        ((IThNet) Cache.get(IThNet.class)).uploadModeRecordData(requestUploadModeInfo).enqueue(new Network.IHCallBack(requestUploadModeInfo));
    }

    @Override // com.govee.base2newth.data.IServiceDataOp
    public void destroy() {
        if (this.f78988n) {
            return;
        }
        this.f78993s.clear();
        this.f78987m = false;
        this.f78988n = true;
        this.f78989o = 0;
        t(false);
        setOpResult(null);
        this.f78996v.setOpResult(null);
        this.f78996v.onDestroy();
        this.f78990p.clear();
    }

    @Override // com.govee.base2newth.data.IServiceDataOp
    @NotNull
    public String getKey() {
        return this.f78976a + "_" + this.f78977b;
    }

    @Override // com.govee.base2newth.data.IServiceDataOp
    public long getLoadEndTime() {
        return 0L;
    }

    @Override // com.govee.base2newth.data.IServiceDataOp
    public boolean inServicing() {
        return this.f78987m;
    }

    @NotNull
    public final String k() {
        return this.f78977b;
    }

    @Override // com.govee.base2newth.data.IServiceDataOp
    public void loadServiceData() {
        if (!AccountConfig.read().isHadToken()) {
            h(this.f78982h, 0L);
            return;
        }
        this.f78987m = true;
        t(true);
        u();
    }

    @Override // com.govee.base2newth.data.IServiceDataOp
    public void loadServiceData4Compare(@NotNull Pair<Long, Long> timeRange4Compare) {
        Intrinsics.checkNotNullParameter(timeRange4Compare, "timeRange4Compare");
    }

    @NotNull
    public final String m() {
        return this.f78976a;
    }

    public final long n() {
        return this.f78978c;
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onErrorResponse(@NotNull ErrorResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (this.f78990p.isMyTransaction(response)) {
            BaseRequest baseRequest = response.request;
            SafeLog.Companion companion = SafeLog.Companion;
            String str = this.f78979d;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.e(str, "onErrorResponse() request = " + baseRequest);
            }
            if (baseRequest instanceof RequestSubmitDataTask) {
                o();
                return;
            }
            if (baseRequest instanceof RequestDataLinks) {
                this.f78989o = this.f;
                h(this.f78984j, 500L);
            } else if (baseRequest instanceof RequestGetModeInfo) {
                this.f78993s.clear();
                this.f78986l.set(false);
                CountDownLatch countDownLatch = this.f78985k;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public final void onResponseDataLinks(@NotNull ResponseDataLinks response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (this.f78990p.isMyTransaction(response)) {
            SafeLog.Companion companion = SafeLog.Companion;
            String str = this.f78979d;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(str, "下载链接返回 retryGetLinkTimes = " + this.f78989o);
            }
            List<ResponseDataLinks.Data> list = response.data;
            List<ResponseDataLinks.Data> list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                for (ResponseDataLinks.Data data : list) {
                    if (data.noData()) {
                        j().removeWaitingGetLinkTask(data.taskId);
                    } else if (data.inError()) {
                        j().addInErrorGetLinkMap(data.taskId);
                    } else if (data.dataSuc()) {
                        List<String> list3 = data.links;
                        if (list3 == null || list3.isEmpty()) {
                            j().removeWaitingGetLinkTask(data.taskId);
                        } else {
                            j().addWaitingDownloadLinkMap(data.taskId, list3);
                        }
                    }
                }
            }
            h(this.f78984j, 1000L);
            int i2 = this.f78989o + 1;
            this.f78989o = i2;
            if (i2 < this.f) {
                h(this.f78981g, this.f78980e);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.ASYNC)
    public final void onResponseGetUploadModeInfo(@NotNull ResponseGetUploadModeInfo response) {
        List<ModeData> relDTOList;
        List<ModeData> listEmptyList;
        Intrinsics.checkNotNullParameter(response, "response");
        if (this.f78990p.isMyTransaction(response)) {
            SafeLog.Companion companion = SafeLog.Companion;
            String str = this.f78979d;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                ResponseGetUploadModeInfo.ModeInfoData data = response.getData();
                LogInfra.Log.w(str, "-----请求模式信息成功 modeDatas： " + ((data == null || (relDTOList = data.getRelDTOList()) == null) ? null : Integer.valueOf(relDTOList.size())));
            }
            this.f78993s.clear();
            List<ModeData> list = this.f78993s;
            ResponseGetUploadModeInfo.ModeInfoData data2 = response.getData();
            if (data2 == null || (listEmptyList = data2.getRelDTOList()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            list.addAll(listEmptyList);
            this.f78986l.set(true);
            CountDownLatch countDownLatch = this.f78985k;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public final void onResponseSubmitDataTask(@NotNull ResponseSubmitDataTask response) throws InterruptedException {
        Intrinsics.checkNotNullParameter(response, "response");
        if (this.f78990p.isMyTransaction(response)) {
            try {
                SafeLog.Companion companion = SafeLog.Companion;
                String str = this.f78979d;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    CountDownLatch countDownLatch = this.f78985k;
                    Long lValueOf = countDownLatch != null ? Long.valueOf(countDownLatch.getCount()) : null;
                    LogInfra.Log.e(str, "loadDataTaskCDT ，loadDataTaskCDT:" + lValueOf + "  --" + this.f78986l.get());
                }
                CountDownLatch countDownLatch2 = this.f78985k;
                if (countDownLatch2 != null) {
                    countDownLatch2.await(20L, TimeUnit.SECONDS);
                }
                if (this.f78986l.get()) {
                    String str2 = this.f78979d;
                    if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                        LogInfra.Log.e(str2, "-------请求档位与数据成功，请求下载链接");
                    }
                    p(response);
                    return;
                }
                String str3 = this.f78979d;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.e(str3, "-------请求档位失败" + this.f78986l.get());
                }
                o();
            } catch (Exception e2) {
                SafeLog.Companion companion2 = SafeLog.Companion;
                String str4 = this.f78979d;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.e(str4, "请求档位接口超时，" + e2);
                }
                o();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public final void onResponseUploadData(@NotNull ResponseUploadData response) throws IOException {
        Intrinsics.checkNotNullParameter(response, "response");
        if (this.f78990p.isMyTransaction(response)) {
            RequestUploadData request = response.getRequest();
            Intrinsics.checkNotNull(request);
            f(request);
        }
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public final void onResponseUploadModeInfo(@NotNull ResponseUploadModeInfo response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (this.f78990p.isMyTransaction(response)) {
            BaseRequest request = response.getRequest();
            if (request instanceof RequestUploadModeInfo) {
                e((RequestUploadModeInfo) request);
            }
        }
    }

    @Override // com.govee.base2newth.data.IServiceDataOp
    public void setLoadFromType(int i2) {
    }

    @Override // com.govee.base2newth.data.IServiceDataOp
    public void setOpResult(@Nullable IServiceDataOpResult iServiceDataOpResult) {
        this.f78994t = iServiceDataOpResult;
    }

    @Override // com.govee.base2newth.data.IServiceDataOp
    public void uploadData() {
        if (AccountConfig.read().isHadToken()) {
            ShareController.f32975a.k(this.f78976a, this.f78977b, new Function1() { // from class: com.govee.base_h71xx.sku_base.chart.viewmodel.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ServiceDataOpH7151.x(this.f79052c, ((Boolean) obj).booleanValue());
                }
            });
        }
    }

    @Override // com.govee.base2newth.data.IServiceDataOp
    public void uploadDataWithSubDevice() {
    }

    public final void y(@Nullable String str, @Nullable String str2) throws IOException {
        String string;
        SafeLog.Companion companion = SafeLog.Companion;
        String str3 = this.f78979d;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(str3, "-----构建本地未上报数据请求  ");
        }
        List<TemHum> thDataFromDevice4List = DbController.getThDataFromDevice4List(str, str2, 7200);
        List<TemHum> list = thDataFromDevice4List;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = thDataFromDevice4List.size();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            int i2 = 0;
            for (TemHum temHum : thDataFromDevice4List) {
                String strValueOf = String.valueOf(temHum.getTem());
                Charset charset = Charsets.f142324b;
                byte[] bytes = strValueOf.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                byteArrayOutputStream.write(bytes);
                byte[] bytes2 = ",".getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                byteArrayOutputStream.write(bytes2);
                byte[] bytes3 = String.valueOf(temHum.getHum()).getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
                byteArrayOutputStream.write(bytes3);
                byte[] bytes4 = ",".getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
                byteArrayOutputStream.write(bytes4);
                byte[] bytes5 = String.valueOf(temHum.getTime()).getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes5, "getBytes(...)");
                byteArrayOutputStream.write(bytes5);
                i2++;
                if (i2 != size) {
                    byte[] bytes6 = "|".getBytes(charset);
                    Intrinsics.checkNotNullExpressionValue(bytes6, "getBytes(...)");
                    byteArrayOutputStream.write(bytes6);
                }
            }
            string = byteArrayOutputStream.toString();
        } catch (IOException e2) {
            e2.printStackTrace();
            string = null;
        }
        StreamUtil.closeStream(byteArrayOutputStream);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        RequestUploadData requestUploadData = new RequestUploadData(this.f78990p.createTransaction(), str, str2, string);
        this.f78991q.put(requestUploadData.getUploadThDataKey(), thDataFromDevice4List);
        ((IThNet) Cache.get(IThNet.class)).uploadData(requestUploadData).enqueue(new Network.IHCallBack(requestUploadData));
    }
}