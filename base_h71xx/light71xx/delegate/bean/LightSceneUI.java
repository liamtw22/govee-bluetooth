package com.govee.base_h71xx.light71xx.delegate.bean;

import androidx.annotation.DrawableRes;
import androidx.annotation.Keep;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class LightSceneUI {
    private int sceneCode;

    @NotNull
    private String sceneName;
    private final int selectIconId;
    private final int unSelectIconId;

    public LightSceneUI() {
        this(0, 0, null, 0, 15, null);
    }

    public static /* synthetic */ LightSceneUI copy$default(LightSceneUI lightSceneUI, int i2, int i3, String str, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i2 = lightSceneUI.selectIconId;
        }
        if ((i6 & 2) != 0) {
            i3 = lightSceneUI.unSelectIconId;
        }
        if ((i6 & 4) != 0) {
            str = lightSceneUI.sceneName;
        }
        if ((i6 & 8) != 0) {
            i5 = lightSceneUI.sceneCode;
        }
        return lightSceneUI.copy(i2, i3, str, i5);
    }

    public final int component1() {
        return this.selectIconId;
    }

    public final int component2() {
        return this.unSelectIconId;
    }

    @NotNull
    public final String component3() {
        return this.sceneName;
    }

    public final int component4() {
        return this.sceneCode;
    }

    @NotNull
    public final LightSceneUI copy(@DrawableRes int i2, @DrawableRes int i3, @NotNull String sceneName, int i5) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        return new LightSceneUI(i2, i3, sceneName, i5);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LightSceneUI)) {
            return false;
        }
        LightSceneUI lightSceneUI = (LightSceneUI) obj;
        return this.selectIconId == lightSceneUI.selectIconId && this.unSelectIconId == lightSceneUI.unSelectIconId && Intrinsics.areEqual(this.sceneName, lightSceneUI.sceneName) && this.sceneCode == lightSceneUI.sceneCode;
    }

    public final int getSceneCode() {
        return this.sceneCode;
    }

    @NotNull
    public final String getSceneName() {
        return this.sceneName;
    }

    public final int getSelectIconId() {
        return this.selectIconId;
    }

    public final int getUnSelectIconId() {
        return this.unSelectIconId;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.selectIconId) * 31) + Integer.hashCode(this.unSelectIconId)) * 31) + this.sceneName.hashCode()) * 31) + Integer.hashCode(this.sceneCode);
    }

    public final void setSceneCode(int i2) {
        this.sceneCode = i2;
    }

    public final void setSceneName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sceneName = str;
    }

    @NotNull
    public String toString() {
        return "LightSceneUI(selectIconId=" + this.selectIconId + ", unSelectIconId=" + this.unSelectIconId + ", sceneName=" + this.sceneName + ", sceneCode=" + this.sceneCode + ")";
    }

    public LightSceneUI(@DrawableRes int i2, @DrawableRes int i3, @NotNull String sceneName, int i5) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        this.selectIconId = i2;
        this.unSelectIconId = i3;
        this.sceneName = sceneName;
        this.sceneCode = i5;
    }

    public /* synthetic */ LightSceneUI(int i2, int i3, String str, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? -1 : i2, (i6 & 2) != 0 ? -1 : i3, (i6 & 4) != 0 ? "" : str, (i6 & 8) != 0 ? -1 : i5);
    }
}