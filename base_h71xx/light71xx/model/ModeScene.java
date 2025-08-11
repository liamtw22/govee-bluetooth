package com.govee.base_h71xx.light71xx.model;

import com.govee.base2light.ble.BleUtil;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ModeScene {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Companion f77602b = new Companion(null);

    /* renamed from: a, reason: collision with root package name */
    private int f77603a;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final ModeScene a(@NotNull byte[] validBytes, int i2) {
            Intrinsics.checkNotNullParameter(validBytes, "validBytes");
            ModeScene modeScene = new ModeScene(0, 1, null);
            modeScene.e(BleUtil.getUnsignedByte(validBytes[i2 + 1]));
            return modeScene;
        }

        private Companion() {
        }
    }

    public ModeScene() {
        this(0, 1, null);
    }

    public static /* synthetic */ ModeScene copy$default(ModeScene modeScene, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = modeScene.f77603a;
        }
        return modeScene.b(i2);
    }

    @JvmStatic
    @NotNull
    public static final ModeScene parseBytes(@NotNull byte[] bArr, int i2) {
        return f77602b.a(bArr, i2);
    }

    public final int a() {
        return this.f77603a;
    }

    @NotNull
    public final ModeScene b(int i2) {
        return new ModeScene(i2);
    }

    @NotNull
    public final byte[] c() {
        return new byte[]{0, (byte) this.f77603a};
    }

    public final int d() {
        return this.f77603a;
    }

    public final void e(int i2) {
        this.f77603a = i2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(ModeScene.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.govee.base_h71xx.light71xx.model.ModeScene");
        return this.f77603a == ((ModeScene) obj).f77603a;
    }

    public int hashCode() {
        return this.f77603a;
    }

    @NotNull
    public String toString() {
        return "ModeScene(sceneValue=" + this.f77603a + ")";
    }

    public ModeScene(int i2) {
        this.f77603a = i2;
    }

    public /* synthetic */ ModeScene(int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 1 : i2);
    }
}