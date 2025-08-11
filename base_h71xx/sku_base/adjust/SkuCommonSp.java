package com.govee.base_h71xx.sku_base.adjust;

import android.text.TextUtils;
import com.govee.base_h71xx.sku_base.constant.BusKey;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.ihoment.base2app.infra.AbsConfig;
import com.ihoment.base2app.infra.StorageInfra;
import com.liveeventbus.LiveEventBus;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nSkuCommonSp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SkuCommonSp.kt\ncom/govee/base_h71xx/sku_base/adjust/SkuCommonSp\n+ 2 LiveEventBusUtils.kt\ncom/govee/base_h71xx/utils/LiveEventBusUtilsKt\n*L\n1#1,139:1\n12#2,2:140\n12#2,2:142\n*S KotlinDebug\n*F\n+ 1 SkuCommonSp.kt\ncom/govee/base_h71xx/sku_base/adjust/SkuCommonSp\n*L\n122#1:140,2\n132#1:142,2\n*E\n"})
/* loaded from: classes9.dex */
public final class SkuCommonSp extends AbsConfig {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @Nullable
    private static SkuCommonSp sp;

    @NotNull
    private HashMap<String, Integer> temCaliMap = new HashMap<>();

    @NotNull
    private HashMap<String, Integer> humCaliMap = new HashMap<>();

    @NotNull
    private HashMap<String, Integer> sensorTemCaliMap = new HashMap<>();

    @NotNull
    private HashMap<String, ResponseSupportDevice.Device> bindDeviceMap = new HashMap<>();

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SkuCommonSp a() {
            if (b() == null) {
                SkuCommonSp skuCommonSp = (SkuCommonSp) StorageInfra.get(SkuCommonSp.class);
                if (skuCommonSp == null) {
                    skuCommonSp = new SkuCommonSp();
                    skuCommonSp.writeDef();
                }
                c(skuCommonSp);
            }
            SkuCommonSp skuCommonSpB = b();
            Intrinsics.checkNotNull(skuCommonSpB);
            return skuCommonSpB;
        }

        @Nullable
        public final SkuCommonSp b() {
            return SkuCommonSp.sp;
        }

        public final void c(@Nullable SkuCommonSp skuCommonSp) {
            SkuCommonSp.sp = skuCommonSp;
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

    @NotNull
    public final HashMap<String, ResponseSupportDevice.Device> getBindDeviceMap() {
        return this.bindDeviceMap;
    }

    @Nullable
    public final ResponseSupportDevice.Device getBindThDevice(@Nullable String str, @Nullable String str2) {
        ResponseSupportDevice.Device device;
        String key = getKey(str, str2);
        if (TextUtils.isEmpty(key) || (device = this.bindDeviceMap.get(key)) == null) {
            return null;
        }
        return device;
    }

    public final int getHumCaliMap(@NotNull String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Integer num = this.humCaliMap.get(sku);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final int getSensorTemCaliMap(@NotNull String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Integer num = this.sensorTemCaliMap.get(sku);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final int getTemCaliMap(@NotNull String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Integer num = this.temCaliMap.get(sku);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // com.ihoment.base2app.infra.AbsConfig
    protected void initDefaultAttrs() {
    }

    public final void removeBindThDevice(@Nullable String str, @Nullable String str2) {
        LiveEventBus.get(BusKey.f79069a.b(str, str2), Boolean.class).g(Boolean.FALSE);
        String key = getKey(str, str2);
        if (TextUtils.isEmpty(key)) {
            return;
        }
        this.bindDeviceMap.remove(key);
        writeDef();
    }

    public final void saveBindThDevice(@Nullable String str, @Nullable String str2, @Nullable ResponseSupportDevice.Device device) {
        LiveEventBus.get(BusKey.f79069a.b(str, str2), Boolean.class).g(Boolean.TRUE);
        String key = getKey(str, str2);
        if (TextUtils.isEmpty(key) || device == null) {
            return;
        }
        this.bindDeviceMap.put(key, device);
        writeDef();
    }

    public final void saveHumCaliMap(@NotNull String sku, int i2) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        this.humCaliMap.put(sku, Integer.valueOf(i2));
        writeDef();
    }

    public final void saveSensorTemCaliMap(@NotNull String sku, int i2) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        this.sensorTemCaliMap.put(sku, Integer.valueOf(i2));
        writeDef();
    }

    public final void saveTemCaliMap(@NotNull String sku, int i2) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        this.temCaliMap.put(sku, Integer.valueOf(i2));
        writeDef();
    }

    public final void setBindDeviceMap(@NotNull HashMap<String, ResponseSupportDevice.Device> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.bindDeviceMap = map;
    }
}