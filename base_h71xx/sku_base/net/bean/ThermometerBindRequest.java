package com.govee.base_h71xx.sku_base.net.bean;

import com.govee.base2home.device.BindEncrypt;
import com.govee.base2kt.utils.EncryptUtils;
import com.ihoment.base2app.network.BaseRequest;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ThermometerBindRequest extends BaseRequest {

    @NotNull
    private String device;

    @NotNull
    private String sku;

    @NotNull
    private String subDevice;

    @NotNull
    private String subSku;
    private long timestamp;

    @NotNull
    private String value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThermometerBindRequest(@Nullable String str, @NotNull String sku, @NotNull String device, @NotNull String subSku, @NotNull String subDevice) {
        super(str);
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(subSku, "subSku");
        Intrinsics.checkNotNullParameter(subDevice, "subDevice");
        this.sku = sku;
        this.device = device;
        this.subSku = subSku;
        this.subDevice = subDevice;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.timestamp = jCurrentTimeMillis;
        this.value = generateSignatureKey(jCurrentTimeMillis);
    }

    private final String generateSignatureKey(long j2) {
        return EncryptUtils.f35506a.f(BindEncrypt.f32132a.c(this.sku, this.device, j2));
    }

    @NotNull
    public final String getDevice() {
        return this.device;
    }

    @NotNull
    public final String getSku() {
        return this.sku;
    }

    @NotNull
    public final String getSubDevice() {
        return this.subDevice;
    }

    @NotNull
    public final String getSubSku() {
        return this.subSku;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public final void setDevice(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.device = str;
    }

    public final void setSku(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sku = str;
    }

    public final void setSubDevice(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.subDevice = str;
    }

    public final void setSubSku(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.subSku = str;
    }

    public final void setTimestamp(long j2) {
        this.timestamp = j2;
    }

    public final void setValue(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.value = str;
    }
}