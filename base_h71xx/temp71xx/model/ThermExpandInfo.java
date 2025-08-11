package com.govee.base_h71xx.temp71xx.model;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import com.govee.base_h71xx.sku_base.adjust.component.bean.ThermometerSensorInfo;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.govee.base_h71xx.temp71xx.model.IThermExpand;
import com.govee.base_h71xx.temp71xx.repository.TempKVImpl;
import com.govee.base_h71xx.temp71xx.viewModel.ThermBindHelper;
import com.ihoment.base2app.ext.LiveDataExtKt;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nThermExpandInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThermExpandInfo.kt\ncom/govee/base_h71xx/temp71xx/model/ThermExpandInfo\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,286:1\n18#2,4:287\n18#2,4:291\n18#2,4:295\n18#2,4:299\n70#2,4:303\n32#2,4:307\n32#2,4:311\n32#2,4:315\n18#2,4:319\n32#2,4:323\n32#2,4:327\n*S KotlinDebug\n*F\n+ 1 ThermExpandInfo.kt\ncom/govee/base_h71xx/temp71xx/model/ThermExpandInfo\n*L\n46#1:287,4\n53#1:291,4\n56#1:295,4\n63#1:299,4\n130#1:303,4\n135#1:307,4\n139#1:311,4\n144#1:315,4\n157#1:319,4\n171#1:323,4\n223#1:327,4\n*E\n"})
/* loaded from: classes9.dex */
public abstract class ThermExpandInfo implements IThermExpand {

    /* renamed from: a, reason: collision with root package name */
    @Nullable
    private String f79173a;

    /* renamed from: b, reason: collision with root package name */
    @Nullable
    private String f79174b;

    /* renamed from: d, reason: collision with root package name */
    @Nullable
    private String f79176d;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private MutableLiveData<Boolean> f79178g;

    /* renamed from: h, reason: collision with root package name */
    @NotNull
    private MutableLiveData<Boolean> f79179h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    private MutableLiveData<BindStatus> f79180i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    private final Lazy f79181j;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private final String f79175c = ThermBindHelper.f79242g;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    private MutableLiveData<ResponseSupportDevice.Device> f79177e = new MutableLiveData<>(null);

    @NotNull
    private MutableLiveData<ThermometerSensorInfo> f = new MutableLiveData<>(new ThermometerSensorInfo(false, false, 0, 0, false, 0, 63, null));

    public ThermExpandInfo() {
        Boolean bool = Boolean.FALSE;
        this.f79178g = new MutableLiveData<>(bool);
        this.f79179h = new MutableLiveData<>(bool);
        this.f79180i = new MutableLiveData<>(BindStatus.BIND_NONE);
        this.f79181j = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.temp71xx.model.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ThermExpandInfo.G();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Handler G() {
        return new Handler(Looper.getMainLooper());
    }

    private final void H() {
        z().removeCallbacksAndMessages(null);
        this.f79180i.postValue(BindStatus.BIND_CONNECTED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(ThermExpandInfo thermExpandInfo) {
        thermExpandInfo.l(true);
    }

    private final void T() {
        if (this.f79177e.getValue() == null || this.f79180i.getValue() != BindStatus.BIND_CONNECTED) {
            return;
        }
        z().removeCallbacksAndMessages(null);
        this.f79180i.postValue(BindStatus.BIND_CONNECTING);
        z().postDelayed(new Runnable() { // from class: com.govee.base_h71xx.temp71xx.model.c
            @Override // java.lang.Runnable
            public final void run() {
                ThermExpandInfo.U(this.f79184c);
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U(ThermExpandInfo thermExpandInfo) {
        thermExpandInfo.l(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X(ThermometerSensorInfo thermometerSensorInfo) {
        thermometerSensorInfo.r(true);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(ThermExpandInfo thermExpandInfo) {
        m(thermExpandInfo, false, 1, null);
    }

    private final boolean h(ThermometerSensorInfo thermometerSensorInfo) {
        return (!thermometerSensorInfo.l() || thermometerSensorInfo.m() || thermometerSensorInfo.k() == 65535) ? false : true;
    }

    private final void k(boolean z2) {
        if ((this.f79180i.getValue() == BindStatus.BIND_CONNECTING || this.f79180i.getValue() == BindStatus.BIND_CONNECT_FAILED) && z2 && this.f79177e.getValue() != null) {
            SafeLog.Companion companion = SafeLog.Companion;
            String str = this.f79175c;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.w(str, "------上报绑定成功，移除延迟校验  BindStatus: " + this.f79180i.getValue());
            }
            H();
        }
    }

    private final void l(boolean z2) {
        z().removeCallbacksAndMessages(null);
        if (!E() && z2) {
            SafeLog.Companion companion = SafeLog.Companion;
            String str = this.f79175c;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.e(str, "当前没有绑定设备，刷新为未绑定");
            }
            W();
            return;
        }
        if (g()) {
            SafeLog.Companion companion2 = SafeLog.Companion;
            String str2 = this.f79175c;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.w(str2, "读操作--设备绑定成功");
            }
            H();
            return;
        }
        if (z2) {
            SafeLog.Companion companion3 = SafeLog.Companion;
            String str3 = this.f79175c;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.w(str3, "绑定超时,刷新绑定失败状态");
            }
            this.f79180i.postValue(BindStatus.BIND_CONNECT_FAILED);
            return;
        }
        SafeLog.Companion companion4 = SafeLog.Companion;
        String str4 = this.f79175c;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(str4, "读操作--绑定设备中，进行延迟校验");
        }
        this.f79180i.postValue(BindStatus.BIND_CONNECTING);
        z().postDelayed(new Runnable() { // from class: com.govee.base_h71xx.temp71xx.model.a
            @Override // java.lang.Runnable
            public final void run() {
                ThermExpandInfo.n(this.f79183c);
            }
        }, 89000L);
    }

    static /* synthetic */ void m(ThermExpandInfo thermExpandInfo, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkBindStatus");
        }
        if ((i2 & 1) != 0) {
            z2 = false;
        }
        thermExpandInfo.l(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(ThermExpandInfo thermExpandInfo) {
        thermExpandInfo.l(true);
    }

    private final Handler u() {
        return (Handler) this.f79181j.getValue();
    }

    public final int A() {
        ThermometerSensorInfo value = this.f.getValue();
        if (value != null) {
            return value.j();
        }
        return 16777215;
    }

    @Nullable
    public final String B() {
        return this.f79176d;
    }

    @NotNull
    public final String C() {
        return this.f79175c;
    }

    @Nullable
    public final ThermometerSensorInfo D() {
        return this.f.getValue();
    }

    public final boolean E() {
        return this.f79177e.getValue() != null;
    }

    public final boolean F() {
        ThermometerSensorInfo value;
        ThermometerSensorInfo value2 = this.f.getValue();
        return (value2 == null || value2.l() || (value = this.f.getValue()) == null || !value.m()) ? false : true;
    }

    public final void I() {
        if (this.f79180i.getValue() != BindStatus.BIND_CONNECTED) {
            this.f79180i.postValue(BindStatus.BIND_CONNECTING);
        }
    }

    public final void J(boolean z2) {
        MutableLiveData<ThermometerSensorInfo> mutableLiveData = this.f;
        ThermometerSensorInfo value = mutableLiveData.getValue();
        if (value != null) {
            value.r(z2);
        } else {
            value = null;
        }
        mutableLiveData.postValue(value);
    }

    public final void K(@NotNull MutableLiveData<BindStatus> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.f79180i = mutableLiveData;
    }

    public final void L(@Nullable String str) {
        this.f79174b = str;
    }

    public final void M(@Nullable String str) {
        this.f79173a = str;
    }

    public final void N(@NotNull MutableLiveData<ThermometerSensorInfo> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.f = mutableLiveData;
    }

    public final void O(@NotNull MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.f79178g = mutableLiveData;
    }

    public final void P(@NotNull MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.f79179h = mutableLiveData;
    }

    public final void Q(@Nullable String str) {
        this.f79176d = str;
    }

    public final void R(@NotNull ResponseSupportDevice.Device bindDev) {
        Intrinsics.checkNotNullParameter(bindDev, "bindDev");
        SafeLog.Companion companion = SafeLog.Companion;
        String str = this.f79175c;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str, "--------点击绑定设备，刷新连接中");
        }
        z().removeCallbacksAndMessages(null);
        this.f79177e.postValue(bindDev);
        this.f79180i.postValue(BindStatus.BIND_CONNECTING);
        z().postDelayed(new Runnable() { // from class: com.govee.base_h71xx.temp71xx.model.f
            @Override // java.lang.Runnable
            public final void run() {
                ThermExpandInfo.S(this.f79186c);
            }
        }, 90000L);
    }

    public final void V(@NotNull ThermometerSensorInfo model) {
        ThermometerSensorInfo value;
        Intrinsics.checkNotNullParameter(model, "model");
        ThermometerSensorInfo value2 = this.f.getValue();
        if (value2 == null || value2.m() != model.m()) {
            SafeLog.Companion companion = SafeLog.Companion;
            String str = this.f79175c;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(str, "触发温度计来源改变，当前model.isSensor：" + model.m());
            }
            onSensorChange(model.m());
        }
        boolean zH = h(model);
        ThermometerSensorInfo value3 = this.f.getValue();
        boolean z2 = false;
        if ((value3 != null && h(value3)) == zH || !E() || zH) {
            ThermometerSensorInfo value4 = this.f.getValue();
            if (value4 != null && value4.m() == model.m() && ((value = this.f.getValue()) == null || value.l() != model.l())) {
                SafeLog.Companion companion2 = SafeLog.Companion;
                String str2 = this.f79175c;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.d(str2, "当前绑定温度计触发上下线改变，当前model.isOnline：" + model.l());
                }
                onBindTherOnlineChange(model.l());
                if (!model.l() && !model.m()) {
                    T();
                }
            }
        } else {
            SafeLog.Companion companion3 = SafeLog.Companion;
            String str3 = this.f79175c;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(str3, "绑定设备离线状态发生改吧，当前model.isSensor：" + model.m());
            }
            this.f79180i.postValue(BindStatus.BIND_CONNECT_FAILED);
        }
        ThermometerSensorInfo value5 = this.f.getValue();
        if (value5 == null || value5.o() != model.o()) {
            SafeLog.Companion companion4 = SafeLog.Companion;
            String str4 = this.f79175c;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(str4, "当前sensor 温度单位切换，当前model.isSensorFaq：" + model.o());
            }
            onSensorUnitChange(model.o());
        }
        this.f.postValue(model);
        if (model.l() && !model.m()) {
            z2 = true;
        }
        k(z2);
    }

    public final void W() {
        String str;
        SafeLog.Companion companion = SafeLog.Companion;
        String str2 = this.f79175c;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(str2, "--------刷新无绑定状态");
        }
        z().removeCallbacksAndMessages(null);
        this.f79177e.postValue(null);
        String str3 = this.f79173a;
        if (str3 != null && str3.length() != 0 && (str = this.f79174b) != null && str.length() != 0) {
            TempKVImpl tempKVImplA = TempKVImpl.Companion.a();
            String str4 = this.f79173a;
            Intrinsics.checkNotNull(str4);
            String str5 = this.f79174b;
            Intrinsics.checkNotNull(str5);
            tempKVImplA.removeBindTemp(str4, str5);
        }
        this.f79180i.postValue(BindStatus.BIND_NONE);
        LiveDataExtKt.updateParams$default((MutableLiveData) this.f, false, new Function1() { // from class: com.govee.base_h71xx.temp71xx.model.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ThermExpandInfo.X((ThermometerSensorInfo) obj);
            }
        }, 1, (Object) null);
    }

    public final void Y(@NotNull ResponseSupportDevice.Device bindDev) {
        Intrinsics.checkNotNullParameter(bindDev, "bindDev");
        z().removeCallbacksAndMessages(null);
        this.f79177e.postValue(bindDev);
        I();
        z().postDelayed(new Runnable() { // from class: com.govee.base_h71xx.temp71xx.model.d
            @Override // java.lang.Runnable
            public final void run() {
                ThermExpandInfo.Z(this.f79185c);
            }
        }, 1000L);
    }

    public final boolean g() {
        ThermometerSensorInfo value;
        ThermometerSensorInfo value2 = this.f.getValue();
        return (value2 == null || !value2.l() || (value = this.f.getValue()) == null || value.m()) ? false : true;
    }

    public final boolean i() {
        return this.f79180i.getValue() == BindStatus.BIND_CONNECT_FAILED;
    }

    public final boolean j() {
        return this.f79180i.getValue() == BindStatus.BIND_CONNECTING;
    }

    @Nullable
    public final ResponseSupportDevice.Device o() {
        return this.f79177e.getValue();
    }

    @Override // com.govee.base_h71xx.temp71xx.model.IThermExpand
    public void onBindTherOnlineChange(boolean z2) {
        IThermExpand.DefaultImpls.onBindTherOnlineChange(this, z2);
    }

    @Override // com.govee.base_h71xx.temp71xx.model.IThermExpand
    public void onSensorChange(boolean z2) {
        IThermExpand.DefaultImpls.onSensorChange(this, z2);
    }

    @Override // com.govee.base_h71xx.temp71xx.model.IThermExpand
    public void onSensorUnitChange(boolean z2) {
        IThermExpand.DefaultImpls.onSensorUnitChange(this, z2);
    }

    @NotNull
    public final MutableLiveData<ResponseSupportDevice.Device> p() {
        return this.f79177e;
    }

    @NotNull
    public final String q() {
        String deviceName;
        ResponseSupportDevice.Device value = this.f79177e.getValue();
        return (value == null || (deviceName = value.getDeviceName()) == null) ? "" : deviceName;
    }

    public final int r() {
        ThermometerSensorInfo value = this.f.getValue();
        if (value != null) {
            return value.k();
        }
        return 16777215;
    }

    @NotNull
    public final MutableLiveData<BindStatus> s() {
        return this.f79180i;
    }

    @Nullable
    public final String t() {
        return this.f79174b;
    }

    @Nullable
    public final String v() {
        return this.f79173a;
    }

    @NotNull
    public final MutableLiveData<ThermometerSensorInfo> w() {
        return this.f;
    }

    @NotNull
    public final MutableLiveData<Boolean> x() {
        return this.f79178g;
    }

    @NotNull
    public final MutableLiveData<Boolean> y() {
        return this.f79179h;
    }

    @NotNull
    public final Handler z() {
        return u();
    }
}