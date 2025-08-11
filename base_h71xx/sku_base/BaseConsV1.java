package com.govee.base_h71xx.sku_base;

import android.os.Bundle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class BaseConsV1 {

    @NotNull
    public static final String A = "intent_ac_adjust_wifiVersionSoft";

    @NotNull
    public static final String B = "intent_ac_adjust_wifiVersionHard";

    @NotNull
    public static final String C = "intent_ac_water_storage_off";

    @NotNull
    public static final String D = "intent_ac_new_tem_hum";

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final BaseConsV1 f77928a = new BaseConsV1();

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final String f77929b = "intent_ac_key_addInfo";

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final String f77930c = "intent_ac_adjust_sku";

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final String f77931d = "intent_ac_adjust_spec";

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public static final String f77932e = "intent_ac_adjust_device";

    @NotNull
    public static final String f = "intent_ac_adjust_deviceName";

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public static final String f77933g = "intent_ac_adjust_goodsType";

    /* renamed from: h, reason: collision with root package name */
    @NotNull
    public static final String f77934h = "intent_ac_adjust_filter";

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public static final String f77935i = "intent_ac_adjust_bleAddress";

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public static final String f77936j = "intent_ac_adjust_bleName";

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public static final String f77937k = "intent_ac_adjust_wifiMac";

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public static final String f77938l = "intent_ac_adjust_topic";

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    public static final String f77939m = "intent_ac_adjust_versionHard";

    /* renamed from: n, reason: collision with root package name */
    @NotNull
    public static final String f77940n = "intent_ac_adjust_versionSoft";

    /* renamed from: o, reason: collision with root package name */
    @NotNull
    public static final String f77941o = "intent_ac_adjust_mcu_versionSoft";

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public static final String f77942p = "intent_ac_water_leak_open";

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public static final String f77943q = "intent_ac_is_leak_water_open";

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public static final String f77944r = "intent_ac_mcu_version";

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public static final String f77945s = "high_temperature_protected";

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public static final String f77946t = "intent_ac_data";

    /* renamed from: u, reason: collision with root package name */
    @NotNull
    public static final String f77947u = "intent_ac_info";

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public static final String f77948v = "intent_ac_type";

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public static final String f77949w = "intent_ac_bind";

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public static final String f77950x = "intent_ac_key_bind_gateway";

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public static final String f77951y = "intent_ac_state";

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public static final String f77952z = "channel_id_filter_expired";

    private BaseConsV1() {
    }

    @NotNull
    public final Bundle a(@Nullable String str, @Nullable String str2, @Nullable String str3, int i2, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10) {
        Bundle bundle = new Bundle();
        bundle.putString("intent_ac_adjust_sku", str);
        bundle.putString("intent_ac_adjust_spec", str3);
        bundle.putString("intent_ac_adjust_device", str2);
        bundle.putString("intent_ac_adjust_deviceName", str4);
        bundle.putInt("intent_ac_adjust_goodsType", i2);
        bundle.putString("intent_ac_adjust_bleAddress", str6);
        bundle.putString("intent_ac_adjust_bleName", str5);
        bundle.putString("intent_ac_adjust_wifiMac", str7);
        bundle.putString("intent_ac_adjust_topic", str8);
        bundle.putString("intent_ac_adjust_versionHard", str9);
        bundle.putString("intent_ac_adjust_versionSoft", str10);
        return bundle;
    }
}