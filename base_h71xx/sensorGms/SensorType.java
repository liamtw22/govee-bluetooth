package com.govee.base_h71xx.sensorGms;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class SensorType {

    /* renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ SensorType[] f77837c;

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f77838d;
    public static final SensorType NONE = new SensorType("NONE", 0);
    public static final SensorType TEMPERATURE = new SensorType("TEMPERATURE", 1);
    public static final SensorType HUMIDITY = new SensorType("HUMIDITY", 2);
    public static final SensorType BOTH = new SensorType("BOTH", 3);

    static {
        SensorType[] sensorTypeArrC = c();
        f77837c = sensorTypeArrC;
        f77838d = EnumEntriesKt.enumEntries(sensorTypeArrC);
    }

    private SensorType(String str, int i2) {
    }

    private static final /* synthetic */ SensorType[] c() {
        return new SensorType[]{NONE, TEMPERATURE, HUMIDITY, BOTH};
    }

    @NotNull
    public static EnumEntries<SensorType> getEntries() {
        return f77838d;
    }

    public static SensorType valueOf(String str) {
        return (SensorType) Enum.valueOf(SensorType.class, str);
    }

    public static SensorType[] values() {
        return (SensorType[]) f77837c.clone();
    }

    public final boolean supportHumidity() {
        return this == HUMIDITY || this == BOTH;
    }

    public final boolean supportTemperature() {
        return this == TEMPERATURE || this == BOTH;
    }
}