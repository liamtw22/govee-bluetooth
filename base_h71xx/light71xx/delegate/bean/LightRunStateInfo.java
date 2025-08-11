package com.govee.base_h71xx.light71xx.delegate.bean;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class LightRunStateInfo {
    private int protocolCode;

    @NotNull
    private String stateName;

    public LightRunStateInfo(int i2, @NotNull String stateName) {
        Intrinsics.checkNotNullParameter(stateName, "stateName");
        this.protocolCode = i2;
        this.stateName = stateName;
    }

    public static /* synthetic */ LightRunStateInfo copy$default(LightRunStateInfo lightRunStateInfo, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = lightRunStateInfo.protocolCode;
        }
        if ((i3 & 2) != 0) {
            str = lightRunStateInfo.stateName;
        }
        return lightRunStateInfo.copy(i2, str);
    }

    public final int component1() {
        return this.protocolCode;
    }

    @NotNull
    public final String component2() {
        return this.stateName;
    }

    @NotNull
    public final LightRunStateInfo copy(int i2, @NotNull String stateName) {
        Intrinsics.checkNotNullParameter(stateName, "stateName");
        return new LightRunStateInfo(i2, stateName);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LightRunStateInfo)) {
            return false;
        }
        LightRunStateInfo lightRunStateInfo = (LightRunStateInfo) obj;
        return this.protocolCode == lightRunStateInfo.protocolCode && Intrinsics.areEqual(this.stateName, lightRunStateInfo.stateName);
    }

    public final int getProtocolCode() {
        return this.protocolCode;
    }

    @NotNull
    public final String getStateName() {
        return this.stateName;
    }

    public int hashCode() {
        return (Integer.hashCode(this.protocolCode) * 31) + this.stateName.hashCode();
    }

    public final void setProtocolCode(int i2) {
        this.protocolCode = i2;
    }

    public final void setStateName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.stateName = str;
    }

    @NotNull
    public String toString() {
        return "LightRunStateInfo(protocolCode=" + this.protocolCode + ", stateName=" + this.stateName + ")";
    }
}