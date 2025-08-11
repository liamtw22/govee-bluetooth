package com.govee.base_h71xx.light71xx.delegate.configuration;

import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.govee.base2light.pact.BleIotInfo;
import com.govee.base2light.pact.newdetail.BaseViewDelegate;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nNightLightConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NightLightConfig.kt\ncom/govee/base_h71xx/light71xx/delegate/configuration/NightLightConfig\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,108:1\n1#2:109\n*E\n"})
/* loaded from: classes9.dex */
public final class NightLightConfig {

    /* renamed from: a, reason: collision with root package name */
    @Nullable
    private IDelegateInterceptor f77456a;

    /* renamed from: b, reason: collision with root package name */
    @Nullable
    private IDelegateInterceptor f77457b;

    /* renamed from: c, reason: collision with root package name */
    @Nullable
    private IDelegateInterceptor f77458c;

    /* renamed from: d, reason: collision with root package name */
    @Nullable
    private IDelegateInterceptor f77459d;

    /* renamed from: e, reason: collision with root package name */
    @Nullable
    private IDelegateInterceptor f77460e;

    private final void a(IDelegateInterceptor iDelegateInterceptor) {
        this.f77457b = iDelegateInterceptor;
    }

    private final void c(IDelegateInterceptor iDelegateInterceptor) {
        this.f77459d = iDelegateInterceptor;
    }

    private final void d(IDelegateInterceptor iDelegateInterceptor) {
        this.f77456a = iDelegateInterceptor;
    }

    private final void e(IDelegateInterceptor iDelegateInterceptor) {
        this.f77458c = iDelegateInterceptor;
    }

    private final void f(IDelegateInterceptor iDelegateInterceptor) {
        this.f77460e = iDelegateInterceptor;
    }

    public final void b(@NotNull NightLightParams nightLightParams) {
        Intrinsics.checkNotNullParameter(nightLightParams, "nightLightParams");
        IDelegateInterceptor iDelegateInterceptorC = nightLightParams.c();
        if (iDelegateInterceptorC != null) {
            d(iDelegateInterceptorC);
        }
        IDelegateInterceptor iDelegateInterceptorA = nightLightParams.a();
        if (iDelegateInterceptorA != null) {
            a(iDelegateInterceptorA);
        }
        IDelegateInterceptor iDelegateInterceptorD = nightLightParams.d();
        if (iDelegateInterceptorD != null) {
            e(iDelegateInterceptorD);
        }
        IDelegateInterceptor iDelegateInterceptorB = nightLightParams.b();
        if (iDelegateInterceptorB != null) {
            c(iDelegateInterceptorB);
        }
        IDelegateInterceptor iDelegateInterceptorE = nightLightParams.e();
        if (iDelegateInterceptorE != null) {
            f(iDelegateInterceptorE);
        }
    }

    @Nullable
    public final BaseViewDelegate g(@NotNull AppCompatActivity ac, @NotNull ViewGroup container, @NotNull BleIotInfo bleIotInfo) {
        Intrinsics.checkNotNullParameter(ac, "ac");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(bleIotInfo, "bleIotInfo");
        IDelegateInterceptor iDelegateInterceptor = this.f77457b;
        if (iDelegateInterceptor != null) {
            return iDelegateInterceptor.getDelegateView(ac, container, bleIotInfo);
        }
        return null;
    }

    @Nullable
    public final BaseViewDelegate h(@NotNull AppCompatActivity ac, @NotNull ViewGroup container, @NotNull BleIotInfo bleIotInfo) {
        Intrinsics.checkNotNullParameter(ac, "ac");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(bleIotInfo, "bleIotInfo");
        IDelegateInterceptor iDelegateInterceptor = this.f77459d;
        if (iDelegateInterceptor != null) {
            return iDelegateInterceptor.getDelegateView(ac, container, bleIotInfo);
        }
        return null;
    }

    @Nullable
    public final BaseViewDelegate i(@NotNull AppCompatActivity ac, @NotNull ViewGroup container, @NotNull BleIotInfo bleIotInfo) {
        Intrinsics.checkNotNullParameter(ac, "ac");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(bleIotInfo, "bleIotInfo");
        IDelegateInterceptor iDelegateInterceptor = this.f77456a;
        if (iDelegateInterceptor != null) {
            return iDelegateInterceptor.getDelegateView(ac, container, bleIotInfo);
        }
        return null;
    }

    @Nullable
    public final BaseViewDelegate j(@NotNull AppCompatActivity ac, @NotNull ViewGroup container, @NotNull BleIotInfo bleIotInfo) {
        Intrinsics.checkNotNullParameter(ac, "ac");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(bleIotInfo, "bleIotInfo");
        IDelegateInterceptor iDelegateInterceptor = this.f77458c;
        if (iDelegateInterceptor != null) {
            return iDelegateInterceptor.getDelegateView(ac, container, bleIotInfo);
        }
        return null;
    }

    @Nullable
    public final BaseViewDelegate k(@NotNull AppCompatActivity ac, @NotNull ViewGroup container, @NotNull BleIotInfo bleIotInfo) {
        Intrinsics.checkNotNullParameter(ac, "ac");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(bleIotInfo, "bleIotInfo");
        IDelegateInterceptor iDelegateInterceptor = this.f77460e;
        if (iDelegateInterceptor != null) {
            return iDelegateInterceptor.getDelegateView(ac, container, bleIotInfo);
        }
        return null;
    }
}