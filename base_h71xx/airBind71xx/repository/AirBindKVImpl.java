package com.govee.base_h71xx.airBind71xx.repository;

import android.text.TextUtils;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.ihoment.base2app.infra.AbsConfig;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.infra.StorageInfra;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nAirBindKVImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AirBindKVImpl.kt\ncom/govee/base_h71xx/airBind71xx/repository/AirBindKVImpl\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,97:1\n18#2,4:98\n*S KotlinDebug\n*F\n+ 1 AirBindKVImpl.kt\ncom/govee/base_h71xx/airBind71xx/repository/AirBindKVImpl\n*L\n49#1:98,4\n*E\n"})
/* loaded from: classes8.dex */
public final class AirBindKVImpl extends AbsConfig implements IAirBindKV {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @Nullable
    private static AirBindKVImpl sp;

    @NotNull
    private HashMap<String, ResponseSupportDevice.Device> bindDeviceMap = new HashMap<>();

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AirBindKVImpl a() {
            if (b() == null) {
                AirBindKVImpl airBindKVImpl = (AirBindKVImpl) StorageInfra.get(AirBindKVImpl.class);
                if (airBindKVImpl == null) {
                    airBindKVImpl = new AirBindKVImpl();
                    airBindKVImpl.writeDef();
                }
                c(airBindKVImpl);
            }
            AirBindKVImpl airBindKVImplB = b();
            Intrinsics.checkNotNull(airBindKVImplB);
            return airBindKVImplB;
        }

        @Nullable
        public final AirBindKVImpl b() {
            return AirBindKVImpl.sp;
        }

        public final void c(@Nullable AirBindKVImpl airBindKVImpl) {
            AirBindKVImpl.sp = airBindKVImpl;
        }

        private Companion() {
        }
    }

    private final String getKey(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return "";
        }
        return str + "_" + str2;
    }

    @Nullable
    public final ResponseSupportDevice.Device checkBindThDevice(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        ResponseSupportDevice.Device device;
        String key = getKey(str, str2);
        if (TextUtils.isEmpty(key) || (device = this.bindDeviceMap.get(key)) == null || !device.isSame(str3)) {
            return null;
        }
        return device;
    }

    @Override // com.govee.base_h71xx.airBind71xx.repository.IAirBindKV
    public void clearBindDeviceInfo(@NotNull String sku, @NotNull String device) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        String key = getKey(sku, device);
        if (TextUtils.isEmpty(key)) {
            return;
        }
        this.bindDeviceMap.remove(key);
        writeDef();
    }

    @Override // com.govee.base_h71xx.airBind71xx.repository.IAirBindKV
    @Nullable
    public ResponseSupportDevice.Device getBindDevice(@NotNull String tempSku, @NotNull String tempDevice) {
        Intrinsics.checkNotNullParameter(tempSku, "tempSku");
        Intrinsics.checkNotNullParameter(tempDevice, "tempDevice");
        String key = getKey(tempSku, tempDevice);
        if (TextUtils.isEmpty(key)) {
            return null;
        }
        return this.bindDeviceMap.get(key);
    }

    @Override // com.ihoment.base2app.infra.AbsConfig
    protected void initDefaultAttrs() {
    }

    @Override // com.govee.base_h71xx.airBind71xx.repository.IAirBindKV
    public void removeBindDevice(@NotNull String sku, @NotNull String device) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        this.bindDeviceMap.remove(getKey(sku, device));
        writeDef();
    }

    @Override // com.govee.base_h71xx.airBind71xx.repository.IAirBindKV
    public void saveBindDevice(@NotNull String tempSku, @NotNull String tempDevice, @NotNull ResponseSupportDevice.Device tempDev) {
        Intrinsics.checkNotNullParameter(tempSku, "tempSku");
        Intrinsics.checkNotNullParameter(tempDevice, "tempDevice");
        Intrinsics.checkNotNullParameter(tempDev, "tempDev");
        String key = getKey(tempSku, tempDevice);
        if (TextUtils.isEmpty(key)) {
            return;
        }
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d("AirBindCtrShareVm", "-----保存空气净化器到sp key:" + key + "  tempDev:" + tempDev.getBleAddress());
        }
        this.bindDeviceMap.put(key, tempDev);
        writeDef();
    }
}