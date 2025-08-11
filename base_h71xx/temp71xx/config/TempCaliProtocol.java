package com.govee.base_h71xx.temp71xx.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class TempCaliProtocol {
    public static final TempCaliProtocol PROTOCOL_V1 = new TempCaliProtocol("PROTOCOL_V1", 0);
    public static final TempCaliProtocol PROTOCOL_V2 = new TempCaliProtocol("PROTOCOL_V2", 1);
    public static final TempCaliProtocol PROTOCOL_V3 = new TempCaliProtocol("PROTOCOL_V3", 2);

    /* renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ TempCaliProtocol[] f79157c;

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f79158d;

    static {
        TempCaliProtocol[] tempCaliProtocolArrC = c();
        f79157c = tempCaliProtocolArrC;
        f79158d = EnumEntriesKt.enumEntries(tempCaliProtocolArrC);
    }

    private TempCaliProtocol(String str, int i2) {
    }

    private static final /* synthetic */ TempCaliProtocol[] c() {
        return new TempCaliProtocol[]{PROTOCOL_V1, PROTOCOL_V2, PROTOCOL_V3};
    }

    @NotNull
    public static EnumEntries<TempCaliProtocol> getEntries() {
        return f79158d;
    }

    public static TempCaliProtocol valueOf(String str) {
        return (TempCaliProtocol) Enum.valueOf(TempCaliProtocol.class, str);
    }

    public static TempCaliProtocol[] values() {
        return (TempCaliProtocol[]) f79157c.clone();
    }
}