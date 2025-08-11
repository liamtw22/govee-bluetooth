package com.govee.ble.group.v1;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes10.dex */
public final class GroupBleConfig {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final GroupBleConfig f80139a = new GroupBleConfig();

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    private static final List<Integer> f80140b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private static final Map<Integer, Integer> f80141c = new LinkedHashMap();

    private GroupBleConfig() {
    }

    @JvmStatic
    public static final void addSupportMtuGoodsType(int i2, int i3) {
        List<Integer> list = f80140b;
        if (list.contains(Integer.valueOf(i2))) {
            return;
        }
        list.add(Integer.valueOf(i2));
        f80141c.put(Integer.valueOf(i2), Integer.valueOf(i3));
    }

    @JvmStatic
    public static final int getConfigMtuSize(int i2) {
        Integer num = f80141c.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 512;
    }

    @JvmStatic
    public static final boolean isSupportRequestMtu(int i2) {
        return f80140b.contains(Integer.valueOf(i2));
    }
}