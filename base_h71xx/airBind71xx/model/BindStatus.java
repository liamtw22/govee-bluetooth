package com.govee.base_h71xx.airBind71xx.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class BindStatus {

    /* renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ BindStatus[] f75993c;

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f75994d;
    public static final BindStatus BIND_NONE = new BindStatus("BIND_NONE", 0);
    public static final BindStatus BIND_CONNECTING = new BindStatus("BIND_CONNECTING", 1);
    public static final BindStatus BIND_CONNECTED = new BindStatus("BIND_CONNECTED", 2);
    public static final BindStatus BIND_CONNECT_FAILED = new BindStatus("BIND_CONNECT_FAILED", 3);

    static {
        BindStatus[] bindStatusArrC = c();
        f75993c = bindStatusArrC;
        f75994d = EnumEntriesKt.enumEntries(bindStatusArrC);
    }

    private BindStatus(String str, int i2) {
    }

    private static final /* synthetic */ BindStatus[] c() {
        return new BindStatus[]{BIND_NONE, BIND_CONNECTING, BIND_CONNECTED, BIND_CONNECT_FAILED};
    }

    @NotNull
    public static EnumEntries<BindStatus> getEntries() {
        return f75994d;
    }

    public static BindStatus valueOf(String str) {
        return (BindStatus) Enum.valueOf(BindStatus.class, str);
    }

    public static BindStatus[] values() {
        return (BindStatus[]) f75993c.clone();
    }
}