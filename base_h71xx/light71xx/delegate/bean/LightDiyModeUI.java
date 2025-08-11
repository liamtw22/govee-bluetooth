package com.govee.base_h71xx.light71xx.delegate.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class LightDiyModeUI {

    /* renamed from: a, reason: collision with root package name */
    private int f77440a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    private String f77441b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private String f77442c;

    public LightDiyModeUI() {
        this(0, null, null, 7, null);
    }

    public static /* synthetic */ LightDiyModeUI copy$default(LightDiyModeUI lightDiyModeUI, int i2, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = lightDiyModeUI.f77440a;
        }
        if ((i3 & 2) != 0) {
            str = lightDiyModeUI.f77441b;
        }
        if ((i3 & 4) != 0) {
            str2 = lightDiyModeUI.f77442c;
        }
        return lightDiyModeUI.d(i2, str, str2);
    }

    public final int a() {
        return this.f77440a;
    }

    @NotNull
    public final String b() {
        return this.f77441b;
    }

    @NotNull
    public final String c() {
        return this.f77442c;
    }

    @NotNull
    public final LightDiyModeUI d(int i2, @NotNull String diyModeImg, @NotNull String diyModeName) {
        Intrinsics.checkNotNullParameter(diyModeImg, "diyModeImg");
        Intrinsics.checkNotNullParameter(diyModeName, "diyModeName");
        return new LightDiyModeUI(i2, diyModeImg, diyModeName);
    }

    public final int e() {
        return this.f77440a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LightDiyModeUI)) {
            return false;
        }
        LightDiyModeUI lightDiyModeUI = (LightDiyModeUI) obj;
        return this.f77440a == lightDiyModeUI.f77440a && Intrinsics.areEqual(this.f77441b, lightDiyModeUI.f77441b) && Intrinsics.areEqual(this.f77442c, lightDiyModeUI.f77442c);
    }

    @NotNull
    public final String f() {
        return this.f77441b;
    }

    @NotNull
    public final String g() {
        return this.f77442c;
    }

    public final void h(int i2) {
        this.f77440a = i2;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f77440a) * 31) + this.f77441b.hashCode()) * 31) + this.f77442c.hashCode();
    }

    public final void i(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f77441b = str;
    }

    public final void j(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f77442c = str;
    }

    @NotNull
    public String toString() {
        return "LightDiyModeUI(diyModeCode=" + this.f77440a + ", diyModeImg=" + this.f77441b + ", diyModeName=" + this.f77442c + ")";
    }

    public LightDiyModeUI(int i2, @NotNull String diyModeImg, @NotNull String diyModeName) {
        Intrinsics.checkNotNullParameter(diyModeImg, "diyModeImg");
        Intrinsics.checkNotNullParameter(diyModeName, "diyModeName");
        this.f77440a = i2;
        this.f77441b = diyModeImg;
        this.f77442c = diyModeName;
    }

    public /* synthetic */ LightDiyModeUI(int i2, String str, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? -1 : i2, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? "" : str2);
    }
}