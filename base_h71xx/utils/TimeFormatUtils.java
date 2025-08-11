package com.govee.base_h71xx.utils;

import com.govee.ui.R;
import com.ihoment.base2app.util.ResUtil;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class TimeFormatUtils {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final TimeFormatUtils f79263a = new TimeFormatUtils();

    private TimeFormatUtils() {
    }

    @NotNull
    public final String a(int i2, int i3) {
        String strValueOf;
        String strValueOf2 = "00";
        if (i2 == 0) {
            strValueOf = "00";
        } else if (i2 < 10) {
            strValueOf = "0" + i2;
        } else {
            strValueOf = String.valueOf(i2);
        }
        if (i3 != 0) {
            if (i3 < 10) {
                strValueOf2 = "0" + i3;
            } else {
                strValueOf2 = String.valueOf(i3);
            }
        }
        return strValueOf + ":" + strValueOf2;
    }

    @NotNull
    public final String b(int i2) {
        int i3 = i2 / 60;
        int i5 = i2 % 60;
        if (i3 > 1) {
            if (i5 > 1) {
                return i3 + ResUtil.getString(R.string.hours) + " " + i5 + ResUtil.getString(R.string.mins);
            }
            if (i5 == 0) {
                return i3 + ResUtil.getString(R.string.hours);
            }
            return i3 + ResUtil.getString(R.string.hours) + " " + i5 + ResUtil.getString(R.string.min);
        }
        if (i3 != 1) {
            if (i5 > 1) {
                return i5 + ResUtil.getString(R.string.mins);
            }
            return i5 + ResUtil.getString(R.string.min);
        }
        if (i5 > 1) {
            return i3 + ResUtil.getString(R.string.hour) + " " + i5 + ResUtil.getString(R.string.mins);
        }
        if (i5 == 0) {
            return i3 + ResUtil.getString(R.string.hour);
        }
        return i3 + ResUtil.getString(R.string.hour) + " " + i5 + ResUtil.getString(R.string.min);
    }

    @NotNull
    public final String c(int i2) {
        int i3 = i2 / 60;
        int i5 = i2 % 60;
        if (i3 > 1) {
            if (i5 > 1) {
                return i3 + ResUtil.getString(R.string.hours_complete) + " " + i5 + ResUtil.getString(R.string.mins_complete);
            }
            if (i5 == 0) {
                return i3 + ResUtil.getString(R.string.hours_complete);
            }
            return i3 + ResUtil.getString(R.string.hours_complete) + " " + i5 + ResUtil.getString(R.string.min_complete);
        }
        if (i3 != 1) {
            if (i5 > 1) {
                return i5 + ResUtil.getString(R.string.mins_complete);
            }
            return i5 + ResUtil.getString(R.string.min_complete);
        }
        if (i5 > 1) {
            return i3 + ResUtil.getString(R.string.hour_complete) + " " + i5 + ResUtil.getString(R.string.mins_complete);
        }
        if (i5 == 0) {
            return i3 + ResUtil.getString(R.string.hour_complete);
        }
        return i3 + ResUtil.getString(R.string.hour_complete) + " " + i5 + ResUtil.getString(R.string.min_complete);
    }

    @NotNull
    public final String d(int i2) {
        int i3 = i2 / 60;
        int i5 = i2 % 60;
        if (i3 > 1) {
            if (i5 > 1) {
                return i3 + ResUtil.getString(R.string.hours) + i5 + ResUtil.getString(R.string.mins);
            }
            if (i5 == 0) {
                return i3 + ResUtil.getString(R.string.hours);
            }
            return i3 + ResUtil.getString(R.string.hours) + i5 + ResUtil.getString(R.string.min);
        }
        if (i3 != 1) {
            if (i5 > 1) {
                return i5 + ResUtil.getString(R.string.mins);
            }
            return i5 + ResUtil.getString(R.string.min);
        }
        if (i5 > 1) {
            return i3 + ResUtil.getString(R.string.hour) + i5 + ResUtil.getString(R.string.mins);
        }
        if (i5 == 0) {
            return i3 + ResUtil.getString(R.string.hour);
        }
        return i3 + ResUtil.getString(R.string.hour) + i5 + ResUtil.getString(R.string.min);
    }
}