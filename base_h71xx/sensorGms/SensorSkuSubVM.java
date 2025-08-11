package com.govee.base_h71xx.sensorGms;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import com.govee.base2home.analytics.ParamFixedValue;
import com.govee.base2kt.ext.KtExtKt;
import com.govee.base_h71xx.network.H71xxApiService;
import com.govee.base_h71xx.network.H71xxApiServiceKt;
import com.govee.base_h71xx.sensorGms.bean.AbsSensorInfo;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.govee.base_h71xx.temp71xx.model.BindStatus;
import com.govee.base_h71xx.temp71xx.repository.TempKVImpl;
import com.govee.base_h71xx.temp71xx.utils.IotGetThValueHelper;
import com.govee.base_h71xx.temp71xx.utils.TherCalcuUtils;
import com.govee.base_h71xx.utils.RecordUtilsKt;
import com.govee.mvvm.ext.BaseViewModelExtKt;
import com.govee.mvvm.network.AppException;
import com.govee.mvvm.network.BaseResponse;
import com.govee.skubusiness.viewmodel.BaseSkuSharedViewModel;
import com.govee.skubusiness.viewmodel.BaseSkuSubViewModel;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.FormBody;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nSensorSkuSubVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SensorSkuSubVM.kt\ncom/govee/base_h71xx/sensorGms/SensorSkuSubVM\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,446:1\n63#2,4:447\n63#2,4:451\n63#2,4:455\n63#2,4:459\n63#2,4:463\n63#2,4:467\n63#2,4:471\n63#2,4:475\n63#2,4:482\n32#2,4:486\n63#2,4:490\n32#2,4:494\n1#3:479\n295#4,2:480\n*S KotlinDebug\n*F\n+ 1 SensorSkuSubVM.kt\ncom/govee/base_h71xx/sensorGms/SensorSkuSubVM\n*L\n190#1:447,4\n230#1:451,4\n260#1:455,4\n265#1:459,4\n299#1:463,4\n302#1:467,4\n318#1:471,4\n346#1:475,4\n164#1:482,4\n167#1:486,4\n287#1:490,4\n289#1:494,4\n394#1:480,2\n*E\n"})
/* loaded from: classes9.dex */
public final class SensorSkuSubVM<absSensorInfo extends AbsSensorInfo> extends BaseSkuSubViewModel<BindSensorRepo> implements ISensorCmd<absSensorInfo>, ISensorData {

    @NotNull
    public static final Companion X = new Companion(null);

    @NotNull
    public static final String Y = "tag_SensorVM";
    private ISensorConfig<absSensorInfo> B;

    @Nullable
    private List<ResponseSupportDevice.Device> G;

    @Nullable
    private IotGetThValueHelper R;

    @Nullable
    private String S;
    private boolean V;

    @NotNull
    private final Lazy H = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sensorGms.q
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SensorSkuSubVM.Y();
        }
    });

    @NotNull
    private final Lazy L = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sensorGms.r
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SensorSkuSubVM.y0();
        }
    });

    @NotNull
    private final Lazy M = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sensorGms.s
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SensorSkuSubVM.X();
        }
    });

    @NotNull
    private final Lazy N = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sensorGms.t
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SensorSkuSubVM.C0();
        }
    });

    @NotNull
    private final Lazy P = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sensorGms.u
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SensorSkuSubVM.Z();
        }
    });

    @NotNull
    private final Lazy Q = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sensorGms.v
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SensorSkuSubVM.B0();
        }
    });

    @NotNull
    private final Lazy T = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sensorGms.w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SensorSkuSubVM.p0();
        }
    });

    @NotNull
    private final Lazy W = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sensorGms.j
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SensorSkuSubVM.w0(this.f77863c);
        }
    });

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @DebugMetadata(c = "com.govee.base_h71xx.sensorGms.SensorSkuSubVM$querySupportDeviceInfo$1", f = "SensorSkuSubVM.kt", i = {}, l = {155, 156}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.govee.base_h71xx.sensorGms.SensorSkuSubVM$querySupportDeviceInfo$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super BaseResponse<ResponseSupportDevice.Data>>, Object> {
        int label;
        final /* synthetic */ SensorSkuSubVM<absSensorInfo> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(SensorSkuSubVM<absSensorInfo> sensorSkuSubVM, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.this$0 = sensorSkuSubVM;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x005d, code lost:
        
            if (r6 == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0083, code lost:
        
            if (r6 == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                goto L86
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L60
            L1e:
                kotlin.ResultKt.throwOnFailure(r6)
                com.govee.base2home.iot.share.ShareController r6 = com.govee.base2home.iot.share.ShareController.f32975a
                com.govee.base_h71xx.sensorGms.SensorSkuSubVM<absSensorInfo extends com.govee.base_h71xx.sensorGms.bean.AbsSensorInfo> r1 = r5.this$0
                com.govee.base2light.pact.BleIotInfo r1 = r1.w()
                java.lang.String r1 = r1.sku
                com.govee.base_h71xx.sensorGms.SensorSkuSubVM<absSensorInfo extends com.govee.base_h71xx.sensorGms.bean.AbsSensorInfo> r4 = r5.this$0
                com.govee.base2light.pact.BleIotInfo r4 = r4.w()
                java.lang.String r4 = r4.device
                boolean r6 = r6.l(r1, r4)
                java.lang.String r1 = "device"
                java.lang.String r4 = "sku"
                if (r6 == 0) goto L63
                com.govee.base_h71xx.network.H71xxApiService r6 = com.govee.base_h71xx.network.H71xxApiServiceKt.getH71xxApiService()
                com.govee.base_h71xx.sensorGms.SensorSkuSubVM<absSensorInfo extends com.govee.base_h71xx.sensorGms.bean.AbsSensorInfo> r2 = r5.this$0
                com.govee.base2light.pact.BleIotInfo r2 = r2.w()
                java.lang.String r2 = r2.sku
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
                com.govee.base_h71xx.sensorGms.SensorSkuSubVM<absSensorInfo extends com.govee.base_h71xx.sensorGms.bean.AbsSensorInfo> r4 = r5.this$0
                com.govee.base2light.pact.BleIotInfo r4 = r4.w()
                java.lang.String r4 = r4.device
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)
                r5.label = r3
                java.lang.Object r6 = r6.getBindSupportDevices4Shared(r2, r4, r5)
                if (r6 != r0) goto L60
                goto L85
            L60:
                com.govee.mvvm.network.BaseStatusResponse r6 = (com.govee.mvvm.network.BaseStatusResponse) r6
                return r6
            L63:
                com.govee.base_h71xx.network.H71xxApiService r6 = com.govee.base_h71xx.network.H71xxApiServiceKt.getH71xxApiService()
                com.govee.base_h71xx.sensorGms.SensorSkuSubVM<absSensorInfo extends com.govee.base_h71xx.sensorGms.bean.AbsSensorInfo> r3 = r5.this$0
                com.govee.base2light.pact.BleIotInfo r3 = r3.w()
                java.lang.String r3 = r3.sku
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
                com.govee.base_h71xx.sensorGms.SensorSkuSubVM<absSensorInfo extends com.govee.base_h71xx.sensorGms.bean.AbsSensorInfo> r4 = r5.this$0
                com.govee.base2light.pact.BleIotInfo r4 = r4.w()
                java.lang.String r4 = r4.device
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)
                r5.label = r2
                java.lang.Object r6 = r6.getBindSupportDevices(r3, r4, r5)
                if (r6 != r0) goto L86
            L85:
                return r0
            L86:
                com.govee.mvvm.network.BaseStatusResponse r6 = (com.govee.mvvm.network.BaseStatusResponse) r6
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sensorGms.SensorSkuSubVM.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super BaseResponse<ResponseSupportDevice.Data>> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.f141676a);
        }
    }

    @DebugMetadata(c = "com.govee.base_h71xx.sensorGms.SensorSkuSubVM$writeBindDeviceSuccess$1", f = "SensorSkuSubVM.kt", i = {}, l = {285}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.govee.base_h71xx.sensorGms.SensorSkuSubVM$writeBindDeviceSuccess$1, reason: invalid class name and case insensitive filesystem */
    static final class C08511 extends SuspendLambda implements Function1<Continuation<? super BaseResponse<Object>>, Object> {
        final /* synthetic */ RequestBody $requestBody;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08511(RequestBody requestBody, Continuation<? super C08511> continuation) {
            super(1, continuation);
            this.$requestBody = requestBody;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C08511(this.$requestBody, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            H71xxApiService h71xxApiService = H71xxApiServiceKt.getH71xxApiService();
            RequestBody requestBody = this.$requestBody;
            this.label = 1;
            Object objBindThermometer = h71xxApiService.bindThermometer(requestBody, this);
            return objBindThermometer == coroutine_suspended ? coroutine_suspended : objBindThermometer;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super BaseResponse<Object>> continuation) {
            return ((C08511) create(continuation)).invokeSuspend(Unit.f141676a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A0(SensorSkuSubVM sensorSkuSubVM) {
        ISensorConfig<absSensorInfo> iSensorConfig = sensorSkuSubVM.B;
        ISensorConfig<absSensorInfo> iSensorConfig2 = null;
        if (iSensorConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorConfig");
            iSensorConfig = null;
        }
        if (iSensorConfig.isTimerReadSensorInfo()) {
            ISensorConfig<absSensorInfo> iSensorConfig3 = sensorSkuSubVM.B;
            if (iSensorConfig3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sensorConfig");
            } else {
                iSensorConfig2 = iSensorConfig3;
            }
            iSensorConfig2.readSensorInfoCmd();
        } else {
            sensorSkuSubVM.a0();
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData B0() {
        return new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData C0() {
        return new MutableLiveData();
    }

    private final void D0(ResponseSupportDevice.Device device) {
        e0().postValue(device);
        saveBindTemp(device);
        ISensorConfig<absSensorInfo> iSensorConfig = this.B;
        ISensorConfig<absSensorInfo> iSensorConfig2 = null;
        if (iSensorConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorConfig");
            iSensorConfig = null;
        }
        iSensorConfig.writeTemCaliCmd(false, false, device.getTemCali());
        ISensorConfig<absSensorInfo> iSensorConfig3 = this.B;
        if (iSensorConfig3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorConfig");
        } else {
            iSensorConfig2 = iSensorConfig3;
        }
        iSensorConfig2.writeHumCaliCmd(false, false, device.getHumCali());
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strG, "updateDeviceInfo() bindDev = " + KtExtKt.toJson(device));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F0(SensorSkuSubVM sensorSkuSubVM, Object obj) {
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = sensorSkuSubVM.g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strG, "writeBindDeviceSuccess()  success");
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G0(SensorSkuSubVM sensorSkuSubVM, AppException it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = sensorSkuSubVM.g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(strG, "writeBindDeviceSuccess()  error  it = " + it2);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData X() {
        return new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData Y() {
        return new MutableLiveData(BindStatus.BIND_NONE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData Z() {
        return new MutableLiveData();
    }

    private final void a0() {
        IotGetThValueHelper iotGetThValueHelper = this.R;
        if (iotGetThValueHelper != null) {
            iotGetThValueHelper.b();
        }
        this.R = null;
    }

    private final void b0(String str) {
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strG, "checkBindDeviceMac() macAddress = " + str + " ;  supportDevices = " + this.G + " ; bindStatus = " + f0().getValue());
        }
        if (f0().getValue() != BindStatus.BIND_CONNECTED) {
            updateBindStatus(BindStatus.BIND_CONNECTING);
        }
        if (this.G != null) {
            ResponseSupportDevice.Device deviceQ0 = q0(str);
            if (deviceQ0 == null) {
                ISensorConfig<absSensorInfo> iSensorConfig = this.B;
                ISensorConfig<absSensorInfo> iSensorConfig2 = null;
                if (iSensorConfig == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sensorConfig");
                    iSensorConfig = null;
                }
                iSensorConfig.onNeedUnbindTh(str, new Function1() { // from class: com.govee.base_h71xx.sensorGms.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SensorSkuSubVM.c0(this.f77862c, ((Boolean) obj).booleanValue());
                    }
                });
                if (getLocalBindDeviceInfo(str) != null) {
                    updateBindStatus(BindStatus.BIND_NONE);
                    ISensorConfig<absSensorInfo> iSensorConfig3 = this.B;
                    if (iSensorConfig3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sensorConfig");
                    } else {
                        iSensorConfig2 = iSensorConfig3;
                    }
                    iSensorConfig2.showUnbindDialog();
                    return;
                }
                return;
            }
            D0(deviceQ0);
        } else {
            ResponseSupportDevice.Device localBindDeviceInfo = getLocalBindDeviceInfo(str);
            if (localBindDeviceInfo != null) {
                D0(localBindDeviceInfo);
            }
        }
        d0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c0(SensorSkuSubVM sensorSkuSubVM, boolean z2) {
        if (z2) {
            sensorSkuSubVM.updateBindStatus(BindStatus.BIND_NONE);
        }
        return Unit.f141676a;
    }

    private final void d0() {
        absSensorInfo value = k0().getValue();
        boolean z2 = false;
        if (value != null && value.a()) {
            z2 = true;
        }
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strG, "checkOnline()  isBindOnline = " + z2);
        }
        if (z2) {
            updateBindStatus(BindStatus.BIND_CONNECTED);
            return;
        }
        String strG2 = g();
        Intrinsics.checkNotNullExpressionValue(strG2, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strG2, "checkOnline() 初次绑定90秒后检查是否在线");
        }
        this.V = true;
        h0().postDelayed(i0(), 90000L);
    }

    private final Handler h0() {
        return (Handler) this.T.getValue();
    }

    private final Runnable i0() {
        return (Runnable) this.W.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Handler p0() {
        return new Handler(Looper.getMainLooper());
    }

    private final ResponseSupportDevice.Device q0(String str) {
        List<ResponseSupportDevice.Device> list = this.G;
        Object obj = null;
        if (list == null) {
            return null;
        }
        if (list.isEmpty()) {
            list = null;
        }
        if (list == null) {
            return null;
        }
        Iterator<T> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (((ResponseSupportDevice.Device) next).isSame(str)) {
                obj = next;
                break;
            }
        }
        return (ResponseSupportDevice.Device) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u0(SensorSkuSubVM sensorSkuSubVM, ResponseSupportDevice.Data data) {
        List<ResponseSupportDevice.Device> support;
        if (data != null && (support = data.getSupport()) != null) {
            if (support.isEmpty()) {
                support = null;
            }
            if (support != null) {
                sensorSkuSubVM.G = support;
                String str = sensorSkuSubVM.S;
                if (str != null) {
                    sensorSkuSubVM.b0(str);
                }
                SafeLog.Companion companion = SafeLog.Companion;
                String strG = sensorSkuSubVM.g();
                Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.i(strG, "querySupportDeviceInfo() success  supportDevices = " + KtExtKt.toJson(support));
                }
            }
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v0(SensorSkuSubVM sensorSkuSubVM, AppException it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = sensorSkuSubVM.g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(strG, "querySupportDeviceInfo()  error  it = " + it2);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Runnable w0(final SensorSkuSubVM sensorSkuSubVM) {
        return new Runnable() { // from class: com.govee.base_h71xx.sensorGms.k
            @Override // java.lang.Runnable
            public final void run() {
                SensorSkuSubVM.x0(this.f77864c);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x0(SensorSkuSubVM sensorSkuSubVM) {
        sensorSkuSubVM.V = false;
        absSensorInfo value = sensorSkuSubVM.k0().getValue();
        if (value == null || value.a()) {
            return;
        }
        if (sensorSkuSubVM.f0().getValue() == BindStatus.BIND_CONNECTING || sensorSkuSubVM.f0().getValue() == BindStatus.BIND_CONNECTED) {
            sensorSkuSubVM.updateBindStatus(BindStatus.BIND_CONNECT_FAILED);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData y0() {
        return new MutableLiveData();
    }

    private final void z0() {
        if (this.R == null) {
            IotGetThValueHelper iotGetThValueHelper = new IotGetThValueHelper();
            this.R = iotGetThValueHelper;
            iotGetThValueHelper.c(new Function0() { // from class: com.govee.base_h71xx.sensorGms.l
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SensorSkuSubVM.A0(this.f77865c);
                }
            });
            IotGetThValueHelper iotGetThValueHelper2 = this.R;
            if (iotGetThValueHelper2 != null) {
                iotGetThValueHelper2.d(true);
            }
        }
    }

    @Override // com.govee.base_h71xx.sensorGms.ISensorCmd
    /* renamed from: E0, reason: merged with bridge method [inline-methods] */
    public void updateThermometerSensorInfo(@NotNull absSensorInfo thermometerSensorInfo) {
        Intrinsics.checkNotNullParameter(thermometerSensorInfo, "thermometerSensorInfo");
        k0().postValue(thermometerSensorInfo);
        m0().postValue(Boolean.TRUE);
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strG, "updateThermometerSensorInfo()bindStatus.value = " + f0().getValue() + " thermometerSensorInfo = " + KtExtKt.toJson(thermometerSensorInfo));
        }
        ISensorConfig<absSensorInfo> iSensorConfig = this.B;
        if (iSensorConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorConfig");
            iSensorConfig = null;
        }
        if (iSensorConfig.bindStatusOtherOrigin()) {
            BindStatus value = f0().getValue();
            BindStatus bindStatus = BindStatus.BIND_NONE;
            if (value == bindStatus && !thermometerSensorInfo.f()) {
                updateBindStatus(BindStatus.BIND_CONNECTING);
            } else if (f0().getValue() != bindStatus && thermometerSensorInfo.f()) {
                updateBindStatus(bindStatus);
            }
        }
        if (thermometerSensorInfo.f()) {
            if (this.V || f0().getValue() != BindStatus.BIND_CONNECTED) {
                return;
            }
            updateBindStatus(BindStatus.BIND_CONNECT_FAILED);
            return;
        }
        if (!thermometerSensorInfo.e()) {
            if (f0().getValue() == BindStatus.BIND_CONNECTED) {
                updateBindStatus(BindStatus.BIND_CONNECT_FAILED);
            }
        } else if (f0().getValue() == BindStatus.BIND_CONNECTING || f0().getValue() == BindStatus.BIND_CONNECT_FAILED) {
            updateBindStatus(BindStatus.BIND_CONNECTED);
        }
    }

    @NotNull
    public final MutableLiveData<ResponseSupportDevice.Device> e0() {
        return (MutableLiveData) this.M.getValue();
    }

    @NotNull
    public final MutableLiveData<BindStatus> f0() {
        return (MutableLiveData) this.H.getValue();
    }

    @NotNull
    public final MutableLiveData<Boolean> g0() {
        return (MutableLiveData) this.P.getValue();
    }

    @Override // com.govee.base_h71xx.sensorGms.ISensorData
    @Nullable
    public ResponseSupportDevice.Device getLocalBindDeviceInfo(@Nullable String str) {
        if (str != null) {
            return TempKVImpl.Companion.a().checkBindThDevice(w().sku, w().device, str);
        }
        return null;
    }

    @Override // com.govee.base_h71xx.sensorGms.ISensorData
    public int getLocalCali(@NotNull String sku, @NotNull String device, boolean z2) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        return z2 ? TempKVImpl.Companion.a().getTempTemCali(sku, device) : TempKVImpl.Companion.a().getTempHumCali(sku, device);
    }

    @Override // com.govee.base_h71xx.sensorGms.ISensorData
    public boolean getMLocalTempUnit() {
        TempKVImpl tempKVImplA = TempKVImpl.Companion.a();
        String sku = w().sku;
        Intrinsics.checkNotNullExpressionValue(sku, "sku");
        String device = w().device;
        Intrinsics.checkNotNullExpressionValue(device, "device");
        return tempKVImplA.getIsFaq(sku, device);
    }

    @NotNull
    public final ISensorConfig<absSensorInfo> j0() {
        ISensorConfig<absSensorInfo> iSensorConfig = this.B;
        if (iSensorConfig != null) {
            return iSensorConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sensorConfig");
        return null;
    }

    @NotNull
    public final MutableLiveData<absSensorInfo> k0() {
        return (MutableLiveData) this.L.getValue();
    }

    @NotNull
    public final absSensorInfo l0() {
        absSensorInfo value = k0().getValue();
        if (value != null) {
            return value;
        }
        ISensorConfig<absSensorInfo> iSensorConfig = this.B;
        if (iSensorConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorConfig");
            iSensorConfig = null;
        }
        return iSensorConfig.getDefSensorInfo();
    }

    @NotNull
    public final MutableLiveData<Boolean> m0() {
        return (MutableLiveData) this.Q.getValue();
    }

    @NotNull
    public final TherCalcuUtils n0() {
        int iC;
        boolean z2;
        int i2;
        int i3;
        int localCali;
        int localCali2;
        AbsSensorInfo absSensorInfoL0 = l0();
        boolean zA = absSensorInfoL0.a();
        if (zA) {
            ResponseSupportDevice.Device localBindDeviceInfo = getLocalBindDeviceInfo(this.S);
            if (localBindDeviceInfo != null) {
                localCali2 = getLocalCali(localBindDeviceInfo.getSku(), localBindDeviceInfo.getDevice(), true);
                localCali = getLocalCali(localBindDeviceInfo.getSku(), localBindDeviceInfo.getDevice(), false);
            } else {
                localCali = 0;
                localCali2 = 0;
            }
            iC = absSensorInfoL0.d();
            z2 = false;
            i3 = localCali;
            i2 = localCali2;
        } else {
            String sku = w().sku;
            Intrinsics.checkNotNullExpressionValue(sku, "sku");
            String device = w().device;
            Intrinsics.checkNotNullExpressionValue(device, "device");
            int localCali3 = getLocalCali(sku, device, true);
            String sku2 = w().sku;
            Intrinsics.checkNotNullExpressionValue(sku2, "sku");
            String device2 = w().device;
            Intrinsics.checkNotNullExpressionValue(device2, "device");
            int localCali4 = getLocalCali(sku2, device2, false);
            iC = absSensorInfoL0.c();
            z2 = true;
            i2 = localCali3;
            i3 = localCali4;
        }
        int i5 = iC;
        String str = w().sku;
        ISensorConfig<absSensorInfo> iSensorConfig = this.B;
        if (iSensorConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorConfig");
            iSensorConfig = null;
        }
        return TherCalcuUtils.parseValue(str, i5, i2, i3, z2, iSensorConfig.sensorType().supportTemperature() || zA);
    }

    @NotNull
    public final MutableLiveData<Boolean> o0() {
        return (MutableLiveData) this.N.getValue();
    }

    @Override // com.govee.mvvm.base.viewmodel.BaseViewModel, androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        a0();
        h0().removeCallbacks(i0());
    }

    @Override // com.govee.base_h71xx.sensorGms.ISensorData
    public void querySupportDeviceInfo() {
        BaseViewModelExtKt.request$default(this, new AnonymousClass1(this, null), null, new Function1() { // from class: com.govee.base_h71xx.sensorGms.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SensorSkuSubVM.u0(this.f77868c, (ResponseSupportDevice.Data) obj);
            }
        }, new Function1() { // from class: com.govee.base_h71xx.sensorGms.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SensorSkuSubVM.v0(this.f77869c, (AppException) obj);
            }
        }, false, null, null, null, null, 498, null);
    }

    public final void r0(@NotNull BaseSkuSharedViewModel<?, ?> baseSkuVm, @NotNull ISensorConfig<absSensorInfo> sensorConfig) {
        Intrinsics.checkNotNullParameter(baseSkuVm, "baseSkuVm");
        Intrinsics.checkNotNullParameter(sensorConfig, "sensorConfig");
        this.B = sensorConfig;
        A(baseSkuVm);
        querySupportDeviceInfo();
        if (x() instanceof BindSensorRepo) {
            x().g();
        }
    }

    @Override // com.govee.base_h71xx.sensorGms.ISensorCmd
    public void readBindMacAddress(@Nullable String str) {
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strG, "readBindMacAddress() macAddress = " + str + " ; bindStatus.value = " + f0().getValue());
        }
        this.S = str;
        boolean z2 = false;
        if (str != null && str.length() > 0) {
            z2 = true;
        }
        String strG2 = g();
        Intrinsics.checkNotNullExpressionValue(strG2, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strG2, "readBindMacAddress() macAddress = " + str);
        }
        if (z2) {
            Intrinsics.checkNotNull(str);
            b0(str);
            z0();
            return;
        }
        ISensorConfig<absSensorInfo> iSensorConfig = this.B;
        if (iSensorConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorConfig");
            iSensorConfig = null;
        }
        if (iSensorConfig.sensorType() != SensorType.NONE) {
            z0();
        }
        BindStatus value = f0().getValue();
        BindStatus bindStatus = BindStatus.BIND_NONE;
        if (value != bindStatus) {
            updateBindStatus(bindStatus);
        }
    }

    @Override // com.govee.base_h71xx.sensorGms.ISensorData
    public void removeLocalBindDeviceInfo() {
        TempKVImpl tempKVImplA = TempKVImpl.Companion.a();
        String sku = w().sku;
        Intrinsics.checkNotNullExpressionValue(sku, "sku");
        String device = w().device;
        Intrinsics.checkNotNullExpressionValue(device, "device");
        tempKVImplA.removeBindTemp(sku, device);
    }

    public final boolean s0() {
        return f0().getValue() != BindStatus.BIND_NONE;
    }

    @Override // com.govee.base_h71xx.sensorGms.ISensorData
    public void saveBindTemp(@NotNull ResponseSupportDevice.Device tempDev) {
        Intrinsics.checkNotNullParameter(tempDev, "tempDev");
        TempKVImpl tempKVImplA = TempKVImpl.Companion.a();
        String sku = w().sku;
        Intrinsics.checkNotNullExpressionValue(sku, "sku");
        String device = w().device;
        Intrinsics.checkNotNullExpressionValue(device, "device");
        tempKVImplA.saveBindTemp(sku, device, tempDev);
    }

    @Override // com.govee.base_h71xx.sensorGms.ISensorData
    public void saveLocalCali(@NotNull String sku, @NotNull String device, boolean z2, boolean z5, int i2) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        if (z5) {
            TempKVImpl.Companion.a().saveTempTemCali(sku, device, i2);
        } else {
            TempKVImpl.Companion.a().saveTempHumCali(sku, device, i2);
        }
    }

    @Override // com.govee.base_h71xx.sensorGms.ISensorData
    public void setMLocalTempUnit(boolean z2) {
        TempKVImpl tempKVImplA = TempKVImpl.Companion.a();
        String sku = w().sku;
        Intrinsics.checkNotNullExpressionValue(sku, "sku");
        String device = w().device;
        Intrinsics.checkNotNullExpressionValue(device, "device");
        tempKVImplA.saveIsFaq(sku, device, z2);
    }

    public final boolean t0() {
        return f0().getValue() == BindStatus.BIND_CONNECTED;
    }

    @Override // com.govee.base_h71xx.sensorGms.ISensorCmd
    public void tempUnitChange(boolean z2) {
        setMLocalTempUnit(z2);
        o0().postValue(Boolean.valueOf(z2));
        m0().postValue(Boolean.TRUE);
    }

    @Override // com.govee.base_h71xx.sensorGms.ISensorCmd
    public void updateBindStatus(@NotNull BindStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strG, "updateBindStatus() status = " + status);
        }
        if (status == BindStatus.BIND_NONE) {
            ISensorConfig<absSensorInfo> iSensorConfig = null;
            e0().postValue(null);
            removeLocalBindDeviceInfo();
            MutableLiveData<absSensorInfo> mutableLiveDataK0 = k0();
            absSensorInfo value = k0().getValue();
            if (value != null) {
                value.j(true);
            } else {
                value = null;
            }
            mutableLiveDataK0.postValue(value);
            ISensorConfig<absSensorInfo> iSensorConfig2 = this.B;
            if (iSensorConfig2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sensorConfig");
            } else {
                iSensorConfig = iSensorConfig2;
            }
            if (iSensorConfig.sensorType() == SensorType.NONE) {
                a0();
            }
        }
        f0().postValue(status);
        if (status != BindStatus.BIND_CONNECTING) {
            this.V = false;
            h0().removeCallbacks(i0());
        }
    }

    @Override // com.govee.base_h71xx.sensorGms.ISensorCmd
    public void updateCaliInfo(boolean z2, boolean z5, int i2) {
        if (z2) {
            String sku = w().sku;
            Intrinsics.checkNotNullExpressionValue(sku, "sku");
            String device = w().device;
            Intrinsics.checkNotNullExpressionValue(device, "device");
            saveLocalCali(sku, device, true, z5, i2);
        } else {
            ResponseSupportDevice.Device localBindDeviceInfo = getLocalBindDeviceInfo(this.S);
            if (localBindDeviceInfo != null) {
                saveLocalCali(localBindDeviceInfo.getSku(), localBindDeviceInfo.getDevice(), false, z5, i2);
            }
        }
        MutableLiveData<Boolean> mutableLiveDataG0 = g0();
        Boolean bool = Boolean.TRUE;
        mutableLiveDataG0.postValue(bool);
        m0().postValue(bool);
    }

    @Override // com.govee.base_h71xx.sensorGms.ISensorCmd
    public void writeBindDeviceSuccess(@NotNull ResponseSupportDevice.Device deviceInfo) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        updateBindStatus(BindStatus.BIND_CONNECTING);
        z0();
        D0(deviceInfo);
        d0();
        String sku = w().sku;
        Intrinsics.checkNotNullExpressionValue(sku, "sku");
        String bind_thermometer_suc = ParamFixedValue.N4;
        Intrinsics.checkNotNullExpressionValue(bind_thermometer_suc, "bind_thermometer_suc");
        RecordUtilsKt.recordUseCount(sku, bind_thermometer_suc);
        FormBody.Builder builder = new FormBody.Builder(null, 1, 0 == true ? 1 : 0);
        String sku2 = w().sku;
        Intrinsics.checkNotNullExpressionValue(sku2, "sku");
        FormBody.Builder builderAdd = builder.add("sku", sku2);
        String device = w().device;
        Intrinsics.checkNotNullExpressionValue(device, "device");
        BaseViewModelExtKt.request$default(this, new C08511(builderAdd.add("device", device).add("subSku", deviceInfo.getSku()).add("subDevice", deviceInfo.getDevice()).build(), null), null, new Function1() { // from class: com.govee.base_h71xx.sensorGms.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SensorSkuSubVM.F0(this.f77866c, obj);
            }
        }, new Function1() { // from class: com.govee.base_h71xx.sensorGms.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SensorSkuSubVM.G0(this.f77867c, (AppException) obj);
            }
        }, false, null, null, null, null, 498, null);
    }
}