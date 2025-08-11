package com.govee.base_h71xx.sku_base.adjust.component;

import androidx.annotation.Keep;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class EcologyMode {

    @NotNull
    private EcologyModeType key;
    private int mode;

    @NotNull
    private String modeName;
    private int modeValue;

    public EcologyMode() {
        this(null, 0, 0, null, 15, null);
    }

    public static /* synthetic */ EcologyMode copy$default(EcologyMode ecologyMode, EcologyModeType ecologyModeType, int i2, int i3, String str, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            ecologyModeType = ecologyMode.key;
        }
        if ((i5 & 2) != 0) {
            i2 = ecologyMode.mode;
        }
        if ((i5 & 4) != 0) {
            i3 = ecologyMode.modeValue;
        }
        if ((i5 & 8) != 0) {
            str = ecologyMode.modeName;
        }
        return ecologyMode.copy(ecologyModeType, i2, i3, str);
    }

    @NotNull
    public final EcologyModeType component1() {
        return this.key;
    }

    public final int component2() {
        return this.mode;
    }

    public final int component3() {
        return this.modeValue;
    }

    @NotNull
    public final String component4() {
        return this.modeName;
    }

    @NotNull
    public final EcologyMode copy(@NotNull EcologyModeType key, int i2, int i3, @NotNull String modeName) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(modeName, "modeName");
        return new EcologyMode(key, i2, i3, modeName);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EcologyMode)) {
            return false;
        }
        EcologyMode ecologyMode = (EcologyMode) obj;
        return this.key == ecologyMode.key && this.mode == ecologyMode.mode && this.modeValue == ecologyMode.modeValue && Intrinsics.areEqual(this.modeName, ecologyMode.modeName);
    }

    @NotNull
    public final EcologyModeType getKey() {
        return this.key;
    }

    public final int getMode() {
        return this.mode;
    }

    @NotNull
    public final String getModeName() {
        return this.modeName;
    }

    public final int getModeValue() {
        return this.modeValue;
    }

    public int hashCode() {
        return (((((this.key.hashCode() * 31) + Integer.hashCode(this.mode)) * 31) + Integer.hashCode(this.modeValue)) * 31) + this.modeName.hashCode();
    }

    public final void setKey(@NotNull EcologyModeType ecologyModeType) {
        Intrinsics.checkNotNullParameter(ecologyModeType, "<set-?>");
        this.key = ecologyModeType;
    }

    public final void setMode(int i2) {
        this.mode = i2;
    }

    public final void setModeName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.modeName = str;
    }

    public final void setModeValue(int i2) {
        this.modeValue = i2;
    }

    @NotNull
    public String toString() {
        return "EcologyMode(key=" + this.key + ", mode=" + this.mode + ", modeValue=" + this.modeValue + ", modeName=" + this.modeName + ")";
    }

    public EcologyMode(@NotNull EcologyModeType key, int i2, int i3, @NotNull String modeName) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(modeName, "modeName");
        this.key = key;
        this.mode = i2;
        this.modeValue = i3;
        this.modeName = modeName;
    }

    public /* synthetic */ EcologyMode(EcologyModeType ecologyModeType, int i2, int i3, String str, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? EcologyModeType.GEAR : ecologyModeType, (i5 & 2) != 0 ? 0 : i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? "" : str);
    }
}