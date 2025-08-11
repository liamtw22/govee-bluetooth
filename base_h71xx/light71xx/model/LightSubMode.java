package com.govee.base_h71xx.light71xx.model;

import com.govee.base2home.analytics.ParamFixedValue;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class LightSubMode {

    @NotNull
    public static final Companion Companion;

    /* renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ LightSubMode[] f77589c;

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f77590d;
    public static final LightSubMode COLOR = new LightSubMode("COLOR", 0);
    public static final LightSubMode SCENE = new LightSubMode("SCENE", 1);
    public static final LightSubMode DIY = new LightSubMode(ParamFixedValue.P0, 2);
    public static final LightSubMode DEFAULT = new LightSubMode("DEFAULT", 3);

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final LightSubMode a(int i2) {
            BleProtocolConstants bleProtocolConstants = BleProtocolConstants.f77953a;
            return i2 == bleProtocolConstants.j() ? LightSubMode.COLOR : i2 == bleProtocolConstants.n() ? LightSubMode.SCENE : i2 == bleProtocolConstants.l() ? LightSubMode.DIY : i2 == bleProtocolConstants.k() ? LightSubMode.DEFAULT : LightSubMode.COLOR;
        }

        private Companion() {
        }
    }

    public /* synthetic */ class WhenMappings {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f77591a;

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
            f77591a = iArr;
        }
    }

    static {
        LightSubMode[] lightSubModeArrC = c();
        f77589c = lightSubModeArrC;
        f77590d = EnumEntriesKt.enumEntries(lightSubModeArrC);
        Companion = new Companion(null);
    }

    private LightSubMode(String str, int i2) {
    }

    private static final /* synthetic */ LightSubMode[] c() {
        return new LightSubMode[]{COLOR, SCENE, DIY, DEFAULT};
    }

    @NotNull
    public static EnumEntries<LightSubMode> getEntries() {
        return f77590d;
    }

    @JvmStatic
    @NotNull
    public static final LightSubMode getModeByValue(int i2) {
        return Companion.a(i2);
    }

    public static LightSubMode valueOf(String str) {
        return (LightSubMode) Enum.valueOf(LightSubMode.class, str);
    }

    public static LightSubMode[] values() {
        return (LightSubMode[]) f77589c.clone();
    }

    public final byte getByteValue() {
        int iJ;
        int i2 = WhenMappings.f77591a[ordinal()];
        if (i2 == 1) {
            iJ = BleProtocolConstants.f77953a.j();
        } else if (i2 == 2) {
            iJ = BleProtocolConstants.f77953a.n();
        } else if (i2 == 3) {
            iJ = BleProtocolConstants.f77953a.l();
        } else {
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            iJ = BleProtocolConstants.f77953a.k();
        }
        return (byte) iJ;
    }
}