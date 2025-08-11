package com.govee.base_h71xx.airBind71xx.model;

import com.govee.ctlchannel.core.SourceType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public final class BindEvent {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f75990a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f75991b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private final SourceType f75992c;

    public BindEvent(boolean z2, @NotNull String macStr, @NotNull SourceType sourceType) {
        Intrinsics.checkNotNullParameter(macStr, "macStr");
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        this.f75990a = z2;
        this.f75991b = macStr;
        this.f75992c = sourceType;
    }

    @NotNull
    public final String a() {
        return this.f75991b;
    }

    public final boolean b() {
        return this.f75990a;
    }

    @NotNull
    public final SourceType c() {
        return this.f75992c;
    }
}