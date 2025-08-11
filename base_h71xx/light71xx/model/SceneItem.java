package com.govee.base_h71xx.light71xx.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class SceneItem {

    /* renamed from: a, reason: collision with root package name */
    private final int f77604a;

    /* renamed from: b, reason: collision with root package name */
    private final int f77605b;

    /* renamed from: c, reason: collision with root package name */
    private final int f77606c;

    /* renamed from: d, reason: collision with root package name */
    private final int f77607d;

    public SceneItem(int i2, int i3, int i5, int i6) {
        this.f77604a = i2;
        this.f77605b = i3;
        this.f77606c = i5;
        this.f77607d = i6;
    }

    public static /* synthetic */ SceneItem copy$default(SceneItem sceneItem, int i2, int i3, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i2 = sceneItem.f77604a;
        }
        if ((i7 & 2) != 0) {
            i3 = sceneItem.f77605b;
        }
        if ((i7 & 4) != 0) {
            i5 = sceneItem.f77606c;
        }
        if ((i7 & 8) != 0) {
            i6 = sceneItem.f77607d;
        }
        return sceneItem.e(i2, i3, i5, i6);
    }

    public final int a() {
        return this.f77604a;
    }

    public final int b() {
        return this.f77605b;
    }

    public final int c() {
        return this.f77606c;
    }

    public final int d() {
        return this.f77607d;
    }

    @NotNull
    public final SceneItem e(int i2, int i3, int i5, int i6) {
        return new SceneItem(i2, i3, i5, i6);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(SceneItem.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.govee.base_h71xx.light71xx.model.SceneItem");
        return this.f77607d == ((SceneItem) obj).f77607d;
    }

    public final int f() {
        return this.f77606c;
    }

    public final int g() {
        return this.f77607d;
    }

    public final int h() {
        return this.f77604a;
    }

    public int hashCode() {
        return this.f77607d;
    }

    public final int i() {
        return this.f77605b;
    }

    @NotNull
    public String toString() {
        return "SceneItem(selectIconId=" + this.f77604a + ", unSelectIconId=" + this.f77605b + ", labelResId=" + this.f77606c + ", sceneValue=" + this.f77607d + ")";
    }
}