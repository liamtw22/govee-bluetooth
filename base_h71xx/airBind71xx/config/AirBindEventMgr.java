package com.govee.base_h71xx.airBind71xx.config;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.ihoment.base2app.util.SingletonHolder2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes8.dex */
public final class AirBindEventMgr implements LifecycleEventObserver {

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public static final Companion f75958x = new Companion(null);

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private final String f75959c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private final String f75960d;

    @Nullable
    private Function1<? super ResponseSupportDevice.Device, Unit> f;

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    private Function1<? super String, Unit> f75961g;

    /* renamed from: p, reason: collision with root package name */
    @Nullable
    private Function1<? super EventMsgResult, Unit> f75962p;

    /* renamed from: v, reason: collision with root package name */
    @Nullable
    private Function1<? super EventMsgResult, Unit> f75963v;

    /* renamed from: w, reason: collision with root package name */
    @Nullable
    private Function1<? super Boolean, Unit> f75964w;

    public static final class Companion extends SingletonHolder2<AirBindEventMgr, String, String> {

        /* renamed from: com.govee.base_h71xx.airBind71xx.config.AirBindEventMgr$Companion$1, reason: invalid class name */
        /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<String, String, AirBindEventMgr> {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            AnonymousClass1() {
                super(2, AirBindEventMgr.class, "<init>", "<init>(Ljava/lang/String;Ljava/lang/String;)V", 0);
            }

            @Override // kotlin.jvm.functions.Function2
            public final AirBindEventMgr invoke(String p02, String p1) {
                Intrinsics.checkNotNullParameter(p02, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                return new AirBindEventMgr(p02, p1, null);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super(AnonymousClass1.INSTANCE);
        }
    }

    public /* synthetic */ AirBindEventMgr(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    private final void a() {
        this.f = null;
        this.f75961g = null;
        this.f75962p = null;
        this.f75963v = null;
        this.f75964w = null;
    }

    public final void b(@NotNull ResponseSupportDevice.Device deviceBind) {
        Intrinsics.checkNotNullParameter(deviceBind, "deviceBind");
        Function1<? super ResponseSupportDevice.Device, Unit> function1 = this.f;
        if (function1 != null) {
            function1.invoke(deviceBind);
        }
    }

    public final void c(@NotNull String bleAddress) {
        Intrinsics.checkNotNullParameter(bleAddress, "bleAddress");
        Function1<? super String, Unit> function1 = this.f75961g;
        if (function1 != null) {
            function1.invoke(bleAddress);
        }
    }

    @NotNull
    public final String d() {
        return this.f75960d;
    }

    @NotNull
    public final String e() {
        return this.f75959c;
    }

    @Nullable
    public final Function1<Boolean, Unit> f() {
        return this.f75964w;
    }

    @Nullable
    public final Function1<EventMsgResult, Unit> g() {
        return this.f75962p;
    }

    @Nullable
    public final Function1<ResponseSupportDevice.Device, Unit> h() {
        return this.f;
    }

    @Nullable
    public final Function1<String, Unit> i() {
        return this.f75961g;
    }

    @Nullable
    public final Function1<EventMsgResult, Unit> j() {
        return this.f75963v;
    }

    public final void k(boolean z2, @Nullable String str) {
        EventMsgResult eventMsgResult = new EventMsgResult(z2, str);
        Function1<? super EventMsgResult, Unit> function1 = this.f75962p;
        if (function1 != null) {
            function1.invoke(eventMsgResult);
        }
    }

    public final void l() {
        Function1<? super Boolean, Unit> function1 = this.f75964w;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
    }

    public final void m(boolean z2, @Nullable String str) {
        EventMsgResult eventMsgResult = new EventMsgResult(z2, str);
        Function1<? super EventMsgResult, Unit> function1 = this.f75963v;
        if (function1 != null) {
            function1.invoke(eventMsgResult);
        }
    }

    public final void n(@Nullable Function1<? super Boolean, Unit> function1) {
        this.f75964w = function1;
    }

    public final void o(@Nullable Function1<? super EventMsgResult, Unit> function1) {
        this.f75962p = function1;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(@NotNull LifecycleOwner source, @NotNull Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_DESTROY) {
            a();
        }
    }

    public final void p(@Nullable Function1<? super ResponseSupportDevice.Device, Unit> function1) {
        this.f = function1;
    }

    public final void q(@Nullable Function1<? super String, Unit> function1) {
        this.f75961g = function1;
    }

    public final void r(@Nullable Function1<? super EventMsgResult, Unit> function1) {
        this.f75963v = function1;
    }

    private AirBindEventMgr(String str, String str2) {
        this.f75959c = str;
        this.f75960d = str2;
    }
}