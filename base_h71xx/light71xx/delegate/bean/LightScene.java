package com.govee.base_h71xx.light71xx.delegate.bean;

import androidx.annotation.Keep;
import com.govee.base2light.ble.scenes.CategoryV1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class LightScene {

    @Nullable
    private CategoryV1.SceneV1 scene;
    private int sceneCode;

    public LightScene() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ LightScene copy$default(LightScene lightScene, int i2, CategoryV1.SceneV1 sceneV1, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = lightScene.sceneCode;
        }
        if ((i3 & 2) != 0) {
            sceneV1 = lightScene.scene;
        }
        return lightScene.copy(i2, sceneV1);
    }

    public final int component1() {
        return this.sceneCode;
    }

    @Nullable
    public final CategoryV1.SceneV1 component2() {
        return this.scene;
    }

    @NotNull
    public final LightScene copy(int i2, @Nullable CategoryV1.SceneV1 sceneV1) {
        return new LightScene(i2, sceneV1);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LightScene)) {
            return false;
        }
        LightScene lightScene = (LightScene) obj;
        return this.sceneCode == lightScene.sceneCode && Intrinsics.areEqual(this.scene, lightScene.scene);
    }

    @Nullable
    public final CategoryV1.SceneV1 getScene() {
        return this.scene;
    }

    public final int getSceneCode() {
        return this.sceneCode;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.sceneCode) * 31;
        CategoryV1.SceneV1 sceneV1 = this.scene;
        return iHashCode + (sceneV1 == null ? 0 : sceneV1.hashCode());
    }

    public final void setScene(@Nullable CategoryV1.SceneV1 sceneV1) {
        this.scene = sceneV1;
    }

    public final void setSceneCode(int i2) {
        this.sceneCode = i2;
    }

    @NotNull
    public String toString() {
        return "LightScene(sceneCode=" + this.sceneCode + ", scene=" + this.scene + ")";
    }

    public LightScene(int i2, @Nullable CategoryV1.SceneV1 sceneV1) {
        this.sceneCode = i2;
        this.scene = sceneV1;
    }

    public /* synthetic */ LightScene(int i2, CategoryV1.SceneV1 sceneV1, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? -1 : i2, (i3 & 2) != 0 ? null : sceneV1);
    }
}