package com.govee.base_h71xx.sku_base.adjust.notify_event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class UpdateConnectState {

    /* renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ UpdateConnectState[] f78401c;

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f78402d;
    public static final UpdateConnectState STATUS_ING = new UpdateConnectState("STATUS_ING", 0);
    public static final UpdateConnectState STATUS_FAIL = new UpdateConnectState("STATUS_FAIL", 1);
    public static final UpdateConnectState STATUS_DEVICE_CLOSE = new UpdateConnectState("STATUS_DEVICE_CLOSE", 2);

    static {
        UpdateConnectState[] updateConnectStateArrC = c();
        f78401c = updateConnectStateArrC;
        f78402d = EnumEntriesKt.enumEntries(updateConnectStateArrC);
    }

    private UpdateConnectState(String str, int i2) {
    }

    private static final /* synthetic */ UpdateConnectState[] c() {
        return new UpdateConnectState[]{STATUS_ING, STATUS_FAIL, STATUS_DEVICE_CLOSE};
    }

    @NotNull
    public static EnumEntries<UpdateConnectState> getEntries() {
        return f78402d;
    }

    public static UpdateConnectState valueOf(String str) {
        return (UpdateConnectState) Enum.valueOf(UpdateConnectState.class, str);
    }

    public static UpdateConnectState[] values() {
        return (UpdateConnectState[]) f78401c.clone();
    }
}