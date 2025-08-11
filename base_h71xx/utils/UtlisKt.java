package com.govee.base_h71xx.utils;

import android.content.res.Resources;
import android.util.TypedValue;
import androidx.annotation.StringRes;
import com.govee.base_h71xx.base.utils.KtExKt;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.util.AppUtil;
import com.ihoment.base2app.util.ToastUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nutlis.kt\nKotlin\n*S Kotlin\n*F\n+ 1 utlis.kt\ncom/govee/base_h71xx/utils/UtlisKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,128:1\n1#2:129\n*E\n"})
/* loaded from: classes9.dex */
public final class UtlisKt {
    public static final float getDp(float f) {
        return TypedValue.applyDimension(1, f, Resources.getSystem().getDisplayMetrics());
    }

    public static final int getDpInt(float f) {
        return (int) TypedValue.applyDimension(1, f, Resources.getSystem().getDisplayMetrics());
    }

    public static final void logIf(@NotNull Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (LogInfra.openLog()) {
            block.invoke();
        }
    }

    public static final void logd(@NotNull String tag, @NotNull String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        LogInfra.Log.d(tag, message);
    }

    public static final void loge(@NotNull String tag, @NotNull String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        LogInfra.Log.e(tag, message);
    }

    public static final void logi(@NotNull String tag, @NotNull String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        LogInfra.Log.i(tag, message);
    }

    public static final void logv(@NotNull String tag, @NotNull String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        LogInfra.Log.v(tag, message);
    }

    public static final void logw(@NotNull String tag, @NotNull String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        LogInfra.Log.w(tag, message);
    }

    @Nullable
    public static final Float toSafeFloat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() <= 0) {
            str = null;
        }
        if (str != null) {
            return Float.valueOf(Float.parseFloat(str));
        }
        return null;
    }

    @Nullable
    public static final Float toSafeFloatOrNull(@NotNull String str) {
        String strReplace$default;
        Intrinsics.checkNotNullParameter(str, "<this>");
        String str2 = str.length() > 0 ? str : null;
        if (str2 == null || (strReplace$default = StringsKt.replace$default(str2, ',', '.', false, 4, (Object) null)) == null) {
            return null;
        }
        return StringsKt.toFloatOrNull(strReplace$default);
    }

    public static final int toScreenW(int i2) {
        return (AppUtil.getScreenWidth() * i2) / 375;
    }

    public static final void toast(int i2) {
        ToastUtil.getInstance().toast(i2);
    }

    public static /* synthetic */ void toast$default(int i2, int i3, int i5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            i3 = 0;
        }
        if ((i6 & 4) != 0) {
            i5 = 80;
        }
        toast(i2, i3, i5);
    }

    public static final void logd(@NotNull String tag, @NotNull String message, boolean z2) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (z2) {
            LogInfra.Log.d(tag, message);
        }
    }

    public static final void loge(@NotNull String tag, @NotNull String message, boolean z2) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (z2) {
            LogInfra.Log.e(tag, message);
        }
    }

    public static final void logi(@NotNull String tag, @NotNull String message, boolean z2) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (z2) {
            LogInfra.Log.d(tag, message);
        }
    }

    public static final double toScreenW(double d2) {
        return (AppUtil.getScreenWidth() * d2) / 375;
    }

    public static final void toast(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        ToastUtil.getInstance().toast(str);
    }

    public static final float getDp(int i2) {
        return (i2 * KtExKt.getAppContext().getResources().getDisplayMetrics().density) + 0.5f;
    }

    public static final int toScreenW(float f) {
        return (int) ((AppUtil.getScreenWidth() * f) / 375);
    }

    public static final void toast(@StringRes int i2, int i3, int i5) {
        ToastUtil.getInstance().toast(i2, i3, i5);
    }
}