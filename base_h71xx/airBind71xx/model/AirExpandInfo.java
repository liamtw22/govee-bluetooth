package com.govee.base_h71xx.airBind71xx.model;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import com.govee.base2kt.ext.KtExtKt;
import com.govee.base_h71xx.airBind71xx.model.IAirExpend;
import com.govee.base_h71xx.airBind71xx.repository.AirBindKVImpl;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.govee.data.SkuCons;
import com.ihoment.base2app.ext.ExtKt;
import com.ihoment.base2app.ext.MainThreadLiveData;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nAirExpandInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AirExpandInfo.kt\ncom/govee/base_h71xx/airBind71xx/model/AirExpandInfo\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,286:1\n18#2,4:287\n18#2,4:291\n18#2,4:295\n70#2,4:299\n32#2,4:303\n32#2,4:307\n32#2,4:311\n18#2,4:315\n32#2,4:319\n32#2,4:323\n63#2,4:327\n*S KotlinDebug\n*F\n+ 1 AirExpandInfo.kt\ncom/govee/base_h71xx/airBind71xx/model/AirExpandInfo\n*L\n66#1:287,4\n74#1:291,4\n79#1:295,4\n139#1:299,4\n144#1:303,4\n148#1:307,4\n153#1:311,4\n180#1:315,4\n195#1:319,4\n224#1:323,4\n27#1:327,4\n*E\n"})
/* loaded from: classes8.dex */
public abstract class AirExpandInfo implements IAirExpend {

    /* renamed from: b, reason: collision with root package name */
    @Nullable
    private String f75968b;

    /* renamed from: c, reason: collision with root package name */
    @Nullable
    private String f75969c;

    /* renamed from: d, reason: collision with root package name */
    @Nullable
    private String f75970d;

    @NotNull
    private MainThreadLiveData<Boolean> f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private final Lazy f75972g;

    /* renamed from: h, reason: collision with root package name */
    @NotNull
    private final Lazy f75973h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    private MutableLiveData<AirSensorInfo> f75974i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    private MainThreadLiveData<Boolean> f75975j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    private MainThreadLiveData<BindStatus> f75976k;

    /* renamed from: l, reason: collision with root package name */
    @Nullable
    private AirSensorInfo f75977l;

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    private final Lazy f75978m;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f75967a = "AirBindCtrShareVm";

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    private MainThreadLiveData<ResponseSupportDevice.Device> f75971e = new MainThreadLiveData<>(null);

    public AirExpandInfo() {
        Boolean bool = Boolean.FALSE;
        this.f = new MainThreadLiveData<>(bool);
        this.f75972g = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.airBind71xx.model.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AirExpandInfo.K();
            }
        });
        this.f75973h = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.airBind71xx.model.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AirExpandInfo.L();
            }
        });
        this.f75974i = new MutableLiveData<>(new AirSensorInfo(false, false, 0, 0, 0, 0, 63, null));
        this.f75975j = new MainThreadLiveData<>(bool);
        this.f75976k = new MainThreadLiveData<>(BindStatus.BIND_NONE);
        this.f75978m = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.airBind71xx.model.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AirExpandInfo.M();
            }
        });
    }

    private final Handler C() {
        return (Handler) this.f75978m.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MainThreadLiveData K() {
        return new MainThreadLiveData(new ModeAuto(false, false, false, 0, 0, 31, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MainThreadLiveData L() {
        return new MainThreadLiveData(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Handler M() {
        return new Handler(Looper.getMainLooper());
    }

    private final void N() {
        F().removeCallbacksAndMessages(null);
        this.f75976k.postValue(BindStatus.BIND_CONNECTED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(AirExpandInfo airExpandInfo) {
        airExpandInfo.o(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(AirExpandInfo airExpandInfo) {
        p(airExpandInfo, false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(AirExpandInfo airExpandInfo) {
        SafeLog.Companion companion = SafeLog.Companion;
        String str = airExpandInfo.f75967a;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            AirSensorInfo value = airExpandInfo.f75974i.getValue();
            LogInfra.Log.i(str, "90秒后检查设备在线状态 mAirSensorInfoLd.value = " + (value != null ? KtExtKt.toJson(value) : null));
        }
        airExpandInfo.o(true);
    }

    private final boolean j(AirSensorInfo airSensorInfo) {
        return (!airSensorInfo.o() || airSensorInfo.p() || airSensorInfo.k() == 65535) ? false : true;
    }

    private final void m(boolean z2) {
        if ((this.f75976k.getValue() == BindStatus.BIND_CONNECTING || this.f75976k.getValue() == BindStatus.BIND_CONNECT_FAILED) && z2 && this.f75971e.getValue() != null) {
            SafeLog.Companion companion = SafeLog.Companion;
            String str = this.f75967a;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.w(str, "------air上报绑定成功，移除延迟校验  BindStatus: " + this.f75976k.getValue());
            }
            N();
        }
    }

    private final void n() {
    }

    private final void o(boolean z2) {
        F().removeCallbacksAndMessages(null);
        if (!I() && z2) {
            SafeLog.Companion companion = SafeLog.Companion;
            String str = this.f75967a;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.e(str, "air当前没有绑定设备，刷新为未绑定");
            }
            Z();
            return;
        }
        if (i()) {
            SafeLog.Companion companion2 = SafeLog.Companion;
            String str2 = this.f75967a;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.w(str2, "读操作--设备绑定成功");
            }
            N();
            return;
        }
        if (z2) {
            SafeLog.Companion companion3 = SafeLog.Companion;
            String str3 = this.f75967a;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.w(str3, "air绑定超时,刷新绑定失败状态");
            }
            this.f75976k.postValue(BindStatus.BIND_CONNECT_FAILED);
            return;
        }
        SafeLog.Companion companion4 = SafeLog.Companion;
        String str4 = this.f75967a;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(str4, "air读操作--绑定设备中，进行延迟校验");
        }
        O();
        F().postDelayed(new Runnable() { // from class: com.govee.base_h71xx.airBind71xx.model.f
            @Override // java.lang.Runnable
            public final void run() {
                AirExpandInfo.q(this.f76003c);
            }
        }, 89000L);
    }

    static /* synthetic */ void p(AirExpandInfo airExpandInfo, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkBindStatus");
        }
        if ((i2 & 1) != 0) {
            z2 = false;
        }
        airExpandInfo.o(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(AirExpandInfo airExpandInfo) {
        airExpandInfo.o(true);
    }

    @NotNull
    public final MainThreadLiveData<BindStatus> A() {
        return this.f75976k;
    }

    @Nullable
    public final String B() {
        return this.f75969c;
    }

    @Nullable
    public final String D() {
        return this.f75968b;
    }

    @NotNull
    public final MainThreadLiveData<Boolean> E() {
        return this.f75975j;
    }

    @NotNull
    public final Handler F() {
        return C();
    }

    @Nullable
    public final String G() {
        return this.f75970d;
    }

    @NotNull
    public final String H() {
        return this.f75967a;
    }

    public final boolean I() {
        return this.f75971e.getValue() != null;
    }

    public final boolean J() {
        Boolean value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return ExtKt.isTrue(value.booleanValue());
    }

    public final void O() {
        if (this.f75976k.getValue() == BindStatus.BIND_NONE) {
            this.f75976k.postValue(BindStatus.BIND_CONNECTING);
        }
    }

    public final void P(@NotNull MainThreadLiveData<Boolean> mainThreadLiveData) {
        Intrinsics.checkNotNullParameter(mainThreadLiveData, "<set-?>");
        this.f = mainThreadLiveData;
    }

    public final void Q(@NotNull MutableLiveData<AirSensorInfo> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.f75974i = mutableLiveData;
    }

    public final void R(@NotNull MainThreadLiveData<BindStatus> mainThreadLiveData) {
        Intrinsics.checkNotNullParameter(mainThreadLiveData, "<set-?>");
        this.f75976k = mainThreadLiveData;
    }

    public final void S(@Nullable String str) {
        this.f75969c = str;
    }

    public final void T(@Nullable String str) {
        this.f75968b = str;
        if (Intrinsics.areEqual(str, SkuCons.L)) {
            F().postDelayed(new Runnable() { // from class: com.govee.base_h71xx.airBind71xx.model.g
                @Override // java.lang.Runnable
                public final void run() {
                    AirExpandInfo.h(this.f76004c);
                }
            }, 90000L);
        }
    }

    public final void U(@NotNull MainThreadLiveData<Boolean> mainThreadLiveData) {
        Intrinsics.checkNotNullParameter(mainThreadLiveData, "<set-?>");
        this.f75975j = mainThreadLiveData;
    }

    public final void V(@Nullable String str) {
        this.f75970d = str;
    }

    public final void W(@NotNull AirSensorInfo model) {
        AirSensorInfo value;
        Intrinsics.checkNotNullParameter(model, "model");
        AirSensorInfo value2 = this.f75974i.getValue();
        if (!(value2 != null && value2.p() == model.p())) {
            SafeLog.Companion companion = SafeLog.Companion;
            String str = this.f75967a;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(str, "触发isSensor来源改变，当前model.isSensor：" + model.p());
            }
            onSensorChange(model.p());
        }
        boolean zJ = j(model);
        AirSensorInfo value3 = this.f75974i.getValue();
        if ((value3 != null && j(value3)) == zJ || !I() || zJ) {
            AirSensorInfo value4 = this.f75974i.getValue();
            if (value4 != null && value4.p() == model.p() && ((value = this.f75974i.getValue()) == null || value.o() != model.o())) {
                SafeLog.Companion companion2 = SafeLog.Companion;
                String str2 = this.f75967a;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.d(str2, "当前上下线改变，当前model.isOnline：" + model.o());
                }
                if (!model.p() && !model.o()) {
                    this.f75976k.postValue(BindStatus.BIND_CONNECT_FAILED);
                }
            }
        } else {
            SafeLog.Companion companion3 = SafeLog.Companion;
            String str3 = this.f75967a;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(str3, "绑定设备离线状态发生改吧，当前model.isSensor：" + model.p());
            }
            this.f75976k.postValue(BindStatus.BIND_CONNECT_FAILED);
        }
        this.f75977l = model;
        this.f75974i.postValue(model);
        m(zJ);
    }

    public final void X(@NotNull ResponseSupportDevice.Device bindDev) {
        Intrinsics.checkNotNullParameter(bindDev, "bindDev");
        SafeLog.Companion companion = SafeLog.Companion;
        String str = this.f75967a;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str, "--------点击绑定设备，刷新连接中");
        }
        F().removeCallbacksAndMessages(null);
        this.f75971e.postValue(bindDev);
        this.f75976k.postValue(BindStatus.BIND_CONNECTING);
        F().postDelayed(new Runnable() { // from class: com.govee.base_h71xx.airBind71xx.model.e
            @Override // java.lang.Runnable
            public final void run() {
                AirExpandInfo.Y(this.f76002c);
            }
        }, 90000L);
    }

    public final void Z() {
        String str;
        SafeLog.Companion companion = SafeLog.Companion;
        String str2 = this.f75967a;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(str2, "--------刷新无绑定状态");
        }
        AirSensorInfo airSensorInfo = null;
        F().removeCallbacksAndMessages(null);
        this.f75971e.postValue(null);
        String str3 = this.f75968b;
        if (str3 != null && str3.length() != 0 && (str = this.f75969c) != null && str.length() != 0) {
            AirBindKVImpl airBindKVImplA = AirBindKVImpl.Companion.a();
            String str4 = this.f75968b;
            Intrinsics.checkNotNull(str4);
            String str5 = this.f75969c;
            Intrinsics.checkNotNull(str5);
            airBindKVImplA.removeBindDevice(str4, str5);
        }
        this.f75976k.postValue(BindStatus.BIND_NONE);
        MutableLiveData<AirSensorInfo> mutableLiveData = this.f75974i;
        AirSensorInfo value = this.f75977l;
        if (value == null) {
            value = mutableLiveData.getValue();
        }
        if (value != null) {
            value.u(true);
            airSensorInfo = value;
        }
        mutableLiveData.postValue(airSensorInfo);
    }

    public final void a0(@NotNull ResponseSupportDevice.Device bindDev) {
        Intrinsics.checkNotNullParameter(bindDev, "bindDev");
        F().removeCallbacksAndMessages(null);
        this.f75971e.postValue(bindDev);
        O();
        F().postDelayed(new Runnable() { // from class: com.govee.base_h71xx.airBind71xx.model.d
            @Override // java.lang.Runnable
            public final void run() {
                AirExpandInfo.b0(this.f76001c);
            }
        }, 1000L);
    }

    public final boolean i() {
        AirSensorInfo value;
        AirSensorInfo value2 = this.f75974i.getValue();
        return (value2 == null || !value2.o() || (value = this.f75974i.getValue()) == null || value.p()) ? false : true;
    }

    public final boolean k() {
        return this.f75976k.getValue() == BindStatus.BIND_CONNECT_FAILED;
    }

    public final boolean l() {
        return this.f75976k.getValue() == BindStatus.BIND_CONNECTING;
    }

    @Override // com.govee.base_h71xx.airBind71xx.model.IAirExpend
    public void onSensorChange(boolean z2) {
        IAirExpend.DefaultImpls.onSensorChange(this, z2);
    }

    public final int r() {
        AirSensorInfo value = this.f75974i.getValue();
        if (value != null) {
            return value.k();
        }
        return 65535;
    }

    public final int s() {
        AirSensorInfo value = this.f75974i.getValue();
        if (value != null) {
            return value.m();
        }
        return 65535;
    }

    @Nullable
    public final ResponseSupportDevice.Device t() {
        return this.f75971e.getValue();
    }

    @NotNull
    public final MainThreadLiveData<ResponseSupportDevice.Device> u() {
        return this.f75971e;
    }

    @NotNull
    public final String v() {
        String deviceName;
        ResponseSupportDevice.Device value = this.f75971e.getValue();
        return (value == null || (deviceName = value.getDeviceName()) == null) ? "" : deviceName;
    }

    @NotNull
    public final MainThreadLiveData<Boolean> w() {
        return this.f;
    }

    @NotNull
    public final MutableLiveData<AirSensorInfo> x() {
        return this.f75974i;
    }

    @NotNull
    public final MainThreadLiveData<ModeAuto> y() {
        return (MainThreadLiveData) this.f75972g.getValue();
    }

    @NotNull
    public final MainThreadLiveData<Boolean> z() {
        return (MainThreadLiveData) this.f75973h.getValue();
    }
}