package com.govee.base_h71xx.sku_base.adjust.component.ac.viewmodel;

import com.govee.base_h71xx.sku_base.adjust.component.bean.TimerInfoV2;
import com.govee.mvvm.base.viewmodel.BaseViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class TimerShowViewModel extends BaseViewModel {

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    private TimerInfoV2 f78202v = new TimerInfoV2(0, false, false, (byte) 0, 0, 0, (byte) 0, 0, 0, 511, null);

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    private String f78203w = "";

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private List<TimerInfoV2> f78204x = new ArrayList();

    /* renamed from: y, reason: collision with root package name */
    private boolean f78205y;

    public final void A(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f78203w = str;
    }

    @NotNull
    public final TimerInfoV2 t() {
        return this.f78202v;
    }

    public final boolean u() {
        return this.f78205y;
    }

    @NotNull
    public final List<TimerInfoV2> v() {
        return this.f78204x;
    }

    @NotNull
    public final String w() {
        return this.f78203w;
    }

    public final void x(@NotNull TimerInfoV2 timerInfoV2) {
        Intrinsics.checkNotNullParameter(timerInfoV2, "<set-?>");
        this.f78202v = timerInfoV2;
    }

    public final void y(boolean z2) {
        this.f78205y = z2;
    }

    public final void z(@NotNull List<TimerInfoV2> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.f78204x = list;
    }
}