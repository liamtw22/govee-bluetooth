package com.govee.base_h71xx.sku_base.net.bean;

import com.ihoment.base2app.network.BaseRequest;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class SettingExtV1Request extends BaseRequest {

    @Nullable
    private Integer autoShutDownOnOff;

    @NotNull
    private String device;

    @NotNull
    private String sku;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingExtV1Request(@Nullable String str, @NotNull String sku, @NotNull String device) {
        super(str);
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        this.sku = sku;
        this.device = device;
    }

    @Nullable
    public final Integer getAutoShutDownOnOff() {
        return this.autoShutDownOnOff;
    }

    @NotNull
    public final String getDevice() {
        return this.device;
    }

    @NotNull
    public final String getSku() {
        return this.sku;
    }

    public final void setAutoShutDownOnOff(@Nullable Integer num) {
        this.autoShutDownOnOff = num;
    }

    public final void setDevice(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.device = str;
    }

    public final void setSku(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sku = str;
    }
}