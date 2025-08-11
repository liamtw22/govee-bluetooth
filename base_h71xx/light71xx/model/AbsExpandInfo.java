package com.govee.base_h71xx.light71xx.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public abstract class AbsExpandInfo implements NotifyChangePoint {

    /* renamed from: a, reason: collision with root package name */
    @Nullable
    private String f77567a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    private LightModeInfo f77568b = new LightModeInfo(LightSubMode.COLOR, null, null, null, 14, null);

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private BrightnessOnOff f77569c = new BrightnessOnOff(0, 0, false, 6, null);

    /* renamed from: d, reason: collision with root package name */
    @Nullable
    private ModeDiy f77570d;

    @NotNull
    public final BrightnessOnOff a() {
        return this.f77569c;
    }

    @NotNull
    public final LightModeInfo b() {
        return this.f77568b;
    }

    @Nullable
    public final ModeDiy c() {
        return this.f77570d;
    }

    @Nullable
    public final String d() {
        return this.f77567a;
    }

    public final void e(@NotNull BrightnessOnOff value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.f77569c, value)) {
            return;
        }
        this.f77569c = value;
        onBrightnessOnOffChange(value);
    }

    public final void f(@NotNull LightModeInfo value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.f77568b, value)) {
            return;
        }
        this.f77568b = value;
        onSubModeInfoChange(value);
    }

    public final void g(@Nullable ModeDiy modeDiy) {
        if (Intrinsics.areEqual(this.f77570d, modeDiy)) {
            return;
        }
        this.f77570d = modeDiy;
        onDiyParamsChange(modeDiy);
    }

    public final void h(@Nullable String str) {
        this.f77567a = str;
    }
}