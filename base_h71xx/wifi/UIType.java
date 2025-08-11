package com.govee.base_h71xx.wifi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class UIType {

    /* renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ UIType[] f79302c;

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f79303d;
    public static final UIType wifi_searching = new UIType("wifi_searching", 0);
    public static final UIType wifi_choose_normal = new UIType("wifi_choose_normal", 1);
    public static final UIType wifi_choose_other = new UIType("wifi_choose_other", 2);
    public static final UIType wifi_expand = new UIType("wifi_expand", 3);
    public static final UIType ble_unable = new UIType("ble_unable", 4);
    public static final UIType ble_disconnect = new UIType("ble_disconnect", 5);

    static {
        UIType[] uITypeArrC = c();
        f79302c = uITypeArrC;
        f79303d = EnumEntriesKt.enumEntries(uITypeArrC);
    }

    private UIType(String str, int i2) {
    }

    private static final /* synthetic */ UIType[] c() {
        return new UIType[]{wifi_searching, wifi_choose_normal, wifi_choose_other, wifi_expand, ble_unable, ble_disconnect};
    }

    @NotNull
    public static EnumEntries<UIType> getEntries() {
        return f79303d;
    }

    public static UIType valueOf(String str) {
        return (UIType) Enum.valueOf(UIType.class, str);
    }

    public static UIType[] values() {
        return (UIType[]) f79302c.clone();
    }
}