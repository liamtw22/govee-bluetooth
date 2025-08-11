package com.govee.base_h71xx.airBind71xx.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes8.dex */
public final class AirValueEvent {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f75987a;

    public AirValueEvent(@NotNull String airValue) {
        Intrinsics.checkNotNullParameter(airValue, "airValue");
        this.f75987a = airValue;
    }

    public static /* synthetic */ AirValueEvent copy$default(AirValueEvent airValueEvent, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = airValueEvent.f75987a;
        }
        return airValueEvent.b(str);
    }

    @NotNull
    public final String a() {
        return this.f75987a;
    }

    @NotNull
    public final AirValueEvent b(@NotNull String airValue) {
        Intrinsics.checkNotNullParameter(airValue, "airValue");
        return new AirValueEvent(airValue);
    }

    @NotNull
    public final String c() {
        return this.f75987a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AirValueEvent) && Intrinsics.areEqual(this.f75987a, ((AirValueEvent) obj).f75987a);
    }

    public int hashCode() {
        return this.f75987a.hashCode();
    }

    @NotNull
    public String toString() {
        return "AirValueEvent(airValue=" + this.f75987a + ")";
    }
}