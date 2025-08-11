package com.govee.base_h71xx.sku_base.adjust.component.bean;

import com.govee.base_h71xx.base.utils.TempCacluExKt;
import com.govee.base_h71xx.sku_base.adjust.SkuCommonSp;
import com.zhy.android.percent.support.PercentLayoutHelper;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ThermometerInfo {

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public static final Companion f78228j = new Companion(null);

    /* renamed from: k, reason: collision with root package name */
    public static final int f78229k = 16777215;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public static final String f78230l = "ThermometerInfo";

    /* renamed from: a, reason: collision with root package name */
    private boolean f78231a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f78232b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private String f78233c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private String f78234d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    private String f78235e;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private String f78236g;

    /* renamed from: h, reason: collision with root package name */
    @NotNull
    private String f78237h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    private String f78238i;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final float a(int i2, @NotNull String sku) {
            Intrinsics.checkNotNullParameter(sku, "sku");
            boolean z2 = (i2 >> 23) == 0;
            int i3 = i2 & 8388607;
            return MathKt.roundToInt(((((z2 ? i3 / 1000 : (-i3) / 1000) * 10) + SkuCommonSp.Companion.a().getTemCaliMap(sku)) / 100.0f) * 10) / 10.0f;
        }

        public final float b(int i2, @NotNull String sku) {
            Intrinsics.checkNotNullParameter(sku, "sku");
            boolean z2 = (i2 >> 23) == 0;
            int i3 = i2 & 8388607;
            return MathKt.roundToInt(((((((z2 ? i3 / 1000 : (-i3) / 1000) * 10) + SkuCommonSp.Companion.a().getTemCaliMap(sku)) / 100.0f) * 1.8d) + 32) * 10) / 10.0f;
        }

        public final float c(int i2, @NotNull String sku) {
            Intrinsics.checkNotNullParameter(sku, "sku");
            return ((((i2 & 8388607) % 1000) * 10.0f) + SkuCommonSp.Companion.a().getHumCaliMap(sku)) / 100.0f;
        }

        public final float d(int i2, @NotNull String sku, boolean z2) {
            Intrinsics.checkNotNullParameter(sku, "sku");
            return z2 ? TempCacluExKt.getFahValueNoRound(i2, sku) : TempCacluExKt.getCelValueNoRound(i2, sku);
        }

        @JvmStatic
        @NotNull
        public final ThermometerInfo e(@NotNull ThermometerInfo info, int i2, @NotNull String sku) {
            Intrinsics.checkNotNullParameter(info, "info");
            Intrinsics.checkNotNullParameter(sku, "sku");
            if (i2 == 16777215) {
                info.s("-- ℉");
                info.r("-- ℃");
                info.t("--");
                info.x(i2);
                info.y("--kPa");
                info.v("-- ℉");
                info.u("--℃");
                return info;
            }
            float celValueNoRound = TempCacluExKt.getCelValueNoRound(i2, sku);
            float fahValueNoRound = TempCacluExKt.getFahValueNoRound(i2, sku);
            float fC = c(i2, sku);
            info.s(TempCacluExKt.showRund2Int4F(fahValueNoRound));
            info.r(TempCacluExKt.showRund2Int4C(celValueNoRound));
            info.t(((int) fC) + PercentLayoutHelper.PercentLayoutInfo.BASEMODE.PERCENT);
            info.x(i2);
            Pair<Float, Float> pairCalculationDewP2Vpd = TempCacluExKt.calculationDewP2Vpd(celValueNoRound, fC);
            String vpdRoundShow = TempCacluExKt.getVpdRoundShow(pairCalculationDewP2Vpd.getSecond().floatValue());
            String dpTempShow = TempCacluExKt.getDpTempShow(pairCalculationDewP2Vpd.getFirst().floatValue(), false);
            String dpTempShow2 = TempCacluExKt.getDpTempShow(pairCalculationDewP2Vpd.getFirst().floatValue(), true);
            info.y(vpdRoundShow);
            info.v(dpTempShow2);
            info.u(dpTempShow);
            return info;
        }

        private Companion() {
        }
    }

    public ThermometerInfo() {
        this(false, false, null, null, null, 0, 63, null);
    }

    public static /* synthetic */ ThermometerInfo copy$default(ThermometerInfo thermometerInfo, boolean z2, boolean z5, String str, String str2, String str3, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = thermometerInfo.f78231a;
        }
        if ((i3 & 2) != 0) {
            z5 = thermometerInfo.f78232b;
        }
        if ((i3 & 4) != 0) {
            str = thermometerInfo.f78233c;
        }
        if ((i3 & 8) != 0) {
            str2 = thermometerInfo.f78234d;
        }
        if ((i3 & 16) != 0) {
            str3 = thermometerInfo.f78235e;
        }
        if ((i3 & 32) != 0) {
            i2 = thermometerInfo.f;
        }
        String str4 = str3;
        int i5 = i2;
        return thermometerInfo.g(z2, z5, str, str2, str4, i5);
    }

    @JvmStatic
    @NotNull
    public static final ThermometerInfo parseValue(@NotNull ThermometerInfo thermometerInfo, int i2, @NotNull String str) {
        return f78228j.e(thermometerInfo, i2, str);
    }

    public final boolean a() {
        return this.f78231a;
    }

    public final boolean b() {
        return this.f78232b;
    }

    @NotNull
    public final String c() {
        return this.f78233c;
    }

    @NotNull
    public final String d() {
        return this.f78234d;
    }

    @NotNull
    public final String e() {
        return this.f78235e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThermometerInfo)) {
            return false;
        }
        ThermometerInfo thermometerInfo = (ThermometerInfo) obj;
        return this.f78231a == thermometerInfo.f78231a && this.f78232b == thermometerInfo.f78232b && Intrinsics.areEqual(this.f78233c, thermometerInfo.f78233c) && Intrinsics.areEqual(this.f78234d, thermometerInfo.f78234d) && Intrinsics.areEqual(this.f78235e, thermometerInfo.f78235e) && this.f == thermometerInfo.f;
    }

    public final int f() {
        return this.f;
    }

    @NotNull
    public final ThermometerInfo g(boolean z2, boolean z5, @NotNull String curFaq, @NotNull String curCel, @NotNull String curHumidify, int i2) {
        Intrinsics.checkNotNullParameter(curFaq, "curFaq");
        Intrinsics.checkNotNullParameter(curCel, "curCel");
        Intrinsics.checkNotNullParameter(curHumidify, "curHumidify");
        return new ThermometerInfo(z2, z5, curFaq, curCel, curHumidify, i2);
    }

    @NotNull
    public final String h() {
        return this.f78234d;
    }

    public int hashCode() {
        return (((((((((Boolean.hashCode(this.f78231a) * 31) + Boolean.hashCode(this.f78232b)) * 31) + this.f78233c.hashCode()) * 31) + this.f78234d.hashCode()) * 31) + this.f78235e.hashCode()) * 31) + Integer.hashCode(this.f);
    }

    @NotNull
    public final String i() {
        return this.f78233c;
    }

    @NotNull
    public final String j() {
        return this.f78235e;
    }

    @NotNull
    public final String k() {
        return this.f78238i;
    }

    @NotNull
    public final String l() {
        return this.f78237h;
    }

    public final int m() {
        return this.f;
    }

    @NotNull
    public final String n() {
        return this.f78236g;
    }

    public final boolean o() {
        return this.f78231a;
    }

    public final boolean p() {
        return this.f78232b;
    }

    public final void q(boolean z2) {
        this.f78231a = z2;
    }

    public final void r(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f78234d = str;
    }

    public final void s(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f78233c = str;
    }

    public final void t(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f78235e = str;
    }

    @NotNull
    public String toString() {
        return "ThermometerInfo(isConnect=" + this.f78231a + ", isFaq=" + this.f78232b + ", curFaq=" + this.f78233c + ", curCel=" + this.f78234d + ", curHumidify=" + this.f78235e + ", thermometerValue=" + this.f + ")";
    }

    public final void u(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f78238i = str;
    }

    public final void v(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f78237h = str;
    }

    public final void w(boolean z2) {
        this.f78232b = z2;
    }

    public final void x(int i2) {
        this.f = i2;
    }

    public final void y(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f78236g = str;
    }

    public ThermometerInfo(boolean z2, boolean z5, @NotNull String curFaq, @NotNull String curCel, @NotNull String curHumidify, int i2) {
        Intrinsics.checkNotNullParameter(curFaq, "curFaq");
        Intrinsics.checkNotNullParameter(curCel, "curCel");
        Intrinsics.checkNotNullParameter(curHumidify, "curHumidify");
        this.f78231a = z2;
        this.f78232b = z5;
        this.f78233c = curFaq;
        this.f78234d = curCel;
        this.f78235e = curHumidify;
        this.f = i2;
        this.f78236g = "--kPa";
        this.f78237h = "-- ℉";
        this.f78238i = "--℃";
    }

    public /* synthetic */ ThermometerInfo(boolean z2, boolean z5, String str, String str2, String str3, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z2, (i3 & 2) != 0 ? false : z5, (i3 & 4) != 0 ? "-- ℉" : str, (i3 & 8) != 0 ? "-- ℃" : str2, (i3 & 16) != 0 ? "--%" : str3, (i3 & 32) != 0 ? 16777215 : i2);
    }
}