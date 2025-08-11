package com.govee.base_h71xx.airBind71xx.model;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes8.dex */
public final class EcoStatusEvent {

    /* renamed from: a, reason: collision with root package name */
    private final int f75995a;

    public EcoStatusEvent(int i2) {
        this.f75995a = i2;
    }

    public static /* synthetic */ EcoStatusEvent copy$default(EcoStatusEvent ecoStatusEvent, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = ecoStatusEvent.f75995a;
        }
        return ecoStatusEvent.b(i2);
    }

    public final int a() {
        return this.f75995a;
    }

    @NotNull
    public final EcoStatusEvent b(int i2) {
        return new EcoStatusEvent(i2);
    }

    public final int c() {
        return this.f75995a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof EcoStatusEvent) && this.f75995a == ((EcoStatusEvent) obj).f75995a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f75995a);
    }

    @NotNull
    public String toString() {
        return "EcoStatusEvent(ecoEnable=" + this.f75995a + ")";
    }
}