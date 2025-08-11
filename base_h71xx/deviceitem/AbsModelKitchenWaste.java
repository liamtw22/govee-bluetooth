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

@SourceDebugExtension({"SMAP\nCookerItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CookerItem.kt\ncom/govee/base_h71xx/deviceitem/AbsModelKitchenWaste\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,1055:1\n63#2,4:1056\n63#2,4:1060\n63#2,4:1064\n*S KotlinDebug\n*F\n+ 1 CookerItem.kt\ncom/govee/base_h71xx/deviceitem/AbsModelKitchenWaste\n*L\n472#1:1056,4\n580#1:1060,4\n583#1:1064,4\n*E\n"})
/* loaded from: classes9.dex */
public abstract class AbsModelKitchenWaste extends AbsBaseBleModel implements IIotOnline {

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
    public AbsModelKitchenWaste(@NotNull AbsDevice device) {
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
        this.P = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.deviceitem.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbsModelKitchenWaste.n0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean P(AbsModelKitchenWaste absModelKitchenWaste) {
        IotExt iotExt = absModelKitchenWaste.G;
        if (iotExt != null) {
            return iotExt.getPlayState();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int Q(AbsModelKitchenWaste absModelKitchenWaste) {
        if (absModelKitchenWaste.f0()) {
            return 2;
        }
        int i2 = absModelKitchenWaste.H;
        if (i2 == -1) {
            return absModelKitchenWaste.Z() ? 1 : 0;
        }
        if (i2 == 2) {
            absModelKitchenWaste.L = System.currentTimeMillis() - 10000;
        }
        return absModelKitchenWaste.H;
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

    private final boolean Z() {
        return this.N > 0 && Math.abs(System.currentTimeMillis() - this.N) >= 60000;
    }

    private final CardCommService d0() {
        return (CardCommService) this.P.getValue();
    }

    private final boolean f0() {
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
    public static final Unit v0(AbsModelKitchenWaste absModelKitchenWaste, boolean z2, boolean z5) {
        if (z5) {
            DeviceSwitchConfig.read().setSwitch(absModelKitchenWaste.i().getSku(), absModelKitchenWaste.i().getDevice(), z2);
        }
        return Unit.f141676a;
    }

    private final void w0() {
        IotExt iotExt = this.G;
        String topic = iotExt != null ? iotExt.getTopic() : null;
        if (topic == null || topic.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - this.M) >= 30000 || Math.abs(jCurrentTimeMillis - this.L) >= 30000) {
            this.M = jCurrentTimeMillis;
            String strT = t0() ? "status" : T();
            Iot.f32949o.m(topic, V(strT), strT, U());
        }
    }

    private final void x0() {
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

    public int W() {
        return -1;
    }

    @Nullable
    public final BleExt X() {
        return this.B;
    }

    @Nullable
    public final IotExt Y() {
        return this.G;
    }

    public final long a0() {
        return this.M;
    }

    public final long b0() {
        return this.L;
    }

    @NotNull
    public final Function0<Boolean> c0() {
        return new Function0() { // from class: com.govee.base_h71xx.deviceitem.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AbsModelKitchenWaste.P(this.f77383c));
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
            w0();
            this.H = -1;
        }
    }

    @NotNull
    public final Function0<Integer> e0() {
        return new Function0() { // from class: com.govee.base_h71xx.deviceitem.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(AbsModelKitchenWaste.Q(this.f77382c));
            }
        };
    }

    public void g0(@NotNull IotMsg msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public void h0(@NotNull IotMsgV1 msg, @NotNull String jsonStr) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
    }

    public int hintResId() {
        return -1;
    }

    public void i0(@NotNull IotMsgV2 msg, @NotNull String jsonStr) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
    }

    public int j0() {
        return -1;
    }

    public final void k0() {
        BleExt bleExt = this.B;
        final String secretCode = bleExt != null ? bleExt.getSecretCode() : null;
        BleExt bleExt2 = this.B;
        final String address = bleExt2 != null ? bleExt2.getAddress() : null;
        if (secretCode == null || secretCode.length() == 0 || address == null || address.length() == 0) {
            return;
        }
        Ext4ThreadKt.executeInTread4Safe(new Function0() { // from class: com.govee.base_h71xx.deviceitem.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbsModelKitchenWaste.l0(address, secretCode);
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

    public int s0() {
        return -1;
    }

    @Override // com.govee.kt.ui.device.IIotOnline
    public final void stopIotTimer4Status() {
        this.H = e0().invoke().intValue() != 2 ? -1 : 2;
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
        x0();
    }

    protected abstract boolean t0();

    public final void u0(@NotNull Context context, final boolean z2) {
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
            CardCommService cardCommServiceD0 = d0();
            String sku = i().getSku();
            Intrinsics.checkNotNullExpressionValue(sku, "getSku(...)");
            String device = i().getDevice();
            Intrinsics.checkNotNullExpressionValue(device, "getDevice(...)");
            cardCommServiceD0.send2Device(sku, device, n(), deviceItemOpInfoK, new Function1() { // from class: com.govee.base_h71xx.deviceitem.m
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AbsModelKitchenWaste.v0(this.f77380c, z2, ((Boolean) obj).booleanValue());
                }
            });
        }
    }

    public int y0() {
        return -1;
    }
}