package com.govee.base_h71xx.sku_base.adjust.component.bean;

import androidx.annotation.Keep;
import com.govee.base2home.pact.BleUtil;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class DelayOffInfo {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private int isOpen;
    private int leaveSecond;
    private int min;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final DelayOffInfo a(@NotNull byte[] bytes) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            DelayOffInfo delayOffInfo = new DelayOffInfo(0, 0, 0, 7, null);
            delayOffInfo.setOpen(BleUtil.getUnsignedByte(bytes[0]));
            delayOffInfo.setMin(BleUtil.getSignedInt(new byte[]{bytes[1], bytes[2]}, true));
            delayOffInfo.setLeaveSecond(BleUtil.getSignedInt(new byte[]{bytes[3], bytes[4], bytes[5]}, true));
            return delayOffInfo;
        }

        private Companion() {
        }
    }

    public DelayOffInfo() {
        this(0, 0, 0, 7, null);
    }

    public static /* synthetic */ DelayOffInfo copy$default(DelayOffInfo delayOffInfo, int i2, int i3, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i2 = delayOffInfo.isOpen;
        }
        if ((i6 & 2) != 0) {
            i3 = delayOffInfo.min;
        }
        if ((i6 & 4) != 0) {
            i5 = delayOffInfo.leaveSecond;
        }
        return delayOffInfo.copy(i2, i3, i5);
    }

    @JvmStatic
    @NotNull
    public static final DelayOffInfo parseInfo(@NotNull byte[] bArr) {
        return Companion.a(bArr);
    }

    public final int component1() {
        return this.isOpen;
    }

    public final int component2() {
        return this.min;
    }

    public final int component3() {
        return this.leaveSecond;
    }

    @NotNull
    public final DelayOffInfo copy(int i2, int i3, int i5) {
        return new DelayOffInfo(i2, i3, i5);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DelayOffInfo)) {
            return false;
        }
        DelayOffInfo delayOffInfo = (DelayOffInfo) obj;
        return this.isOpen == delayOffInfo.isOpen && this.min == delayOffInfo.min && this.leaveSecond == delayOffInfo.leaveSecond;
    }

    public final int getLeaveSecond() {
        return this.leaveSecond;
    }

    public final int getMin() {
        return this.min;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.isOpen) * 31) + Integer.hashCode(this.min)) * 31) + Integer.hashCode(this.leaveSecond);
    }

    public final int isOpen() {
        return this.isOpen;
    }

    public final void setLeaveSecond(int i2) {
        this.leaveSecond = i2;
    }

    public final void setMin(int i2) {
        this.min = i2;
    }

    public final void setOpen(int i2) {
        this.isOpen = i2;
    }

    @NotNull
    public String toString() {
        return "DelayOffInfo(isOpen=" + this.isOpen + ", min=" + this.min + ", leaveSecond=" + this.leaveSecond + ")";
    }

    public DelayOffInfo(int i2, int i3, int i5) {
        this.isOpen = i2;
        this.min = i3;
        this.leaveSecond = i5;
    }

    public /* synthetic */ DelayOffInfo(int i2, int i3, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? 0 : i2, (i6 & 2) != 0 ? 0 : i3, (i6 & 4) != 0 ? 0 : i5);
    }
}