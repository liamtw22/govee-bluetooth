package com.govee.base_h71xx.pact;

import android.text.TextUtils;
import com.govee.base2home.iot.Iot;
import com.govee.base2home.iot.protype.v2.IotMsgV2;
import com.govee.base2home.main.AbsDevice;
import com.govee.base2kt.ext.Ext4ThreadKt;
import com.govee.base2kt.utils.BleUtils;
import com.govee.base2light.ac.AbsIotManagerV1;
import com.govee.base_h71xx.airBind71xx.model.IotAirQualityReadController;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.base_h71xx.sku_base.config.SecretKeyConfig;
import com.govee.base_h71xx.sku_base.iot.CmdPtReal;
import com.govee.base_h71xx.sku_base.iot.ResultPt;
import com.govee.kt.AbsDeviceModel4BleIot;
import com.govee.kt.ui.device.base.BleExt;
import com.govee.kt.ui.device.base.IotExt;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.JsonUtil;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nAbsDeviceModel4BleIotH71xx.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsDeviceModel4BleIotH71xx.kt\ncom/govee/base_h71xx/pact/AbsDeviceModel4BleIotH71xx\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,193:1\n18#2,4:194\n46#2,4:198\n*S KotlinDebug\n*F\n+ 1 AbsDeviceModel4BleIotH71xx.kt\ncom/govee/base_h71xx/pact/AbsDeviceModel4BleIotH71xx\n*L\n104#1:194,4\n177#1:198,4\n*E\n"})
/* loaded from: classes9.dex */
public abstract class AbsDeviceModel4BleIotH71xx extends AbsDeviceModel4BleIot {
    private long W;

    @Nullable
    private SensorData X;
    private boolean Y;
    private boolean Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsDeviceModel4BleIotH71xx(@NotNull AbsDevice device) {
        super(device);
        Intrinsics.checkNotNullParameter(device, "device");
    }

    private final boolean D0() {
        return SensorKV4Item.Companion.a().getShowSensorUi(i().getSku(), i().getDevice());
    }

    private final void I0(String str) {
        ResultPt resultPt;
        String jsonObjectStr = AbsIotManagerV1.getJsonObjectStr(str, "op");
        if (jsonObjectStr == null || (resultPt = (ResultPt) JsonUtil.fromJson(jsonObjectStr, ResultPt.class)) == null) {
            return;
        }
        List<byte[]> ptBytes = resultPt.getPtBytes();
        if (ptBytes.isEmpty()) {
            return;
        }
        for (byte[] bArr : ptBytes) {
            if (bArr.length == 20 && bArr[1] == M0()) {
                this.X = H0(BleUtils.f35496a.j0(bArr));
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L0(String str, String str2) {
        SecretKeyConfig.Companion.a().saveSecretKey(str, str2);
        return Unit.f141676a;
    }

    private final void Q0() {
        BleExt bleExtW = W();
        String secretCode = bleExtW != null ? bleExtW.getSecretCode() : null;
        BleExt bleExtW2 = W();
        String address = bleExtW2 != null ? bleExtW2.getAddress() : null;
        if (secretCode == null || secretCode.length() == 0 || address == null || address.length() == 0) {
            return;
        }
        String secretKey = SecretKeyConfig.Companion.a().getSecretKey(address);
        if (TextUtils.isEmpty(secretKey) || !StringsKt.equals$default(secretKey, secretCode, false, 2, null)) {
            j0();
        }
    }

    public final boolean A0() {
        return this.Y;
    }

    @Nullable
    public final SensorData B0() {
        return this.X;
    }

    public boolean C0() {
        return E0() ? F0() && D0() && (e0().invoke().intValue() == 2 || b()) : F0() && D0() && e0().invoke().intValue() == 2;
    }

    public boolean E0() {
        return this.Z;
    }

    public boolean F0() {
        return false;
    }

    public void G0(@NotNull byte[] scanRecord) {
        Intrinsics.checkNotNullParameter(scanRecord, "scanRecord");
    }

    @Nullable
    public SensorData H0(@NotNull byte[] valid17Bytes) {
        Intrinsics.checkNotNullParameter(valid17Bytes, "valid17Bytes");
        return null;
    }

    public boolean J0() {
        return false;
    }

    public void K0(@NotNull String topic) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        SafeLog.Companion companion = SafeLog.Companion;
        String sku = i().getSku();
        Intrinsics.checkNotNullExpressionValue(sku, "getSku(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.v(sku, "------查询sensor数据操作");
        }
        Iot.f32949o.w(topic, V("ptReal"), new CmdPtReal(new IotAirQualityReadController(M0())));
    }

    public byte M0() {
        return BleProtocolConstants.f77953a.P();
    }

    public final void N0(boolean z2) {
        this.Y = z2;
    }

    public final void O0(@Nullable SensorData sensorData) {
        this.X = sensorData;
    }

    public void P0(boolean z2) {
        this.Z = z2;
    }

    @Override // com.govee.kt.ui.device.base.AbsLightModel4BleIot
    public void i0(@NotNull IotMsgV2 msg, @NotNull String jsonStr) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        super.i0(msg, jsonStr);
        if (F0()) {
            I0(jsonStr);
        }
    }

    @Override // com.govee.kt.ui.device.base.AbsLightModel4BleIot
    public void j0() {
        BleExt bleExtW = W();
        final String secretCode = bleExtW != null ? bleExtW.getSecretCode() : null;
        BleExt bleExtW2 = W();
        final String address = bleExtW2 != null ? bleExtW2.getAddress() : null;
        if (secretCode == null || secretCode.length() == 0 || address == null || address.length() == 0) {
            return;
        }
        Ext4ThreadKt.executeInTread4Safe(new Function0() { // from class: com.govee.base_h71xx.pact.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbsDeviceModel4BleIotH71xx.L0(address, secretCode);
            }
        });
    }

    @Override // com.govee.kt.ui.device.base.AbsLightModel4BleIot, com.govee.kt.ui.device.base.AbsBaseBleModel, com.govee.kt.ui.device.base.IModel
    public void syncDevice(@NotNull AbsDevice newDevice) {
        Intrinsics.checkNotNullParameter(newDevice, "newDevice");
        super.syncDevice(newDevice);
        this.Y = J0();
        Q0();
    }

    @Override // com.govee.kt.ui.device.base.AbsLightModel4BleIot
    public void u0() {
        if (!r0()) {
            z0();
        }
        super.u0();
    }

    @Override // com.govee.kt.ui.device.base.AbsBaseBleModel
    public void x(@NotNull byte[] scanRecord) {
        Intrinsics.checkNotNullParameter(scanRecord, "scanRecord");
        super.x(scanRecord);
        if (E0()) {
            G0(scanRecord);
        }
    }

    public void z0() {
        IotExt iotExtX = X();
        String topic = iotExtX != null ? iotExtX.getTopic() : null;
        if (topic == null || topic.length() == 0 || !F0() || !C0()) {
            return;
        }
        SafeLog.Companion companion = SafeLog.Companion;
        String sku = i().getSku();
        Intrinsics.checkNotNullExpressionValue(sku, "getSku(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(sku, "------checkIfNeedSendSensorQuery，" + i().getSku() + "-" + i().getDevice() + " needQuerySensor: " + F0());
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - this.W) >= 60000) {
            this.W = jCurrentTimeMillis;
            K0(topic);
        }
    }
}