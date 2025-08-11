package com.govee.base_h71xx.sku_base.adjust.component.bean;

import androidx.annotation.Keep;
import com.govee.base2light.ble.BleUtil;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class NotDisturbInfo {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private int endHour;
    private int endMin;
    private boolean isEnable;
    private boolean isForever;
    private int startHour;
    private int startMin;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final NotDisturbInfo a(@NotNull byte[] bytes) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            NotDisturbInfo notDisturbInfo = new NotDisturbInfo(false, false, 0, 0, 0, 0, 63, null);
            byte b3 = bytes[0];
            BleProtocolConstants bleProtocolConstants = BleProtocolConstants.f77953a;
            notDisturbInfo.setEnable(b3 == bleProtocolConstants.M0());
            notDisturbInfo.setForever(bytes[1] == bleProtocolConstants.L0());
            if (BleUtil.getSignedInt(new byte[]{bytes[1], bytes[2], bytes[3], bytes[4]}) == 0) {
                notDisturbInfo.setForever(true);
            }
            if (notDisturbInfo.isForever()) {
                notDisturbInfo.setStartHour(0);
                notDisturbInfo.setStartMin(0);
                notDisturbInfo.setEndHour(23);
                notDisturbInfo.setEndMin(59);
                return notDisturbInfo;
            }
            notDisturbInfo.setStartHour(BleUtil.getUnsignedByte(bytes[1]));
            notDisturbInfo.setStartMin(BleUtil.getUnsignedByte(bytes[2]));
            notDisturbInfo.setEndHour(BleUtil.getUnsignedByte(bytes[3]));
            notDisturbInfo.setEndMin(BleUtil.getUnsignedByte(bytes[4]));
            return notDisturbInfo;
        }

        private Companion() {
        }
    }

    public NotDisturbInfo() {
        this(false, false, 0, 0, 0, 0, 63, null);
    }

    public static /* synthetic */ NotDisturbInfo copy$default(NotDisturbInfo notDisturbInfo, boolean z2, boolean z5, int i2, int i3, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z2 = notDisturbInfo.isEnable;
        }
        if ((i7 & 2) != 0) {
            z5 = notDisturbInfo.isForever;
        }
        if ((i7 & 4) != 0) {
            i2 = notDisturbInfo.startHour;
        }
        if ((i7 & 8) != 0) {
            i3 = notDisturbInfo.startMin;
        }
        if ((i7 & 16) != 0) {
            i5 = notDisturbInfo.endHour;
        }
        if ((i7 & 32) != 0) {
            i6 = notDisturbInfo.endMin;
        }
        int i8 = i5;
        int i9 = i6;
        return notDisturbInfo.copy(z2, z5, i2, i3, i8, i9);
    }

    @JvmStatic
    @NotNull
    public static final NotDisturbInfo parseInfo(@NotNull byte[] bArr) {
        return Companion.a(bArr);
    }

    public final boolean component1() {
        return this.isEnable;
    }

    public final boolean component2() {
        return this.isForever;
    }

    public final int component3() {
        return this.startHour;
    }

    public final int component4() {
        return this.startMin;
    }

    public final int component5() {
        return this.endHour;
    }

    public final int component6() {
        return this.endMin;
    }

    @NotNull
    public final NotDisturbInfo copy(boolean z2, boolean z5, int i2, int i3, int i5, int i6) {
        return new NotDisturbInfo(z2, z5, i2, i3, i5, i6);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotDisturbInfo)) {
            return false;
        }
        NotDisturbInfo notDisturbInfo = (NotDisturbInfo) obj;
        return this.isEnable == notDisturbInfo.isEnable && this.isForever == notDisturbInfo.isForever && this.startHour == notDisturbInfo.startHour && this.startMin == notDisturbInfo.startMin && this.endHour == notDisturbInfo.endHour && this.endMin == notDisturbInfo.endMin;
    }

    public final int getEndHour() {
        return this.endHour;
    }

    public final int getEndMin() {
        return this.endMin;
    }

    public final int getStartHour() {
        return this.startHour;
    }

    public final int getStartMin() {
        return this.startMin;
    }

    public int hashCode() {
        return (((((((((Boolean.hashCode(this.isEnable) * 31) + Boolean.hashCode(this.isForever)) * 31) + Integer.hashCode(this.startHour)) * 31) + Integer.hashCode(this.startMin)) * 31) + Integer.hashCode(this.endHour)) * 31) + Integer.hashCode(this.endMin);
    }

    public final boolean isEnable() {
        return this.isEnable;
    }

    public final boolean isForever() {
        return this.isForever;
    }

    public final void setEnable(boolean z2) {
        this.isEnable = z2;
    }

    public final void setEndHour(int i2) {
        this.endHour = i2;
    }

    public final void setEndMin(int i2) {
        this.endMin = i2;
    }

    public final void setForever(boolean z2) {
        this.isForever = z2;
    }

    public final void setStartHour(int i2) {
        this.startHour = i2;
    }

    public final void setStartMin(int i2) {
        this.startMin = i2;
    }

    @NotNull
    public String toString() {
        return "NotDisturbInfo(isEnable=" + this.isEnable + ", isForever=" + this.isForever + ", startHour=" + this.startHour + ", startMin=" + this.startMin + ", endHour=" + this.endHour + ", endMin=" + this.endMin + ")";
    }

    public NotDisturbInfo(boolean z2, boolean z5, int i2, int i3, int i5, int i6) {
        this.isEnable = z2;
        this.isForever = z5;
        this.startHour = i2;
        this.startMin = i3;
        this.endHour = i5;
        this.endMin = i6;
    }

    public /* synthetic */ NotDisturbInfo(boolean z2, boolean z5, int i2, int i3, int i5, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? false : z2, (i7 & 2) != 0 ? true : z5, (i7 & 4) != 0 ? 0 : i2, (i7 & 8) != 0 ? 0 : i3, (i7 & 16) != 0 ? 23 : i5, (i7 & 32) != 0 ? 59 : i6);
    }
}