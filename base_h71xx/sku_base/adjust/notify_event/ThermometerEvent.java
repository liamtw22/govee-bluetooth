package com.govee.base_h71xx.sku_base.adjust.notify_event;

import com.govee.base_h71xx.sku_base.adjust.component.bean.ThermometerInfo;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ThermometerEvent {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Companion f78368a = new Companion(null);

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void sendThermometerChange$default(Companion companion, ThermometerInfo thermometerInfo, ResponseSupportDevice.Device device, int i2, boolean z2, int i3, Object obj) {
            if ((i3 & 8) != 0) {
                z2 = false;
            }
            companion.e(thermometerInfo, device, i2, z2);
        }

        @JvmStatic
        public final void a(@NotNull String bleAddress) {
            Intrinsics.checkNotNullParameter(bleAddress, "bleAddress");
            EventBus.getDefault().n(new EventThermometerBindCheck(bleAddress));
        }

        @JvmStatic
        public final void b(@NotNull ResponseSupportDevice.Device device) {
            Intrinsics.checkNotNullParameter(device, "device");
            EventBindTh eventBindTh = new EventBindTh();
            eventBindTh.b(device);
            EventBus.getDefault().n(eventBindTh);
        }

        @JvmStatic
        public final void c(boolean z2, @Nullable String str) {
            EventBindThResult eventBindThResult = new EventBindThResult();
            eventBindThResult.d(z2);
            eventBindThResult.c(str);
            EventBus.getDefault().n(eventBindThResult);
        }

        @JvmStatic
        public final void d() {
            EventShowBindGuide eventShowBindGuide = new EventShowBindGuide();
            eventShowBindGuide.b(true);
            EventBus.getDefault().n(eventShowBindGuide);
        }

        @JvmStatic
        public final void e(@NotNull ThermometerInfo info, @Nullable ResponseSupportDevice.Device device, int i2, boolean z2) {
            Intrinsics.checkNotNullParameter(info, "info");
            EventBus.getDefault().n(new ThermometerChange(info, device, i2, z2));
        }

        @JvmStatic
        public final void f(@NotNull String bleAddress) {
            Intrinsics.checkNotNullParameter(bleAddress, "bleAddress");
            EventUnbindTh eventUnbindTh = new EventUnbindTh();
            eventUnbindTh.b(bleAddress);
            EventBus.getDefault().n(eventUnbindTh);
        }

        @JvmStatic
        public final void g(boolean z2, @Nullable String str) {
            EventUnbindThResult eventUnbindThResult = new EventUnbindThResult();
            eventUnbindThResult.d(z2);
            eventUnbindThResult.c(str);
            EventBus.getDefault().n(eventUnbindThResult);
        }

        private Companion() {
        }
    }

    public static final class EventBindTh {

        /* renamed from: a, reason: collision with root package name */
        public ResponseSupportDevice.Device f78369a;

        @NotNull
        public final ResponseSupportDevice.Device a() {
            ResponseSupportDevice.Device device = this.f78369a;
            if (device != null) {
                return device;
            }
            Intrinsics.throwUninitializedPropertyAccessException("device");
            return null;
        }

        public final void b(@NotNull ResponseSupportDevice.Device device) {
            Intrinsics.checkNotNullParameter(device, "<set-?>");
            this.f78369a = device;
        }
    }

    public static final class EventBindThResult {

        /* renamed from: a, reason: collision with root package name */
        private boolean f78370a;

        /* renamed from: b, reason: collision with root package name */
        @Nullable
        private String f78371b = "";

        @Nullable
        public final String a() {
            return this.f78371b;
        }

        public final boolean b() {
            return this.f78370a;
        }

        public final void c(@Nullable String str) {
            this.f78371b = str;
        }

        public final void d(boolean z2) {
            this.f78370a = z2;
        }
    }

    public static final class EventShowBindGuide {

        /* renamed from: a, reason: collision with root package name */
        private boolean f78372a;

        public final boolean a() {
            return this.f78372a;
        }

        public final void b(boolean z2) {
            this.f78372a = z2;
        }
    }

    public static final class EventThermometerBindCheck {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        private String f78373a;

        public EventThermometerBindCheck() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @NotNull
        public final String a() {
            return this.f78373a;
        }

        public final void b(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.f78373a = str;
        }

        public EventThermometerBindCheck(@NotNull String bleAddress) {
            Intrinsics.checkNotNullParameter(bleAddress, "bleAddress");
            this.f78373a = bleAddress;
        }

        public /* synthetic */ EventThermometerBindCheck(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str);
        }
    }

    public static final class EventUnbindTh {

        /* renamed from: a, reason: collision with root package name */
        public String f78374a;

        @NotNull
        public final String a() {
            String str = this.f78374a;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("bleAddress");
            return null;
        }

        public final void b(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.f78374a = str;
        }
    }

    public static final class EventUnbindThResult {

        /* renamed from: a, reason: collision with root package name */
        private boolean f78375a;

        /* renamed from: b, reason: collision with root package name */
        @Nullable
        private String f78376b = "";

        @Nullable
        public final String a() {
            return this.f78376b;
        }

        public final boolean b() {
            return this.f78375a;
        }

        public final void c(@Nullable String str) {
            this.f78376b = str;
        }

        public final void d(boolean z2) {
            this.f78375a = z2;
        }
    }

    @JvmStatic
    public static final void checkThermometerBind(@NotNull String str) {
        f78368a.a(str);
    }

    @JvmStatic
    public static final void sendBindTh(@NotNull ResponseSupportDevice.Device device) {
        f78368a.b(device);
    }

    @JvmStatic
    public static final void sendBindThResult(boolean z2, @Nullable String str) {
        f78368a.c(z2, str);
    }

    @JvmStatic
    public static final void sendShowBindGuide() {
        f78368a.d();
    }

    @JvmStatic
    public static final void sendThermometerChange(@NotNull ThermometerInfo thermometerInfo, @Nullable ResponseSupportDevice.Device device, int i2, boolean z2) {
        f78368a.e(thermometerInfo, device, i2, z2);
    }

    @JvmStatic
    public static final void sendUnbindTh(@NotNull String str) {
        f78368a.f(str);
    }

    @JvmStatic
    public static final void sendUnbindThResult(boolean z2, @Nullable String str) {
        f78368a.g(z2, str);
    }

    public static final class ThermometerChange {

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public static final Companion f78377e = new Companion(null);
        public static final int f = -1;

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        private ThermometerInfo f78378a;

        /* renamed from: b, reason: collision with root package name */
        @Nullable
        private ResponseSupportDevice.Device f78379b;

        /* renamed from: c, reason: collision with root package name */
        private int f78380c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f78381d;

        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }

        public ThermometerChange(@NotNull ThermometerInfo info, @Nullable ResponseSupportDevice.Device device, int i2, boolean z2) {
            Intrinsics.checkNotNullParameter(info, "info");
            this.f78378a = info;
            this.f78379b = device;
            this.f78380c = i2;
            this.f78381d = z2;
        }

        @Nullable
        public final ResponseSupportDevice.Device a() {
            return this.f78379b;
        }

        @NotNull
        public final ThermometerInfo b() {
            return this.f78378a;
        }

        public final int c() {
            return this.f78380c;
        }

        public final boolean d() {
            return this.f78381d;
        }

        public final void e(@Nullable ResponseSupportDevice.Device device) {
            this.f78379b = device;
        }

        public final void f(@NotNull ThermometerInfo thermometerInfo) {
            Intrinsics.checkNotNullParameter(thermometerInfo, "<set-?>");
            this.f78378a = thermometerInfo;
        }

        public final void g(int i2) {
            this.f78380c = i2;
        }

        public /* synthetic */ ThermometerChange(ThermometerInfo thermometerInfo, ResponseSupportDevice.Device device, int i2, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(thermometerInfo, device, i2, (i3 & 8) != 0 ? false : z2);
        }
    }
}