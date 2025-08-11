package com.govee.base_h71xx.sku_base.adjust.component;

import com.govee.base2home.analytics.ParamFixedValue;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class EcologyModeType {

    /* renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ EcologyModeType[] f78084c;

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f78085d;
    public static final EcologyModeType GEAR = new EcologyModeType("GEAR", 0);
    public static final EcologyModeType SlEEP = new EcologyModeType("SlEEP", 1);
    public static final EcologyModeType NATURAL = new EcologyModeType("NATURAL", 2);
    public static final EcologyModeType CUSTOM = new EcologyModeType("CUSTOM", 3);
    public static final EcologyModeType AUTO = new EcologyModeType("AUTO", 4);
    public static final EcologyModeType TURBO_WIND = new EcologyModeType("TURBO_WIND", 5);
    public static final EcologyModeType GREEN_TEA = new EcologyModeType("GREEN_TEA", 6);
    public static final EcologyModeType OO_LONG_TEA = new EcologyModeType("OO_LONG_TEA", 7);
    public static final EcologyModeType COFFEE = new EcologyModeType("COFFEE", 8);
    public static final EcologyModeType RED_TEA = new EcologyModeType("RED_TEA", 9);
    public static final EcologyModeType DIY = new EcologyModeType(ParamFixedValue.P0, 10);
    public static final EcologyModeType BOIL = new EcologyModeType("BOIL", 11);
    public static final EcologyModeType SMALL_ICE = new EcologyModeType("SMALL_ICE", 12);
    public static final EcologyModeType MIDDLE_ICE = new EcologyModeType("MIDDLE_ICE", 13);
    public static final EcologyModeType LARGE_ICE = new EcologyModeType("LARGE_ICE", 14);
    public static final EcologyModeType ICE_MAKING = new EcologyModeType("ICE_MAKING", 15);
    public static final EcologyModeType CLEANING = new EcologyModeType("CLEANING", 16);
    public static final EcologyModeType DESCALING = new EcologyModeType("DESCALING", 17);

    static {
        EcologyModeType[] ecologyModeTypeArrC = c();
        f78084c = ecologyModeTypeArrC;
        f78085d = EnumEntriesKt.enumEntries(ecologyModeTypeArrC);
    }

    private EcologyModeType(String str, int i2) {
    }

    private static final /* synthetic */ EcologyModeType[] c() {
        return new EcologyModeType[]{GEAR, SlEEP, NATURAL, CUSTOM, AUTO, TURBO_WIND, GREEN_TEA, OO_LONG_TEA, COFFEE, RED_TEA, DIY, BOIL, SMALL_ICE, MIDDLE_ICE, LARGE_ICE, ICE_MAKING, CLEANING, DESCALING};
    }

    @NotNull
    public static EnumEntries<EcologyModeType> getEntries() {
        return f78085d;
    }

    public static EcologyModeType valueOf(String str) {
        return (EcologyModeType) Enum.valueOf(EcologyModeType.class, str);
    }

    public static EcologyModeType[] values() {
        return (EcologyModeType[]) f78084c.clone();
    }
}