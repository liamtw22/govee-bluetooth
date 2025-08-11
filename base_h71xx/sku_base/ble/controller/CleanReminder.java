package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2kt.utils.BleUtils;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class CleanReminder implements Serializable {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private int isOpenInt;
    private int remainCleanTime;
    private int setCleanHour;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CleanReminder a(@NotNull byte[] validBytes) {
            Intrinsics.checkNotNullParameter(validBytes, "validBytes");
            byte b3 = validBytes[0];
            BleUtils.Companion companion = BleUtils.f35496a;
            return new CleanReminder(b3, companion.H(validBytes[1]), companion.H(validBytes[2]));
        }

        @NotNull
        public final CleanReminder b(@NotNull byte[] validBytes) {
            Intrinsics.checkNotNullParameter(validBytes, "validBytes");
            return new CleanReminder(validBytes[0], validBytes[1], validBytes[2]);
        }

        private Companion() {
        }
    }

    public CleanReminder() {
        this(0, 0, 0, 7, null);
    }

    public static /* synthetic */ CleanReminder copy$default(CleanReminder cleanReminder, int i2, int i3, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i2 = cleanReminder.isOpenInt;
        }
        if ((i6 & 2) != 0) {
            i3 = cleanReminder.setCleanHour;
        }
        if ((i6 & 4) != 0) {
            i5 = cleanReminder.remainCleanTime;
        }
        return cleanReminder.copy(i2, i3, i5);
    }

    public final int component1() {
        return this.isOpenInt;
    }

    public final int component2() {
        return this.setCleanHour;
    }

    public final int component3() {
        return this.remainCleanTime;
    }

    @NotNull
    public final CleanReminder copy(int i2, int i3, int i5) {
        return new CleanReminder(i2, i3, i5);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CleanReminder)) {
            return false;
        }
        CleanReminder cleanReminder = (CleanReminder) obj;
        return this.isOpenInt == cleanReminder.isOpenInt && this.setCleanHour == cleanReminder.setCleanHour && this.remainCleanTime == cleanReminder.remainCleanTime;
    }

    public final int getRemainCleanTime() {
        return this.remainCleanTime;
    }

    public final int getSetCleanHour() {
        return this.setCleanHour;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.isOpenInt) * 31) + Integer.hashCode(this.setCleanHour)) * 31) + Integer.hashCode(this.remainCleanTime);
    }

    public final boolean isOpen() {
        return this.isOpenInt == 1;
    }

    public final int isOpenInt() {
        return this.isOpenInt;
    }

    public final void setOpenInt(int i2) {
        this.isOpenInt = i2;
    }

    public final void setRemainCleanTime(int i2) {
        this.remainCleanTime = i2;
    }

    public final void setSetCleanHour(int i2) {
        this.setCleanHour = i2;
    }

    @NotNull
    public String toString() {
        return "CleanReminder(isOpenInt=" + this.isOpenInt + ", setCleanHour=" + this.setCleanHour + ", remainCleanTime=" + this.remainCleanTime + ")";
    }

    public CleanReminder(int i2, int i3, int i5) {
        this.isOpenInt = i2;
        this.setCleanHour = i3;
        this.remainCleanTime = i5;
    }

    public /* synthetic */ CleanReminder(int i2, int i3, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? 0 : i2, (i6 & 2) != 0 ? 72 : i3, (i6 & 4) != 0 ? 0 : i5);
    }
}