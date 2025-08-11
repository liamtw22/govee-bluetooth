package com.govee.base_h71xx.sku_base.chart.bean;

import androidx.annotation.ColorRes;
import androidx.annotation.Keep;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class ChartModeBean {
    private int colorResId;
    private int modeValue;

    @NotNull
    private String name;

    public ChartModeBean(@NotNull String name, @ColorRes int i2, int i3) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.colorResId = i2;
        this.modeValue = i3;
    }

    public static /* synthetic */ ChartModeBean copy$default(ChartModeBean chartModeBean, String str, int i2, int i3, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = chartModeBean.name;
        }
        if ((i5 & 2) != 0) {
            i2 = chartModeBean.colorResId;
        }
        if ((i5 & 4) != 0) {
            i3 = chartModeBean.modeValue;
        }
        return chartModeBean.copy(str, i2, i3);
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    public final int component2() {
        return this.colorResId;
    }

    public final int component3() {
        return this.modeValue;
    }

    @NotNull
    public final ChartModeBean copy(@NotNull String name, @ColorRes int i2, int i3) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new ChartModeBean(name, i2, i3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChartModeBean)) {
            return false;
        }
        ChartModeBean chartModeBean = (ChartModeBean) obj;
        return Intrinsics.areEqual(this.name, chartModeBean.name) && this.colorResId == chartModeBean.colorResId && this.modeValue == chartModeBean.modeValue;
    }

    public final int getColorResId() {
        return this.colorResId;
    }

    public final int getModeValue() {
        return this.modeValue;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + Integer.hashCode(this.colorResId)) * 31) + Integer.hashCode(this.modeValue);
    }

    public final void setColorResId(int i2) {
        this.colorResId = i2;
    }

    public final void setModeValue(int i2) {
        this.modeValue = i2;
    }

    public final void setName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    @NotNull
    public String toString() {
        return "ChartModeBean(name=" + this.name + ", colorResId=" + this.colorResId + ", modeValue=" + this.modeValue + ")";
    }

    public /* synthetic */ ChartModeBean(String str, int i2, int i3, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, (i5 & 4) != 0 ? -1 : i3);
    }
}