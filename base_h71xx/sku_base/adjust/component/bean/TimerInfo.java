package com.govee.base_h71xx.sku_base.adjust.component.bean;

import androidx.annotation.Keep;
import com.govee.base2home.util.TimeFormatM;
import com.govee.base2light.ble.BleUtil;
import com.govee.base2light.util.NumUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class TimerInfo implements Serializable {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private boolean enable;
    private byte enableAndSwitch;
    private int group;
    private int hour;
    private int min;
    private boolean open;
    private byte repeat;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a(int i2) {
            RangesKt.coerceAtLeast(i2, 0);
            RangesKt.coerceAtMost(i2, 23);
            return i2;
        }

        public final int b(int i2) {
            RangesKt.coerceAtLeast(i2, 0);
            RangesKt.coerceAtMost(i2, 59);
            return i2;
        }

        @JvmStatic
        @NotNull
        public final TimerInfo c(@NotNull byte[] validBytes) {
            Intrinsics.checkNotNullParameter(validBytes, "validBytes");
            TimerInfo timerInfo = new TimerInfo(0, false, false, (byte) 0, 0, 0, (byte) 0, 127, null);
            timerInfo.setGroup(BleUtil.getUnsignedByte(validBytes[0]));
            timerInfo.setEnable(((byte) (validBytes[1] & (-16))) == Byte.MIN_VALUE);
            timerInfo.setOpen(((byte) (validBytes[1] & 15)) == 1);
            timerInfo.setEnableAndSwitch(e(timerInfo.getEnable(), timerInfo.getOpen()));
            timerInfo.setHour(a(BleUtil.getUnsignedByte(validBytes[2])));
            timerInfo.setMin(b(BleUtil.getUnsignedByte(validBytes[3])));
            timerInfo.setRepeat(validBytes[4]);
            return timerInfo;
        }

        @JvmStatic
        @NotNull
        public final List<TimerInfo> d(int i2, @NotNull List<byte[]> validBytes) {
            Intrinsics.checkNotNullParameter(validBytes, "validBytes");
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            for (byte[] bArr : validBytes) {
                int i5 = i3 + 1;
                TimerInfo timerInfo = new TimerInfo(0, false, false, (byte) 0, 0, 0, (byte) 0, 127, null);
                timerInfo.setGroup(i2 + i3);
                timerInfo.setEnable(((byte) (bArr[0] & (-16))) == Byte.MIN_VALUE);
                timerInfo.setOpen(((byte) (bArr[0] & 15)) == 1);
                timerInfo.setEnableAndSwitch(e(timerInfo.getEnable(), timerInfo.getOpen()));
                timerInfo.setHour(a(BleUtil.getUnsignedByte(bArr[1])));
                timerInfo.setMin(b(BleUtil.getUnsignedByte(bArr[2])));
                timerInfo.setRepeat(bArr[3]);
                arrayList.add(timerInfo);
                i3 = i5;
            }
            return arrayList;
        }

        public final byte e(boolean z2, boolean z5) {
            return (byte) (Integer.parseInt((z2 ? 1 : 0) + "000000" + (z5 ? 1 : 0), CharsKt.checkRadix(2)) & 255);
        }

        private Companion() {
        }
    }

    @Keep
    public static final class TimeInfoListContainer {

        @NotNull
        private List<TimerInfo> list;

        public TimeInfoListContainer(@NotNull List<TimerInfo> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            this.list = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TimeInfoListContainer copy$default(TimeInfoListContainer timeInfoListContainer, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = timeInfoListContainer.list;
            }
            return timeInfoListContainer.copy(list);
        }

        @NotNull
        public final List<TimerInfo> component1() {
            return this.list;
        }

        @NotNull
        public final TimeInfoListContainer copy(@NotNull List<TimerInfo> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            return new TimeInfoListContainer(list);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof TimeInfoListContainer) && Intrinsics.areEqual(this.list, ((TimeInfoListContainer) obj).list);
        }

        @NotNull
        public final List<TimerInfo> getList() {
            return this.list;
        }

        public int hashCode() {
            return this.list.hashCode();
        }

        public final void setList(@NotNull List<TimerInfo> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.list = list;
        }

        @NotNull
        public String toString() {
            return "TimeInfoListContainer(list=" + this.list + ")";
        }
    }

    public TimerInfo() {
        this(0, false, false, (byte) 0, 0, 0, (byte) 0, 127, null);
    }

    public static /* synthetic */ TimerInfo copy$default(TimerInfo timerInfo, int i2, boolean z2, boolean z5, byte b3, int i3, int i5, byte b5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i2 = timerInfo.group;
        }
        if ((i6 & 2) != 0) {
            z2 = timerInfo.enable;
        }
        if ((i6 & 4) != 0) {
            z5 = timerInfo.open;
        }
        if ((i6 & 8) != 0) {
            b3 = timerInfo.enableAndSwitch;
        }
        if ((i6 & 16) != 0) {
            i3 = timerInfo.hour;
        }
        if ((i6 & 32) != 0) {
            i5 = timerInfo.min;
        }
        if ((i6 & 64) != 0) {
            b5 = timerInfo.repeat;
        }
        int i7 = i5;
        byte b6 = b5;
        int i8 = i3;
        boolean z6 = z5;
        return timerInfo.copy(i2, z2, z6, b3, i8, i7, b6);
    }

    @JvmStatic
    @NotNull
    public static final TimerInfo parseBytes(@NotNull byte[] bArr) {
        return Companion.c(bArr);
    }

    @JvmStatic
    @NotNull
    public static final List<TimerInfo> parseBytes4List(int i2, @NotNull List<byte[]> list) {
        return Companion.d(i2, list);
    }

    public final void checkTimeFormat() {
        this.hour = NumUtil.checkNum(this.hour, 0, 23);
        this.min = NumUtil.checkNum(this.min, 0, 59);
    }

    @NotNull
    public final TimerInfo clone() {
        return new TimerInfo(this.group, this.enable, this.open, this.enableAndSwitch, this.hour, this.min, this.repeat);
    }

    public final int component1() {
        return this.group;
    }

    public final boolean component2() {
        return this.enable;
    }

    public final boolean component3() {
        return this.open;
    }

    public final byte component4() {
        return this.enableAndSwitch;
    }

    public final int component5() {
        return this.hour;
    }

    public final int component6() {
        return this.min;
    }

    public final byte component7() {
        return this.repeat;
    }

    @NotNull
    public final TimerInfo copy(int i2, boolean z2, boolean z5, byte b3, int i3, int i5, byte b5) {
        return new TimerInfo(i2, z2, z5, b3, i3, i5, b5);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimerInfo)) {
            return false;
        }
        TimerInfo timerInfo = (TimerInfo) obj;
        return this.group == timerInfo.group && this.enable == timerInfo.enable && this.open == timerInfo.open && this.enableAndSwitch == timerInfo.enableAndSwitch && this.hour == timerInfo.hour && this.min == timerInfo.min && this.repeat == timerInfo.repeat;
    }

    @NotNull
    public final String getDisplayTimeStr() {
        String strW = TimeFormatM.getInstance().w(this.hour, this.min);
        Intrinsics.checkNotNullExpressionValue(strW, "formatTimeToHM_4_Light(...)");
        return strW;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final byte getEnableAndSwitch() {
        return this.enableAndSwitch;
    }

    public final int getGroup() {
        return this.group;
    }

    public final int getHour() {
        return this.hour;
    }

    public final int getMin() {
        return this.min;
    }

    public final boolean getOpen() {
        return this.open;
    }

    public final byte getRepeat() {
        return this.repeat;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.group) * 31) + Boolean.hashCode(this.enable)) * 31) + Boolean.hashCode(this.open)) * 31) + Byte.hashCode(this.enableAndSwitch)) * 31) + Integer.hashCode(this.hour)) * 31) + Integer.hashCode(this.min)) * 31) + Byte.hashCode(this.repeat);
    }

    public final void setEnable(boolean z2) {
        this.enable = z2;
    }

    public final void setEnableAndSwitch(byte b3) {
        this.enableAndSwitch = b3;
    }

    public final void setGroup(int i2) {
        this.group = i2;
    }

    public final void setHour(int i2) {
        this.hour = i2;
    }

    public final void setMin(int i2) {
        this.min = i2;
    }

    public final void setOpen(boolean z2) {
        this.open = z2;
    }

    public final void setRepeat(byte b3) {
        this.repeat = b3;
    }

    @NotNull
    public String toString() {
        int i2 = this.group;
        boolean z2 = this.enable;
        boolean z5 = this.open;
        byte b3 = this.enableAndSwitch;
        return "TimerInfo(group=" + i2 + ", enable=" + z2 + ", open=" + z5 + ", enableAndSwitch=" + ((int) b3) + ", hour=" + this.hour + ", min=" + this.min + ", repeat=" + ((int) this.repeat) + ")";
    }

    public TimerInfo(int i2, boolean z2, boolean z5, byte b3, int i3, int i5, byte b5) {
        this.group = i2;
        this.enable = z2;
        this.open = z5;
        this.enableAndSwitch = b3;
        this.hour = i3;
        this.min = i5;
        this.repeat = b5;
    }

    public /* synthetic */ TimerInfo(int i2, boolean z2, boolean z5, byte b3, int i3, int i5, byte b5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? -1 : i2, (i6 & 2) != 0 ? false : z2, (i6 & 4) != 0 ? false : z5, (i6 & 8) != 0 ? (byte) 0 : b3, (i6 & 16) != 0 ? 0 : i3, (i6 & 32) != 0 ? 0 : i5, (i6 & 64) != 0 ? Byte.MIN_VALUE : b5);
    }
}