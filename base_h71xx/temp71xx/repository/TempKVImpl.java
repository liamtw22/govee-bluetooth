package com.govee.base_h71xx.temp71xx.repository;

import android.text.TextUtils;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.govee.base_h71xx.temp71xx.viewModel.ThermBindHelper;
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

@SourceDebugExtension({"SMAP\nTempKVImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TempKVImpl.kt\ncom/govee/base_h71xx/temp71xx/repository/TempKVImpl\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,170:1\n18#2,4:171\n*S KotlinDebug\n*F\n+ 1 TempKVImpl.kt\ncom/govee/base_h71xx/temp71xx/repository/TempKVImpl\n*L\n58#1:171,4\n*E\n"})
/* loaded from: classes9.dex */
public final class TempKVImpl extends AbsConfig implements ITempKV {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @Nullable
    private static TempKVImpl sp;

    @NotNull
    private HashMap<String, Integer> temCaliMap = new HashMap<>();

    @NotNull
    private HashMap<String, Integer> humCaliMap = new HashMap<>();

    @NotNull
    private HashMap<String, Boolean> isFaqMap = new HashMap<>();

    @NotNull
    private HashMap<String, ResponseSupportDevice.Device> bindDeviceMap = new HashMap<>();

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TempKVImpl a() {
            if (b() == null) {
                TempKVImpl tempKVImpl = (TempKVImpl) StorageInfra.get(TempKVImpl.class);
                if (tempKVImpl == null) {
                    tempKVImpl = new TempKVImpl();
                    tempKVImpl.writeDef();
                }
                c(tempKVImpl);
            }
            TempKVImpl tempKVImplB = b();
            Intrinsics.checkNotNull(tempKVImplB);
            return tempKVImplB;
        }

        @Nullable
        public final TempKVImpl b() {
            return TempKVImpl.sp;
        }

        public final void c(@Nullable TempKVImpl tempKVImpl) {
            TempKVImpl.sp = tempKVImpl;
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

    @Override // com.govee.base_h71xx.temp71xx.repository.ITempKV
    public void clearTempInfo(@NotNull String sku, @NotNull String device) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        String key = getKey(sku, device);
        if (TextUtils.isEmpty(key)) {
            return;
        }
        this.isFaqMap.remove(key);
        this.temCaliMap.remove(key);
        this.humCaliMap.remove(key);
        this.bindDeviceMap.remove(key);
        writeDef();
    }

    @Override // com.govee.base_h71xx.temp71xx.repository.ITempKV
    @Nullable
    public ResponseSupportDevice.Device getBindTemp(@NotNull String tempSku, @NotNull String tempDevice) {
        Intrinsics.checkNotNullParameter(tempSku, "tempSku");
        Intrinsics.checkNotNullParameter(tempDevice, "tempDevice");
        String key = getKey(tempSku, tempDevice);
        if (TextUtils.isEmpty(key)) {
            return null;
        }
        return this.bindDeviceMap.get(key);
    }

    @Override // com.govee.base_h71xx.temp71xx.repository.ITempKV
    public boolean getIsFaq(@NotNull String tempSku, @NotNull String tempDevice) {
        Intrinsics.checkNotNullParameter(tempSku, "tempSku");
        Intrinsics.checkNotNullParameter(tempDevice, "tempDevice");
        Boolean bool = this.isFaqMap.get(getKey(tempSku, tempDevice));
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    @Override // com.govee.base_h71xx.temp71xx.repository.ITempKV
    public int getTempHumCali(@NotNull String tempSku, @NotNull String tempDevice) {
        Intrinsics.checkNotNullParameter(tempSku, "tempSku");
        Intrinsics.checkNotNullParameter(tempDevice, "tempDevice");
        Integer num = this.humCaliMap.get(getKey(tempSku, tempDevice));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // com.govee.base_h71xx.temp71xx.repository.ITempKV
    public int getTempTemCali(@NotNull String tempSku, @NotNull String tempDevice) {
        Intrinsics.checkNotNullParameter(tempSku, "tempSku");
        Intrinsics.checkNotNullParameter(tempDevice, "tempDevice");
        Integer num = this.temCaliMap.get(getKey(tempSku, tempDevice));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // com.ihoment.base2app.infra.AbsConfig
    protected void initDefaultAttrs() {
    }

    @Override // com.govee.base_h71xx.temp71xx.repository.ITempKV
    public void removeBindTemp(@NotNull String sku, @NotNull String device) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        this.bindDeviceMap.remove(getKey(sku, device));
        writeDef();
    }

    @Override // com.govee.base_h71xx.temp71xx.repository.ITempKV
    public void saveBindTemp(@NotNull String tempSku, @NotNull String tempDevice, @NotNull ResponseSupportDevice.Device tempDev) {
        Intrinsics.checkNotNullParameter(tempSku, "tempSku");
        Intrinsics.checkNotNullParameter(tempDevice, "tempDevice");
        Intrinsics.checkNotNullParameter(tempDev, "tempDev");
        String key = getKey(tempSku, tempDevice);
        if (TextUtils.isEmpty(key)) {
            return;
        }
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(ThermBindHelper.f79242g, "-----保存温度计到sp key:" + key + "  tempDev:" + tempDev.getBleAddress());
        }
        this.bindDeviceMap.put(key, tempDev);
        writeDef();
    }

    @Override // com.govee.base_h71xx.temp71xx.repository.ITempKV
    public void saveIsFaq(@NotNull String tempSku, @NotNull String tempDevice, boolean z2) {
        Intrinsics.checkNotNullParameter(tempSku, "tempSku");
        Intrinsics.checkNotNullParameter(tempDevice, "tempDevice");
        String key = getKey(tempSku, tempDevice);
        if (TextUtils.isEmpty(key)) {
            return;
        }
        this.isFaqMap.put(key, Boolean.valueOf(z2));
        writeDef();
    }

    @Override // com.govee.base_h71xx.temp71xx.repository.ITempKV
    public void saveTempHumCali(@NotNull String tempSku, @NotNull String tempDevice, int i2) {
        Intrinsics.checkNotNullParameter(tempSku, "tempSku");
        Intrinsics.checkNotNullParameter(tempDevice, "tempDevice");
        String key = getKey(tempSku, tempDevice);
        if (TextUtils.isEmpty(key)) {
            return;
        }
        this.humCaliMap.put(key, Integer.valueOf(i2));
        writeDef();
    }

    @Override // com.govee.base_h71xx.temp71xx.repository.ITempKV
    public void saveTempTemCali(@NotNull String tempSku, @NotNull String tempDevice, int i2) {
        Intrinsics.checkNotNullParameter(tempSku, "tempSku");
        Intrinsics.checkNotNullParameter(tempDevice, "tempDevice");
        String key = getKey(tempSku, tempDevice);
        if (TextUtils.isEmpty(key)) {
            return;
        }
        this.temCaliMap.put(key, Integer.valueOf(i2));
        writeDef();
    }
}