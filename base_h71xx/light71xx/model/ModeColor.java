package com.govee.base_h71xx.light71xx.model;

import android.graphics.Color;
import com.govee.base2light.ble.BleUtil;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ModeColor {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Companion f77592c = new Companion(null);

    /* renamed from: a, reason: collision with root package name */
    private int f77593a;

    /* renamed from: b, reason: collision with root package name */
    private int f77594b;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final ModeColor a(@NotNull byte[] validBytes, int i2) {
            Intrinsics.checkNotNullParameter(validBytes, "validBytes");
            int i3 = 0;
            ModeColor modeColor = new ModeColor(i3, i3, 3, null);
            modeColor.g(ModeColor.f77592c.b(validBytes, i2));
            modeColor.h(BleUtil.getSignedInt(new byte[]{validBytes[i2 + 3], validBytes[i2 + 4]}, true));
            return modeColor;
        }

        @JvmStatic
        public final int b(@NotNull byte[] validBytes, int i2) {
            Intrinsics.checkNotNullParameter(validBytes, "validBytes");
            return BleUtil.getSignedInt(new byte[]{-1, validBytes[i2], validBytes[i2 + 1], validBytes[i2 + 2]}, true);
        }

        private Companion() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ModeColor() {
        int i2 = 0;
        this(i2, i2, 3, null);
    }

    public static /* synthetic */ ModeColor copy$default(ModeColor modeColor, int i2, int i3, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = modeColor.f77593a;
        }
        if ((i5 & 2) != 0) {
            i3 = modeColor.f77594b;
        }
        return modeColor.c(i2, i3);
    }

    @JvmStatic
    @NotNull
    public static final ModeColor parseBytes(@NotNull byte[] bArr, int i2) {
        return f77592c.a(bArr, i2);
    }

    @JvmStatic
    public static final int parseBytes2Int(@NotNull byte[] bArr, int i2) {
        return f77592c.b(bArr, i2);
    }

    public final int a() {
        return this.f77593a;
    }

    public final int b() {
        return this.f77594b;
    }

    @NotNull
    public final ModeColor c(int i2, int i3) {
        return new ModeColor(i2, i3);
    }

    @NotNull
    public final byte[] d() {
        byte[] signedBytesFor3 = BleUtil.getSignedBytesFor3(this.f77593a, true);
        Intrinsics.checkNotNullExpressionValue(signedBytesFor3, "getSignedBytesFor3(...)");
        byte[] signedBytesFor2 = BleUtil.getSignedBytesFor2(this.f77594b, true);
        Intrinsics.checkNotNullExpressionValue(signedBytesFor2, "getSignedBytesFor2(...)");
        return ArraysKt.plus(signedBytesFor3, signedBytesFor2);
    }

    public final int e() {
        return this.f77593a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(ModeColor.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.govee.base_h71xx.light71xx.model.ModeColor");
        ModeColor modeColor = (ModeColor) obj;
        return this.f77593a == modeColor.f77593a && this.f77594b == modeColor.f77594b;
    }

    public final int f() {
        return this.f77594b;
    }

    public final void g(int i2) {
        this.f77593a = i2;
    }

    public final void h(int i2) {
        this.f77594b = i2;
    }

    public int hashCode() {
        return (this.f77593a * 31) + this.f77594b;
    }

    @NotNull
    public String toString() {
        return "ModeColor(colorRgb=" + this.f77593a + ", kelvin=" + this.f77594b + ")";
    }

    public ModeColor(int i2, int i3) {
        this.f77593a = i2;
        this.f77594b = i3;
    }

    public /* synthetic */ ModeColor(int i2, int i3, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? Color.parseColor("#ffff8d0b") : i2, (i5 & 2) != 0 ? 0 : i3);
    }
}