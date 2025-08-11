package com.govee.base_h71xx.light71xx.delegate.bean;

import androidx.annotation.Keep;
import com.govee.ui.R;
import com.ihoment.base2app.util.ResUtil;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class LightColor {
    private int color;

    public LightColor() {
        this(0, 1, null);
    }

    public static /* synthetic */ LightColor copy$default(LightColor lightColor, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = lightColor.color;
        }
        return lightColor.copy(i2);
    }

    public final int component1() {
        return this.color;
    }

    @NotNull
    public final LightColor copy(int i2) {
        return new LightColor(i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LightColor) && this.color == ((LightColor) obj).color;
    }

    public final int getColor() {
        return this.color;
    }

    public int hashCode() {
        return Integer.hashCode(this.color);
    }

    public final void setColor(int i2) {
        this.color = i2;
    }

    @NotNull
    public String toString() {
        return "LightColor(color=" + this.color + ")";
    }

    public LightColor(int i2) {
        this.color = i2;
    }

    public /* synthetic */ LightColor(int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? ResUtil.getColor(R.color.red) : i2);
    }
}