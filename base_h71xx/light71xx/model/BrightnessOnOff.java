package com.govee.base_h71xx.light71xx.model;

import com.govee.base2home.pact.BleUtil;
import com.govee.base_h71xx.base.utils.KtExKt;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.base_h71xx.utils.UtlisKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class BrightnessOnOff extends LightSubCmd {

    /* renamed from: h, reason: collision with root package name */
    @NotNull
    public static final Companion f77571h = new Companion(null);

    /* renamed from: e, reason: collision with root package name */
    private int f77572e;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f77573g;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final byte[] a(@NotNull BrightnessOnOff brightnessOnOff) {
            Intrinsics.checkNotNullParameter(brightnessOnOff, "brightnessOnOff");
            byte bA = (byte) brightnessOnOff.a();
            return brightnessOnOff.e() ? new byte[]{bA, (byte) BleProtocolConstants.f77953a.i(), (byte) brightnessOnOff.d()} : new byte[]{bA, (byte) BleProtocolConstants.f77953a.m(), (byte) brightnessOnOff.f()};
        }

        @JvmStatic
        @NotNull
        public final BrightnessOnOff b(@NotNull byte[] validBytes, int i2) {
            Intrinsics.checkNotNullParameter(validBytes, "validBytes");
            BrightnessOnOff brightnessOnOff = new BrightnessOnOff(0, 0, false, 7, null);
            brightnessOnOff.i(BleUtil.getUnsignedByte(validBytes[i2]));
            brightnessOnOff.g(BleUtil.getUnsignedByte(validBytes[i2 + 1]));
            UtlisKt.logd("NightLight", "BrightnessOnOff-parseBytes: " + KtExKt.toJson(brightnessOnOff));
            return brightnessOnOff;
        }

        private Companion() {
        }
    }

    public BrightnessOnOff() {
        this(0, 0, false, 7, null);
    }

    @JvmStatic
    @NotNull
    public static final byte[] getBytes(@NotNull BrightnessOnOff brightnessOnOff) {
        return f77571h.a(brightnessOnOff);
    }

    @JvmStatic
    @NotNull
    public static final BrightnessOnOff parseBytes(@NotNull byte[] bArr, int i2) {
        return f77571h.b(bArr, i2);
    }

    @NotNull
    public final BrightnessOnOff c() {
        return new BrightnessOnOff(this.f77572e, this.f, this.f77573g);
    }

    public final int d() {
        return this.f;
    }

    public final boolean e() {
        return this.f77573g;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(BrightnessOnOff.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.govee.base_h71xx.light71xx.model.BrightnessOnOff");
        BrightnessOnOff brightnessOnOff = (BrightnessOnOff) obj;
        return this.f77572e == brightnessOnOff.f77572e && this.f == brightnessOnOff.f;
    }

    public final int f() {
        return this.f77572e;
    }

    public final void g(int i2) {
        this.f = i2;
    }

    public final void h(boolean z2) {
        this.f77573g = z2;
    }

    public int hashCode() {
        return (this.f77572e * 31) + this.f;
    }

    public final void i(int i2) {
        this.f77572e = i2;
    }

    @NotNull
    public String toString() {
        return "BrightnessOnOff(onOff=" + this.f77572e + ", brightness=" + this.f + ", defaultSetBrightness=" + this.f77573g + ")";
    }

    public /* synthetic */ BrightnessOnOff(int i2, int i3, boolean z2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 1 : i2, (i5 & 2) != 0 ? 100 : i3, (i5 & 4) != 0 ? true : z2);
    }

    public BrightnessOnOff(int i2, int i3, boolean z2) {
        super(LightSubCmd.f77585b.b());
        this.f77572e = i2;
        this.f = i3;
        this.f77573g = z2;
    }
}