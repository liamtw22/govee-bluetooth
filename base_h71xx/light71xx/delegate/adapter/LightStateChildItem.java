package com.govee.base_h71xx.light71xx.delegate.adapter;

import androidx.annotation.Keep;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.govee.base_h71xx.light71xx.delegate.bean.LightRunStateInfo;
import com.govee.base_h71xx.light71xx.delegate.bean.LightState;
import com.govee.base_h71xx.light71xx.delegate.bean.LightStateUIType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class LightStateChildItem implements MultiItemEntity {
    private final int itemType;

    @NotNull
    private LightState lightStateBean;
    private int padding;

    @NotNull
    private LightRunStateInfo stateInfo;
    private float textSize;

    public LightStateChildItem(@NotNull LightRunStateInfo stateInfo, @NotNull LightState lightStateBean) {
        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
        Intrinsics.checkNotNullParameter(lightStateBean, "lightStateBean");
        this.stateInfo = stateInfo;
        this.lightStateBean = lightStateBean;
        this.padding = 9;
        this.textSize = 14.0f;
        this.itemType = 2;
    }

    public static /* synthetic */ LightStateChildItem copy$default(LightStateChildItem lightStateChildItem, LightRunStateInfo lightRunStateInfo, LightState lightState, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            lightRunStateInfo = lightStateChildItem.stateInfo;
        }
        if ((i2 & 2) != 0) {
            lightState = lightStateChildItem.lightStateBean;
        }
        return lightStateChildItem.copy(lightRunStateInfo, lightState);
    }

    @NotNull
    public final LightRunStateInfo component1() {
        return this.stateInfo;
    }

    @NotNull
    public final LightState component2() {
        return this.lightStateBean;
    }

    @NotNull
    public final LightStateChildItem copy(@NotNull LightRunStateInfo stateInfo, @NotNull LightState lightStateBean) {
        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
        Intrinsics.checkNotNullParameter(lightStateBean, "lightStateBean");
        return new LightStateChildItem(stateInfo, lightStateBean);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LightStateChildItem)) {
            return false;
        }
        LightStateChildItem lightStateChildItem = (LightStateChildItem) obj;
        return Intrinsics.areEqual(this.stateInfo, lightStateChildItem.stateInfo) && Intrinsics.areEqual(this.lightStateBean, lightStateChildItem.lightStateBean);
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return this.itemType;
    }

    @NotNull
    public final LightState getLightStateBean() {
        return this.lightStateBean;
    }

    public final int getPadding() {
        return this.padding;
    }

    @NotNull
    public final LightRunStateInfo getStateInfo() {
        return this.stateInfo;
    }

    public final float getTextSize() {
        return this.textSize;
    }

    public int hashCode() {
        return (this.stateInfo.hashCode() * 31) + this.lightStateBean.hashCode();
    }

    public final void setLightStateBean(@NotNull LightState lightState) {
        Intrinsics.checkNotNullParameter(lightState, "<set-?>");
        this.lightStateBean = lightState;
    }

    public final void setPadding(int i2) {
        this.padding = i2;
    }

    public final void setStateInfo(@NotNull LightRunStateInfo lightRunStateInfo) {
        Intrinsics.checkNotNullParameter(lightRunStateInfo, "<set-?>");
        this.stateInfo = lightRunStateInfo;
    }

    public final void setTextSize(float f) {
        this.textSize = f;
    }

    @NotNull
    public String toString() {
        return "LightStateChildItem(stateInfo=" + this.stateInfo + ", lightStateBean=" + this.lightStateBean + ")";
    }

    public /* synthetic */ LightStateChildItem(LightRunStateInfo lightRunStateInfo, LightState lightState, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            lightState = new LightState(lightRunStateInfo.getProtocolCode(), LightStateUIType.UN_KNOWN, null, null, null, 28, null);
        }
        this(lightRunStateInfo, lightState);
    }
}