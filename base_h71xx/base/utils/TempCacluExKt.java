package com.govee.base_h71xx.base.utils;

import android.annotation.SuppressLint;
import com.govee.base_h71xx.sku_base.adjust.SkuCommonSp;
import com.govee.base_h71xx.temp71xx.viewModel.ThermBindHelper;
import com.govee.base_h71xx.utils.UtlisKt;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension({"SMAP\nTempCacluEx.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TempCacluEx.kt\ncom/govee/base_h71xx/base/utils/TempCacluExKt\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,183:1\n18#2,4:184\n18#2,4:188\n18#2,4:192\n46#2,4:196\n*S KotlinDebug\n*F\n+ 1 TempCacluEx.kt\ncom/govee/base_h71xx/base/utils/TempCacluExKt\n*L\n34#1:184,4\n41#1:188,4\n64#1:192,4\n85#1:196,4\n*E\n"})
/* loaded from: classes9.dex */
public final class TempCacluExKt {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private static final String f76584a = "ThermometerInfo";

    @NotNull
    public static final Pair<Float, Float> calculationDewP2Vpd(float f, float f3) {
        Float fValueOf = Float.valueOf(0.0f);
        if (f == 0.0f) {
            return new Pair<>(fValueOf, fValueOf);
        }
        float f4 = f3 / 100.0f;
        float fLog = ((f * 17.27f) / (f + 237.7f)) + ((float) Math.log(f4));
        return new Pair<>(Float.valueOf((237.7f * fLog) / (17.27f - fLog)), Float.valueOf(((float) Math.pow(2.718281828459045d, r1 / (r6 - 0.4f))) * 0.61078f * (1 - f4)));
    }

    public static final float getC2FSafe4NaN(float f) {
        try {
            return MathKt.roundToInt(((f * 1.8d) + 32) * 10) / 10.0f;
        } catch (Exception unused) {
            return 0.0f;
        }
    }

    public static final float getCelValueNoRound(int i2, @NotNull String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        boolean z2 = (i2 >> 23) == 0;
        int i3 = 8388607 & i2;
        UtlisKt.logi("ThermometerInfo", "getCelValue()  sku:" + sku + " temCaliMap = " + SkuCommonSp.Companion.a().getTemCaliMap(sku) + "   value:" + i2);
        float f = (z2 ? ((i3 / 1000) * 10) + r2 : (((-i3) / 1000) * 10) + r2) / 100.0f;
        SafeLog.Companion companion = SafeLog.Companion;
        if (!LogInfra.openLog() && !SafeLog.BLE_BROADCAST_LOG_OPEN) {
            return f;
        }
        LogInfra.Log.d(ThermBindHelper.f79242g, "c计算值 =" + f + "   " + (MathKt.roundToInt(10 * f) / 10.0f) + "  sku:" + sku);
        return f;
    }

    @SuppressLint({"DefaultLocale"})
    @NotNull
    public static final String getDpTempShow(float f, boolean z2) {
        float fRoundToInt;
        if (!z2) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.f142101a;
            String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str + " ℃";
        }
        try {
            fRoundToInt = MathKt.roundToInt(((f * 1.8d) + 32) * 10) / 10.0f;
        } catch (Exception unused) {
            fRoundToInt = 0.0f;
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.f142101a;
        String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(fRoundToInt)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2 + " ℉";
    }

    public static final float getFahValueNoRound(int i2, @NotNull String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        boolean z2 = (i2 >> 23) == 0;
        int i3 = 8388607 & i2;
        int temCaliMap = SkuCommonSp.Companion.a().getTemCaliMap(sku);
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d("ThermometerInfo", "getFahValue() temCaliMap = " + temCaliMap + "   realValue = " + i3 + "    value:" + i2);
        }
        float f = (z2 ? ((i3 / 1000) * 10) + temCaliMap : (((-i3) / 1000) * 10) + temCaliMap) / 100.0f;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d("ThermometerInfo", "计算值 =" + f + "   " + MathKt.roundToInt(((f * 1.8d) + 32) * 10) + "  sku:" + sku);
        }
        return (f * 1.8f) + 32;
    }

    @NotNull
    public static final Pair<Float, Float> getThermValueOrigin(int i2, int i3, boolean z2) {
        int i5 = 8388607 & i2;
        float f = ((((i2 >> 23) == 0 ? i5 / 1000 : (-i5) / 1000) * 10) + i3) / 100.0f;
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.v(ThermBindHelper.f79242g, "getThermValueOrigin temCaliMap: " + i3 + "  originFaq:" + z2 + " thermValue:" + f + " value:" + i2 + " realValue:" + i5);
        }
        return z2 ? new Pair<>(Float.valueOf(f), Float.valueOf((f - 32) / 1.8f)) : new Pair<>(Float.valueOf((1.8f * f) + 32), Float.valueOf(f));
    }

    @SuppressLint({"DefaultLocale"})
    @NotNull
    public static final String getVpdRoundShow(float f) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f142101a;
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str + "kPa";
    }

    @NotNull
    public static final String showRund2Int4C(float f) {
        return (MathKt.roundToInt(f * 10) / 10.0f) + " ℃";
    }

    @NotNull
    public static final String showRund2Int4F(float f) {
        return (MathKt.roundToInt(f * 10) / 10.0f) + " ℉";
    }

    @NotNull
    public static final String showRund2IntValue(float f) {
        return String.valueOf(MathKt.roundToInt(f * 10) / 10.0f);
    }
}