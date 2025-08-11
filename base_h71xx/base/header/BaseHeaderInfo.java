package com.govee.base_h71xx.base.header;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public class BaseHeaderInfo {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final Companion f76508d = new Companion(null);

    /* renamed from: e, reason: collision with root package name */
    public static final int f76509e = 3;
    public static final int f = 2;

    /* renamed from: g, reason: collision with root package name */
    public static final int f76510g = 1;

    /* renamed from: h, reason: collision with root package name */
    public static final int f76511h = 0;

    /* renamed from: i, reason: collision with root package name */
    public static final int f76512i = 1;

    /* renamed from: j, reason: collision with root package name */
    public static final int f76513j = 2;

    /* renamed from: a, reason: collision with root package name */
    private int f76514a;

    /* renamed from: b, reason: collision with root package name */
    private int f76515b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private String f76516c;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public BaseHeaderInfo() {
        this(0, 0, null, 7, null);
    }

    @NotNull
    public final String a() {
        return this.f76516c;
    }

    public final int b() {
        return this.f76515b;
    }

    public final int c() {
        return this.f76514a;
    }

    public final void d(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f76516c = str;
    }

    public final void e(int i2) {
        this.f76515b = i2;
    }

    public final void f(int i2) {
        this.f76514a = i2;
    }

    public BaseHeaderInfo(int i2, int i3, @NotNull String devName) {
        Intrinsics.checkNotNullParameter(devName, "devName");
        this.f76514a = i2;
        this.f76515b = i3;
        this.f76516c = devName;
    }

    public /* synthetic */ BaseHeaderInfo(int i2, int i3, String str, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 1 : i2, (i5 & 2) != 0 ? 0 : i3, (i5 & 4) != 0 ? "" : str);
    }
}