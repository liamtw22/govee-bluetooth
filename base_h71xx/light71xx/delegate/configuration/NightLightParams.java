package com.govee.base_h71xx.light71xx.delegate.configuration;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class NightLightParams {

    /* renamed from: a, reason: collision with root package name */
    @Nullable
    private final IDelegateInterceptor f77461a;

    /* renamed from: b, reason: collision with root package name */
    @Nullable
    private IDelegateInterceptor f77462b;

    /* renamed from: c, reason: collision with root package name */
    @Nullable
    private IDelegateInterceptor f77463c;

    /* renamed from: d, reason: collision with root package name */
    @Nullable
    private IDelegateInterceptor f77464d;

    /* renamed from: e, reason: collision with root package name */
    @Nullable
    private IDelegateInterceptor f77465e;

    public static final class Build {

        /* renamed from: a, reason: collision with root package name */
        @Nullable
        private IDelegateInterceptor f77466a;

        /* renamed from: b, reason: collision with root package name */
        @Nullable
        private IDelegateInterceptor f77467b;

        /* renamed from: c, reason: collision with root package name */
        @Nullable
        private IDelegateInterceptor f77468c;

        /* renamed from: d, reason: collision with root package name */
        @Nullable
        private IDelegateInterceptor f77469d;

        /* renamed from: e, reason: collision with root package name */
        @Nullable
        private IDelegateInterceptor f77470e;

        @NotNull
        public final NightLightParams a() {
            return new NightLightParams(this, null);
        }

        @Nullable
        public final IDelegateInterceptor b() {
            return this.f77467b;
        }

        @Nullable
        public final IDelegateInterceptor c() {
            return this.f77469d;
        }

        @Nullable
        public final IDelegateInterceptor d() {
            return this.f77466a;
        }

        @Nullable
        public final IDelegateInterceptor e() {
            return this.f77468c;
        }

        @Nullable
        public final IDelegateInterceptor f() {
            return this.f77470e;
        }

        @NotNull
        public final Build g(@NotNull IDelegateInterceptor iDelegateInterceptor) {
            Intrinsics.checkNotNullParameter(iDelegateInterceptor, "iDelegateInterceptor");
            this.f77467b = iDelegateInterceptor;
            return this;
        }

        @NotNull
        public final Build h(@NotNull IDelegateInterceptor iDelegateInterceptor) {
            Intrinsics.checkNotNullParameter(iDelegateInterceptor, "iDelegateInterceptor");
            this.f77469d = iDelegateInterceptor;
            return this;
        }

        @NotNull
        public final Build i(@NotNull IDelegateInterceptor iDelegateInterceptor) {
            Intrinsics.checkNotNullParameter(iDelegateInterceptor, "iDelegateInterceptor");
            this.f77466a = iDelegateInterceptor;
            return this;
        }

        @NotNull
        public final Build j(@NotNull IDelegateInterceptor iDelegateInterceptor) {
            Intrinsics.checkNotNullParameter(iDelegateInterceptor, "iDelegateInterceptor");
            this.f77468c = iDelegateInterceptor;
            return this;
        }

        @NotNull
        public final Build k(@NotNull IDelegateInterceptor iDelegateInterceptor) {
            Intrinsics.checkNotNullParameter(iDelegateInterceptor, "iDelegateInterceptor");
            this.f77470e = iDelegateInterceptor;
            return this;
        }

        public final void l(@Nullable IDelegateInterceptor iDelegateInterceptor) {
            this.f77467b = iDelegateInterceptor;
        }

        public final void m(@Nullable IDelegateInterceptor iDelegateInterceptor) {
            this.f77469d = iDelegateInterceptor;
        }

        public final void n(@Nullable IDelegateInterceptor iDelegateInterceptor) {
            this.f77466a = iDelegateInterceptor;
        }

        public final void o(@Nullable IDelegateInterceptor iDelegateInterceptor) {
            this.f77468c = iDelegateInterceptor;
        }

        public final void p(@Nullable IDelegateInterceptor iDelegateInterceptor) {
            this.f77470e = iDelegateInterceptor;
        }
    }

    public /* synthetic */ NightLightParams(Build build, DefaultConstructorMarker defaultConstructorMarker) {
        this(build);
    }

    @Nullable
    public final IDelegateInterceptor a() {
        return this.f77462b;
    }

    @Nullable
    public final IDelegateInterceptor b() {
        return this.f77464d;
    }

    @Nullable
    public final IDelegateInterceptor c() {
        return this.f77461a;
    }

    @Nullable
    public final IDelegateInterceptor d() {
        return this.f77463c;
    }

    @Nullable
    public final IDelegateInterceptor e() {
        return this.f77465e;
    }

    private NightLightParams(Build build) {
        this.f77461a = build.d();
        this.f77462b = build.b();
        this.f77463c = build.e();
        this.f77464d = build.c();
        this.f77465e = build.f();
    }
}