package com.govee.base_h71xx.sku_base.add;

import android.content.Context;
import com.govee.base2home.analytics.AnalyticsRecorder;
import com.govee.base2home.analytics.EventKey;
import com.govee.base2home.device.net.DeviceBindRequest;
import com.govee.base2home.main.AbsDevice;
import com.govee.base2home.main.DeviceExtMode;
import com.govee.base2light.ai4picture.SquareAiRefreshHelper;
import com.govee.base_h71xx.utils.UtlisKt;
import com.govee.bind.SafeBindMgr;
import com.govee.bind.bean.ConfirmGidReq;
import com.govee.bind.bean.DeviceBindResp;
import com.govee.bind.behavior.IBindDeviceServer;
import com.govee.mvvm.ext.BaseViewModelExtKt;
import com.govee.mvvm.network.AppException;
import com.govee.ui.R;
import com.govee.ui.dialog.SafeBindFlagMgr;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.ResUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nBindDeviceServerH71xxImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BindDeviceServerH71xxImpl.kt\ncom/govee/base_h71xx/sku_base/add/BindDeviceServerH71xxImpl\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,124:1\n70#2,4:125\n18#2,4:129\n*S KotlinDebug\n*F\n+ 1 BindDeviceServerH71xxImpl.kt\ncom/govee/base_h71xx/sku_base/add/BindDeviceServerH71xxImpl\n*L\n88#1:125,4\n79#1:129,4\n*E\n"})
/* loaded from: classes9.dex */
public final class BindDeviceServerH71xxImpl implements IBindDeviceServer {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private Context f78030a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    private BaseAddInfo f78031b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private final Function1<String, String> f78032c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private final Function1<Boolean, Unit> f78033d;

    /* renamed from: e, reason: collision with root package name */
    @Nullable
    private Function2<? super Boolean, ? super String, Unit> f78034e;

    /* JADX WARN: Multi-variable type inference failed */
    public BindDeviceServerH71xxImpl(@NotNull Context context, @NotNull BaseAddInfo addInfo, @NotNull Function1<? super String, String> makeDeviceSettingsJsonStr, @NotNull Function1<? super Boolean, Unit> resultCall) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(addInfo, "addInfo");
        Intrinsics.checkNotNullParameter(makeDeviceSettingsJsonStr, "makeDeviceSettingsJsonStr");
        Intrinsics.checkNotNullParameter(resultCall, "resultCall");
        this.f78030a = context;
        this.f78031b = addInfo;
        this.f78032c = makeDeviceSettingsJsonStr;
        this.f78033d = resultCall;
    }

    private final void d(String str, String str2) {
        DeviceExtMode deviceExtModeI = i(str2);
        BaseAddInfo baseAddInfo = this.f78031b;
        final DeviceBindRequest deviceBindRequest = new DeviceBindRequest(SquareAiRefreshHelper.f44714c.transactions.createTransaction(), new AbsDevice(baseAddInfo.d(), baseAddInfo.m(), baseAddInfo.q(), baseAddInfo.r(), baseAddInfo.e(), baseAddInfo.f(), deviceExtModeI));
        if (str != null && str.length() != 0) {
            deviceBindRequest.gid = str;
            deviceBindRequest.bindVersion = 1;
        }
        BaseViewModelExtKt.requestInGlobalScope$default(new BindDeviceServerH71xxImpl$bindDeviceReq$1(deviceBindRequest, null), null, null, new Function1() { // from class: com.govee.base_h71xx.sku_base.add.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindDeviceServerH71xxImpl.f(deviceBindRequest, this, (AppException) obj);
            }
        }, null, null, new Function2() { // from class: com.govee.base_h71xx.sku_base.add.b
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return BindDeviceServerH71xxImpl.h(deviceBindRequest, this, (DeviceBindResp) obj, (String) obj2);
            }
        }, 54, null);
    }

    static /* synthetic */ void e(BindDeviceServerH71xxImpl bindDeviceServerH71xxImpl, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = null;
        }
        bindDeviceServerH71xxImpl.d(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(DeviceBindRequest deviceBindRequest, final BindDeviceServerH71xxImpl bindDeviceServerH71xxImpl, final AppException it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.e(SafeBindMgr.f79943c, "设备绑定失败 ," + it2.getErrorMsg());
        }
        String string = it2.getErrCode() == 1000 ? ResUtil.getString(R.string.network_anomaly) : it2.getErrorMsg();
        Intrinsics.checkNotNull(string);
        UtlisKt.toast(string);
        AnalyticsRecorder.getInstance().f(it2.getErrCode() == 1000 ? EventKey.f27020p : EventKey.f27021q, "sku", deviceBindRequest.sku);
        if (it2.getErrCode() == 410) {
            SafeBindFlagMgr.f138861a.f(bindDeviceServerH71xxImpl.f78030a, deviceBindRequest.gid, deviceBindRequest.sku, deviceBindRequest.device, new Function0() { // from class: com.govee.base_h71xx.sku_base.add.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BindDeviceServerH71xxImpl.g(this.f78039c, it2);
                }
            });
        } else {
            Function1<Boolean, Unit> function1 = bindDeviceServerH71xxImpl.f78033d;
            Boolean bool = Boolean.FALSE;
            function1.invoke(bool);
            Function2<? super Boolean, ? super String, Unit> function2 = bindDeviceServerH71xxImpl.f78034e;
            if (function2 != null) {
                function2.invoke(bool, it2.getErrorMsg());
            }
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(BindDeviceServerH71xxImpl bindDeviceServerH71xxImpl, AppException appException) {
        Function1<Boolean, Unit> function1 = bindDeviceServerH71xxImpl.f78033d;
        Boolean bool = Boolean.FALSE;
        function1.invoke(bool);
        Function2<? super Boolean, ? super String, Unit> function2 = bindDeviceServerH71xxImpl.f78034e;
        if (function2 != null) {
            function2.invoke(bool, appException.getErrorMsg());
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(DeviceBindRequest deviceBindRequest, BindDeviceServerH71xxImpl bindDeviceServerH71xxImpl, DeviceBindResp deviceBindResp, String str) {
        Intrinsics.checkNotNullParameter(deviceBindResp, "<unused var>");
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(SafeBindMgr.f79943c, "设备绑定成功");
        }
        AnalyticsRecorder.getInstance().f(EventKey.f27019o, "sku", deviceBindRequest.sku);
        Function1<Boolean, Unit> function1 = bindDeviceServerH71xxImpl.f78033d;
        Boolean bool = Boolean.TRUE;
        function1.invoke(bool);
        Function2<? super Boolean, ? super String, Unit> function2 = bindDeviceServerH71xxImpl.f78034e;
        if (function2 != null) {
            function2.invoke(bool, "");
        }
        if (str != null) {
            UtlisKt.toast(str);
        }
        return Unit.f141676a;
    }

    private final DeviceExtMode i(String str) {
        DeviceExtMode deviceExtMode = new DeviceExtMode();
        deviceExtMode.setLastDeviceData("{}");
        deviceExtMode.setDeviceSettings(this.f78032c.invoke(str));
        deviceExtMode.setSubDevice("{}");
        return deviceExtMode;
    }

    @Override // com.govee.bind.behavior.IBindDeviceServer
    public void bindDevice(@Nullable String str, @Nullable String str2, @NotNull Function2<? super Boolean, ? super String, Unit> statusCall) {
        Intrinsics.checkNotNullParameter(statusCall, "statusCall");
        this.f78034e = statusCall;
        d(str, str2);
    }

    @NotNull
    public final ConfirmGidReq j() {
        BaseAddInfo baseAddInfo = this.f78031b;
        return new ConfirmGidReq.Builder(null, null, null, null, null, null, null, null, 255, null).p(baseAddInfo.m()).m(baseAddInfo.d()).o(Integer.valueOf(baseAddInfo.f())).n(null).b(baseAddInfo.r()).a(baseAddInfo.q()).q(baseAddInfo.v()).r(baseAddInfo.A()).c();
    }

    @NotNull
    public final BaseAddInfo k() {
        return this.f78031b;
    }

    @NotNull
    public final Context l() {
        return this.f78030a;
    }

    public final void m(@NotNull BaseAddInfo baseAddInfo) {
        Intrinsics.checkNotNullParameter(baseAddInfo, "<set-?>");
        this.f78031b = baseAddInfo;
    }

    public final void n(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.f78030a = context;
    }
}