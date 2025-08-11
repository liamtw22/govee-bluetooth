package com.govee.base_h71xx.sensorGms.bean;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class CalibrationInfo {

    /* renamed from: a, reason: collision with root package name */
    private boolean f77849a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f77850b;

    /* renamed from: c, reason: collision with root package name */
    private int f77851c;

    public CalibrationInfo(boolean z2, boolean z5, int i2) {
        this.f77849a = z2;
        this.f77850b = z5;
        this.f77851c = i2;
    }

    public static /* synthetic */ CalibrationInfo copy$default(CalibrationInfo calibrationInfo, boolean z2, boolean z5, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = calibrationInfo.f77849a;
        }
        if ((i3 & 2) != 0) {
            z5 = calibrationInfo.f77850b;
        }
        if ((i3 & 4) != 0) {
            i2 = calibrationInfo.f77851c;
        }
        return calibrationInfo.d(z2, z5, i2);
    }

    public final boolean a() {
        return this.f77849a;
    }

    public final boolean b() {
        return this.f77850b;
    }

    public final int c() {
        return this.f77851c;
    }

    @NotNull
    public final CalibrationInfo d(boolean z2, boolean z5, int i2) {
        return new CalibrationInfo(z2, z5, i2);
    }

    public final int e() {
        return this.f77851c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CalibrationInfo)) {
            return false;
        }
        CalibrationInfo calibrationInfo = (CalibrationInfo) obj;
        return this.f77849a == calibrationInfo.f77849a && this.f77850b == calibrationInfo.f77850b && this.f77851c == calibrationInfo.f77851c;
    }

    public final boolean f() {
        return this.f77849a;
    }

    public final boolean g() {
        return this.f77850b;
    }

    public final void h(int i2) {
        this.f77851c = i2;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.f77849a) * 31) + Boolean.hashCode(this.f77850b)) * 31) + Integer.hashCode(this.f77851c);
    }

    public final void i(boolean z2) {
        this.f77849a = z2;
    }

    public final void j(boolean z2) {
        this.f77850b = z2;
    }

    @NotNull
    public String toString() {
        return "CalibrationInfo(isSensor=" + this.f77849a + ", isTemp=" + this.f77850b + ", calibrationValue=" + this.f77851c + ")";
    }
}