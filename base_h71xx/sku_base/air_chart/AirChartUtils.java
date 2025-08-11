package com.govee.base_h71xx.sku_base.air_chart;

import com.ihoment.base2app.util.ByteUtil;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class AirChartUtils {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final AirChartUtils f78418a = new AirChartUtils();

    private AirChartUtils() {
    }

    public final int a(int i2) {
        int i3;
        byte b3 = (byte) i2;
        int bitValue = ByteUtil.getBitValue(b3, 6);
        int bitValue2 = ByteUtil.getBitValue(b3, 7);
        int i5 = b3 & 7;
        if (bitValue == 1) {
            i3 = i5 == 0 ? 3009 : 3000;
            if (i5 == 1) {
                i3 = 3100;
            }
            if (i5 == 2) {
                i3 = 3200;
            }
            if (i5 == 3) {
                i3 = 3300;
            }
            if (i5 == 4) {
                i3 = 3400;
            }
            if (i5 == 5) {
                i3 = 3500;
            }
            if (i5 == 6) {
                i3 = 3700;
            }
        } else {
            int i6 = i5 == 1 ? 1100 : 0;
            if (i5 == 2) {
                i6 = 1200;
            }
            if (i5 == 3) {
                i6 = 1300;
            }
            if (i5 == 4) {
                i6 = 1400;
            }
            i3 = i6;
            if (i5 == 5) {
                i3 = 1500;
            }
        }
        if (bitValue2 != 1) {
            return i3;
        }
        int i7 = i5 == 1 ? 4100 : 4600;
        if (i5 == 2) {
            i7 = 4200;
        }
        if (i5 == 3) {
            i7 = 4300;
        }
        if (i5 == 4) {
            i7 = 4400;
        }
        if (i5 == 5) {
            return 4500;
        }
        return i7;
    }
}