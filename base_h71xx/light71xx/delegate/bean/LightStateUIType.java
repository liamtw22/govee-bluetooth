package com.govee.base_h71xx.light71xx.delegate.bean;

import com.govee.base2home.analytics.ParamFixedValue;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class LightStateUIType {

    @NotNull
    public static final Companion Companion;

    /* renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ LightStateUIType[] f77447c;

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f77448d;
    public static final LightStateUIType UN_KNOWN = new LightStateUIType("UN_KNOWN", 0);
    public static final LightStateUIType COLOR = new LightStateUIType("COLOR", 1);
    public static final LightStateUIType SCENE = new LightStateUIType("SCENE", 2);
    public static final LightStateUIType DIY = new LightStateUIType(ParamFixedValue.P0, 3);

    public static final class Companion {

        public /* synthetic */ class WhenMappings {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f77449a;

            static {
                int[] iArr = new int[LightStateUIType.values().length];
                try {
                    iArr[LightStateUIType.COLOR.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[LightStateUIType.SCENE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[LightStateUIType.DIY.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f77449a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final LightModeUIType a(@NotNull LightStateUIType lightStateUIType) {
            Intrinsics.checkNotNullParameter(lightStateUIType, "lightStateUIType");
            int i2 = WhenMappings.f77449a[lightStateUIType.ordinal()];
            return i2 != 1 ? i2 != 2 ? i2 != 3 ? LightModeUIType.UN_KNOWN : LightModeUIType.COLOR : LightModeUIType.SCENE : LightModeUIType.COLOR;
        }

        private Companion() {
        }
    }

    static {
        LightStateUIType[] lightStateUITypeArrC = c();
        f77447c = lightStateUITypeArrC;
        f77448d = EnumEntriesKt.enumEntries(lightStateUITypeArrC);
        Companion = new Companion(null);
    }

    private LightStateUIType(String str, int i2) {
    }

    private static final /* synthetic */ LightStateUIType[] c() {
        return new LightStateUIType[]{UN_KNOWN, COLOR, SCENE, DIY};
    }

    @NotNull
    public static EnumEntries<LightStateUIType> getEntries() {
        return f77448d;
    }

    public static LightStateUIType valueOf(String str) {
        return (LightStateUIType) Enum.valueOf(LightStateUIType.class, str);
    }

    public static LightStateUIType[] values() {
        return (LightStateUIType[]) f77447c.clone();
    }
}