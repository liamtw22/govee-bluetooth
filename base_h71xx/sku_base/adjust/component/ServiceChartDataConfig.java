package com.govee.base_h71xx.sku_base.adjust.component;

import com.govee.data.SkuCons;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ServiceChartDataConfig {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final ServiceChartDataConfig f78086a = new ServiceChartDataConfig();

    private ServiceChartDataConfig() {
    }

    public final boolean a(int i2) {
        return i2 == 72 || i2 == 79 || i2 == 110 || i2 == 118 || i2 == 160 || i2 == 254;
    }

    public final boolean b(@NotNull String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        switch (sku.hashCode()) {
            case 68180704:
                return sku.equals(SkuCons.f86332v);
            case 68180705:
                return sku.equals(SkuCons.J);
            case 68180706:
                return sku.equals(SkuCons.L);
            case 68180707:
                return sku.equals(SkuCons.K);
            case 68180708:
            case 68180709:
            default:
                return false;
            case 68180710:
                return sku.equals(SkuCons.f86320j);
            case 68180711:
                return sku.equals(SkuCons.X);
        }
    }

    public final boolean c(int i2) {
        return i2 == 60 || i2 == 61 || i2 == 81 || i2 == 99 || i2 == 126 || i2 == 151 || i2 == 252 || i2 == 259 || i2 == 232 || i2 == 233 || i2 == 308 || i2 == 309;
    }

    public final boolean d(@Nullable Integer num) {
        if (num != null && num.intValue() == 233) {
            return true;
        }
        if (num != null && num.intValue() == 258) {
            return true;
        }
        if (num != null && num.intValue() == 232) {
            return true;
        }
        if (num != null && num.intValue() == 259) {
            return true;
        }
        if (num != null && num.intValue() == 151) {
            return true;
        }
        if (num != null && num.intValue() == 160) {
            return true;
        }
        if (num != null && num.intValue() == 254) {
            return true;
        }
        if (num != null && num.intValue() == 110) {
            return true;
        }
        if (num != null && num.intValue() == 72) {
            return true;
        }
        if (num != null && num.intValue() == 79) {
            return true;
        }
        if (num != null && num.intValue() == 61) {
            return true;
        }
        if (num != null && num.intValue() == 118) {
            return true;
        }
        if (num != null && num.intValue() == 126) {
            return true;
        }
        if (num != null && num.intValue() == 99) {
            return true;
        }
        if (num != null && num.intValue() == 170) {
            return true;
        }
        return num != null && num.intValue() == 81;
    }

    public final boolean e(@Nullable Integer num) {
        if (num != null && num.intValue() == 233) {
            return true;
        }
        if (num != null && num.intValue() == 232) {
            return true;
        }
        if (num != null && num.intValue() == 259) {
            return true;
        }
        if (num != null && num.intValue() == 151) {
            return true;
        }
        if (num != null && num.intValue() == 160) {
            return true;
        }
        if (num != null && num.intValue() == 254) {
            return true;
        }
        if (num != null && num.intValue() == 110) {
            return true;
        }
        if (num != null && num.intValue() == 72) {
            return true;
        }
        if (num != null && num.intValue() == 79) {
            return true;
        }
        if (num != null && num.intValue() == 60) {
            return true;
        }
        if (num != null && num.intValue() == 61) {
            return true;
        }
        if (num != null && num.intValue() == 118) {
            return true;
        }
        if (num != null && num.intValue() == 126) {
            return true;
        }
        if (num != null && num.intValue() == 99) {
            return true;
        }
        if (num != null && num.intValue() == 81) {
            return true;
        }
        if (num != null && num.intValue() == 308) {
            return true;
        }
        return num != null && num.intValue() == 309;
    }

    public final boolean f(@Nullable Integer num) {
        return num != null && num.intValue() == 81;
    }
}