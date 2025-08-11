package com.govee.base_h71xx.deviceitem;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.android.arouter.launcher.ARouter;
import com.govee.base2home.constant.PathBaseHome;
import com.govee.base2home.iot.Iot;
import com.govee.base2home.iot.IotTransactions;
import com.govee.base2home.iot.protype.v0.IotMsg;
import com.govee.base2home.iot.protype.v1.IotMsgV1;
import com.govee.base2home.iot.protype.v2.IotMsgV2;
import com.govee.base2home.main.AbsDevice;
import com.govee.base2home.main.DeviceExtMode;
import com.govee.base2home.onOff.DeviceSwitchConfig;
import com.govee.base2kt.ext.Ext4ThreadKt;
import com.govee.base2light.ble.AbsBle;
import com.govee.base2light.ble.controller.AbsSingleController;
import com.govee.base_h71xx.sku_base.config.SecretKeyConfig;
import com.govee.ble.BleController;
import com.govee.kt.ui.device.DeviceItemOpInfo;
import com.govee.kt.ui.device.IIotOnline;
import com.govee.kt.ui.device.Item28;
import com.govee.kt.ui.device.base.AbsBaseBleModel;
import com.govee.kt.ui.device.base.BleExt;
import com.govee.kt.ui.device.base.IotExt;
import com.govee.route.CardCommService;
import com.govee.ui.R;
import com.ihoment.base2app.ext.ExtKt;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.JsonUtil;
import com.kk.taurus.playerbase.utils.NetworkUtils;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nRunStateItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunStateItem.kt\ncom/govee/base_h71xx/deviceitem/AbsModel4RunState\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,571:1\n63#2,4:572\n63#2,4:576\n63#2,4:580\n*S KotlinDebug\n*F\n+ 1 RunStateItem.kt\ncom/govee/base_h71xx/deviceitem/AbsModel4RunState\n*L\n177#1:572,4\n268#1:576,4\n271#1:580,4\n*E\n"})
/* loaded from: classes9.dex */
public abstract class AbsModel4RunState extends AbsBaseBleModel implements IIotOnline {

    @NotNull
    public static final Companion Q = new Companion(null);
    private static final long R = 30000;

    @NotNull
    private final IotTransactions A;

    @Nullable
    private BleExt B;

    @Nullable
    private IotExt G;
    private int H;
    private long L;
    private long M;
    private long N;

    @NotNull
    private final Lazy P;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsModel4RunState(@NotNull AbsDevice device) {
        super(device);
        Intrinsics.checkNotNullParameter(device, "device");
        this.A = new IotTransactions();
        this.H = -1;
        this.N = -1L;
        DeviceExtMode deviceExt = device.getDeviceExt();
        if (deviceExt != null) {
            this.B = (BleExt) JsonUtil.fromJson(deviceExt.getDeviceSettings(), BleExt.class);
            this.G = (IotExt) JsonUtil.fromJson(deviceExt.getDeviceSettings(), IotExt.class);
        }
        this.P = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.deviceitem.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbsModel4RunState.n0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean P(AbsModel4RunState absModel4RunState) {
        IotExt iotExt = absModel4RunState.G;
        if (iotExt != null) {
            return iotExt.getPlayState();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int Q(AbsModel4RunState absModel4RunState) {
        if (absModel4RunState.e0()) {
            return 2;
        }
        int i2 = absModel4RunState.H;
        if (i2 == -1) {
            return absModel4RunState.Y() ? 1 : 0;
        }
        if (i2 == 2) {
            absModel4RunState.L = System.currentTimeMillis() - 10000;
        }
        return absModel4RunState.H;
    }

    private final boolean S(Context context) {
        boolean zIsNetConnected = NetworkUtils.isNetConnected(context);
        boolean zV = BleController.getInstance().v();
        if (!zIsNetConnected && !zV) {
            ExtKt.toast(R.string.b2light_main_operation_fail_ble_not_open);
            return false;
        }
        if (zIsNetConnected || b()) {
            return true;
        }
        ExtKt.toast(R.string.b2light_main_operation_fail_ble_not_range_in);
        return false;
    }

    private final String V(String str) {
        String strB = this.A.b(Intrinsics.areEqual("status", str));
        Intrinsics.checkNotNullExpressionValue(strB, "createTransaction(...)");
        return strB;
    }

    private final boolean Y() {
        return this.N > 0 && Math.abs(System.currentTimeMillis() - this.N) >= 60000;
    }

    private final CardCommService c0() {
        return (CardCommService) this.P.getValue();
    }

    private final boolean e0() {
        return Math.abs(System.currentTimeMillis() - this.L) < 60000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l0(String str, String str2) {
        SecretKeyConfig.Companion.a().saveSecretKey(str, str2);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CardCommService n0() {
        Object objNavigation = ARouter.getInstance().c(PathBaseHome.l1).navigation();
        Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.govee.route.CardCommService");
        return (CardCommService) objNavigation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u0(AbsModel4RunState absModel4RunState, boolean z2, boolean z5) {
        if (z5) {
            DeviceSwitchConfig.read().setSwitch(absModel4RunState.i().getSku(), absModel4RunState.i().getDevice(), z2);
        }
        return Unit.f141676a;
    }

    private final void v0() {
        IotExt iotExt = this.G;
        String topic = iotExt != null ? iotExt.getTopic() : null;
        if (topic == null || topic.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - this.M) >= 30000 || Math.abs(jCurrentTimeMillis - this.L) >= 30000) {
            this.M = jCurrentTimeMillis;
            String strT = s0() ? "status" : T();
            Iot.f32949o.m(topic, V(strT), strT, U());
        }
    }

    private final void w0() {
        BleExt bleExt = this.B;
        String secretCode = bleExt != null ? bleExt.getSecretCode() : null;
        BleExt bleExt2 = this.B;
        String address = bleExt2 != null ? bleExt2.getAddress() : null;
        if (secretCode == null || secretCode.length() == 0 || address == null || address.length() == 0) {
            return;
        }
        String secretKey = SecretKeyConfig.Companion.a().getSecretKey(address);
        if (TextUtils.isEmpty(secretKey) || !StringsKt.equals$default(secretKey, secretCode, false, 2, null)) {
            k0();
        }
    }

    @NotNull
    protected abstract AbsBle R();

    @NotNull
    protected abstract String T();

    protected int U() {
        return 0;
    }

    @Nullable
    public final BleExt W() {
        return this.B;
    }

    @Nullable
    public final IotExt X() {
        return this.G;
    }

    public final long Z() {
        return this.M;
    }

    public final long a0() {
        return this.L;
    }

    @NotNull
    public final Function0<Boolean> b0() {
        return new Function0() { // from class: com.govee.base_h71xx.deviceitem.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AbsModel4RunState.P(this.f77372c));
            }
        };
    }

    @Override // com.govee.kt.ui.device.IIotOnline
    public final void checkIotOnline() {
        if (!Iot.f32949o.j()) {
            this.M = 0L;
            Iot.f32949o.r();
        } else {
            if (this.N == -1) {
                this.N = System.currentTimeMillis();
            }
            v0();
            this.H = -1;
        }
    }

    @NotNull
    public final Function0<Integer> d0() {
        return new Function0() { // from class: com.govee.base_h71xx.deviceitem.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(AbsModel4RunState.Q(this.f77375c));
            }
        };
    }

    protected boolean f0() {
        return true;
    }

    public void g0(@NotNull IotMsg msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public void h0(@NotNull IotMsgV1 msg, @NotNull String jsonStr) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
    }

    public void i0(@NotNull IotMsgV2 msg, @NotNull String jsonStr) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
    }

    @Nullable
    public Item28.RunStateInfo j0() {
        return null;
    }

    public final void k0() {
        BleExt bleExt = this.B;
        final String secretCode = bleExt != null ? bleExt.getSecretCode() : null;
        BleExt bleExt2 = this.B;
        final String address = bleExt2 != null ? bleExt2.getAddress() : null;
        if (secretCode == null || secretCode.length() == 0 || address == null || address.length() == 0) {
            return;
        }
        Ext4ThreadKt.executeInTread4Safe(new Function0() { // from class: com.govee.base_h71xx.deviceitem.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbsModel4RunState.l0(address, secretCode);
            }
        });
    }

    @Nullable
    protected AbsSingleController m0() {
        return null;
    }

    public final void o0(@Nullable BleExt bleExt) {
        this.B = bleExt;
    }

    public final void p0(@Nullable IotExt iotExt) {
        this.G = iotExt;
    }

    public final void q0(long j2) {
        this.M = j2;
    }

    @Override // com.govee.kt.ui.device.IIotOnline
    public final void quickIotOnlineCheck() {
        IotExt iotExt = this.G;
        String topic = iotExt != null ? iotExt.getTopic() : null;
        if (topic == null || topic.length() == 0) {
            return;
        }
        Iot.f32949o.m(topic, V("online"), "online", U());
    }

    public final void r0(long j2) {
        this.L = j2;
    }

    protected abstract boolean s0();

    @Override // com.govee.kt.ui.device.IIotOnline
    public final void stopIotTimer4Status() {
        this.H = d0().invoke().intValue() != 2 ? -1 : 2;
        SafeLog.Companion companion = SafeLog.Companion;
        String strP = p();
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strP, "iotResetStartOpTime() " + i().getKey() + " ; stopTimerIotStatus = " + this.H);
        }
    }

    @Override // com.govee.kt.ui.device.base.AbsBaseBleModel, com.govee.kt.ui.device.base.IModel
    public void syncDevice(@NotNull AbsDevice newDevice) {
        String deviceSettings;
        Intrinsics.checkNotNullParameter(newDevice, "newDevice");
        super.syncDevice(newDevice);
        DeviceExtMode deviceExt = i().getDeviceExt();
        if (deviceExt == null || (deviceSettings = deviceExt.getDeviceSettings()) == null) {
            return;
        }
        this.B = (BleExt) JsonUtil.fromJson(deviceSettings, BleExt.class);
        this.G = (IotExt) JsonUtil.fromJson(deviceSettings, IotExt.class);
        w0();
    }

    public final void t0(@NotNull Context context, final boolean z2) {
        DeviceItemOpInfo deviceItemOpInfoK;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zE = e(context);
        SafeLog.Companion companion = SafeLog.Companion;
        String strP = p();
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strP, "switchOp() switchOn = " + z2 + " ; protocolOk = " + zE);
        }
        if (zE) {
            boolean zS = S(context);
            String strP2 = p();
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.i(strP2, "switchOp() canBleIotOp = " + zS);
            }
            if (!zS || (deviceItemOpInfoK = k(z2)) == null) {
                return;
            }
            CardCommService cardCommServiceC0 = c0();
            String sku = i().getSku();
            Intrinsics.checkNotNullExpressionValue(sku, "getSku(...)");
            String device = i().getDevice();
            Intrinsics.checkNotNullExpressionValue(device, "getDevice(...)");
            cardCommServiceC0.send2Device(sku, device, n(), deviceItemOpInfoK, new Function1() { // from class: com.govee.base_h71xx.deviceitem.k
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AbsModel4RunState.u0(this.f77376c, z2, ((Boolean) obj).booleanValue());
                }
            });
        }
    }
}