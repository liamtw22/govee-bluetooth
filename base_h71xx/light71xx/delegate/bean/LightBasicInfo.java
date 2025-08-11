package com.govee.base_h71xx.light71xx.delegate.bean;

import androidx.annotation.Keep;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class LightBasicInfo {
    private int brightness;

    @NotNull
    private LightModeUIType lightModeUIType;
    private boolean lightSwitch;

    public LightBasicInfo() {
        this(false, 0, null, 7, null);
    }

    public static /* synthetic */ LightBasicInfo copy$default(LightBasicInfo lightBasicInfo, boolean z2, int i2, LightModeUIType lightModeUIType, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = lightBasicInfo.lightSwitch;
        }
        if ((i3 & 2) != 0) {
            i2 = lightBasicInfo.brightness;
        }
        if ((i3 & 4) != 0) {
            lightModeUIType = lightBasicInfo.lightModeUIType;
        }
        return lightBasicInfo.copy(z2, i2, lightModeUIType);
    }

    public final boolean component1() {
        return this.lightSwitch;
    }

    public final int component2() {
        return this.brightness;
    }

    @NotNull
    public final LightModeUIType component3() {
        return this.lightModeUIType;
    }

    @NotNull
    public final LightBasicInfo copy(boolean z2, int i2, @NotNull LightModeUIType lightModeUIType) {
        Intrinsics.checkNotNullParameter(lightModeUIType, "lightModeUIType");
        return new LightBasicInfo(z2, i2, lightModeUIType);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LightBasicInfo)) {
            return false;
        }
        LightBasicInfo lightBasicInfo = (LightBasicInfo) obj;
        return this.lightSwitch == lightBasicInfo.lightSwitch && this.brightness == lightBasicInfo.brightness && this.lightModeUIType == lightBasicInfo.lightModeUIType;
    }

    public final int getBrightness() {
        return this.brightness;
    }

    @NotNull
    public final LightModeUIType getLightModeUIType() {
        return this.lightModeUIType;
    }

    public final boolean getLightSwitch() {
        return this.lightSwitch;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.lightSwitch) * 31) + Integer.hashCode(this.brightness)) * 31) + this.lightModeUIType.hashCode();
    }

    public final void setBrightness(int i2) {
        this.brightness = i2;
    }

    public final void setLightModeUIType(@NotNull LightModeUIType lightModeUIType) {
        Intrinsics.checkNotNullParameter(lightModeUIType, "<set-?>");
        this.lightModeUIType = lightModeUIType;
    }

    public final void setLightSwitch(boolean z2) {
        this.lightSwitch = z2;
    }

    @NotNull
    public String toString() {
        return "LightBasicInfo(lightSwitch=" + this.lightSwitch + ", brightness=" + this.brightness + ", lightModeUIType=" + this.lightModeUIType + ")";
    }

    public LightBasicInfo(boolean z2, int i2, @NotNull LightModeUIType lightModeUIType) {
        Intrinsics.checkNotNullParameter(lightModeUIType, "lightModeUIType");
        this.lightSwitch = z2;
        this.brightness = i2;
        this.lightModeUIType = lightModeUIType;
    }

    public /* synthetic */ LightBasicInfo(boolean z2, int i2, LightModeUIType lightModeUIType, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? true : z2, (i3 & 2) != 0 ? 50 : i2, (i3 & 4) != 0 ? LightModeUIType.COLOR : lightModeUIType);
    }
}