package com.govee.base_h71xx.sku_base.adjust.component.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ShakeSwitchInfo {

    /* renamed from: a, reason: collision with root package name */
    private boolean f78227a;

    public ShakeSwitchInfo() {
        this(false, 1, null);
    }

    public static /* synthetic */ ShakeSwitchInfo copy$default(ShakeSwitchInfo shakeSwitchInfo, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = shakeSwitchInfo.f78227a;
        }
        return shakeSwitchInfo.b(z2);
    }

    public final boolean a() {
        return this.f78227a;
    }

    @NotNull
    public final ShakeSwitchInfo b(boolean z2) {
        return new ShakeSwitchInfo(z2);
    }

    public final boolean c() {
        return this.f78227a;
    }

    public final void d(boolean z2) {
        this.f78227a = z2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ShakeSwitchInfo) && this.f78227a == ((ShakeSwitchInfo) obj).f78227a;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f78227a);
    }

    @NotNull
    public String toString() {
        return "ShakeSwitchInfo(isEnable=" + this.f78227a + ")";
    }

    public ShakeSwitchInfo(boolean z2) {
        this.f78227a = z2;
    }

    public /* synthetic */ ShakeSwitchInfo(boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z2);
    }
}