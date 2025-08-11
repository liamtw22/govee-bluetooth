package com.govee.base_h71xx.sku_base.adjust.component.ac.viewmodel;

import com.govee.base_h71xx.sku_base.adjust.component.bean.TimerInfoV2;
import com.govee.mvvm.base.viewmodel.BaseViewModel;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class TimerSetViewModel extends BaseViewModel {

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    private TimerInfoV2 f78198v = new TimerInfoV2(0, false, false, (byte) 0, 0, 0, (byte) 0, 0, 0, 511, null);

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    private String f78199w = "";

    /* renamed from: x, reason: collision with root package name */
    private boolean f78200x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f78201y;

    public final void A(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f78199w = str;
    }

    @NotNull
    public final TimerInfoV2 t() {
        return this.f78198v;
    }

    public final boolean u() {
        return this.f78201y;
    }

    @NotNull
    public final String v() {
        return this.f78199w;
    }

    public final boolean w() {
        return this.f78200x;
    }

    public final void x(@NotNull TimerInfoV2 timerInfoV2) {
        Intrinsics.checkNotNullParameter(timerInfoV2, "<set-?>");
        this.f78198v = timerInfoV2;
    }

    public final void y(boolean z2) {
        this.f78200x = z2;
    }

    public final void z(boolean z2) {
        this.f78201y = z2;
    }
}