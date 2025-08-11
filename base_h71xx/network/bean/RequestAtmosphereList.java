package com.govee.base_h71xx.network.bean;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class RequestAtmosphereList {

    @NotNull
    private String device;
    private int shared;

    @NotNull
    private String sku;

    public RequestAtmosphereList(@NotNull String sku, @NotNull String device, int i2) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        this.sku = sku;
        this.device = device;
        this.shared = i2;
    }

    public static /* synthetic */ RequestAtmosphereList copy$default(RequestAtmosphereList requestAtmosphereList, String str, String str2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = requestAtmosphereList.sku;
        }
        if ((i3 & 2) != 0) {
            str2 = requestAtmosphereList.device;
        }
        if ((i3 & 4) != 0) {
            i2 = requestAtmosphereList.shared;
        }
        return requestAtmosphereList.copy(str, str2, i2);
    }

    @NotNull
    public final String component1() {
        return this.sku;
    }

    @NotNull
    public final String component2() {
        return this.device;
    }

    public final int component3() {
        return this.shared;
    }

    @NotNull
    public final RequestAtmosphereList copy(@NotNull String sku, @NotNull String device, int i2) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        return new RequestAtmosphereList(sku, device, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RequestAtmosphereList)) {
            return false;
        }
        RequestAtmosphereList requestAtmosphereList = (RequestAtmosphereList) obj;
        return Intrinsics.areEqual(this.sku, requestAtmosphereList.sku) && Intrinsics.areEqual(this.device, requestAtmosphereList.device) && this.shared == requestAtmosphereList.shared;
    }

    @NotNull
    public final String getDevice() {
        return this.device;
    }

    public final int getShared() {
        return this.shared;
    }

    @NotNull
    public final String getSku() {
        return this.sku;
    }

    public int hashCode() {
        return (((this.sku.hashCode() * 31) + this.device.hashCode()) * 31) + Integer.hashCode(this.shared);
    }

    public final void setDevice(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.device = str;
    }

    public final void setShared(int i2) {
        this.shared = i2;
    }

    public final void setSku(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sku = str;
    }

    @NotNull
    public String toString() {
        return "RequestAtmosphereList(sku=" + this.sku + ", device=" + this.device + ", shared=" + this.shared + ")";
    }
}