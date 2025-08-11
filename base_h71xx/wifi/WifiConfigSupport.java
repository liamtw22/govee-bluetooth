package com.govee.base_h71xx.wifi;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class WifiConfigSupport implements Serializable {
    private final boolean bleDisconnectCloseAc;
    private final boolean isCanPhysicalBtnBack;
    private final boolean supportSkip;

    public WifiConfigSupport() {
        this(false, false, false, 7, null);
    }

    public static /* synthetic */ WifiConfigSupport copy$default(WifiConfigSupport wifiConfigSupport, boolean z2, boolean z5, boolean z6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = wifiConfigSupport.isCanPhysicalBtnBack;
        }
        if ((i2 & 2) != 0) {
            z5 = wifiConfigSupport.supportSkip;
        }
        if ((i2 & 4) != 0) {
            z6 = wifiConfigSupport.bleDisconnectCloseAc;
        }
        return wifiConfigSupport.copy(z2, z5, z6);
    }

    public final boolean component1() {
        return this.isCanPhysicalBtnBack;
    }

    public final boolean component2() {
        return this.supportSkip;
    }

    public final boolean component3() {
        return this.bleDisconnectCloseAc;
    }

    @NotNull
    public final WifiConfigSupport copy(boolean z2, boolean z5, boolean z6) {
        return new WifiConfigSupport(z2, z5, z6);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WifiConfigSupport)) {
            return false;
        }
        WifiConfigSupport wifiConfigSupport = (WifiConfigSupport) obj;
        return this.isCanPhysicalBtnBack == wifiConfigSupport.isCanPhysicalBtnBack && this.supportSkip == wifiConfigSupport.supportSkip && this.bleDisconnectCloseAc == wifiConfigSupport.bleDisconnectCloseAc;
    }

    public final boolean getBleDisconnectCloseAc() {
        return this.bleDisconnectCloseAc;
    }

    public final boolean getSupportSkip() {
        return this.supportSkip;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.isCanPhysicalBtnBack) * 31) + Boolean.hashCode(this.supportSkip)) * 31) + Boolean.hashCode(this.bleDisconnectCloseAc);
    }

    public final boolean isCanPhysicalBtnBack() {
        return this.isCanPhysicalBtnBack;
    }

    @NotNull
    public String toString() {
        return "WifiConfigSupport(isCanPhysicalBtnBack=" + this.isCanPhysicalBtnBack + ", supportSkip=" + this.supportSkip + ", bleDisconnectCloseAc=" + this.bleDisconnectCloseAc + ")";
    }

    public WifiConfigSupport(boolean z2, boolean z5, boolean z6) {
        this.isCanPhysicalBtnBack = z2;
        this.supportSkip = z5;
        this.bleDisconnectCloseAc = z6;
    }

    public /* synthetic */ WifiConfigSupport(boolean z2, boolean z5, boolean z6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z2, (i2 & 2) != 0 ? false : z5, (i2 & 4) != 0 ? false : z6);
    }
}