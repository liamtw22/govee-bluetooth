package com.govee.base_h71xx.deviceitem;

import android.text.TextUtils;
import com.govee.base2home.iot.Iot;
import com.govee.base2home.iot.IotTransactions;
import com.govee.base2home.iot.protype.v0.IotMsg;
import com.govee.base2home.iot.protype.v1.IotMsgV1;
import com.govee.base2home.iot.protype.v2.IotMsgV2;
import com.govee.base2home.main.AbsDevice;
import com.govee.base2home.main.DeviceExtMode;
import com.govee.base2kt.ext.Ext4ThreadKt;
import com.govee.base_h71xx.sku_base.config.SecretKeyConfig;
import com.govee.kt.ui.device.IIotOnline;
import com.govee.kt.ui.device.base.AbsBaseBleModel;
import com.govee.kt.ui.device.base.BleExt;
import com.govee.kt.ui.device.base.IotExt;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.JsonUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Item.kt\ncom/govee/base_h71xx/deviceitem/AbsModel4H7170\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,643:1\n63#2,4:644\n*S KotlinDebug\n*F\n+ 1 Item.kt\ncom/govee/base_h71xx/deviceitem/AbsModel4H7170\n*L\n325#1:644,4\n*E\n"})
/* loaded from: classes9.dex */
public abstract class AbsModel4H7170 extends AbsBaseBleModel implements IModeUi4, IIotOnline {

    @NotNull
    public static final Companion P = new Companion(null);
    private static final long Q = 30000;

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

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsModel4H7170(@NotNull AbsDevice device) {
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
        X();
    }

    private final String N(String str) {
        String strB = this.A.b(Intrinsics.areEqual("status", str));
        Intrinsics.checkNotNullExpressionValue(strB, "createTransaction(...)");
        return strB;
    }

    private final boolean Q() {
        return this.N > 0 && Math.abs(System.currentTimeMillis() - this.N) >= 60000;
    }

    private final boolean T() {
        return Math.abs(System.currentTimeMillis() - this.L) < 60000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y(String str, String str2) {
        SecretKeyConfig.Companion.a().saveSecretKey(str, str2);
        return Unit.f141676a;
    }

    private final void e0() {
        IotExt iotExt = this.G;
        String topic = iotExt != null ? iotExt.getTopic() : null;
        if (topic == null || topic.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - this.M) >= 30000 || Math.abs(jCurrentTimeMillis - this.L) >= 30000) {
            this.M = jCurrentTimeMillis;
            String strL = d0() ? "status" : L();
            Iot.f32949o.m(topic, N(strL), strL, M());
        }
    }

    private final void f0() {
        BleExt bleExt = this.B;
        String secretCode = bleExt != null ? bleExt.getSecretCode() : null;
        BleExt bleExt2 = this.B;
        String address = bleExt2 != null ? bleExt2.getAddress() : null;
        if (secretCode == null || secretCode.length() == 0 || address == null || address.length() == 0) {
            return;
        }
        String secretKey = SecretKeyConfig.Companion.a().getSecretKey(address);
        if (TextUtils.isEmpty(secretKey) || !StringsKt.equals$default(secretKey, secretCode, false, 2, null)) {
            X();
        }
    }

    @NotNull
    protected abstract String L();

    protected int M() {
        return 0;
    }

    @Nullable
    public final BleExt O() {
        return this.B;
    }

    @Nullable
    public final IotExt P() {
        return this.G;
    }

    public final long R() {
        return this.M;
    }

    public final long S() {
        return this.L;
    }

    public void U(@NotNull IotMsg msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public void V(@NotNull IotMsgV1 msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public void W(@NotNull IotMsgV2 msg, @NotNull String jsonStr) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
    }

    public final void X() {
        BleExt bleExt = this.B;
        final String secretCode = bleExt != null ? bleExt.getSecretCode() : null;
        BleExt bleExt2 = this.B;
        final String address = bleExt2 != null ? bleExt2.getAddress() : null;
        if (secretCode == null || secretCode.length() == 0 || address == null || address.length() == 0) {
            return;
        }
        Ext4ThreadKt.executeInTread4Safe(new Function0() { // from class: com.govee.base_h71xx.deviceitem.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbsModel4H7170.Y(address, secretCode);
            }
        });
    }

    public final void Z(@Nullable BleExt bleExt) {
        this.B = bleExt;
    }

    public final void a0(@Nullable IotExt iotExt) {
        this.G = iotExt;
    }

    public final void b0(long j2) {
        this.M = j2;
    }

    @Override // com.govee.base_h71xx.deviceitem.IModeUi4
    public final boolean bleVis() {
        return b();
    }

    public final void c0(long j2) {
        this.L = j2;
    }

    @Override // com.govee.kt.ui.device.IIotOnline
    public final void checkIotOnline() {
        if (Iot.f32949o.j()) {
            if (this.N == -1) {
                this.N = System.currentTimeMillis();
            }
            e0();
        } else {
            this.M = 0L;
            Iot.f32949o.r();
        }
        this.H = -1;
    }

    protected abstract boolean d0();

    @Override // com.govee.base_h71xx.deviceitem.IModeUi4
    public int hintResId() {
        return -1;
    }

    @Override // com.govee.base_h71xx.deviceitem.IModeUi4
    public int hintStateResId() {
        return -1;
    }

    @Override // com.govee.kt.ui.device.IIotOnline
    public final void quickIotOnlineCheck() {
        IotExt iotExt = this.G;
        String topic = iotExt != null ? iotExt.getTopic() : null;
        if (topic == null || topic.length() == 0) {
            return;
        }
        Iot.f32949o.m(topic, N("online"), "online", M());
    }

    @Override // com.govee.kt.ui.device.IIotOnline
    public final void stopIotTimer4Status() {
        this.H = wifiStatus() != 2 ? -1 : 2;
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
        f0();
    }

    @Override // com.govee.base_h71xx.deviceitem.IModeUi4
    public boolean uiChangeResult(@NotNull IItemUi4 ui) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        boolean zCheckBleVis = ui.checkBleVis(b());
        if (ui.checkSwitchOn(o())) {
            zCheckBleVis = true;
        }
        if (ui.checkWorkStatusStr(workStatusStr())) {
            zCheckBleVis = true;
        }
        if (ui.checkWorkStatusBgResId(workStatusBgResId())) {
            zCheckBleVis = true;
        }
        if (ui.checkWorkStatusFlagDrawableResId(workStatusFlagDrawableResId())) {
            zCheckBleVis = true;
        }
        if (ui.checkWorkStatusTextColor(workStatusTextColor())) {
            zCheckBleVis = true;
        }
        if (ui.checkWifiStatus(wifiStatus())) {
            zCheckBleVis = true;
        }
        if (ui.checkHintResId(hintResId())) {
            zCheckBleVis = true;
        }
        if (ui.checkHintStateResId(hintStateResId())) {
            return true;
        }
        return zCheckBleVis;
    }

    @Override // com.govee.base_h71xx.deviceitem.IModeUi4
    public final int wifiStatus() {
        if (T()) {
            return 2;
        }
        int i2 = this.H;
        if (i2 == -1) {
            return Q() ? 1 : 0;
        }
        if (i2 == 2) {
            this.L = System.currentTimeMillis() - 10000;
        }
        return this.H;
    }
}