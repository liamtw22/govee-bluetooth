package com.govee.base_h71xx.temp71xx.utils;

import com.govee.base_h71xx.base.utils.TempCacluExKt;
import com.govee.base_h71xx.sku_base.adjust.SkuCommonSp;
import com.govee.base_h71xx.temp71xx.viewModel.ThermBindHelper;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.zhy.android.percent.support.PercentLayoutHelper;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nTherCalcuUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TherCalcuUtils.kt\ncom/govee/base_h71xx/temp71xx/utils/TherCalcuUtils\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,144:1\n70#2,4:145\n46#2,4:149\n*S KotlinDebug\n*F\n+ 1 TherCalcuUtils.kt\ncom/govee/base_h71xx/temp71xx/utils/TherCalcuUtils\n*L\n70#1:145,4\n137#1:149,4\n*E\n"})
/* loaded from: classes9.dex */
public final class TherCalcuUtils {

    /* renamed from: b, reason: collision with root package name */
    public static final int f79191b = 16777215;

    /* renamed from: j, reason: collision with root package name */
    private static float f79198j;

    /* renamed from: o, reason: collision with root package name */
    private static boolean f79203o;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final TherCalcuUtils f79190a = new TherCalcuUtils();

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private static String f79192c = "-- ℉";

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private static String f79193d = "";

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    private static String f79194e = "";

    @NotNull
    private static String f = "-- ℃";

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private static String f79195g = "--";

    /* renamed from: h, reason: collision with root package name */
    @NotNull
    private static String f79196h = "--";

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    private static String f79197i = "--";

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    private static String f79199k = "--kPa";

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    private static String f79200l = "-- ℉";

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    private static String f79201m = "--℃";

    /* renamed from: n, reason: collision with root package name */
    private static int f79202n = 16777215;

    private TherCalcuUtils() {
    }

    private final void E(float f3, float f4, float f5, boolean z2) {
        if (f3 == 0.0f && z2) {
            SafeLog.Companion companion = SafeLog.Companion;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.e(ThermBindHelper.f79242g, "在tem为0的情况计算出的dewPoint是NAN值,这里return 显示缺省- -字符");
                return;
            }
            return;
        }
        int i2 = (int) f5;
        StringCompanionObject stringCompanionObject = StringCompanionObject.f142101a;
        Locale locale = Locale.US;
        String str = String.format(locale, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f4)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        f79193d = str;
        String str2 = String.format(locale, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f3)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        f79194e = str2;
        f79192c = f79193d + " ℉";
        f = f79194e + " ℃";
        f79195g = i2 + PercentLayoutHelper.PercentLayoutInfo.BASEMODE.PERCENT;
        f79196h = String.valueOf(i2);
        String str3 = String.format(locale, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f5)}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        f79197i = str3;
        f79198j = f5;
        if (z2) {
            Pair<Float, Float> pairCalculationDewP2Vpd = TempCacluExKt.calculationDewP2Vpd(f3, f5);
            String vpdRoundShow = TempCacluExKt.getVpdRoundShow(pairCalculationDewP2Vpd.getSecond().floatValue());
            String dpTempShow = TempCacluExKt.getDpTempShow(pairCalculationDewP2Vpd.getFirst().floatValue(), false);
            String dpTempShow2 = TempCacluExKt.getDpTempShow(pairCalculationDewP2Vpd.getFirst().floatValue(), true);
            f79199k = vpdRoundShow;
            f79200l = dpTempShow2;
            f79201m = dpTempShow;
        }
    }

    private final float m(int i2, int i3) {
        int i5 = i2 & 8388607;
        float f3 = (((i5 % 1000) * 10.0f) + i3) / 100.0f;
        SafeLog.Companion companion = SafeLog.Companion;
        if (!LogInfra.openLog() && !SafeLog.BLE_BROADCAST_LOG_OPEN) {
            return f3;
        }
        LogInfra.Log.v(ThermBindHelper.f79242g, "获取湿度原始值， 需要手动校准的精度:realValue:" + i5 + " " + i3 + "  humValue:" + f3);
        return f3;
    }

    @JvmStatic
    @NotNull
    public static final TherCalcuUtils parseValue(@Nullable String str, int i2, int i3, int i5, boolean z2, boolean z5) {
        if (i2 == 16777215) {
            f79192c = "-- ℉";
            f = "-- ℃";
            f79195g = "--";
            f79202n = i2;
            f79199k = "--kPa";
            f79200l = "-- ℉";
            f79201m = "--℃";
        } else {
            f79203o = true;
            Pair<Float, Float> thermValueOrigin = TempCacluExKt.getThermValueOrigin(i2, i3, z2);
            TherCalcuUtils therCalcuUtils = f79190a;
            therCalcuUtils.E(thermValueOrigin.getSecond().floatValue(), thermValueOrigin.getFirst().floatValue(), therCalcuUtils.m(i2, i5), z5);
        }
        return f79190a;
    }

    public final void A(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        f79200l = str;
    }

    public final void B(boolean z2) {
        f79203o = z2;
    }

    public final void C(int i2) {
        f79202n = i2;
    }

    public final void D(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        f79199k = str;
    }

    public final float a(int i2, @NotNull String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        boolean z2 = (i2 >> 23) == 0;
        int i3 = i2 & 8388607;
        return MathKt.roundToInt(((((z2 ? i3 / 1000 : (-i3) / 1000) * 10) + SkuCommonSp.Companion.a().getTemCaliMap(sku)) / 100.0f) * 10) / 10.0f;
    }

    @NotNull
    public final String b() {
        return f79194e;
    }

    @NotNull
    public final String c() {
        return f;
    }

    @NotNull
    public final String d() {
        return f79193d;
    }

    @NotNull
    public final String e() {
        return f79192c;
    }

    public final float f() {
        return f79198j;
    }

    @NotNull
    public final String g() {
        return f79197i;
    }

    @NotNull
    public final String h() {
        return f79196h;
    }

    @NotNull
    public final String i() {
        return f79195g;
    }

    @NotNull
    public final String j() {
        return f79201m;
    }

    @NotNull
    public final String k() {
        return f79200l;
    }

    public final float l(int i2, @NotNull String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        boolean z2 = (i2 >> 23) == 0;
        int i3 = i2 & 8388607;
        return MathKt.roundToInt(((((((z2 ? i3 / 1000 : (-i3) / 1000) * 10) + SkuCommonSp.Companion.a().getTemCaliMap(sku)) / 100.0f) * 1.8d) + 32) * 10) / 10.0f;
    }

    public final boolean n() {
        return f79203o;
    }

    public final int o() {
        return f79202n;
    }

    public final float p(int i2, @NotNull String sku, boolean z2) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        return z2 ? TempCacluExKt.getFahValueNoRound(i2, sku) : TempCacluExKt.getCelValueNoRound(i2, sku);
    }

    @NotNull
    public final String q() {
        return f79199k;
    }

    public final void r(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        f79194e = str;
    }

    public final void s(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        f = str;
    }

    public final void t(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        f79193d = str;
    }

    public final void u(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        f79192c = str;
    }

    public final void v(float f3) {
        f79198j = f3;
    }

    public final void w(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        f79197i = str;
    }

    public final void x(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        f79196h = str;
    }

    public final void y(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        f79195g = str;
    }

    public final void z(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        f79201m = str;
    }
}