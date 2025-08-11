package com.govee.base_h71xx.light71xx.delegate.bean;

import androidx.annotation.Keep;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class LightState {

    @NotNull
    private LightColor lightColor;

    @NotNull
    private LightDiy lightDiy;

    @NotNull
    private LightStateUIType lightMode;

    @NotNull
    private LightScene lightScene;
    private int runState;

    public LightState(int i2, @NotNull LightStateUIType lightMode, @NotNull LightColor lightColor, @NotNull LightScene lightScene, @NotNull LightDiy lightDiy) {
        Intrinsics.checkNotNullParameter(lightMode, "lightMode");
        Intrinsics.checkNotNullParameter(lightColor, "lightColor");
        Intrinsics.checkNotNullParameter(lightScene, "lightScene");
        Intrinsics.checkNotNullParameter(lightDiy, "lightDiy");
        this.runState = i2;
        this.lightMode = lightMode;
        this.lightColor = lightColor;
        this.lightScene = lightScene;
        this.lightDiy = lightDiy;
    }

    public static /* synthetic */ LightState copy$default(LightState lightState, int i2, LightStateUIType lightStateUIType, LightColor lightColor, LightScene lightScene, LightDiy lightDiy, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = lightState.runState;
        }
        if ((i3 & 2) != 0) {
            lightStateUIType = lightState.lightMode;
        }
        if ((i3 & 4) != 0) {
            lightColor = lightState.lightColor;
        }
        if ((i3 & 8) != 0) {
            lightScene = lightState.lightScene;
        }
        if ((i3 & 16) != 0) {
            lightDiy = lightState.lightDiy;
        }
        LightDiy lightDiy2 = lightDiy;
        LightColor lightColor2 = lightColor;
        return lightState.copy(i2, lightStateUIType, lightColor2, lightScene, lightDiy2);
    }

    public final int component1() {
        return this.runState;
    }

    @NotNull
    public final LightStateUIType component2() {
        return this.lightMode;
    }

    @NotNull
    public final LightColor component3() {
        return this.lightColor;
    }

    @NotNull
    public final LightScene component4() {
        return this.lightScene;
    }

    @NotNull
    public final LightDiy component5() {
        return this.lightDiy;
    }

    @NotNull
    public final LightState copy(int i2, @NotNull LightStateUIType lightMode, @NotNull LightColor lightColor, @NotNull LightScene lightScene, @NotNull LightDiy lightDiy) {
        Intrinsics.checkNotNullParameter(lightMode, "lightMode");
        Intrinsics.checkNotNullParameter(lightColor, "lightColor");
        Intrinsics.checkNotNullParameter(lightScene, "lightScene");
        Intrinsics.checkNotNullParameter(lightDiy, "lightDiy");
        return new LightState(i2, lightMode, lightColor, lightScene, lightDiy);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LightState)) {
            return false;
        }
        LightState lightState = (LightState) obj;
        return this.runState == lightState.runState && this.lightMode == lightState.lightMode && Intrinsics.areEqual(this.lightColor, lightState.lightColor) && Intrinsics.areEqual(this.lightScene, lightState.lightScene) && Intrinsics.areEqual(this.lightDiy, lightState.lightDiy);
    }

    @NotNull
    public final LightColor getLightColor() {
        return this.lightColor;
    }

    @NotNull
    public final LightDiy getLightDiy() {
        return this.lightDiy;
    }

    @NotNull
    public final LightStateUIType getLightMode() {
        return this.lightMode;
    }

    @NotNull
    public final LightScene getLightScene() {
        return this.lightScene;
    }

    public final int getRunState() {
        return this.runState;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.runState) * 31) + this.lightMode.hashCode()) * 31) + this.lightColor.hashCode()) * 31) + this.lightScene.hashCode()) * 31) + this.lightDiy.hashCode();
    }

    public final void setLightColor(@NotNull LightColor lightColor) {
        Intrinsics.checkNotNullParameter(lightColor, "<set-?>");
        this.lightColor = lightColor;
    }

    public final void setLightDiy(@NotNull LightDiy lightDiy) {
        Intrinsics.checkNotNullParameter(lightDiy, "<set-?>");
        this.lightDiy = lightDiy;
    }

    public final void setLightMode(@NotNull LightStateUIType lightStateUIType) {
        Intrinsics.checkNotNullParameter(lightStateUIType, "<set-?>");
        this.lightMode = lightStateUIType;
    }

    public final void setLightScene(@NotNull LightScene lightScene) {
        Intrinsics.checkNotNullParameter(lightScene, "<set-?>");
        this.lightScene = lightScene;
    }

    public final void setRunState(int i2) {
        this.runState = i2;
    }

    @NotNull
    public String toString() {
        return "LightState(runState=" + this.runState + ", lightMode=" + this.lightMode + ", lightColor=" + this.lightColor + ", lightScene=" + this.lightScene + ", lightDiy=" + this.lightDiy + ")";
    }

    public /* synthetic */ LightState(int i2, LightStateUIType lightStateUIType, LightColor lightColor, LightScene lightScene, LightDiy lightDiy, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, lightStateUIType, (i3 & 4) != 0 ? new LightColor(0, 1, null) : lightColor, (i3 & 8) != 0 ? new LightScene(0, null, 3, null) : lightScene, (i3 & 16) != 0 ? new LightDiy(0, null, 0, 7, null) : lightDiy);
    }
}