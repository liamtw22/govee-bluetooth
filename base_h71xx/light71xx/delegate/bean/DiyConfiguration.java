package com.govee.base_h71xx.light71xx.delegate.bean;

import androidx.annotation.Keep;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class DiyConfiguration {
    private boolean bgSupportNoColor;
    private int maxColorCount;

    @NotNull
    private Map<Integer, Integer> maxColorCountMap;
    private int maxSpeed;
    private int minSpeed;

    public DiyConfiguration() {
        this(0, 0, 0, false, null, 31, null);
    }

    public static /* synthetic */ DiyConfiguration copy$default(DiyConfiguration diyConfiguration, int i2, int i3, int i5, boolean z2, Map map, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i2 = diyConfiguration.maxColorCount;
        }
        if ((i6 & 2) != 0) {
            i3 = diyConfiguration.minSpeed;
        }
        if ((i6 & 4) != 0) {
            i5 = diyConfiguration.maxSpeed;
        }
        if ((i6 & 8) != 0) {
            z2 = diyConfiguration.bgSupportNoColor;
        }
        if ((i6 & 16) != 0) {
            map = diyConfiguration.maxColorCountMap;
        }
        Map map2 = map;
        int i7 = i5;
        return diyConfiguration.copy(i2, i3, i7, z2, map2);
    }

    public final int component1() {
        return this.maxColorCount;
    }

    public final int component2() {
        return this.minSpeed;
    }

    public final int component3() {
        return this.maxSpeed;
    }

    public final boolean component4() {
        return this.bgSupportNoColor;
    }

    @NotNull
    public final Map<Integer, Integer> component5() {
        return this.maxColorCountMap;
    }

    @NotNull
    public final DiyConfiguration copy(int i2, int i3, int i5, boolean z2, @NotNull Map<Integer, Integer> maxColorCountMap) {
        Intrinsics.checkNotNullParameter(maxColorCountMap, "maxColorCountMap");
        return new DiyConfiguration(i2, i3, i5, z2, maxColorCountMap);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DiyConfiguration)) {
            return false;
        }
        DiyConfiguration diyConfiguration = (DiyConfiguration) obj;
        return this.maxColorCount == diyConfiguration.maxColorCount && this.minSpeed == diyConfiguration.minSpeed && this.maxSpeed == diyConfiguration.maxSpeed && this.bgSupportNoColor == diyConfiguration.bgSupportNoColor && Intrinsics.areEqual(this.maxColorCountMap, diyConfiguration.maxColorCountMap);
    }

    public final boolean getBgSupportNoColor() {
        return this.bgSupportNoColor;
    }

    public final int getMaxColorCount() {
        return this.maxColorCount;
    }

    @NotNull
    public final Map<Integer, Integer> getMaxColorCountMap() {
        return this.maxColorCountMap;
    }

    public final int getMaxSpeed() {
        return this.maxSpeed;
    }

    public final int getMinSpeed() {
        return this.minSpeed;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.maxColorCount) * 31) + Integer.hashCode(this.minSpeed)) * 31) + Integer.hashCode(this.maxSpeed)) * 31) + Boolean.hashCode(this.bgSupportNoColor)) * 31) + this.maxColorCountMap.hashCode();
    }

    public final void setBgSupportNoColor(boolean z2) {
        this.bgSupportNoColor = z2;
    }

    public final void setMaxColorCount(int i2) {
        this.maxColorCount = i2;
    }

    public final void setMaxColorCountMap(@NotNull Map<Integer, Integer> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.maxColorCountMap = map;
    }

    public final void setMaxSpeed(int i2) {
        this.maxSpeed = i2;
    }

    public final void setMinSpeed(int i2) {
        this.minSpeed = i2;
    }

    @NotNull
    public String toString() {
        return "DiyConfiguration(maxColorCount=" + this.maxColorCount + ", minSpeed=" + this.minSpeed + ", maxSpeed=" + this.maxSpeed + ", bgSupportNoColor=" + this.bgSupportNoColor + ", maxColorCountMap=" + this.maxColorCountMap + ")";
    }

    public DiyConfiguration(int i2, int i3, int i5, boolean z2, @NotNull Map<Integer, Integer> maxColorCountMap) {
        Intrinsics.checkNotNullParameter(maxColorCountMap, "maxColorCountMap");
        this.maxColorCount = i2;
        this.minSpeed = i3;
        this.maxSpeed = i5;
        this.bgSupportNoColor = z2;
        this.maxColorCountMap = maxColorCountMap;
    }

    public /* synthetic */ DiyConfiguration(int i2, int i3, int i5, boolean z2, Map map, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? 8 : i2, (i6 & 2) != 0 ? 1 : i3, (i6 & 4) != 0 ? 100 : i5, (i6 & 8) != 0 ? true : z2, (i6 & 16) != 0 ? new LinkedHashMap() : map);
    }
}