package com.govee.base_h71xx.airBind71xx.model;

import com.govee.base2home.pact.BleUtil;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes8.dex */
public final class ModeAuto {

    @NotNull
    public static final Companion f = new Companion(null);

    /* renamed from: a, reason: collision with root package name */
    private boolean f75996a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f75997b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f75998c;

    /* renamed from: d, reason: collision with root package name */
    private int f75999d;

    /* renamed from: e, reason: collision with root package name */
    private int f76000e;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final byte[] a(@NotNull ModeAuto modeAuto) {
            Intrinsics.checkNotNullParameter(modeAuto, "modeAuto");
            return new byte[]{modeAuto.h() ? (byte) 1 : (byte) 0, modeAuto.j() ? (byte) 1 : (byte) 0, modeAuto.k() ? (byte) 1 : (byte) 0, (byte) modeAuto.g()};
        }

        @JvmStatic
        @NotNull
        public final byte[] b(@NotNull ModeAuto modeAuto) {
            Intrinsics.checkNotNullParameter(modeAuto, "modeAuto");
            return new byte[]{modeAuto.j() ? (byte) 1 : (byte) 0, (byte) modeAuto.i(), (byte) modeAuto.g()};
        }

        @JvmStatic
        @NotNull
        public final byte[] c(@NotNull ModeAuto modeAuto) {
            Intrinsics.checkNotNullParameter(modeAuto, "modeAuto");
            return new byte[]{modeAuto.j() ? (byte) 1 : (byte) 0, modeAuto.k() ? (byte) 1 : (byte) 0, (byte) modeAuto.g()};
        }

        @JvmStatic
        @NotNull
        public final byte[] d(@NotNull ModeAuto modeAuto) {
            Intrinsics.checkNotNullParameter(modeAuto, "modeAuto");
            byte b3 = modeAuto.j() ? (byte) 1 : (byte) 0;
            byte[] signedBytesFor2 = BleUtil.getSignedBytesFor2(modeAuto.g(), true);
            return new byte[]{b3, (byte) modeAuto.i(), signedBytesFor2[0], signedBytesFor2[1]};
        }

        @JvmStatic
        @NotNull
        public final ModeAuto e(@NotNull byte[] validBytes, int i2) {
            Intrinsics.checkNotNullParameter(validBytes, "validBytes");
            ModeAuto modeAuto = new ModeAuto(false, false, false, 0, 0, 31, null);
            modeAuto.o(BleUtil.getUnsignedByte(validBytes[i2]) == 1);
            modeAuto.l(BleUtil.getUnsignedByte(validBytes[i2 + 1]) == 1);
            modeAuto.m(BleUtil.getUnsignedByte(validBytes[i2 + 2]) == 1);
            modeAuto.n(BleUtil.getUnsignedByte(validBytes[i2 + 3]));
            return modeAuto;
        }

        @JvmStatic
        @NotNull
        public final ModeAuto f(@NotNull byte[] validBytes, int i2) {
            Intrinsics.checkNotNullParameter(validBytes, "validBytes");
            ModeAuto modeAuto = new ModeAuto(false, false, false, 0, 0, 31, null);
            modeAuto.l(BleUtil.getUnsignedByte(validBytes[i2]) == 1);
            modeAuto.p(BleUtil.getUnsignedByte(validBytes[i2 + 1]));
            modeAuto.n(BleUtil.getSignedInt(new byte[]{validBytes[i2 + 2]}, true));
            return modeAuto;
        }

        @JvmStatic
        @NotNull
        public final ModeAuto g(@NotNull byte[] validBytes, int i2) {
            Intrinsics.checkNotNullParameter(validBytes, "validBytes");
            ModeAuto modeAuto = new ModeAuto(false, false, false, 0, 0, 31, null);
            modeAuto.l(BleUtil.getUnsignedByte(validBytes[i2]) == 1);
            modeAuto.m(BleUtil.getUnsignedByte(validBytes[i2 + 1]) == 1);
            modeAuto.n(BleUtil.getUnsignedByte(validBytes[i2 + 2]));
            return modeAuto;
        }

        @JvmStatic
        @NotNull
        public final ModeAuto h(@NotNull byte[] validBytes, int i2) {
            Intrinsics.checkNotNullParameter(validBytes, "validBytes");
            ModeAuto modeAuto = new ModeAuto(false, false, false, 0, 0, 31, null);
            modeAuto.l(BleUtil.getUnsignedByte(validBytes[i2]) == 1);
            modeAuto.p(BleUtil.getUnsignedByte(validBytes[i2 + 1]));
            modeAuto.n(BleUtil.getSignedInt(new byte[]{validBytes[i2 + 2], validBytes[i2 + 3]}, true));
            if (modeAuto.g() == 0) {
                modeAuto.n(558);
            }
            return modeAuto;
        }

        private Companion() {
        }
    }

    public ModeAuto() {
        this(false, false, false, 0, 0, 31, null);
    }

    public static /* synthetic */ ModeAuto copy$default(ModeAuto modeAuto, boolean z2, boolean z5, boolean z6, int i2, int i3, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z2 = modeAuto.f75996a;
        }
        if ((i5 & 2) != 0) {
            z5 = modeAuto.f75997b;
        }
        if ((i5 & 4) != 0) {
            z6 = modeAuto.f75998c;
        }
        if ((i5 & 8) != 0) {
            i2 = modeAuto.f75999d;
        }
        if ((i5 & 16) != 0) {
            i3 = modeAuto.f76000e;
        }
        int i6 = i3;
        boolean z7 = z6;
        return modeAuto.f(z2, z5, z7, i2, i6);
    }

    @JvmStatic
    @NotNull
    public static final byte[] getModeAutoInfoBytes(@NotNull ModeAuto modeAuto) {
        return f.a(modeAuto);
    }

    @JvmStatic
    @NotNull
    public static final byte[] getModeAutoInfoBytesH7129(@NotNull ModeAuto modeAuto) {
        return f.b(modeAuto);
    }

    @JvmStatic
    @NotNull
    public static final byte[] getModeAutoInfoBytesV2(@NotNull ModeAuto modeAuto) {
        return f.c(modeAuto);
    }

    @JvmStatic
    @NotNull
    public static final byte[] getModeAutoInfoBytesV3(@NotNull ModeAuto modeAuto) {
        return f.d(modeAuto);
    }

    @JvmStatic
    @NotNull
    public static final ModeAuto parseModeAutoInfo(@NotNull byte[] bArr, int i2) {
        return f.e(bArr, i2);
    }

    @JvmStatic
    @NotNull
    public static final ModeAuto parseModeAutoInfoH7129(@NotNull byte[] bArr, int i2) {
        return f.f(bArr, i2);
    }

    @JvmStatic
    @NotNull
    public static final ModeAuto parseModeAutoInfoV2(@NotNull byte[] bArr, int i2) {
        return f.g(bArr, i2);
    }

    @JvmStatic
    @NotNull
    public static final ModeAuto parseModeAutoInfoV3(@NotNull byte[] bArr, int i2) {
        return f.h(bArr, i2);
    }

    public final boolean a() {
        return this.f75996a;
    }

    public final boolean b() {
        return this.f75997b;
    }

    public final boolean c() {
        return this.f75998c;
    }

    public final int d() {
        return this.f75999d;
    }

    public final int e() {
        return this.f76000e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ModeAuto)) {
            return false;
        }
        ModeAuto modeAuto = (ModeAuto) obj;
        return this.f75996a == modeAuto.f75996a && this.f75997b == modeAuto.f75997b && this.f75998c == modeAuto.f75998c && this.f75999d == modeAuto.f75999d && this.f76000e == modeAuto.f76000e;
    }

    @NotNull
    public final ModeAuto f(boolean z2, boolean z5, boolean z6, int i2, int i3) {
        return new ModeAuto(z2, z5, z6, i2, i3);
    }

    public final int g() {
        return this.f75999d;
    }

    public final boolean h() {
        return this.f75996a;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.f75996a) * 31) + Boolean.hashCode(this.f75997b)) * 31) + Boolean.hashCode(this.f75998c)) * 31) + Integer.hashCode(this.f75999d)) * 31) + Integer.hashCode(this.f76000e);
    }

    public final int i() {
        return this.f76000e;
    }

    public final boolean j() {
        return this.f75997b;
    }

    public final boolean k() {
        return this.f75998c;
    }

    public final void l(boolean z2) {
        this.f75997b = z2;
    }

    public final void m(boolean z2) {
        this.f75998c = z2;
    }

    public final void n(int i2) {
        this.f75999d = i2;
    }

    public final void o(boolean z2) {
        this.f75996a = z2;
    }

    public final void p(int i2) {
        this.f76000e = i2;
    }

    @NotNull
    public String toString() {
        return "ModeAuto(enableStatus=" + this.f75996a + ", isEco=" + this.f75997b + ", isEfficient=" + this.f75998c + ", efficientArea=" + this.f75999d + ", subMode=" + this.f76000e + ")";
    }

    public ModeAuto(boolean z2, boolean z5, boolean z6, int i2, int i3) {
        this.f75996a = z2;
        this.f75997b = z5;
        this.f75998c = z6;
        this.f75999d = i2;
        this.f76000e = i3;
    }

    public /* synthetic */ ModeAuto(boolean z2, boolean z5, boolean z6, int i2, int i3, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? false : z2, (i5 & 2) != 0 ? false : z5, (i5 & 4) != 0 ? false : z6, (i5 & 8) != 0 ? 14 : i2, (i5 & 16) != 0 ? 0 : i3);
    }
}