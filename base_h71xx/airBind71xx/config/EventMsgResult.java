package com.govee.base_h71xx.airBind71xx.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes8.dex */
public final class EventMsgResult {

    /* renamed from: a, reason: collision with root package name */
    private boolean f75965a;

    /* renamed from: b, reason: collision with root package name */
    @Nullable
    private String f75966b;

    public EventMsgResult() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ EventMsgResult copy$default(EventMsgResult eventMsgResult, boolean z2, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = eventMsgResult.f75965a;
        }
        if ((i2 & 2) != 0) {
            str = eventMsgResult.f75966b;
        }
        return eventMsgResult.c(z2, str);
    }

    public final boolean a() {
        return this.f75965a;
    }

    @Nullable
    public final String b() {
        return this.f75966b;
    }

    @NotNull
    public final EventMsgResult c(boolean z2, @Nullable String str) {
        return new EventMsgResult(z2, str);
    }

    @Nullable
    public final String d() {
        return this.f75966b;
    }

    public final boolean e() {
        return this.f75965a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EventMsgResult)) {
            return false;
        }
        EventMsgResult eventMsgResult = (EventMsgResult) obj;
        return this.f75965a == eventMsgResult.f75965a && Intrinsics.areEqual(this.f75966b, eventMsgResult.f75966b);
    }

    public final void f(@Nullable String str) {
        this.f75966b = str;
    }

    public final void g(boolean z2) {
        this.f75965a = z2;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.f75965a) * 31;
        String str = this.f75966b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "EventMsgResult(result=" + this.f75965a + ", msg=" + this.f75966b + ")";
    }

    public EventMsgResult(boolean z2, @Nullable String str) {
        this.f75965a = z2;
        this.f75966b = str;
    }

    public /* synthetic */ EventMsgResult(boolean z2, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z2, (i2 & 2) != 0 ? "" : str);
    }
}