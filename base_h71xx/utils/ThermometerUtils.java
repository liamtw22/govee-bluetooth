package com.govee.base_h71xx.utils;

import android.annotation.SuppressLint;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension({"SMAP\nThermometerUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThermometerUtils.kt\ncom/govee/base_h71xx/utils/ThermometerUtils\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,264:1\n18#2,4:265\n*S KotlinDebug\n*F\n+ 1 ThermometerUtils.kt\ncom/govee/base_h71xx/utils/ThermometerUtils\n*L\n25#1:265,4\n*E\n"})
/* loaded from: classes9.dex */
public final class ThermometerUtils {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final ThermometerUtils f79262a = new ThermometerUtils();

    private ThermometerUtils() {
    }

    public static /* synthetic */ String getCelUnitFloatStr$default(ThermometerUtils thermometerUtils, float f, boolean z2, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        if ((i3 & 4) != 0) {
            i2 = 4;
        }
        return thermometerUtils.h(f, z2, i2);
    }

    public static /* synthetic */ String getCelUnitIntStr$default(ThermometerUtils thermometerUtils, float f, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        return thermometerUtils.i(f, z2);
    }

    public static /* synthetic */ float getCelValueFloat$default(ThermometerUtils thermometerUtils, float f, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        return thermometerUtils.j(f, z2);
    }

    public static /* synthetic */ String getFaqUnitFloatStr$default(ThermometerUtils thermometerUtils, float f, boolean z2, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        if ((i3 & 4) != 0) {
            i2 = 4;
        }
        return thermometerUtils.p(f, z2, i2);
    }

    public static /* synthetic */ String getFaqUnitIntStr$default(ThermometerUtils thermometerUtils, float f, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        return thermometerUtils.q(f, z2);
    }

    public static /* synthetic */ float getFaqValueFloat$default(ThermometerUtils thermometerUtils, float f, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        return thermometerUtils.r(f, z2);
    }

    @SuppressLint({"DefaultLocale"})
    public final boolean a(float f) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f142101a;
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf((int) f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d("refactTemp", "checkFloatIsNum checkValue:" + f);
        }
        return Intrinsics.areEqual(str, str2);
    }

    public final float b(float f) {
        return ((float) Math.ceil(f * r0)) / 10;
    }

    public final float c(int i2) {
        return ((float) Math.ceil(i2 * 10.0f)) / 10;
    }

    public final float d(float f) {
        return ((int) (((f * 1.8d) + 32) * 10)) / 10.0f;
    }

    public final float e(float f) {
        return ((int) (((f * 1.8f) + 32) * 10)) / 10.0f;
    }

    public final int f(float f) {
        return MathKt.roundToInt((f * 1.8f) + 32);
    }

    public final int g(float f) {
        return (int) Math.ceil((f * 1.8f) + 32);
    }

    @NotNull
    public final String h(float f, boolean z2, int i2) {
        String strValueOf = String.valueOf(j(f, z2));
        String strSubstring = strValueOf.substring(0, RangesKt.coerceAtMost(i2, strValueOf.length()));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring + " ℃";
    }

    @NotNull
    public final String i(float f, boolean z2) {
        return ((int) j(f, z2)) + " ℃";
    }

    public final float j(float f, boolean z2) {
        return z2 ? b((f - 32) / 1.8f) : b(f);
    }

    public final float k(int i2, boolean z2) {
        return z2 ? b((i2 - 32) / 1.8f) : c(i2);
    }

    public final int l(float f) {
        return (int) (((f - 32) / 1.8f) + 0.01d);
    }

    public final float m(float f) {
        return ((int) (((f - 32) / 1.8f) * 10)) / 10.0f;
    }

    public final float n(double d2) {
        return MathKt.roundToInt(((d2 - 32) / 1.8d) * 10) / 10.0f;
    }

    public final int o(float f) {
        return MathKt.roundToInt((f - 32) / 1.8f);
    }

    @NotNull
    public final String p(float f, boolean z2, int i2) {
        String strValueOf = String.valueOf(r(f, z2));
        String strSubstring = strValueOf.substring(0, RangesKt.coerceAtMost(i2, strValueOf.length()));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring + " ℉";
    }

    @NotNull
    public final String q(float f, boolean z2) {
        return ((int) r(f, z2)) + " ℉";
    }

    public final float r(float f, boolean z2) {
        return ((z2 ? j(f, z2) : b(f)) * 1.8f) + 32;
    }

    public final float s(int i2, boolean z2) {
        return ((z2 ? k(i2, z2) : c(i2)) * 1.8f) + 32;
    }

    public final void t(float f, float f3, @NotNull Function2<? super Integer, ? super Integer, Unit> callBack) {
        int i2;
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        int i3 = (int) f;
        int i5 = (int) f3;
        if (i3 == i5) {
            if (i3 == f) {
                i5 = i3 + 1;
            } else if (i5 == f3) {
                i3 = i5 - 1;
            } else {
                i2 = i5 + 1;
            }
            callBack.invoke(Integer.valueOf(i3), Integer.valueOf(i5));
        }
        i5--;
        i2 = i3 + 1;
        i3 = i5;
        i5 = i2;
        callBack.invoke(Integer.valueOf(i3), Integer.valueOf(i5));
    }

    @NotNull
    public final String u(boolean z2, float f) {
        if (z2) {
            return f + " ℉";
        }
        return f + " ℃";
    }

    public static /* synthetic */ float getCelValueFloat$default(ThermometerUtils thermometerUtils, int i2, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        return thermometerUtils.k(i2, z2);
    }

    public static /* synthetic */ float getFaqValueFloat$default(ThermometerUtils thermometerUtils, int i2, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        return thermometerUtils.s(i2, z2);
    }
}