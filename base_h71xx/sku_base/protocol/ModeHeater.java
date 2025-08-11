package com.govee.base_h71xx.sku_base.protocol;

import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class ModeHeater {

    @NotNull
    public static final Companion Companion;

    /* renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ ModeHeater[] f79086c;

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f79087d;
    public static final ModeHeater GEAR = new ModeHeater("GEAR", 0);
    public static final ModeHeater AUTO = new ModeHeater("AUTO", 1);
    public static final ModeHeater FAN = new ModeHeater("FAN", 2);
    public static final ModeHeater SLEEP = new ModeHeater("SLEEP", 3);

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final ModeHeater a(int i2) {
            BleProtocolConstants bleProtocolConstants = BleProtocolConstants.f77953a;
            return i2 == bleProtocolConstants.o0() ? ModeHeater.GEAR : i2 == bleProtocolConstants.f0() ? ModeHeater.AUTO : i2 == bleProtocolConstants.n0() ? ModeHeater.FAN : i2 == bleProtocolConstants.B0() ? ModeHeater.SLEEP : ModeHeater.GEAR;
        }

        private Companion() {
        }
    }

    public /* synthetic */ class WhenMappings {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f79088a;

        static {
            int[] iArr = new int[ModeHeater.values().length];
            try {
                iArr[ModeHeater.GEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ModeHeater.AUTO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ModeHeater.FAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ModeHeater.SLEEP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f79088a = iArr;
        }
    }

    static {
        ModeHeater[] modeHeaterArrC = c();
        f79086c = modeHeaterArrC;
        f79087d = EnumEntriesKt.enumEntries(modeHeaterArrC);
        Companion = new Companion(null);
    }

    private ModeHeater(String str, int i2) {
    }

    private static final /* synthetic */ ModeHeater[] c() {
        return new ModeHeater[]{GEAR, AUTO, FAN, SLEEP};
    }

    @NotNull
    public static EnumEntries<ModeHeater> getEntries() {
        return f79087d;
    }

    @JvmStatic
    @NotNull
    public static final ModeHeater getModeByValue(int i2) {
        return Companion.a(i2);
    }

    public static ModeHeater valueOf(String str) {
        return (ModeHeater) Enum.valueOf(ModeHeater.class, str);
    }

    public static ModeHeater[] values() {
        return (ModeHeater[]) f79086c.clone();
    }

    public final byte getByteValue() {
        int iO0;
        int i2 = WhenMappings.f79088a[ordinal()];
        if (i2 == 1) {
            iO0 = BleProtocolConstants.f77953a.o0();
        } else if (i2 == 2) {
            iO0 = BleProtocolConstants.f77953a.f0();
        } else if (i2 == 3) {
            iO0 = BleProtocolConstants.f77953a.n0();
        } else {
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            iO0 = BleProtocolConstants.f77953a.B0();
        }
        return (byte) iO0;
    }
}