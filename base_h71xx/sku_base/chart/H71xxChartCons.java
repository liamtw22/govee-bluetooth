package com.govee.base_h71xx.sku_base.chart;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.result.ActivityResultLauncher;
import com.govee.base2home.analytics.AnalyticsRecorder;
import com.govee.base2home.analytics.ParamFixedValue;
import com.govee.base2newth.bbq.ConsV1;
import com.govee.base_h71xx.sku_base.BaseConsV1;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.base_h71xx.sku_base.chart.bean.ChartModeBean;
import com.govee.data.SkuCons;
import com.govee.ui.R;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.JumpUtil;
import com.ihoment.base2app.util.ResUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nH71xxChartCons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 H71xxChartCons.kt\ncom/govee/base_h71xx/sku_base/chart/H71xxChartCons\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,1235:1\n18#2,4:1236\n*S KotlinDebug\n*F\n+ 1 H71xxChartCons.kt\ncom/govee/base_h71xx/sku_base/chart/H71xxChartCons\n*L\n60#1:1236,4\n*E\n"})
/* loaded from: classes9.dex */
public final class H71xxChartCons {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final H71xxChartCons f78777a = new H71xxChartCons();

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final String f78778b = "chart_temp";

    /* renamed from: c, reason: collision with root package name */
    public static final int f78779c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static final int f78780d = 1100;

    /* renamed from: e, reason: collision with root package name */
    public static final int f78781e = 1200;
    public static final int f = 1300;

    /* renamed from: g, reason: collision with root package name */
    public static final int f78782g = 1400;

    /* renamed from: h, reason: collision with root package name */
    public static final int f78783h = 1500;

    /* renamed from: i, reason: collision with root package name */
    public static final int f78784i = 3000;

    /* renamed from: j, reason: collision with root package name */
    public static final int f78785j = 3009;

    /* renamed from: k, reason: collision with root package name */
    public static final int f78786k = 3100;

    /* renamed from: l, reason: collision with root package name */
    public static final int f78787l = 3200;

    /* renamed from: m, reason: collision with root package name */
    public static final int f78788m = 3300;

    /* renamed from: n, reason: collision with root package name */
    public static final int f78789n = 3400;

    /* renamed from: o, reason: collision with root package name */
    public static final int f78790o = 3500;

    /* renamed from: p, reason: collision with root package name */
    public static final int f78791p = 3600;

    /* renamed from: q, reason: collision with root package name */
    public static final int f78792q = 3700;

    /* renamed from: r, reason: collision with root package name */
    public static final int f78793r = 4100;

    /* renamed from: s, reason: collision with root package name */
    public static final int f78794s = 4200;

    /* renamed from: t, reason: collision with root package name */
    public static final int f78795t = 4300;

    /* renamed from: u, reason: collision with root package name */
    public static final int f78796u = 4400;

    /* renamed from: v, reason: collision with root package name */
    public static final int f78797v = 4500;

    /* renamed from: w, reason: collision with root package name */
    public static final int f78798w = 4600;

    /* renamed from: x, reason: collision with root package name */
    public static final int f78799x = 1;

    /* renamed from: y, reason: collision with root package name */
    public static final int f78800y = 2;

    /* renamed from: z, reason: collision with root package name */
    public static final int f78801z = 3;

    private H71xxChartCons() {
    }

    public final int a(int i2, int i3) {
        if (i2 != 72 && i2 != 79 && i2 != 110 && i2 != 118 && i2 != 160 && i2 != 254) {
            return ResUtil.getColor(R.color.ui_color_block_style_60_7_color);
        }
        switch (i3) {
            case 0:
                break;
            case 1100:
                break;
            case 1200:
                break;
            case 1300:
                break;
            case 1400:
                break;
            case 1500:
                break;
            case 3000:
            case 3009:
            case 3100:
            case 3200:
            case 3300:
            case 3400:
            case 3500:
            case 3600:
            case 3700:
                break;
            case 4100:
            case 4200:
            case 4300:
            case 4400:
            case 4500:
            case 4600:
                break;
        }
        return ResUtil.getColor(R.color.ui_color_block_style_60_7_color);
    }

    @NotNull
    public final String b(@NotNull String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        return Intrinsics.areEqual(sku, SkuCons.f86316g) ? "494e5445-4c4c-495f-524f-434b535f2012" : BleProtocolConstants.G2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x01a5, code lost:
    
        if (r14.equals(com.govee.data.SkuCons.E) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x01ae, code lost:
    
        if (r14.equals(com.govee.data.SkuCons.Y) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x01b7, code lost:
    
        if (r14.equals(com.govee.data.SkuCons.D) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x01c0, code lost:
    
        if (r14.equals(com.govee.data.SkuCons.A) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x01c8, code lost:
    
        r3 = com.ihoment.base2app.util.ResUtil.getString(com.govee.ui.R.string.heater_4_h7130_gear_low);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, "getString(...)");
        r0 = new com.govee.base_h71xx.sku_base.chart.bean.ChartModeBean(r3, com.govee.ui.R.color.ui_color_block_style_53_1_color, 0, 4, null);
        r3 = com.ihoment.base2app.util.ResUtil.getString(com.govee.ui.R.string.heater_4_h7130_gear_mid);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, "getString(...)");
        r2 = new com.govee.base_h71xx.sku_base.chart.bean.ChartModeBean(r3, com.govee.ui.R.color.ui_color_block_style_53_2_color, 0, 4, null);
        r4 = com.ihoment.base2app.util.ResUtil.getString(com.govee.ui.R.string.heater_4_h7130_gear_high);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, "getString(...)");
        r3 = new com.govee.base_h71xx.sku_base.chart.bean.ChartModeBean(r4, com.govee.ui.R.color.ui_color_block_style_53_3_color, 0, 4, null);
        r5 = com.ihoment.base2app.util.ResUtil.getString(com.govee.ui.R.string.h7132_mode_fan);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, "getString(...)");
        r4 = new com.govee.base_h71xx.sku_base.chart.bean.ChartModeBean(r5, com.govee.ui.R.color.ui_color_block_style_53_5_color, 0, 4, null);
        r6 = com.ihoment.base2app.util.ResUtil.getString(com.govee.ui.R.string.humidity_4_h7141_auto);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, "getString(...)");
        r5 = new com.govee.base_h71xx.sku_base.chart.bean.ChartModeBean(r6, com.govee.ui.R.color.ui_color_block_style_53_4_color, 0, 4, null);
        r7 = com.ihoment.base2app.util.ResUtil.getString(com.govee.ui.R.string.bbq_preset_others);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, "getString(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0245, code lost:
    
        return kotlin.collections.CollectionsKt.mutableListOf(r0, r2, r3, r4, r5, new com.govee.base_h71xx.sku_base.chart.bean.ChartModeBean(r7, com.govee.ui.R.color.ui_color_block_style_53_6_color, 0, 4, null));
     */
    @kotlin.Deprecated(message = "后续全部需要改为使用goodsType判断方式：getChartModeBeanByGoodsType")
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.govee.base_h71xx.sku_base.chart.bean.ChartModeBean> c(@org.jetbrains.annotations.NotNull java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 608
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.chart.H71xxChartCons.c(java.lang.String):java.util.List");
    }

    @NotNull
    public final List<ChartModeBean> d(int i2) {
        switch (i2) {
            case 61:
                int i3 = R.string.h7111_mode_auto_gear;
                String stringFormat = ResUtil.getStringFormat(i3, 1);
                Intrinsics.checkNotNullExpressionValue(stringFormat, "getStringFormat(...)");
                ChartModeBean chartModeBean = new ChartModeBean(stringFormat, R.color.ui_color_block_style_53_7_color, 1);
                String stringFormat2 = ResUtil.getStringFormat(i3, 2);
                Intrinsics.checkNotNullExpressionValue(stringFormat2, "getStringFormat(...)");
                ChartModeBean chartModeBean2 = new ChartModeBean(stringFormat2, R.color.ui_color_block_style_53_8_color, 2);
                String stringFormat3 = ResUtil.getStringFormat(i3, 3);
                Intrinsics.checkNotNullExpressionValue(stringFormat3, "getStringFormat(...)");
                ChartModeBean chartModeBean3 = new ChartModeBean(stringFormat3, R.color.ui_color_block_style_53_9_color, 3);
                String stringFormat4 = ResUtil.getStringFormat(i3, 4);
                Intrinsics.checkNotNullExpressionValue(stringFormat4, "getStringFormat(...)");
                ChartModeBean chartModeBean4 = new ChartModeBean(stringFormat4, R.color.ui_color_block_style_53_10_color, 4);
                String stringFormat5 = ResUtil.getStringFormat(i3, 5);
                Intrinsics.checkNotNullExpressionValue(stringFormat5, "getStringFormat(...)");
                ChartModeBean chartModeBean5 = new ChartModeBean(stringFormat5, R.color.ui_color_block_style_53_11_color, 5);
                String stringFormat6 = ResUtil.getStringFormat(i3, 6);
                Intrinsics.checkNotNullExpressionValue(stringFormat6, "getStringFormat(...)");
                ChartModeBean chartModeBean6 = new ChartModeBean(stringFormat6, R.color.ui_color_block_style_53_12_color, 6);
                String stringFormat7 = ResUtil.getStringFormat(i3, 7);
                Intrinsics.checkNotNullExpressionValue(stringFormat7, "getStringFormat(...)");
                ChartModeBean chartModeBean7 = new ChartModeBean(stringFormat7, R.color.ui_color_block_style_53_13_color, 7);
                String stringFormat8 = ResUtil.getStringFormat(i3, 8);
                Intrinsics.checkNotNullExpressionValue(stringFormat8, "getStringFormat(...)");
                ChartModeBean chartModeBean8 = new ChartModeBean(stringFormat8, R.color.ui_color_block_style_53_14_color, 8);
                String string = ResUtil.getString(R.string.skipv1_customize);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                int i5 = R.color.ui_color_block_style_53_4_color;
                ChartModeBean chartModeBean9 = new ChartModeBean(string, i5, 11);
                String string2 = ResUtil.getString(R.string.humidity_4_h7141_auto);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                ChartModeBean chartModeBean10 = new ChartModeBean(string2, i5, 10);
                String string3 = ResUtil.getString(R.string.bbq_preset_others);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return CollectionsKt.mutableListOf(chartModeBean, chartModeBean2, chartModeBean3, chartModeBean4, chartModeBean5, chartModeBean6, chartModeBean7, chartModeBean8, chartModeBean9, chartModeBean10, new ChartModeBean(string3, R.color.ui_color_block_style_53_6_color, -1));
            case 72:
            case 110:
            case 118:
                String string4 = ResUtil.getString(R.string.h7121_gear_sleep_mode);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                ChartModeBean chartModeBean11 = new ChartModeBean(string4, R.color.ui_color_block_style_59_4_color, 0, 4, null);
                String string5 = ResUtil.getString(R.string.heater_4_h7130_gear_low);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                ChartModeBean chartModeBean12 = new ChartModeBean(string5, R.color.ui_color_block_style_59_1_color, 0, 4, null);
                String string6 = ResUtil.getString(R.string.heater_4_h7130_gear_mid);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                ChartModeBean chartModeBean13 = new ChartModeBean(string6, R.color.ui_color_block_style_59_2_color, 0, 4, null);
                String string7 = ResUtil.getString(R.string.heater_4_h7130_gear_high);
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                ChartModeBean chartModeBean14 = new ChartModeBean(string7, R.color.ui_color_block_style_59_3_color, 0, 4, null);
                String string8 = ResUtil.getString(R.string.humidity_4_h7141_auto);
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                ChartModeBean chartModeBean15 = new ChartModeBean(string8, R.color.ui_color_block_style_59_6_color, 0, 4, null);
                String string9 = ResUtil.getString(R.string.bbq_preset_others);
                Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                return CollectionsKt.mutableListOf(chartModeBean11, chartModeBean12, chartModeBean13, chartModeBean14, chartModeBean15, new ChartModeBean(string9, R.color.ui_color_block_style_59_7_color, 0, 4, null));
            case 79:
                String string10 = ResUtil.getString(R.string.heater_4_h7130_gear_low);
                Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                ChartModeBean chartModeBean16 = new ChartModeBean(string10, R.color.ui_color_block_style_59_1_color, 0, 4, null);
                String string11 = ResUtil.getString(R.string.heater_4_h7130_gear_mid);
                Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
                ChartModeBean chartModeBean17 = new ChartModeBean(string11, R.color.ui_color_block_style_59_2_color, 0, 4, null);
                String string12 = ResUtil.getString(R.string.heater_4_h7130_gear_high);
                Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
                ChartModeBean chartModeBean18 = new ChartModeBean(string12, R.color.ui_color_block_style_59_3_color, 0, 4, null);
                String string13 = ResUtil.getString(R.string.h7121_gear_sleep_mode);
                Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
                ChartModeBean chartModeBean19 = new ChartModeBean(string13, R.color.ui_color_block_style_59_4_color, 0, 4, null);
                String string14 = ResUtil.getString(R.string.humidity_4_h7141_auto);
                Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
                ChartModeBean chartModeBean20 = new ChartModeBean(string14, R.color.ui_color_block_style_59_6_color, 0, 4, null);
                String string15 = ResUtil.getString(R.string.humidity_4_h7141_custom);
                Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
                ChartModeBean chartModeBean21 = new ChartModeBean(string15, R.color.ui_color_block_style_59_8_color, 0, 4, null);
                String string16 = ResUtil.getString(R.string.bbq_preset_others);
                Intrinsics.checkNotNullExpressionValue(string16, "getString(...)");
                return CollectionsKt.mutableListOf(chartModeBean16, chartModeBean17, chartModeBean18, chartModeBean19, chartModeBean20, chartModeBean21, new ChartModeBean(string16, R.color.ui_color_block_style_59_7_color, 0, 4, null));
            case 81:
            case 99:
                int i6 = R.string.h7111_mode_auto_gear;
                String stringFormat9 = ResUtil.getStringFormat(i6, 1);
                Intrinsics.checkNotNullExpressionValue(stringFormat9, "getStringFormat(...)");
                ChartModeBean chartModeBean22 = new ChartModeBean(stringFormat9, R.color.ui_color_block_style_53_7_color, 1);
                String stringFormat10 = ResUtil.getStringFormat(i6, 2);
                Intrinsics.checkNotNullExpressionValue(stringFormat10, "getStringFormat(...)");
                ChartModeBean chartModeBean23 = new ChartModeBean(stringFormat10, R.color.ui_color_block_style_53_8_color, 2);
                String stringFormat11 = ResUtil.getStringFormat(i6, 3);
                Intrinsics.checkNotNullExpressionValue(stringFormat11, "getStringFormat(...)");
                ChartModeBean chartModeBean24 = new ChartModeBean(stringFormat11, R.color.ui_color_block_style_53_9_color, 3);
                String stringFormat12 = ResUtil.getStringFormat(i6, 4);
                Intrinsics.checkNotNullExpressionValue(stringFormat12, "getStringFormat(...)");
                ChartModeBean chartModeBean25 = new ChartModeBean(stringFormat12, R.color.ui_color_block_style_53_10_color, 4);
                String stringFormat13 = ResUtil.getStringFormat(i6, 5);
                Intrinsics.checkNotNullExpressionValue(stringFormat13, "getStringFormat(...)");
                ChartModeBean chartModeBean26 = new ChartModeBean(stringFormat13, R.color.ui_color_block_style_53_11_color, 5);
                String stringFormat14 = ResUtil.getStringFormat(i6, 6);
                Intrinsics.checkNotNullExpressionValue(stringFormat14, "getStringFormat(...)");
                ChartModeBean chartModeBean27 = new ChartModeBean(stringFormat14, R.color.ui_color_block_style_53_12_color, 6);
                String stringFormat15 = ResUtil.getStringFormat(i6, 7);
                Intrinsics.checkNotNullExpressionValue(stringFormat15, "getStringFormat(...)");
                ChartModeBean chartModeBean28 = new ChartModeBean(stringFormat15, R.color.ui_color_block_style_53_13_color, 7);
                String stringFormat16 = ResUtil.getStringFormat(i6, 8);
                Intrinsics.checkNotNullExpressionValue(stringFormat16, "getStringFormat(...)");
                ChartModeBean chartModeBean29 = new ChartModeBean(stringFormat16, R.color.ui_color_block_style_53_14_color, 8);
                String stringFormat17 = ResUtil.getStringFormat(i6, 9);
                Intrinsics.checkNotNullExpressionValue(stringFormat17, "getStringFormat(...)");
                ChartModeBean chartModeBean30 = new ChartModeBean(stringFormat17, R.color.ui_color_block_style_53_15_color, 9);
                String string17 = ResUtil.getString(R.string.humidity_4_h7141_auto);
                Intrinsics.checkNotNullExpressionValue(string17, "getString(...)");
                ChartModeBean chartModeBean31 = new ChartModeBean(string17, R.color.ui_color_block_style_53_4_color, 10);
                String string18 = ResUtil.getString(R.string.skipv1_customize);
                Intrinsics.checkNotNullExpressionValue(string18, "getString(...)");
                ChartModeBean chartModeBean32 = new ChartModeBean(string18, R.color.ui_color_block_style_53_5_color, 11);
                String string19 = ResUtil.getString(R.string.bbq_preset_others);
                Intrinsics.checkNotNullExpressionValue(string19, "getString(...)");
                return CollectionsKt.mutableListOf(chartModeBean22, chartModeBean23, chartModeBean24, chartModeBean25, chartModeBean26, chartModeBean27, chartModeBean28, chartModeBean29, chartModeBean30, chartModeBean31, chartModeBean32, new ChartModeBean(string19, R.color.ui_color_block_style_53_6_color, -1));
            case 126:
            case 233:
            case 258:
                int i7 = R.string.h7111_mode_auto_gear;
                String stringFormat18 = ResUtil.getStringFormat(i7, 1);
                Intrinsics.checkNotNullExpressionValue(stringFormat18, "getStringFormat(...)");
                ChartModeBean chartModeBean33 = new ChartModeBean(stringFormat18, R.color.ui_color_block_style_53_7_color, 1);
                String stringFormat19 = ResUtil.getStringFormat(i7, 2);
                Intrinsics.checkNotNullExpressionValue(stringFormat19, "getStringFormat(...)");
                ChartModeBean chartModeBean34 = new ChartModeBean(stringFormat19, R.color.ui_color_block_style_53_8_color, 2);
                String stringFormat20 = ResUtil.getStringFormat(i7, 3);
                Intrinsics.checkNotNullExpressionValue(stringFormat20, "getStringFormat(...)");
                ChartModeBean chartModeBean35 = new ChartModeBean(stringFormat20, R.color.ui_color_block_style_53_9_color, 3);
                String stringFormat21 = ResUtil.getStringFormat(i7, 4);
                Intrinsics.checkNotNullExpressionValue(stringFormat21, "getStringFormat(...)");
                ChartModeBean chartModeBean36 = new ChartModeBean(stringFormat21, R.color.ui_color_block_style_53_10_color, 4);
                String stringFormat22 = ResUtil.getStringFormat(i7, 5);
                Intrinsics.checkNotNullExpressionValue(stringFormat22, "getStringFormat(...)");
                ChartModeBean chartModeBean37 = new ChartModeBean(stringFormat22, R.color.ui_color_block_style_53_11_color, 5);
                String stringFormat23 = ResUtil.getStringFormat(i7, 6);
                Intrinsics.checkNotNullExpressionValue(stringFormat23, "getStringFormat(...)");
                ChartModeBean chartModeBean38 = new ChartModeBean(stringFormat23, R.color.ui_color_block_style_53_12_color, 6);
                String stringFormat24 = ResUtil.getStringFormat(i7, 7);
                Intrinsics.checkNotNullExpressionValue(stringFormat24, "getStringFormat(...)");
                ChartModeBean chartModeBean39 = new ChartModeBean(stringFormat24, R.color.ui_color_block_style_53_13_color, 7);
                String stringFormat25 = ResUtil.getStringFormat(i7, 8);
                Intrinsics.checkNotNullExpressionValue(stringFormat25, "getStringFormat(...)");
                ChartModeBean chartModeBean40 = new ChartModeBean(stringFormat25, R.color.ui_color_block_style_53_14_color, 8);
                String stringFormat26 = ResUtil.getStringFormat(i7, 9);
                Intrinsics.checkNotNullExpressionValue(stringFormat26, "getStringFormat(...)");
                ChartModeBean chartModeBean41 = new ChartModeBean(stringFormat26, R.color.ui_color_block_style_53_15_color, 9);
                String string20 = ResUtil.getString(R.string.humidity_4_h7141_auto);
                Intrinsics.checkNotNullExpressionValue(string20, "getString(...)");
                ChartModeBean chartModeBean42 = new ChartModeBean(string20, R.color.ui_color_block_style_53_4_color, 10);
                String string21 = ResUtil.getString(R.string.bbq_preset_others);
                Intrinsics.checkNotNullExpressionValue(string21, "getString(...)");
                return CollectionsKt.mutableListOf(chartModeBean33, chartModeBean34, chartModeBean35, chartModeBean36, chartModeBean37, chartModeBean38, chartModeBean39, chartModeBean40, chartModeBean41, chartModeBean42, new ChartModeBean(string21, R.color.ui_color_block_style_53_6_color, -1));
            case 151:
            case 259:
                int i8 = R.string.h7111_mode_auto_gear;
                String stringFormat27 = ResUtil.getStringFormat(i8, 1);
                Intrinsics.checkNotNullExpressionValue(stringFormat27, "getStringFormat(...)");
                ChartModeBean chartModeBean43 = new ChartModeBean(stringFormat27, R.color.ui_color_block_style_53_7_color, 1);
                String stringFormat28 = ResUtil.getStringFormat(i8, 2);
                Intrinsics.checkNotNullExpressionValue(stringFormat28, "getStringFormat(...)");
                ChartModeBean chartModeBean44 = new ChartModeBean(stringFormat28, R.color.ui_color_block_style_53_8_color, 2);
                String stringFormat29 = ResUtil.getStringFormat(i8, 3);
                Intrinsics.checkNotNullExpressionValue(stringFormat29, "getStringFormat(...)");
                ChartModeBean chartModeBean45 = new ChartModeBean(stringFormat29, R.color.ui_color_block_style_53_9_color, 3);
                String stringFormat30 = ResUtil.getStringFormat(i8, 4);
                Intrinsics.checkNotNullExpressionValue(stringFormat30, "getStringFormat(...)");
                ChartModeBean chartModeBean46 = new ChartModeBean(stringFormat30, R.color.ui_color_block_style_53_10_color, 4);
                String stringFormat31 = ResUtil.getStringFormat(i8, 5);
                Intrinsics.checkNotNullExpressionValue(stringFormat31, "getStringFormat(...)");
                ChartModeBean chartModeBean47 = new ChartModeBean(stringFormat31, R.color.ui_color_block_style_53_11_color, 5);
                String stringFormat32 = ResUtil.getStringFormat(i8, 6);
                Intrinsics.checkNotNullExpressionValue(stringFormat32, "getStringFormat(...)");
                ChartModeBean chartModeBean48 = new ChartModeBean(stringFormat32, R.color.ui_color_block_style_53_12_color, 6);
                String stringFormat33 = ResUtil.getStringFormat(i8, 7);
                Intrinsics.checkNotNullExpressionValue(stringFormat33, "getStringFormat(...)");
                ChartModeBean chartModeBean49 = new ChartModeBean(stringFormat33, R.color.ui_color_block_style_53_13_color, 7);
                String stringFormat34 = ResUtil.getStringFormat(i8, 8);
                Intrinsics.checkNotNullExpressionValue(stringFormat34, "getStringFormat(...)");
                ChartModeBean chartModeBean50 = new ChartModeBean(stringFormat34, R.color.ui_color_block_style_53_14_color, 8);
                String string22 = ResUtil.getString(R.string.skipv1_customize);
                Intrinsics.checkNotNullExpressionValue(string22, "getString(...)");
                ChartModeBean chartModeBean51 = new ChartModeBean(string22, R.color.ui_color_block_style_53_5_color, 11);
                String string23 = ResUtil.getString(R.string.humidity_4_h7141_auto);
                Intrinsics.checkNotNullExpressionValue(string23, "getString(...)");
                ChartModeBean chartModeBean52 = new ChartModeBean(string23, R.color.ui_color_block_style_53_4_color, 10);
                String string24 = ResUtil.getString(R.string.bbq_preset_others);
                Intrinsics.checkNotNullExpressionValue(string24, "getString(...)");
                return CollectionsKt.mutableListOf(chartModeBean43, chartModeBean44, chartModeBean45, chartModeBean46, chartModeBean47, chartModeBean48, chartModeBean49, chartModeBean50, chartModeBean51, chartModeBean52, new ChartModeBean(string24, R.color.ui_color_block_style_53_6_color, -1));
            case 160:
            case 254:
                String string25 = ResUtil.getString(R.string.h7121_gear_sleep_mode);
                Intrinsics.checkNotNullExpressionValue(string25, "getString(...)");
                ChartModeBean chartModeBean53 = new ChartModeBean(string25, R.color.ui_color_block_style_59_4_color, 0, 4, null);
                String string26 = ResUtil.getString(R.string.heater_4_h7130_gear_low);
                Intrinsics.checkNotNullExpressionValue(string26, "getString(...)");
                ChartModeBean chartModeBean54 = new ChartModeBean(string26, R.color.ui_color_block_style_59_1_color, 0, 4, null);
                String string27 = ResUtil.getString(R.string.heater_4_h7130_gear_high);
                Intrinsics.checkNotNullExpressionValue(string27, "getString(...)");
                ChartModeBean chartModeBean55 = new ChartModeBean(string27, R.color.ui_color_block_style_59_3_color, 0, 4, null);
                String string28 = ResUtil.getString(R.string.humidity_4_h7141_custom);
                Intrinsics.checkNotNullExpressionValue(string28, "getString(...)");
                ChartModeBean chartModeBean56 = new ChartModeBean(string28, R.color.ui_color_block_style_59_8_color, 0, 4, null);
                String string29 = ResUtil.getString(R.string.humidity_4_h7141_auto);
                Intrinsics.checkNotNullExpressionValue(string29, "getString(...)");
                ChartModeBean chartModeBean57 = new ChartModeBean(string29, R.color.ui_color_block_style_59_6_color, 0, 4, null);
                String string30 = ResUtil.getString(R.string.bbq_preset_others);
                Intrinsics.checkNotNullExpressionValue(string30, "getString(...)");
                return CollectionsKt.mutableListOf(chartModeBean53, chartModeBean54, chartModeBean55, chartModeBean56, chartModeBean57, new ChartModeBean(string30, R.color.ui_color_block_style_59_7_color, 0, 4, null));
            case 223:
            case 224:
            case 225:
            case 226:
                String string31 = ResUtil.getString(R.string.heater_4_h7130_gear_low);
                Intrinsics.checkNotNullExpressionValue(string31, "getString(...)");
                ChartModeBean chartModeBean58 = new ChartModeBean(string31, R.color.ui_color_block_style_59_1_color, 0, 4, null);
                String string32 = ResUtil.getString(R.string.heater_4_h7130_gear_mid);
                Intrinsics.checkNotNullExpressionValue(string32, "getString(...)");
                ChartModeBean chartModeBean59 = new ChartModeBean(string32, R.color.ui_color_block_style_59_2_color, 0, 4, null);
                String string33 = ResUtil.getString(R.string.heater_4_h7130_gear_high);
                Intrinsics.checkNotNullExpressionValue(string33, "getString(...)");
                ChartModeBean chartModeBean60 = new ChartModeBean(string33, R.color.ui_color_block_style_59_3_color, 0, 4, null);
                String string34 = ResUtil.getString(R.string.h7121_gear_sleep_mode);
                Intrinsics.checkNotNullExpressionValue(string34, "getString(...)");
                ChartModeBean chartModeBean61 = new ChartModeBean(string34, R.color.ui_color_block_style_59_4_color, 0, 4, null);
                String string35 = ResUtil.getString(R.string.h7129_gear_strong);
                Intrinsics.checkNotNullExpressionValue(string35, "getString(...)");
                ChartModeBean chartModeBean62 = new ChartModeBean(string35, R.color.ui_color_block_style_59_5_color, 0, 4, null);
                String string36 = ResUtil.getString(R.string.humidity_4_h7141_auto);
                Intrinsics.checkNotNullExpressionValue(string36, "getString(...)");
                ChartModeBean chartModeBean63 = new ChartModeBean(string36, R.color.ui_color_block_style_59_6_color, 0, 4, null);
                String string37 = ResUtil.getString(R.string.bbq_preset_others);
                Intrinsics.checkNotNullExpressionValue(string37, "getString(...)");
                return CollectionsKt.mutableListOf(chartModeBean58, chartModeBean59, chartModeBean60, chartModeBean61, chartModeBean62, chartModeBean63, new ChartModeBean(string37, R.color.ui_color_block_style_59_7_color, 0, 4, null));
            case 232:
                int i9 = R.string.h7111_mode_auto_gear;
                String stringFormat35 = ResUtil.getStringFormat(i9, 1);
                Intrinsics.checkNotNullExpressionValue(stringFormat35, "getStringFormat(...)");
                ChartModeBean chartModeBean64 = new ChartModeBean(stringFormat35, R.color.ui_color_block_style_53_7_color, 1);
                String stringFormat36 = ResUtil.getStringFormat(i9, 2);
                Intrinsics.checkNotNullExpressionValue(stringFormat36, "getStringFormat(...)");
                ChartModeBean chartModeBean65 = new ChartModeBean(stringFormat36, R.color.ui_color_block_style_53_8_color, 2);
                String stringFormat37 = ResUtil.getStringFormat(i9, 3);
                Intrinsics.checkNotNullExpressionValue(stringFormat37, "getStringFormat(...)");
                ChartModeBean chartModeBean66 = new ChartModeBean(stringFormat37, R.color.ui_color_block_style_53_9_color, 3);
                String stringFormat38 = ResUtil.getStringFormat(i9, 4);
                Intrinsics.checkNotNullExpressionValue(stringFormat38, "getStringFormat(...)");
                ChartModeBean chartModeBean67 = new ChartModeBean(stringFormat38, R.color.ui_color_block_style_53_10_color, 4);
                String stringFormat39 = ResUtil.getStringFormat(i9, 5);
                Intrinsics.checkNotNullExpressionValue(stringFormat39, "getStringFormat(...)");
                ChartModeBean chartModeBean68 = new ChartModeBean(stringFormat39, R.color.ui_color_block_style_53_11_color, 5);
                String stringFormat40 = ResUtil.getStringFormat(i9, 6);
                Intrinsics.checkNotNullExpressionValue(stringFormat40, "getStringFormat(...)");
                ChartModeBean chartModeBean69 = new ChartModeBean(stringFormat40, R.color.ui_color_block_style_53_12_color, 6);
                String stringFormat41 = ResUtil.getStringFormat(i9, 7);
                Intrinsics.checkNotNullExpressionValue(stringFormat41, "getStringFormat(...)");
                ChartModeBean chartModeBean70 = new ChartModeBean(stringFormat41, R.color.ui_color_block_style_53_13_color, 7);
                String stringFormat42 = ResUtil.getStringFormat(i9, 8);
                Intrinsics.checkNotNullExpressionValue(stringFormat42, "getStringFormat(...)");
                ChartModeBean chartModeBean71 = new ChartModeBean(stringFormat42, R.color.ui_color_block_style_53_14_color, 8);
                String string38 = ResUtil.getString(R.string.humidity_4_h7141_auto);
                Intrinsics.checkNotNullExpressionValue(string38, "getString(...)");
                ChartModeBean chartModeBean72 = new ChartModeBean(string38, R.color.ui_color_block_style_53_4_color, 10);
                String string39 = ResUtil.getString(R.string.bbq_preset_others);
                Intrinsics.checkNotNullExpressionValue(string39, "getString(...)");
                return CollectionsKt.mutableListOf(chartModeBean64, chartModeBean65, chartModeBean66, chartModeBean67, chartModeBean68, chartModeBean69, chartModeBean70, chartModeBean71, chartModeBean72, new ChartModeBean(string39, R.color.ui_color_block_style_53_6_color, -1));
            case 308:
            case 309:
                String string40 = ResUtil.getString(R.string.heater_4_h7130_gear_low);
                Intrinsics.checkNotNullExpressionValue(string40, "getString(...)");
                ChartModeBean chartModeBean73 = new ChartModeBean(string40, R.color.ui_color_block_style_53_1_color, 0, 4, null);
                String string41 = ResUtil.getString(R.string.heater_4_h7130_gear_mid);
                Intrinsics.checkNotNullExpressionValue(string41, "getString(...)");
                ChartModeBean chartModeBean74 = new ChartModeBean(string41, R.color.ui_color_block_style_53_2_color, 0, 4, null);
                String string42 = ResUtil.getString(R.string.heater_4_h7130_gear_high);
                Intrinsics.checkNotNullExpressionValue(string42, "getString(...)");
                ChartModeBean chartModeBean75 = new ChartModeBean(string42, R.color.ui_color_block_style_53_3_color, 0, 4, null);
                String string43 = ResUtil.getString(R.string.humidity_4_h7141_auto);
                Intrinsics.checkNotNullExpressionValue(string43, "getString(...)");
                ChartModeBean chartModeBean76 = new ChartModeBean(string43, R.color.ui_color_block_style_53_4_color, 0, 4, null);
                String string44 = ResUtil.getString(R.string.h7150_mode_dry_clothes);
                Intrinsics.checkNotNullExpressionValue(string44, "getString(...)");
                ChartModeBean chartModeBean77 = new ChartModeBean(string44, R.color.ui_color_block_style_53_5_color, 0, 4, null);
                String string45 = ResUtil.getString(R.string.bbq_preset_others);
                Intrinsics.checkNotNullExpressionValue(string45, "getString(...)");
                return CollectionsKt.mutableListOf(chartModeBean73, chartModeBean74, chartModeBean75, chartModeBean76, chartModeBean77, new ChartModeBean(string45, R.color.ui_color_block_style_53_6_color, 0, 4, null));
            default:
                return new ArrayList();
        }
    }

    @NotNull
    public final List<ChartModeBean> e(int i2) {
        if (i2 != 72) {
            if (i2 == 79) {
                String string = ResUtil.getString(R.string.heater_4_h7130_gear_low);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                ChartModeBean chartModeBean = new ChartModeBean(string, R.color.ui_color_block_style_60_1_color, 0, 4, null);
                String string2 = ResUtil.getString(R.string.heater_4_h7130_gear_mid);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                ChartModeBean chartModeBean2 = new ChartModeBean(string2, R.color.ui_color_block_style_59_2_color, 0, 4, null);
                String string3 = ResUtil.getString(R.string.heater_4_h7130_gear_high);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                ChartModeBean chartModeBean3 = new ChartModeBean(string3, R.color.ui_color_block_style_60_3_color, 0, 4, null);
                String string4 = ResUtil.getString(R.string.h7121_gear_sleep_mode);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                ChartModeBean chartModeBean4 = new ChartModeBean(string4, R.color.ui_color_block_style_60_4_color, 0, 4, null);
                String string5 = ResUtil.getString(R.string.humidity_4_h7141_auto);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                ChartModeBean chartModeBean5 = new ChartModeBean(string5, R.color.ui_color_block_style_60_6_color, 0, 4, null);
                String string6 = ResUtil.getString(R.string.humidity_4_h7141_custom);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                return CollectionsKt.mutableListOf(chartModeBean, chartModeBean2, chartModeBean3, chartModeBean4, chartModeBean5, new ChartModeBean(string6, R.color.ui_color_block_style_60_8_color, 0, 4, null));
            }
            if (i2 != 110) {
                if (i2 == 118) {
                    String string7 = ResUtil.getString(R.string.h7121_gear_sleep_mode);
                    Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                    ChartModeBean chartModeBean6 = new ChartModeBean(string7, R.color.ui_color_block_style_60_4_color, 0, 4, null);
                    String string8 = ResUtil.getString(R.string.heater_4_h7130_gear_low);
                    Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                    ChartModeBean chartModeBean7 = new ChartModeBean(string8, R.color.ui_color_block_style_60_1_color, 0, 4, null);
                    String string9 = ResUtil.getString(R.string.heater_4_h7130_gear_mid);
                    Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                    ChartModeBean chartModeBean8 = new ChartModeBean(string9, R.color.ui_color_block_style_60_2_color, 0, 4, null);
                    String string10 = ResUtil.getString(R.string.heater_4_h7130_gear_high);
                    Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                    ChartModeBean chartModeBean9 = new ChartModeBean(string10, R.color.ui_color_block_style_60_3_color, 0, 4, null);
                    String string11 = ResUtil.getString(R.string.humidity_4_h7141_auto);
                    Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
                    return CollectionsKt.mutableListOf(chartModeBean6, chartModeBean7, chartModeBean8, chartModeBean9, new ChartModeBean(string11, R.color.ui_color_block_style_60_6_color, 0, 4, null));
                }
                if (i2 == 160 || i2 == 254) {
                    String string12 = ResUtil.getString(R.string.h7121_gear_sleep_mode);
                    Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
                    ChartModeBean chartModeBean10 = new ChartModeBean(string12, R.color.ui_color_block_style_60_4_color, 0, 4, null);
                    String string13 = ResUtil.getString(R.string.heater_4_h7130_gear_low);
                    Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
                    ChartModeBean chartModeBean11 = new ChartModeBean(string13, R.color.ui_color_block_style_60_1_color, 0, 4, null);
                    String string14 = ResUtil.getString(R.string.heater_4_h7130_gear_high);
                    Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
                    ChartModeBean chartModeBean12 = new ChartModeBean(string14, R.color.ui_color_block_style_60_3_color, 0, 4, null);
                    String string15 = ResUtil.getString(R.string.humidity_4_h7141_custom);
                    Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
                    ChartModeBean chartModeBean13 = new ChartModeBean(string15, R.color.ui_color_block_style_60_8_color, 0, 4, null);
                    String string16 = ResUtil.getString(R.string.humidity_4_h7141_auto);
                    Intrinsics.checkNotNullExpressionValue(string16, "getString(...)");
                    return CollectionsKt.mutableListOf(chartModeBean10, chartModeBean11, chartModeBean12, chartModeBean13, new ChartModeBean(string16, R.color.ui_color_block_style_60_6_color, 0, 4, null));
                }
                if (i2 == 308 || i2 == 309) {
                    String string17 = ResUtil.getString(R.string.heater_4_h7130_gear_low);
                    Intrinsics.checkNotNullExpressionValue(string17, "getString(...)");
                    ChartModeBean chartModeBean14 = new ChartModeBean(string17, R.color.ui_color_block_style_53_1_color, 0, 4, null);
                    String string18 = ResUtil.getString(R.string.heater_4_h7130_gear_mid);
                    Intrinsics.checkNotNullExpressionValue(string18, "getString(...)");
                    ChartModeBean chartModeBean15 = new ChartModeBean(string18, R.color.ui_color_block_style_53_2_color, 0, 4, null);
                    String string19 = ResUtil.getString(R.string.heater_4_h7130_gear_high);
                    Intrinsics.checkNotNullExpressionValue(string19, "getString(...)");
                    ChartModeBean chartModeBean16 = new ChartModeBean(string19, R.color.ui_color_block_style_53_3_color, 0, 4, null);
                    String string20 = ResUtil.getString(R.string.humidity_4_h7141_auto);
                    Intrinsics.checkNotNullExpressionValue(string20, "getString(...)");
                    ChartModeBean chartModeBean17 = new ChartModeBean(string20, R.color.ui_color_block_style_53_4_color, 0, 4, null);
                    String string21 = ResUtil.getString(R.string.h7150_mode_dry_clothes);
                    Intrinsics.checkNotNullExpressionValue(string21, "getString(...)");
                    ChartModeBean chartModeBean18 = new ChartModeBean(string21, R.color.ui_color_block_style_53_5_color, 0, 4, null);
                    String string22 = ResUtil.getString(R.string.bbq_preset_others);
                    Intrinsics.checkNotNullExpressionValue(string22, "getString(...)");
                    return CollectionsKt.mutableListOf(chartModeBean14, chartModeBean15, chartModeBean16, chartModeBean17, chartModeBean18, new ChartModeBean(string22, R.color.ui_color_block_style_53_6_color, 0, 4, null));
                }
                switch (i2) {
                    case 223:
                    case 224:
                    case 225:
                    case 226:
                        int i3 = R.string.h7121_gear_sleep_mode;
                        String string23 = ResUtil.getString(i3);
                        Intrinsics.checkNotNullExpressionValue(string23, "getString(...)");
                        int i5 = R.color.ui_color_block_style_60_4_color;
                        ChartModeBean chartModeBean19 = new ChartModeBean(string23, i5, 0, 4, null);
                        String string24 = ResUtil.getString(R.string.heater_4_h7130_gear_low);
                        Intrinsics.checkNotNullExpressionValue(string24, "getString(...)");
                        ChartModeBean chartModeBean20 = new ChartModeBean(string24, R.color.ui_color_block_style_60_1_color, 0, 4, null);
                        String string25 = ResUtil.getString(R.string.heater_4_h7130_gear_mid);
                        Intrinsics.checkNotNullExpressionValue(string25, "getString(...)");
                        ChartModeBean chartModeBean21 = new ChartModeBean(string25, R.color.ui_color_block_style_60_2_color, 0, 4, null);
                        String string26 = ResUtil.getString(R.string.heater_4_h7130_gear_high);
                        Intrinsics.checkNotNullExpressionValue(string26, "getString(...)");
                        ChartModeBean chartModeBean22 = new ChartModeBean(string26, R.color.ui_color_block_style_60_3_color, 0, 4, null);
                        String string27 = ResUtil.getString(i3);
                        Intrinsics.checkNotNullExpressionValue(string27, "getString(...)");
                        ChartModeBean chartModeBean23 = new ChartModeBean(string27, i5, 0, 4, null);
                        String string28 = ResUtil.getString(R.string.h7129_gear_strong);
                        Intrinsics.checkNotNullExpressionValue(string28, "getString(...)");
                        ChartModeBean chartModeBean24 = new ChartModeBean(string28, R.color.ui_color_block_style_60_5_color, 0, 4, null);
                        String string29 = ResUtil.getString(R.string.humidity_4_h7141_auto);
                        Intrinsics.checkNotNullExpressionValue(string29, "getString(...)");
                        return CollectionsKt.mutableListOf(chartModeBean19, chartModeBean20, chartModeBean21, chartModeBean22, chartModeBean23, chartModeBean24, new ChartModeBean(string29, R.color.ui_color_block_style_60_6_color, 0, 4, null));
                    default:
                        return new ArrayList();
                }
            }
        }
        String string30 = ResUtil.getString(R.string.h7121_gear_sleep_mode);
        Intrinsics.checkNotNullExpressionValue(string30, "getString(...)");
        ChartModeBean chartModeBean25 = new ChartModeBean(string30, R.color.ui_color_block_style_60_4_color, 0, 4, null);
        String string31 = ResUtil.getString(R.string.heater_4_h7130_gear_low);
        Intrinsics.checkNotNullExpressionValue(string31, "getString(...)");
        ChartModeBean chartModeBean26 = new ChartModeBean(string31, R.color.ui_color_block_style_60_1_color, 0, 4, null);
        String string32 = ResUtil.getString(R.string.heater_4_h7130_gear_mid);
        Intrinsics.checkNotNullExpressionValue(string32, "getString(...)");
        ChartModeBean chartModeBean27 = new ChartModeBean(string32, R.color.ui_color_block_style_60_2_color, 0, 4, null);
        String string33 = ResUtil.getString(R.string.heater_4_h7130_gear_high);
        Intrinsics.checkNotNullExpressionValue(string33, "getString(...)");
        ChartModeBean chartModeBean28 = new ChartModeBean(string33, R.color.ui_color_block_style_60_3_color, 0, 4, null);
        String string34 = ResUtil.getString(R.string.humidity_4_h7141_auto);
        Intrinsics.checkNotNullExpressionValue(string34, "getString(...)");
        return CollectionsKt.mutableListOf(chartModeBean25, chartModeBean26, chartModeBean27, chartModeBean28, new ChartModeBean(string34, R.color.ui_color_block_style_60_6_color, 0, 4, null));
    }

    @NotNull
    public final String f(int i2, int i3) {
        if (i2 != 61 && i2 != 72 && i2 != 79 && i2 != 81 && i2 != 110 && i2 != 118 && i2 != 160 && i2 != 254) {
            switch (i2) {
            }
            return "";
        }
        switch (i3) {
            case 0:
                String string = ResUtil.getString(R.string.bbq_preset_others);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                break;
            case 1100:
                String string2 = ResUtil.getString(R.string.heater_4_h7130_gear_low);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                break;
            case 1200:
                String string3 = ResUtil.getString(R.string.heater_4_h7130_gear_mid);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                break;
            case 1300:
                String string4 = ResUtil.getString(R.string.heater_4_h7130_gear_high);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                break;
            case 1400:
                String string5 = ResUtil.getString(R.string.h7121_gear_sleep_mode);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                break;
            case 1500:
                String string6 = ResUtil.getString(R.string.h7129_gear_strong);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                break;
            case 3000:
                String string7 = ResUtil.getString(R.string.humidity_4_h7141_auto);
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                break;
            case 3009:
                break;
            case 3100:
                break;
            case 3200:
                break;
            case 3300:
                break;
            case 3400:
                break;
            case 3500:
                break;
            case 3600:
                String string8 = ResUtil.getString(R.string.h7130_auto_stop);
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                break;
            case 3700:
                String string9 = ResUtil.getString(R.string.h7124_auto_energy_save_low_speed);
                Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                break;
            case 4100:
                break;
            case 4200:
                break;
            case 4300:
                break;
            case 4400:
                break;
            case 4500:
                break;
            case 4600:
                String string10 = ResUtil.getString(R.string.humidity_4_h7141_custom);
                Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                break;
        }
        return "";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b1, code lost:
    
        if (r9.equals(com.govee.data.SkuCons.E) == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ba, code lost:
    
        if (r9.equals(com.govee.data.SkuCons.C) == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00c3, code lost:
    
        if (r9.equals(com.govee.data.SkuCons.Y) == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00cc, code lost:
    
        if (r9.equals(com.govee.data.SkuCons.D) == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00d5, code lost:
    
        if (r9.equals(com.govee.data.SkuCons.B) == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00de, code lost:
    
        if (r9.equals(com.govee.data.SkuCons.A) == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00e1, code lost:
    
        if (r10 == 1) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00e3, code lost:
    
        if (r10 == 2) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00e5, code lost:
    
        if (r10 == 3) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00e7, code lost:
    
        if (r10 == 4) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00e9, code lost:
    
        if (r10 == 5) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00ef, code lost:
    
        return com.ihoment.base2app.util.ResUtil.getColor(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00f6, code lost:
    
        return com.ihoment.base2app.util.ResUtil.getColor(com.govee.ui.R.color.ui_color_block_style_53_4_color);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00fd, code lost:
    
        return com.ihoment.base2app.util.ResUtil.getColor(com.govee.ui.R.color.ui_color_block_style_53_5_color);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0104, code lost:
    
        return com.ihoment.base2app.util.ResUtil.getColor(com.govee.ui.R.color.ui_color_block_style_53_3_color);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x010b, code lost:
    
        return com.ihoment.base2app.util.ResUtil.getColor(com.govee.ui.R.color.ui_color_block_style_53_2_color);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0112, code lost:
    
        return com.ihoment.base2app.util.ResUtil.getColor(com.govee.ui.R.color.ui_color_block_style_53_1_color);
     */
    @kotlin.Deprecated(message = "后续优先使用getSKuModeColorNew()方法")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int g(@org.jetbrains.annotations.NotNull java.lang.String r9, int r10) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.chart.H71xxChartCons.g(java.lang.String, int):int");
    }

    @Nullable
    public final Integer h(int i2, int i3) {
        int color;
        int color2;
        int color3;
        int color4;
        if (i2 != 61) {
            if (i2 == 81 || i2 == 99) {
                switch (i3) {
                    case 1:
                        color2 = ResUtil.getColor(R.color.ui_color_block_style_53_7_color);
                        break;
                    case 2:
                        color2 = ResUtil.getColor(R.color.ui_color_block_style_53_8_color);
                        break;
                    case 3:
                        color2 = ResUtil.getColor(R.color.ui_color_block_style_53_9_color);
                        break;
                    case 4:
                        color2 = ResUtil.getColor(R.color.ui_color_block_style_53_10_color);
                        break;
                    case 5:
                        color2 = ResUtil.getColor(R.color.ui_color_block_style_53_11_color);
                        break;
                    case 6:
                        color2 = ResUtil.getColor(R.color.ui_color_block_style_53_12_color);
                        break;
                    case 7:
                        color2 = ResUtil.getColor(R.color.ui_color_block_style_53_13_color);
                        break;
                    case 8:
                        color2 = ResUtil.getColor(R.color.ui_color_block_style_53_14_color);
                        break;
                    case 9:
                        color2 = ResUtil.getColor(R.color.ui_color_block_style_53_15_color);
                        break;
                    case 10:
                        color2 = ResUtil.getColor(R.color.ui_color_block_style_53_4_color);
                        break;
                    case 11:
                        color2 = ResUtil.getColor(R.color.ui_color_block_style_53_5_color);
                        break;
                    default:
                        color2 = ResUtil.getColor(R.color.ui_color_block_style_53_6_color);
                        break;
                }
                return Integer.valueOf(color2);
            }
            if (i2 != 126) {
                if (i2 != 151) {
                    if (i2 != 232) {
                        if (i2 != 233 && i2 != 258) {
                            if (i2 != 259) {
                                if (i2 != 308 && i2 != 309) {
                                    return null;
                                }
                                int i5 = i3 & 7;
                                return Integer.valueOf(i5 != 1 ? i5 != 2 ? i5 != 3 ? i5 != 4 ? i5 != 5 ? ResUtil.getColor(R.color.ui_color_block_style_53_6_color) : ResUtil.getColor(R.color.ui_color_block_style_53_4_color) : ResUtil.getColor(R.color.ui_color_block_style_53_5_color) : ResUtil.getColor(R.color.ui_color_block_style_53_3_color) : ResUtil.getColor(R.color.ui_color_block_style_53_2_color) : ResUtil.getColor(R.color.ui_color_block_style_53_1_color));
                            }
                        }
                    }
                }
                switch (i3) {
                    case 1:
                        color4 = ResUtil.getColor(R.color.ui_color_block_style_53_7_color);
                        break;
                    case 2:
                        color4 = ResUtil.getColor(R.color.ui_color_block_style_53_8_color);
                        break;
                    case 3:
                        color4 = ResUtil.getColor(R.color.ui_color_block_style_53_9_color);
                        break;
                    case 4:
                        color4 = ResUtil.getColor(R.color.ui_color_block_style_53_10_color);
                        break;
                    case 5:
                        color4 = ResUtil.getColor(R.color.ui_color_block_style_53_11_color);
                        break;
                    case 6:
                        color4 = ResUtil.getColor(R.color.ui_color_block_style_53_12_color);
                        break;
                    case 7:
                        color4 = ResUtil.getColor(R.color.ui_color_block_style_53_13_color);
                        break;
                    case 8:
                        color4 = ResUtil.getColor(R.color.ui_color_block_style_53_14_color);
                        break;
                    case 9:
                    default:
                        color4 = ResUtil.getColor(R.color.ui_color_block_style_53_6_color);
                        break;
                    case 10:
                        color4 = ResUtil.getColor(R.color.ui_color_block_style_53_4_color);
                        break;
                    case 11:
                        color4 = ResUtil.getColor(R.color.ui_color_block_style_53_5_color);
                        break;
                }
                return Integer.valueOf(color4);
            }
            switch (i3) {
                case 1:
                    color3 = ResUtil.getColor(R.color.ui_color_block_style_53_7_color);
                    break;
                case 2:
                    color3 = ResUtil.getColor(R.color.ui_color_block_style_53_8_color);
                    break;
                case 3:
                    color3 = ResUtil.getColor(R.color.ui_color_block_style_53_9_color);
                    break;
                case 4:
                    color3 = ResUtil.getColor(R.color.ui_color_block_style_53_10_color);
                    break;
                case 5:
                    color3 = ResUtil.getColor(R.color.ui_color_block_style_53_11_color);
                    break;
                case 6:
                    color3 = ResUtil.getColor(R.color.ui_color_block_style_53_12_color);
                    break;
                case 7:
                    color3 = ResUtil.getColor(R.color.ui_color_block_style_53_13_color);
                    break;
                case 8:
                    color3 = ResUtil.getColor(R.color.ui_color_block_style_53_14_color);
                    break;
                case 9:
                    color3 = ResUtil.getColor(R.color.ui_color_block_style_53_15_color);
                    break;
                case 10:
                    color3 = ResUtil.getColor(R.color.ui_color_block_style_53_4_color);
                    break;
                default:
                    color3 = ResUtil.getColor(R.color.ui_color_block_style_53_6_color);
                    break;
            }
            return Integer.valueOf(color3);
        }
        switch (i3) {
            case 1:
                color = ResUtil.getColor(R.color.ui_color_block_style_53_7_color);
                break;
            case 2:
                color = ResUtil.getColor(R.color.ui_color_block_style_53_8_color);
                break;
            case 3:
                color = ResUtil.getColor(R.color.ui_color_block_style_53_9_color);
                break;
            case 4:
                color = ResUtil.getColor(R.color.ui_color_block_style_53_10_color);
                break;
            case 5:
                color = ResUtil.getColor(R.color.ui_color_block_style_53_11_color);
                break;
            case 6:
                color = ResUtil.getColor(R.color.ui_color_block_style_53_12_color);
                break;
            case 7:
                color = ResUtil.getColor(R.color.ui_color_block_style_53_13_color);
                break;
            case 8:
                color = ResUtil.getColor(R.color.ui_color_block_style_53_14_color);
                break;
            case 9:
            default:
                color = ResUtil.getColor(R.color.ui_color_block_style_53_6_color);
                break;
            case 10:
                color = ResUtil.getColor(R.color.ui_color_block_style_53_4_color);
                break;
            case 11:
                color = ResUtil.getColor(R.color.ui_color_block_style_53_5_color);
                break;
        }
        return Integer.valueOf(color);
    }

    public final int i(int i2, int i3) {
        int color = ResUtil.getColor(R.color.ui_color_block_style_53_6_color);
        switch (i2) {
            case 223:
            case 224:
            case 225:
            case 226:
                SafeLog.Companion companion = SafeLog.Companion;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.d("color_temp", "-->>>goodsType=" + i2 + ",modeGear=" + i3);
                }
                switch (i3) {
                    case 0:
                        return ResUtil.getColor(R.color.ui_color_block_style_59_7_color);
                    case 1100:
                        return ResUtil.getColor(R.color.ui_color_block_style_59_1_color);
                    case 1200:
                        return ResUtil.getColor(R.color.ui_color_block_style_59_2_color);
                    case 1300:
                        return ResUtil.getColor(R.color.ui_color_block_style_59_3_color);
                    case 1400:
                        return ResUtil.getColor(R.color.ui_color_block_style_59_4_color);
                    case 1500:
                        return ResUtil.getColor(R.color.ui_color_block_style_59_5_color);
                    case 3000:
                    case 3009:
                    case 3100:
                    case 3200:
                    case 3300:
                    case 3400:
                    case 3500:
                    case 3600:
                    case 3700:
                        return ResUtil.getColor(R.color.ui_color_block_style_59_6_color);
                    default:
                        return ResUtil.getColor(R.color.ui_color_block_style_59_7_color);
                }
            default:
                return color;
        }
    }

    public final int j(int i2, int i3) {
        int color = ResUtil.getColor(R.color.ui_color_block_style_53_6_color);
        switch (i2) {
            case 223:
            case 224:
            case 225:
            case 226:
                switch (i3) {
                    case 0:
                        return ResUtil.getColor(R.color.ui_color_block_style_60_7_color);
                    case 1100:
                        return ResUtil.getColor(R.color.ui_color_block_style_60_1_color);
                    case 1200:
                        return ResUtil.getColor(R.color.ui_color_block_style_60_2_color);
                    case 1300:
                        return ResUtil.getColor(R.color.ui_color_block_style_60_3_color);
                    case 1400:
                        return ResUtil.getColor(R.color.ui_color_block_style_60_4_color);
                    case 1500:
                        return ResUtil.getColor(R.color.ui_color_block_style_60_5_color);
                    case 3000:
                    case 3009:
                    case 3100:
                    case 3200:
                    case 3300:
                    case 3400:
                    case 3500:
                    case 3600:
                    case 3700:
                        return ResUtil.getColor(R.color.ui_color_block_style_60_6_color);
                    default:
                        return ResUtil.getColor(R.color.ui_color_block_style_60_7_color);
                }
            default:
                return color;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public final boolean k(@NotNull String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        int iHashCode = sku.hashCode();
        if (iHashCode == 68180768) {
            return !sku.equals(SkuCons.f86319i);
        }
        switch (iHashCode) {
            case 68180740:
                return !sku.equals(SkuCons.A);
            case 68180741:
                return !sku.equals(SkuCons.B);
            case 68180742:
                return !sku.equals(SkuCons.D);
            case 68180743:
                return !sku.equals(SkuCons.Y);
            default:
                switch (iHashCode) {
                    case 68180755:
                        return !sku.equals(SkuCons.C);
                    case 68180756:
                        return !sku.equals(SkuCons.E);
                    default:
                        return true;
                }
        }
    }

    public final boolean l(@NotNull String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        return !Intrinsics.areEqual(sku, SkuCons.f86319i);
    }

    public final boolean m(@Nullable String str) {
        return Intrinsics.areEqual(str, SkuCons.f86316g);
    }

    public final void n(@Nullable Context context, int i2, @NotNull String sku, @NotNull String device, @Nullable String str, @NotNull String bleAddress, @Nullable String str2, int i3, int i5, boolean z2, int i6) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(bleAddress, "bleAddress");
        AnalyticsRecorder.getInstance().g(sku, ParamFixedValue.pc);
        Bundle bundleMakeAdjustAcBundle = ConsV1.makeAdjustAcBundle(i2, sku, device, str, bleAddress, str2, i3, i5);
        bundleMakeAdjustAcBundle.putBoolean("intent_ac_key_unit_type", z2);
        bundleMakeAdjustAcBundle.putInt(BaseConsV1.f77948v, i6);
        JumpUtil.jump(context, m(sku) ? ThChartDetailAc.class : H71xxThChartDetailAc.class, bundleMakeAdjustAcBundle, new int[0]);
    }

    public final void o(@Nullable Context context, int i2, @NotNull String sku, @NotNull String device, @Nullable String str, @NotNull String bleAddress, @Nullable String str2, int i3, int i5, boolean z2, int i6, @Nullable ActivityResultLauncher<Intent> activityResultLauncher) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(bleAddress, "bleAddress");
        AnalyticsRecorder.getInstance().g(sku, ParamFixedValue.pc);
        Bundle bundleMakeAdjustAcBundle = ConsV1.makeAdjustAcBundle(i2, sku, device, str, bleAddress, str2, i3, i5);
        bundleMakeAdjustAcBundle.putBoolean("intent_ac_key_unit_type", z2);
        bundleMakeAdjustAcBundle.putInt(BaseConsV1.f77948v, i6);
        bundleMakeAdjustAcBundle.putBoolean(BaseConsV1.D, true);
        if (activityResultLauncher == null) {
            JumpUtil.jump(context, H71xxThChartDetailAc.class, bundleMakeAdjustAcBundle, new int[0]);
            return;
        }
        Intent intent = new Intent(context, (Class<?>) H71xxThChartDetailAc.class);
        intent.putExtras(bundleMakeAdjustAcBundle);
        activityResultLauncher.launch(intent);
    }
}