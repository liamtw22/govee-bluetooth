package com.govee.base_h71xx.light71xx.model;

import com.govee.base2kt.utils.BleUtils;
import com.govee.base2light.ble.BleUtil;
import com.govee.base_h71xx.utils.UtlisKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class LightModeInfo extends LightSubCmd {

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public static final Companion f77579i = new Companion(null);

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public static final String f77580j = "NightLight";

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    private LightSubMode f77581e;

    @Nullable
    private ModeColor f;

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    private ModeScene f77582g;

    /* renamed from: h, reason: collision with root package name */
    @Nullable
    private Byte f77583h;

    public static final class Companion {

        public /* synthetic */ class WhenMappings {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f77584a;

            static {
                int[] iArr = new int[LightSubMode.values().length];
                try {
                    iArr[LightSubMode.COLOR.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[LightSubMode.SCENE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[LightSubMode.DIY.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[LightSubMode.DEFAULT.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f77584a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final byte[] a(@NotNull LightModeInfo lightModeInfo) {
            byte[] bArrPlus;
            Intrinsics.checkNotNullParameter(lightModeInfo, "lightModeInfo");
            byte bA = (byte) lightModeInfo.a();
            byte byteValue = lightModeInfo.k().getByteValue();
            int i2 = WhenMappings.f77584a[lightModeInfo.k().ordinal()];
            byte[] bArrD = null;
            if (i2 == 1) {
                ModeColor modeColorI = lightModeInfo.i();
                if (modeColorI != null) {
                    bArrD = modeColorI.d();
                }
            } else if (i2 == 2) {
                ModeScene modeSceneJ = lightModeInfo.j();
                if (modeSceneJ != null) {
                    bArrD = modeSceneJ.c();
                }
            } else if (i2 == 3) {
                bArrD = ModeDiy.f77595e.b();
            } else {
                if (i2 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                bArrD = new byte[0];
            }
            if (lightModeInfo.h() == null) {
                bArrPlus = ArraysKt.plus(ArraysKt.plus(new byte[0], bA), byteValue);
            } else {
                byte[] bArrPlus2 = ArraysKt.plus(new byte[0], bA);
                Byte bH = lightModeInfo.h();
                Intrinsics.checkNotNull(bH);
                bArrPlus = ArraysKt.plus(ArraysKt.plus(bArrPlus2, bH.byteValue()), byteValue);
            }
            return bArrD != null ? ArraysKt.plus(bArrPlus, bArrD) : bArrPlus;
        }

        @JvmStatic
        @NotNull
        public final LightModeInfo b(@NotNull byte[] validBytes, int i2) {
            Intrinsics.checkNotNullParameter(validBytes, "validBytes");
            LightModeInfo lightModeInfo = new LightModeInfo(null, null, null, null, 15, null);
            int unsignedByte = BleUtil.getUnsignedByte(validBytes[i2]);
            UtlisKt.logv("NightLight", "LightModeInfo-parseBytes subModeByte: " + BleUtils.f35496a.j(validBytes[i2]) + " subModeByte: " + unsignedByte);
            lightModeInfo.o(LightSubMode.Companion.a(unsignedByte));
            int i3 = WhenMappings.f77584a[lightModeInfo.k().ordinal()];
            if (i3 == 1) {
                lightModeInfo.m(ModeColor.f77592c.a(validBytes, i2 + 1));
                return lightModeInfo;
            }
            if (i3 == 2) {
                lightModeInfo.n(ModeScene.f77602b.a(validBytes, i2 + 1));
                return lightModeInfo;
            }
            if (i3 == 3 || i3 == 4) {
                return lightModeInfo;
            }
            throw new NoWhenBranchMatchedException();
        }

        private Companion() {
        }
    }

    public LightModeInfo() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ LightModeInfo copy$default(LightModeInfo lightModeInfo, LightSubMode lightSubMode, ModeColor modeColor, ModeScene modeScene, Byte b3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            lightSubMode = lightModeInfo.f77581e;
        }
        if ((i2 & 2) != 0) {
            modeColor = lightModeInfo.f;
        }
        if ((i2 & 4) != 0) {
            modeScene = lightModeInfo.f77582g;
        }
        if ((i2 & 8) != 0) {
            b3 = lightModeInfo.f77583h;
        }
        return lightModeInfo.g(lightSubMode, modeColor, modeScene, b3);
    }

    @JvmStatic
    @NotNull
    public static final byte[] getBytes(@NotNull LightModeInfo lightModeInfo) {
        return f77579i.a(lightModeInfo);
    }

    @JvmStatic
    @NotNull
    public static final LightModeInfo parseBytes(@NotNull byte[] bArr, int i2) {
        return f77579i.b(bArr, i2);
    }

    @NotNull
    public final LightSubMode c() {
        return this.f77581e;
    }

    @Nullable
    public final ModeColor d() {
        return this.f;
    }

    @Nullable
    public final ModeScene e() {
        return this.f77582g;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(LightModeInfo.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.govee.base_h71xx.light71xx.model.LightModeInfo");
        LightModeInfo lightModeInfo = (LightModeInfo) obj;
        return this.f77581e == lightModeInfo.f77581e && Intrinsics.areEqual(this.f, lightModeInfo.f) && Intrinsics.areEqual(this.f77582g, lightModeInfo.f77582g);
    }

    @Nullable
    public final Byte f() {
        return this.f77583h;
    }

    @NotNull
    public final LightModeInfo g(@NotNull LightSubMode subMode, @Nullable ModeColor modeColor, @Nullable ModeScene modeScene, @Nullable Byte b3) {
        Intrinsics.checkNotNullParameter(subMode, "subMode");
        return new LightModeInfo(subMode, modeColor, modeScene, b3);
    }

    @Nullable
    public final Byte h() {
        return this.f77583h;
    }

    public int hashCode() {
        int iHashCode = this.f77581e.hashCode() * 31;
        ModeColor modeColor = this.f;
        int iHashCode2 = (iHashCode + (modeColor != null ? modeColor.hashCode() : 0)) * 31;
        ModeScene modeScene = this.f77582g;
        return iHashCode2 + (modeScene != null ? modeScene.hashCode() : 0);
    }

    @Nullable
    public final ModeColor i() {
        return this.f;
    }

    @Nullable
    public final ModeScene j() {
        return this.f77582g;
    }

    @NotNull
    public final LightSubMode k() {
        return this.f77581e;
    }

    public final void l(@Nullable Byte b3) {
        this.f77583h = b3;
    }

    public final void m(@Nullable ModeColor modeColor) {
        this.f = modeColor;
    }

    public final void n(@Nullable ModeScene modeScene) {
        this.f77582g = modeScene;
    }

    public final void o(@NotNull LightSubMode lightSubMode) {
        Intrinsics.checkNotNullParameter(lightSubMode, "<set-?>");
        this.f77581e = lightSubMode;
    }

    @NotNull
    public String toString() {
        return "LightModeInfo(subMode=" + this.f77581e + ", modeColor=" + this.f + ", modeScene=" + this.f77582g + ", deviceState=" + this.f77583h + ")";
    }

    public /* synthetic */ LightModeInfo(LightSubMode lightSubMode, ModeColor modeColor, ModeScene modeScene, Byte b3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? LightSubMode.COLOR : lightSubMode, (i2 & 2) != 0 ? null : modeColor, (i2 & 4) != 0 ? null : modeScene, (i2 & 8) != 0 ? null : b3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightModeInfo(@NotNull LightSubMode subMode, @Nullable ModeColor modeColor, @Nullable ModeScene modeScene, @Nullable Byte b3) {
        super(LightSubCmd.f77585b.a());
        Intrinsics.checkNotNullParameter(subMode, "subMode");
        this.f77581e = subMode;
        this.f = modeColor;
        this.f77582g = modeScene;
        this.f77583h = b3;
    }
}