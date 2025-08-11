package com.govee.base_h71xx.base.adapter;

import androidx.annotation.DrawableRes;
import androidx.annotation.Keep;
import androidx.annotation.StringRes;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class ModeData {
    private int content;
    private int img;
    private boolean isClick;
    private final int mode;

    public ModeData(int i2, @StringRes int i3, @DrawableRes int i5, boolean z2) {
        this.mode = i2;
        this.content = i3;
        this.img = i5;
        this.isClick = z2;
    }

    public static /* synthetic */ ModeData copy$default(ModeData modeData, int i2, int i3, int i5, boolean z2, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i2 = modeData.mode;
        }
        if ((i6 & 2) != 0) {
            i3 = modeData.content;
        }
        if ((i6 & 4) != 0) {
            i5 = modeData.img;
        }
        if ((i6 & 8) != 0) {
            z2 = modeData.isClick;
        }
        return modeData.copy(i2, i3, i5, z2);
    }

    public final int component1() {
        return this.mode;
    }

    public final int component2() {
        return this.content;
    }

    public final int component3() {
        return this.img;
    }

    public final boolean component4() {
        return this.isClick;
    }

    @NotNull
    public final ModeData copy(int i2, @StringRes int i3, @DrawableRes int i5, boolean z2) {
        return new ModeData(i2, i3, i5, z2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ModeData)) {
            return false;
        }
        ModeData modeData = (ModeData) obj;
        return this.mode == modeData.mode && this.content == modeData.content && this.img == modeData.img && this.isClick == modeData.isClick;
    }

    public final int getContent() {
        return this.content;
    }

    public final int getImg() {
        return this.img;
    }

    public final int getMode() {
        return this.mode;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.mode) * 31) + Integer.hashCode(this.content)) * 31) + Integer.hashCode(this.img)) * 31) + Boolean.hashCode(this.isClick);
    }

    public final boolean isClick() {
        return this.isClick;
    }

    public final void setClick(boolean z2) {
        this.isClick = z2;
    }

    public final void setContent(int i2) {
        this.content = i2;
    }

    public final void setImg(int i2) {
        this.img = i2;
    }

    @NotNull
    public String toString() {
        return "ModeData(mode=" + this.mode + ", content=" + this.content + ", img=" + this.img + ", isClick=" + this.isClick + ")";
    }

    public /* synthetic */ ModeData(int i2, int i3, int i5, boolean z2, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, (i6 & 2) != 0 ? -1 : i3, (i6 & 4) != 0 ? -1 : i5, (i6 & 8) != 0 ? true : z2);
    }
}