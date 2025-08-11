package com.govee.base_h71xx.sku_base.adjust.component.bean;

import androidx.annotation.Keep;
import com.govee.base2light.ble.BleUtil;
import com.govee.base_h71xx.utils.ByteUtilsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class LightRgbData {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private int brightness;
    private boolean isBottomLightOn;
    private boolean isLightOn;
    private int rgbValue;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final LightRgbData a(@NotNull byte[] bytes) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            LightRgbData lightRgbData = new LightRgbData(false, 0, 0, false, 15, null);
            lightRgbData.setLightOn(ByteUtilsKt.getByteValueByIndex(BleUtil.getUnsignedByte(bytes[0]), 0) == 1);
            int unsignedByte = BleUtil.getUnsignedByte(bytes[1]);
            if (unsignedByte == 0) {
                unsignedByte = 1;
            }
            lightRgbData.setBrightness(unsignedByte);
            lightRgbData.setRgbValue(BleUtil.getSignedInt(new byte[]{bytes[2], bytes[3], bytes[4]}, true));
            return lightRgbData;
        }

        @JvmStatic
        @NotNull
        public final LightRgbData b(@NotNull byte[] bytes, @NotNull LightRgbData rgbData) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            Intrinsics.checkNotNullParameter(rgbData, "rgbData");
            rgbData.setLightOn(ByteUtilsKt.getByteValueByIndex(BleUtil.getUnsignedByte(bytes[0]), 0) == 1);
            int unsignedByte = BleUtil.getUnsignedByte(bytes[1]);
            if (unsignedByte == 0) {
                unsignedByte = 1;
            }
            rgbData.setBrightness(unsignedByte);
            rgbData.setRgbValue(BleUtil.getSignedInt(new byte[]{bytes[2], bytes[3], bytes[4]}, true));
            return rgbData;
        }

        private Companion() {
        }
    }

    public LightRgbData() {
        this(false, 0, 0, false, 15, null);
    }

    public static /* synthetic */ LightRgbData copy$default(LightRgbData lightRgbData, boolean z2, int i2, int i3, boolean z5, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z2 = lightRgbData.isLightOn;
        }
        if ((i5 & 2) != 0) {
            i2 = lightRgbData.brightness;
        }
        if ((i5 & 4) != 0) {
            i3 = lightRgbData.rgbValue;
        }
        if ((i5 & 8) != 0) {
            z5 = lightRgbData.isBottomLightOn;
        }
        return lightRgbData.copy(z2, i2, i3, z5);
    }

    @JvmStatic
    @NotNull
    public static final LightRgbData parseInfo(@NotNull byte[] bArr) {
        return Companion.a(bArr);
    }

    public final boolean component1() {
        return this.isLightOn;
    }

    public final int component2() {
        return this.brightness;
    }

    public final int component3() {
        return this.rgbValue;
    }

    public final boolean component4() {
        return this.isBottomLightOn;
    }

    @NotNull
    public final LightRgbData copy(boolean z2, int i2, int i3, boolean z5) {
        return new LightRgbData(z2, i2, i3, z5);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LightRgbData)) {
            return false;
        }
        LightRgbData lightRgbData = (LightRgbData) obj;
        return this.isLightOn == lightRgbData.isLightOn && this.brightness == lightRgbData.brightness && this.rgbValue == lightRgbData.rgbValue && this.isBottomLightOn == lightRgbData.isBottomLightOn;
    }

    public final int getBrightness() {
        return this.brightness;
    }

    public final int getRgbValue() {
        return this.rgbValue;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.isLightOn) * 31) + Integer.hashCode(this.brightness)) * 31) + Integer.hashCode(this.rgbValue)) * 31) + Boolean.hashCode(this.isBottomLightOn);
    }

    public final boolean isBottomLightOn() {
        return this.isBottomLightOn;
    }

    public final boolean isLightOn() {
        return this.isLightOn;
    }

    public final void setBottomLightOn(boolean z2) {
        this.isBottomLightOn = z2;
    }

    public final void setBrightness(int i2) {
        this.brightness = i2;
    }

    public final void setLightOn(boolean z2) {
        this.isLightOn = z2;
    }

    public final void setRgbValue(int i2) {
        this.rgbValue = i2;
    }

    @NotNull
    public String toString() {
        return "LightRgbData(isLightOn=" + this.isLightOn + ", brightness=" + this.brightness + ", rgbValue=" + this.rgbValue + ", isBottomLightOn=" + this.isBottomLightOn + ")";
    }

    public LightRgbData(boolean z2, int i2, int i3, boolean z5) {
        this.isLightOn = z2;
        this.brightness = i2;
        this.rgbValue = i3;
        this.isBottomLightOn = z5;
    }

    @JvmStatic
    @NotNull
    public static final LightRgbData parseInfo(@NotNull byte[] bArr, @NotNull LightRgbData lightRgbData) {
        return Companion.b(bArr, lightRgbData);
    }

    public /* synthetic */ LightRgbData(boolean z2, int i2, int i3, boolean z5, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? true : z2, (i5 & 2) != 0 ? 100 : i2, (i5 & 4) != 0 ? 16747787 : i3, (i5 & 8) != 0 ? true : z5);
    }
}