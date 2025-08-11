package com.govee.base_h71xx.utils;

import com.alibaba.android.arouter.utils.Consts;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class StrUtilsKt {
    @NotNull
    public static final String getTempStr(float f, boolean z2) {
        if (z2) {
            return f + " ℉";
        }
        return f + " ℃";
    }

    public static final int toVersionInt(@Nullable String str) {
        if (str == null) {
            return 0;
        }
        try {
            if (str.length() == 0) {
                return 0;
            }
            return Integer.parseInt(StringsKt.trim(StringsKt.replace$default(str, Consts.f2003h, "", false, 4, (Object) null)).toString());
        } catch (Exception unused) {
            return 0;
        }
    }

    @NotNull
    public static final String getTempStr(int i2, boolean z2) {
        if (z2) {
            return i2 + " ℉";
        }
        return i2 + " ℃";
    }
}