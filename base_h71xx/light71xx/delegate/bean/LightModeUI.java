package com.govee.base_h71xx.light71xx.delegate.bean;

import androidx.annotation.Keep;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class LightModeUI {

    @NotNull
    private final LightModeUIType lightModeType;

    @Nullable
    private String remindText;
    private final int selectedIcon;
    private boolean showName;
    private final int strRes;
    private final int unSelectedIcon;

    public LightModeUI(@NotNull LightModeUIType lightModeType, int i2, int i3, int i5, boolean z2, @Nullable String str) {
        Intrinsics.checkNotNullParameter(lightModeType, "lightModeType");
        this.lightModeType = lightModeType;
        this.selectedIcon = i2;
        this.unSelectedIcon = i3;
        this.strRes = i5;
        this.showName = z2;
        this.remindText = str;
    }

    public static /* synthetic */ LightModeUI copy$default(LightModeUI lightModeUI, LightModeUIType lightModeUIType, int i2, int i3, int i5, boolean z2, String str, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            lightModeUIType = lightModeUI.lightModeType;
        }
        if ((i6 & 2) != 0) {
            i2 = lightModeUI.selectedIcon;
        }
        if ((i6 & 4) != 0) {
            i3 = lightModeUI.unSelectedIcon;
        }
        if ((i6 & 8) != 0) {
            i5 = lightModeUI.strRes;
        }
        if ((i6 & 16) != 0) {
            z2 = lightModeUI.showName;
        }
        if ((i6 & 32) != 0) {
            str = lightModeUI.remindText;
        }
        boolean z5 = z2;
        String str2 = str;
        return lightModeUI.copy(lightModeUIType, i2, i3, i5, z5, str2);
    }

    @NotNull
    public final LightModeUIType component1() {
        return this.lightModeType;
    }

    public final int component2() {
        return this.selectedIcon;
    }

    public final int component3() {
        return this.unSelectedIcon;
    }

    public final int component4() {
        return this.strRes;
    }

    public final boolean component5() {
        return this.showName;
    }

    @Nullable
    public final String component6() {
        return this.remindText;
    }

    @NotNull
    public final LightModeUI copy(@NotNull LightModeUIType lightModeType, int i2, int i3, int i5, boolean z2, @Nullable String str) {
        Intrinsics.checkNotNullParameter(lightModeType, "lightModeType");
        return new LightModeUI(lightModeType, i2, i3, i5, z2, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LightModeUI)) {
            return false;
        }
        LightModeUI lightModeUI = (LightModeUI) obj;
        return this.lightModeType == lightModeUI.lightModeType && this.selectedIcon == lightModeUI.selectedIcon && this.unSelectedIcon == lightModeUI.unSelectedIcon && this.strRes == lightModeUI.strRes && this.showName == lightModeUI.showName && Intrinsics.areEqual(this.remindText, lightModeUI.remindText);
    }

    @NotNull
    public final LightModeUIType getLightModeType() {
        return this.lightModeType;
    }

    @Nullable
    public final String getRemindText() {
        return this.remindText;
    }

    public final int getSelectedIcon() {
        return this.selectedIcon;
    }

    public final boolean getShowName() {
        return this.showName;
    }

    public final int getStrRes() {
        return this.strRes;
    }

    public final int getUnSelectedIcon() {
        return this.unSelectedIcon;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.lightModeType.hashCode() * 31) + Integer.hashCode(this.selectedIcon)) * 31) + Integer.hashCode(this.unSelectedIcon)) * 31) + Integer.hashCode(this.strRes)) * 31) + Boolean.hashCode(this.showName)) * 31;
        String str = this.remindText;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final void setRemindText(@Nullable String str) {
        this.remindText = str;
    }

    public final void setShowName(boolean z2) {
        this.showName = z2;
    }

    @NotNull
    public String toString() {
        return "LightModeUI(lightModeType=" + this.lightModeType + ", selectedIcon=" + this.selectedIcon + ", unSelectedIcon=" + this.unSelectedIcon + ", strRes=" + this.strRes + ", showName=" + this.showName + ", remindText=" + this.remindText + ")";
    }

    public /* synthetic */ LightModeUI(LightModeUIType lightModeUIType, int i2, int i3, int i5, boolean z2, String str, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(lightModeUIType, i2, i3, i5, z2, (i6 & 32) != 0 ? null : str);
    }
}