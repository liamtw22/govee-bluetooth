package com.govee.base_h71xx.light71xx.delegate.bean;

import com.govee.base2home.analytics.ParamFixedValue;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class LightModeUIType {

    /* renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ LightModeUIType[] f77443c;

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f77444d;
    public static final LightModeUIType UN_KNOWN = new LightModeUIType("UN_KNOWN", 0);
    public static final LightModeUIType STATE = new LightModeUIType("STATE", 1);
    public static final LightModeUIType COLOR = new LightModeUIType("COLOR", 2);
    public static final LightModeUIType SCENE = new LightModeUIType("SCENE", 3);
    public static final LightModeUIType DIY = new LightModeUIType(ParamFixedValue.P0, 4);

    static {
        LightModeUIType[] lightModeUITypeArrC = c();
        f77443c = lightModeUITypeArrC;
        f77444d = EnumEntriesKt.enumEntries(lightModeUITypeArrC);
    }

    private LightModeUIType(String str, int i2) {
    }

    private static final /* synthetic */ LightModeUIType[] c() {
        return new LightModeUIType[]{UN_KNOWN, STATE, COLOR, SCENE, DIY};
    }

    @NotNull
    public static EnumEntries<LightModeUIType> getEntries() {
        return f77444d;
    }

    public static LightModeUIType valueOf(String str) {
        return (LightModeUIType) Enum.valueOf(LightModeUIType.class, str);
    }

    public static LightModeUIType[] values() {
        return (LightModeUIType[]) f77443c.clone();
    }
}