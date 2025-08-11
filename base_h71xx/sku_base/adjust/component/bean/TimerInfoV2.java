package com.govee.base_h71xx.sku_base.adjust.component.bean;

import androidx.annotation.Keep;
import com.govee.base2home.util.TimeFormatM;
import com.govee.base2kt.utils.BleUtils;
import com.govee.base2light.ble.BleUtil;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class TimerInfoV2 implements Serializable {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private int area;
    private boolean autoClose;
    private int autoModeGear;
    private byte autoModeType;
    private boolean enable;
    private byte enableAndSwitch;
    private int group;
    private int hour;
    private int humidifyValue;
    private boolean isEdit;
    private int isSwitchComfortable;
    private int min;
    private int mode;
    private int modeValue;
    private boolean nightLightSwitch;
    private boolean open;
    private byte repeat;
    private boolean rewuSwitch;
    private boolean shakeSwitch;
    private int targetHum;
    private int temp;
    private int vpdHigh;
    private int vpdLow;

    @SourceDebugExtension({"SMAP\nTimerInfoV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimerInfoV2.kt\ncom/govee/base_h71xx/sku_base/adjust/component/bean/TimerInfoV2$Companion\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,407:1\n63#2,4:408\n*S KotlinDebug\n*F\n+ 1 TimerInfoV2.kt\ncom/govee/base_h71xx/sku_base/adjust/component/bean/TimerInfoV2$Companion\n*L\n121#1:408,4\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final int a(int i2) {
            RangesKt.coerceAtLeast(i2, 0);
            RangesKt.coerceAtMost(i2, 23);
            return i2;
        }

        private final int b(int i2) {
            RangesKt.coerceAtLeast(i2, 0);
            RangesKt.coerceAtMost(i2, 23);
            return i2;
        }

        public static /* synthetic */ TimerInfoV2 parseBytes$default(Companion companion, byte[] bArr, boolean z2, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                z2 = false;
            }
            return companion.c(bArr, z2);
        }

        public static /* synthetic */ List parseMultiReplyBytes$default(Companion companion, byte[] bArr, boolean z2, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                z2 = false;
            }
            return companion.h(bArr, z2);
        }

        public static /* synthetic */ List parseMultiReplyH7149Bytes$default(Companion companion, byte[] bArr, boolean z2, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                z2 = false;
            }
            return companion.i(bArr, z2);
        }

        public static /* synthetic */ byte transformEnableAndSwitch$default(Companion companion, boolean z2, boolean z5, boolean z6, boolean z7, boolean z8, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                z6 = false;
            }
            if ((i2 & 8) != 0) {
                z7 = false;
            }
            if ((i2 & 16) != 0) {
                z8 = false;
            }
            return companion.j(z2, z5, z6, z7, z8);
        }

        @JvmStatic
        @NotNull
        public final TimerInfoV2 c(@NotNull byte[] validBytes, boolean z2) {
            Intrinsics.checkNotNullParameter(validBytes, "validBytes");
            TimerInfoV2 timerInfoV2 = new TimerInfoV2(0, false, false, (byte) 0, 0, 0, (byte) 0, 0, 0, 511, null);
            timerInfoV2.setGroup(BleUtil.getUnsignedByte(validBytes[0]));
            if (z2) {
                boolean[] bytes4Bit = BleUtil.parseBytes4Bit(validBytes[1]);
                if (bytes4Bit.length > 3) {
                    timerInfoV2.setEnable(bytes4Bit[0]);
                    timerInfoV2.setOpen(bytes4Bit[bytes4Bit.length - 1]);
                    timerInfoV2.setNightLightSwitch(bytes4Bit[bytes4Bit.length - 2]);
                    timerInfoV2.setRewuSwitch(bytes4Bit[bytes4Bit.length - 3]);
                    timerInfoV2.setShakeSwitch(bytes4Bit[bytes4Bit.length - 4]);
                }
                timerInfoV2.setEnableAndSwitch(j(timerInfoV2.getEnable(), timerInfoV2.getOpen(), timerInfoV2.getNightLightSwitch(), timerInfoV2.getRewuSwitch(), timerInfoV2.getShakeSwitch()));
            } else {
                timerInfoV2.setEnable(((byte) (validBytes[1] & (-16))) == Byte.MIN_VALUE);
                timerInfoV2.setOpen(((byte) (validBytes[1] & 15)) == 1);
                timerInfoV2.setEnableAndSwitch(transformEnableAndSwitch$default(this, timerInfoV2.getEnable(), timerInfoV2.getOpen(), false, false, false, 28, null));
            }
            timerInfoV2.setHour(a(BleUtil.getUnsignedByte(validBytes[2])));
            timerInfoV2.setMin(b(BleUtil.getUnsignedByte(validBytes[3])));
            timerInfoV2.setRepeat(validBytes[4]);
            timerInfoV2.setMode(validBytes[5]);
            timerInfoV2.setModeValue(validBytes[6]);
            timerInfoV2.setSwitchComfortable(BleUtil.getUnsignedByte(validBytes[7]));
            return timerInfoV2;
        }

        @JvmStatic
        @NotNull
        public final TimerInfoV2 d(@NotNull byte[] validBytes) {
            Intrinsics.checkNotNullParameter(validBytes, "validBytes");
            TimerInfoV2 timerInfoV2 = new TimerInfoV2(0, false, false, (byte) 0, 0, 0, (byte) 0, 0, 0, 511, null);
            timerInfoV2.setGroup(BleUtil.getUnsignedByte(validBytes[0]));
            timerInfoV2.setEnable(((byte) (validBytes[1] & (-16))) == Byte.MIN_VALUE);
            timerInfoV2.setOpen(((byte) (validBytes[1] & 15)) == 1);
            timerInfoV2.setEnableAndSwitch(transformEnableAndSwitch$default(this, timerInfoV2.getEnable(), timerInfoV2.getOpen(), false, false, false, 28, null));
            timerInfoV2.setHour(a(BleUtil.getUnsignedByte(validBytes[2])));
            timerInfoV2.setMin(b(BleUtil.getUnsignedByte(validBytes[3])));
            timerInfoV2.setRepeat(validBytes[4]);
            timerInfoV2.setMode(validBytes[5]);
            timerInfoV2.setModeValue(validBytes[6]);
            timerInfoV2.setArea(BleUtil.getSignedInt(new byte[]{validBytes[7], validBytes[8]}, true));
            return timerInfoV2;
        }

        @JvmStatic
        @NotNull
        public final TimerInfoV2 e(@NotNull byte[] validBytes) {
            Intrinsics.checkNotNullParameter(validBytes, "validBytes");
            TimerInfoV2 timerInfoV2 = new TimerInfoV2(0, false, false, (byte) 0, 0, 0, (byte) 0, 0, 0, 511, null);
            timerInfoV2.setGroup(BleUtil.getUnsignedByte(validBytes[0]));
            boolean[] bytes4Bit = BleUtil.parseBytes4Bit(validBytes[1]);
            if (bytes4Bit.length > 3) {
                timerInfoV2.setEnable(bytes4Bit[0]);
                timerInfoV2.setOpen(bytes4Bit[bytes4Bit.length - 1]);
            }
            timerInfoV2.setEnableAndSwitch(transformEnableAndSwitch$default(this, timerInfoV2.getEnable(), timerInfoV2.getOpen(), false, false, false, 28, null));
            timerInfoV2.setHour(a(BleUtil.getUnsignedByte(validBytes[2])));
            timerInfoV2.setMin(b(BleUtil.getUnsignedByte(validBytes[3])));
            timerInfoV2.setRepeat(validBytes[4]);
            byte b3 = validBytes[5];
            byte b5 = validBytes[6];
            timerInfoV2.setMode(b3);
            timerInfoV2.setModeValue(b5);
            if (timerInfoV2.getMode() == BleProtocolConstants.f77953a.f0()) {
                timerInfoV2.setTemp(b5);
                timerInfoV2.setModeValue(0);
            }
            return timerInfoV2;
        }

        @JvmStatic
        @NotNull
        public final TimerInfoV2 f(@NotNull byte[] validBytes) {
            Intrinsics.checkNotNullParameter(validBytes, "validBytes");
            TimerInfoV2 timerInfoV2 = new TimerInfoV2(0, false, false, (byte) 0, 0, 0, (byte) 0, 0, 0, 511, null);
            timerInfoV2.setGroup(BleUtil.getUnsignedByte(validBytes[0]));
            boolean[] bytes4Bit = BleUtil.parseBytes4Bit(validBytes[1]);
            if (bytes4Bit.length > 3) {
                timerInfoV2.setEnable(bytes4Bit[0]);
                timerInfoV2.setOpen(bytes4Bit[bytes4Bit.length - 1]);
            }
            timerInfoV2.setEnableAndSwitch(transformEnableAndSwitch$default(this, timerInfoV2.getEnable(), timerInfoV2.getOpen(), false, false, false, 28, null));
            timerInfoV2.setHour(a(BleUtil.getUnsignedByte(validBytes[2])));
            timerInfoV2.setMin(b(BleUtil.getUnsignedByte(validBytes[3])));
            timerInfoV2.setRepeat(validBytes[4]);
            BleUtils.Companion companion = BleUtils.f35496a;
            int iH = companion.H(validBytes[5]);
            int iH2 = companion.H(validBytes[6]);
            timerInfoV2.setMode(iH);
            timerInfoV2.setModeValue(iH2);
            if (timerInfoV2.getMode() == BleProtocolConstants.f77953a.f0()) {
                timerInfoV2.setTargetHum(iH2);
                timerInfoV2.setAutoModeGear(BleUtil.getUnsignedByte(validBytes[7]));
            }
            return timerInfoV2;
        }

        @JvmStatic
        @NotNull
        public final List<TimerInfoV2> g(@Nullable byte[] bArr) {
            SafeLog.Companion companion = SafeLog.Companion;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.i("TimerInfoV2", "parseH7152MultiReplyBytes() size = " + (bArr != null ? Integer.valueOf(bArr.length) : null) + " ");
            }
            if (bArr == null || bArr.length == 0 || bArr.length % 7 != 0) {
                return CollectionsKt.emptyList();
            }
            companion.i("TimerInfoV2", "validBytes: " + BleUtil.bytesToHexString(bArr));
            ArrayList arrayList = new ArrayList();
            int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, bArr.length + (-1), 7);
            if (progressionLastElement >= 0) {
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    int i5 = i2 + 1;
                    SafeLog.Companion.i("TimerInfoV2", "parseMultiReplyBytes(): " + i2 + ", " + i3);
                    TimerInfoV2 timerInfoV2 = new TimerInfoV2(0, false, false, (byte) 0, 0, 0, (byte) 0, 0, 0, 511, null);
                    timerInfoV2.setGroup(i2);
                    boolean[] bytes4Bit = BleUtil.parseBytes4Bit(bArr[i3]);
                    if (bytes4Bit.length > 3) {
                        timerInfoV2.setEnable(bytes4Bit[0]);
                        timerInfoV2.setOpen(bytes4Bit[bytes4Bit.length - 1]);
                    }
                    timerInfoV2.setEnableAndSwitch(transformEnableAndSwitch$default(this, timerInfoV2.getEnable(), timerInfoV2.getOpen(), false, false, false, 28, null));
                    timerInfoV2.setHour(a(BleUtil.getUnsignedByte(bArr[i3 + 1])));
                    timerInfoV2.setMin(b(BleUtil.getUnsignedByte(bArr[i3 + 2])));
                    timerInfoV2.setRepeat(bArr[i3 + 3]);
                    BleUtils.Companion companion2 = BleUtils.f35496a;
                    timerInfoV2.setMode(companion2.H(bArr[i3 + 4]));
                    if (timerInfoV2.getMode() == BleProtocolConstants.f77953a.f0()) {
                        timerInfoV2.setTargetHum(companion2.H(bArr[i3 + 5]));
                        timerInfoV2.setModeValue(0);
                        timerInfoV2.setAutoModeGear(companion2.H(bArr[i3 + 6]));
                    } else {
                        timerInfoV2.setModeValue(companion2.H(bArr[i3 + 5]));
                    }
                    arrayList.add(timerInfoV2);
                    if (i3 == progressionLastElement) {
                        break;
                    }
                    i3 += 7;
                    i2 = i5;
                }
            }
            return arrayList;
        }

        @JvmStatic
        @NotNull
        public final List<TimerInfoV2> h(@Nullable byte[] bArr, boolean z2) {
            Companion companion;
            if (bArr == null || bArr.length == 0) {
                return CollectionsKt.emptyList();
            }
            SafeLog.Companion.i("TimerInfoV2", "validBytes: " + BleUtil.bytesToHexString(bArr));
            ArrayList arrayList = new ArrayList();
            int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, bArr.length + (-1), 7);
            if (progressionLastElement >= 0) {
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    int i5 = i2 + 1;
                    SafeLog.Companion.i("TimerInfoV2", "parseMultiReplyBytes(): " + i2 + ", " + i3);
                    TimerInfoV2 timerInfoV2 = new TimerInfoV2(0, false, false, (byte) 0, 0, 0, (byte) 0, 0, 0, 511, null);
                    timerInfoV2.setGroup(i2);
                    if (z2) {
                        boolean[] bytes4Bit = BleUtil.parseBytes4Bit(bArr[i3]);
                        if (bytes4Bit.length > 3) {
                            timerInfoV2.setEnable(bytes4Bit[0]);
                            timerInfoV2.setOpen(bytes4Bit[bytes4Bit.length - 1]);
                            timerInfoV2.setNightLightSwitch(bytes4Bit[bytes4Bit.length - 2]);
                            timerInfoV2.setRewuSwitch(bytes4Bit[bytes4Bit.length - 3]);
                            timerInfoV2.setShakeSwitch(bytes4Bit[bytes4Bit.length - 4]);
                        }
                        companion = this;
                        timerInfoV2.setEnableAndSwitch(companion.j(timerInfoV2.getEnable(), timerInfoV2.getOpen(), timerInfoV2.getNightLightSwitch(), timerInfoV2.getRewuSwitch(), timerInfoV2.getShakeSwitch()));
                    } else {
                        timerInfoV2.setEnable(((byte) (bArr[i3] & (-16))) == Byte.MIN_VALUE);
                        timerInfoV2.setOpen(((byte) (bArr[i3] & 15)) == 1);
                        companion = this;
                        timerInfoV2.setEnableAndSwitch(transformEnableAndSwitch$default(companion, timerInfoV2.getEnable(), timerInfoV2.getOpen(), false, false, false, 28, null));
                    }
                    timerInfoV2.setHour(companion.a(BleUtil.getUnsignedByte(bArr[i3 + 1])));
                    timerInfoV2.setMin(companion.b(BleUtil.getUnsignedByte(bArr[i3 + 2])));
                    timerInfoV2.setRepeat(bArr[i3 + 3]);
                    timerInfoV2.setMode(bArr[i3 + 4]);
                    timerInfoV2.setModeValue(bArr[i3 + 5]);
                    timerInfoV2.setSwitchComfortable(BleUtil.getUnsignedByte(bArr[i3 + 6]));
                    arrayList.add(timerInfoV2);
                    if (i3 == progressionLastElement) {
                        break;
                    }
                    i3 += 7;
                    i2 = i5;
                }
            }
            return arrayList;
        }

        @JvmStatic
        @NotNull
        public final List<TimerInfoV2> i(@Nullable byte[] bArr, boolean z2) {
            boolean z5;
            boolean z6;
            Companion companion;
            if (bArr == null || bArr.length == 0) {
                return CollectionsKt.emptyList();
            }
            SafeLog.Companion.i("TimerInfoV2", "validBytes: " + BleUtil.bytesToHexString(bArr));
            ArrayList arrayList = new ArrayList();
            boolean z7 = false;
            int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, bArr.length + (-1), 10);
            if (progressionLastElement >= 0) {
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    int i5 = i2 + 1;
                    SafeLog.Companion.i("TimerInfoV2", "parseMultiReplyBytes(): " + i2 + ", " + i3);
                    TimerInfoV2 timerInfoV2 = new TimerInfoV2(0, false, false, (byte) 0, 0, 0, (byte) 0, 0, 0, 511, null);
                    timerInfoV2.setGroup(i2);
                    if (z2) {
                        z5 = z7;
                        z6 = true;
                        boolean[] bytes4Bit = BleUtil.parseBytes4Bit(bArr[i3]);
                        if (bytes4Bit.length > 3) {
                            timerInfoV2.setEnable(bytes4Bit[z5 ? 1 : 0]);
                            timerInfoV2.setOpen(bytes4Bit[bytes4Bit.length - 1]);
                            timerInfoV2.setNightLightSwitch(bytes4Bit[bytes4Bit.length - 2]);
                        }
                        companion = this;
                        timerInfoV2.setEnableAndSwitch(transformEnableAndSwitch$default(companion, timerInfoV2.getEnable(), timerInfoV2.getOpen(), timerInfoV2.getNightLightSwitch(), false, false, 24, null));
                    } else {
                        timerInfoV2.setEnable(((byte) (bArr[i3] & (-16))) == Byte.MIN_VALUE ? true : z7);
                        timerInfoV2.setOpen(((byte) (bArr[i3] & 15)) == 1 ? true : z7);
                        z5 = z7;
                        z6 = true;
                        companion = this;
                        timerInfoV2.setEnableAndSwitch(transformEnableAndSwitch$default(companion, timerInfoV2.getEnable(), timerInfoV2.getOpen(), false, false, false, 28, null));
                    }
                    timerInfoV2.setHour(companion.a(BleUtil.getUnsignedByte(bArr[i3 + 1])));
                    timerInfoV2.setMin(companion.b(BleUtil.getUnsignedByte(bArr[i3 + 2])));
                    timerInfoV2.setRepeat(bArr[i3 + 3]);
                    timerInfoV2.setMode(bArr[i3 + 4]);
                    timerInfoV2.setModeValue(bArr[i3 + 5]);
                    timerInfoV2.setAutoModeType(bArr[i3 + 6]);
                    int unsignedByte = BleUtil.getUnsignedByte(bArr[i3 + 7]);
                    timerInfoV2.setHumidifyValue(unsignedByte & 127);
                    if ((unsignedByte >> 7) != z6) {
                        z6 = z5;
                    }
                    timerInfoV2.setAutoClose(z6);
                    timerInfoV2.setVpdLow(BleUtil.getUnsignedByte(bArr[i3 + 8]));
                    timerInfoV2.setVpdHigh(BleUtil.getUnsignedByte(bArr[i3 + 9]));
                    arrayList.add(timerInfoV2);
                    if (i3 == progressionLastElement) {
                        break;
                    }
                    i3 += 10;
                    i2 = i5;
                    z7 = z5;
                }
            }
            return arrayList;
        }

        public final byte j(boolean z2, boolean z5, boolean z6, boolean z7, boolean z8) {
            return (byte) (Integer.parseInt((z2 ? 1 : 0) + "000" + (z8 ? 1 : 0) + (z7 ? 1 : 0) + (z6 ? 1 : 0) + (z5 ? 1 : 0), CharsKt.checkRadix(2)) & 255);
        }

        private Companion() {
        }
    }

    @Keep
    public static final class TimeInfoListContainer {

        @NotNull
        private List<TimerInfoV2> list;

        public TimeInfoListContainer(@NotNull List<TimerInfoV2> list) {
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
        public final List<TimerInfoV2> component1() {
            return this.list;
        }

        @NotNull
        public final TimeInfoListContainer copy(@NotNull List<TimerInfoV2> list) {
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
        public final List<TimerInfoV2> getList() {
            return this.list;
        }

        public int hashCode() {
            return this.list.hashCode();
        }

        public final void setList(@NotNull List<TimerInfoV2> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.list = list;
        }

        @NotNull
        public String toString() {
            return "TimeInfoListContainer(list=" + this.list + ")";
        }
    }

    public TimerInfoV2() {
        this(0, false, false, (byte) 0, 0, 0, (byte) 0, 0, 0, 511, null);
    }

    public static /* synthetic */ TimerInfoV2 copy$default(TimerInfoV2 timerInfoV2, int i2, boolean z2, boolean z5, byte b3, int i3, int i5, byte b5, int i6, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i2 = timerInfoV2.group;
        }
        if ((i8 & 2) != 0) {
            z2 = timerInfoV2.enable;
        }
        if ((i8 & 4) != 0) {
            z5 = timerInfoV2.open;
        }
        if ((i8 & 8) != 0) {
            b3 = timerInfoV2.enableAndSwitch;
        }
        if ((i8 & 16) != 0) {
            i3 = timerInfoV2.hour;
        }
        if ((i8 & 32) != 0) {
            i5 = timerInfoV2.min;
        }
        if ((i8 & 64) != 0) {
            b5 = timerInfoV2.repeat;
        }
        if ((i8 & 128) != 0) {
            i6 = timerInfoV2.mode;
        }
        if ((i8 & 256) != 0) {
            i7 = timerInfoV2.modeValue;
        }
        int i9 = i6;
        int i10 = i7;
        int i11 = i5;
        byte b6 = b5;
        int i12 = i3;
        boolean z6 = z5;
        return timerInfoV2.copy(i2, z2, z6, b3, i12, i11, b6, i9, i10);
    }

    @JvmStatic
    @NotNull
    public static final TimerInfoV2 parseBytes(@NotNull byte[] bArr, boolean z2) {
        return Companion.c(bArr, z2);
    }

    @JvmStatic
    @NotNull
    public static final TimerInfoV2 parseBytesH7122(@NotNull byte[] bArr) {
        return Companion.d(bArr);
    }

    @JvmStatic
    @NotNull
    public static final TimerInfoV2 parseBytesH713b(@NotNull byte[] bArr) {
        return Companion.e(bArr);
    }

    @JvmStatic
    @NotNull
    public static final TimerInfoV2 parseBytesH7151(@NotNull byte[] bArr) {
        return Companion.f(bArr);
    }

    @JvmStatic
    @NotNull
    public static final List<TimerInfoV2> parseH7152MultiReplyBytes(@Nullable byte[] bArr) {
        return Companion.g(bArr);
    }

    @JvmStatic
    @NotNull
    public static final List<TimerInfoV2> parseMultiReplyBytes(@Nullable byte[] bArr, boolean z2) {
        return Companion.h(bArr, z2);
    }

    @JvmStatic
    @NotNull
    public static final List<TimerInfoV2> parseMultiReplyH7149Bytes(@Nullable byte[] bArr, boolean z2) {
        return Companion.i(bArr, z2);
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

    public final int component8() {
        return this.mode;
    }

    public final int component9() {
        return this.modeValue;
    }

    @NotNull
    public final TimerInfoV2 copy(int i2, boolean z2, boolean z5, byte b3, int i3, int i5, byte b5, int i6, int i7) {
        return new TimerInfoV2(i2, z2, z5, b3, i3, i5, b5, i6, i7);
    }

    @NotNull
    public final TimerInfoV2 deepCopy() {
        TimerInfoV2 timerInfoV2Copy$default = copy$default(this, 0, false, false, (byte) 0, 0, 0, (byte) 0, 0, 0, 511, null);
        timerInfoV2Copy$default.nightLightSwitch = this.nightLightSwitch;
        timerInfoV2Copy$default.rewuSwitch = this.rewuSwitch;
        timerInfoV2Copy$default.shakeSwitch = this.shakeSwitch;
        timerInfoV2Copy$default.temp = this.temp;
        timerInfoV2Copy$default.targetHum = this.targetHum;
        return timerInfoV2Copy$default;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimerInfoV2)) {
            return false;
        }
        TimerInfoV2 timerInfoV2 = (TimerInfoV2) obj;
        return this.group == timerInfoV2.group && this.enable == timerInfoV2.enable && this.open == timerInfoV2.open && this.enableAndSwitch == timerInfoV2.enableAndSwitch && this.hour == timerInfoV2.hour && this.min == timerInfoV2.min && this.repeat == timerInfoV2.repeat && this.mode == timerInfoV2.mode && this.modeValue == timerInfoV2.modeValue;
    }

    public final int getArea() {
        return this.area;
    }

    public final boolean getAutoClose() {
        return this.autoClose;
    }

    public final int getAutoModeGear() {
        return this.autoModeGear;
    }

    public final byte getAutoModeType() {
        return this.autoModeType;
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

    public final int getHumidifyValue() {
        return this.humidifyValue;
    }

    public final int getMin() {
        return this.min;
    }

    public final int getMode() {
        return this.mode;
    }

    public final int getModeValue() {
        return this.modeValue;
    }

    public final boolean getNightLightSwitch() {
        return this.nightLightSwitch;
    }

    public final boolean getOpen() {
        return this.open;
    }

    public final byte getRepeat() {
        return this.repeat;
    }

    public final boolean getRewuSwitch() {
        return this.rewuSwitch;
    }

    public final boolean getShakeSwitch() {
        return this.shakeSwitch;
    }

    public final int getTargetHum() {
        return this.targetHum;
    }

    public final int getTemp() {
        return this.temp;
    }

    public final int getVpdHigh() {
        return this.vpdHigh;
    }

    public final int getVpdLow() {
        return this.vpdLow;
    }

    public int hashCode() {
        return (((((((((((((((Integer.hashCode(this.group) * 31) + Boolean.hashCode(this.enable)) * 31) + Boolean.hashCode(this.open)) * 31) + Byte.hashCode(this.enableAndSwitch)) * 31) + Integer.hashCode(this.hour)) * 31) + Integer.hashCode(this.min)) * 31) + Byte.hashCode(this.repeat)) * 31) + Integer.hashCode(this.mode)) * 31) + Integer.hashCode(this.modeValue);
    }

    public final boolean isEdit() {
        return this.isEdit;
    }

    public final int isSwitchComfortable() {
        return this.isSwitchComfortable;
    }

    public final void setArea(int i2) {
        this.area = i2;
    }

    public final void setAutoClose(boolean z2) {
        this.autoClose = z2;
    }

    public final void setAutoModeGear(int i2) {
        this.autoModeGear = i2;
    }

    public final void setAutoModeType(byte b3) {
        this.autoModeType = b3;
    }

    public final void setEdit(boolean z2) {
        this.isEdit = z2;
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

    public final void setHumidifyValue(int i2) {
        this.humidifyValue = i2;
    }

    public final void setMin(int i2) {
        this.min = i2;
    }

    public final void setMode(int i2) {
        this.mode = i2;
    }

    public final void setModeValue(int i2) {
        this.modeValue = i2;
    }

    public final void setNightLightSwitch(boolean z2) {
        this.nightLightSwitch = z2;
    }

    public final void setOpen(boolean z2) {
        this.open = z2;
    }

    public final void setRepeat(byte b3) {
        this.repeat = b3;
    }

    public final void setRewuSwitch(boolean z2) {
        this.rewuSwitch = z2;
    }

    public final void setShakeSwitch(boolean z2) {
        this.shakeSwitch = z2;
    }

    public final void setSwitchComfortable(int i2) {
        this.isSwitchComfortable = i2;
    }

    public final void setTargetHum(int i2) {
        this.targetHum = i2;
    }

    public final void setTemp(int i2) {
        this.temp = i2;
    }

    public final void setVpdHigh(int i2) {
        this.vpdHigh = i2;
    }

    public final void setVpdLow(int i2) {
        this.vpdLow = i2;
    }

    @NotNull
    public String toString() {
        int i2 = this.group;
        boolean z2 = this.enable;
        boolean z5 = this.open;
        byte b3 = this.enableAndSwitch;
        int i3 = this.hour;
        int i5 = this.min;
        byte b5 = this.repeat;
        return "TimerInfoV2(group=" + i2 + ", enable=" + z2 + ", open=" + z5 + ", enableAndSwitch=" + ((int) b3) + ", hour=" + i3 + ", min=" + i5 + ", repeat=" + ((int) b5) + ", mode=" + this.mode + ", modeValue=" + this.modeValue + ", nightLightSwitch=" + this.nightLightSwitch + ", rewuSwitch=" + this.rewuSwitch + ",shakeSwitch = " + this.shakeSwitch + ", temp=" + this.temp + ", targetHum=" + this.targetHum + ")";
    }

    public TimerInfoV2(int i2, boolean z2, boolean z5, byte b3, int i3, int i5, byte b5, int i6, int i7) {
        this.group = i2;
        this.enable = z2;
        this.open = z5;
        this.enableAndSwitch = b3;
        this.hour = i3;
        this.min = i5;
        this.repeat = b5;
        this.mode = i6;
        this.modeValue = i7;
        this.autoModeGear = 3;
        this.temp = 79;
        this.targetHum = 50;
        this.autoModeType = (byte) 1;
        this.humidifyValue = 50;
        this.autoClose = true;
        this.vpdLow = 7;
        this.vpdHigh = 15;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ TimerInfoV2(int r2, boolean r3, boolean r4, byte r5, int r6, int r7, byte r8, int r9, int r10, int r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
        /*
            r1 = this;
            r12 = r11 & 1
            if (r12 == 0) goto L5
            r2 = -1
        L5:
            r12 = r11 & 2
            r0 = 0
            if (r12 == 0) goto Lb
            r3 = r0
        Lb:
            r12 = r11 & 4
            if (r12 == 0) goto L10
            r4 = r0
        L10:
            r12 = r11 & 8
            if (r12 == 0) goto L15
            r5 = r0
        L15:
            r12 = r11 & 16
            if (r12 == 0) goto L1a
            r6 = r0
        L1a:
            r12 = r11 & 32
            if (r12 == 0) goto L1f
            r7 = r0
        L1f:
            r12 = r11 & 64
            if (r12 == 0) goto L25
            r8 = -128(0xffffffffffffff80, float:NaN)
        L25:
            r12 = r11 & 128(0x80, float:1.8E-43)
            r0 = 1
            if (r12 == 0) goto L2b
            r9 = r0
        L2b:
            r11 = r11 & 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L3a
            r12 = r0
            r10 = r8
            r11 = r9
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
            goto L44
        L3a:
            r12 = r10
            r11 = r9
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
        L44:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.adjust.component.bean.TimerInfoV2.<init>(int, boolean, boolean, byte, int, int, byte, int, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}