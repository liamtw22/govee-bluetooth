package com.govee.base_h71xx.sku_base.constant;

import android.util.Log;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class BusKey {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Companion f79069a = new Companion(null);

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final String f79070b = "is_device_connect";

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private static final String f79071c = "is_temp_bind";

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final String f79072d = "is_device_ble_connected";

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public static final String f79073e = "is_device_wifi_connected";

    @NotNull
    public static final String f = "KeyAutoStop";

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a(@Nullable String str, @Nullable String str2) {
            if (str == null) {
                str = "";
            }
            if (str2 == null) {
                str2 = "";
            }
            String str3 = "keyOnOff-" + str + "-" + str2;
            Log.w("SettingAc", "-------------getKeyOnOff: " + str3);
            return str3;
        }

        @NotNull
        public final String b(@Nullable String str, @Nullable String str2) {
            if (str == null) {
                str = "";
            }
            if (str2 == null) {
                str2 = "";
            }
            String str3 = "keyTempBind-" + str + "-" + str2;
            Log.w("SettingAc", "-------------getKeyTempBind: " + str3);
            return str3;
        }

        private Companion() {
        }
    }
}