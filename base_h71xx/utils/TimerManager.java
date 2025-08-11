package com.govee.base_h71xx.utils;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nTimerManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimerManager.kt\ncom/govee/base_h71xx/utils/TimerManager\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,112:1\n384#2,7:113\n506#2,7:122\n216#3,2:120\n1869#4,2:129\n*S KotlinDebug\n*F\n+ 1 TimerManager.kt\ncom/govee/base_h71xx/utils/TimerManager\n*L\n27#1:113,7\n54#1:122,7\n49#1:120,2\n55#1:129,2\n*E\n"})
/* loaded from: classes9.dex */
public final class TimerManager {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final String f79277b = "TimerManager";

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final TimerManager f79276a = new TimerManager();

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private static final Map<String, TimerHelper> f79278c = new LinkedHashMap();

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private static final Map<String, String> f79279d = new LinkedHashMap();

    private TimerManager() {
    }

    public static /* synthetic */ void stopAllTimers$default(TimerManager timerManager, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = null;
        }
        timerManager.b(str);
    }

    @NotNull
    public final TimerHelper a(@NotNull String category, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Map<String, TimerHelper> map = f79278c;
        TimerHelper timerHelper = map.get(tag);
        if (timerHelper == null) {
            f79279d.put(tag, category);
            timerHelper = new TimerHelper(tag);
            map.put(tag, timerHelper);
        }
        return timerHelper;
    }

    public final void b(@Nullable String str) {
        if (str == null) {
            Iterator<Map.Entry<String, TimerHelper>> it2 = f79278c.entrySet().iterator();
            while (it2.hasNext()) {
                it2.next().getValue().stopTimer();
            }
            f79278c.clear();
            f79279d.clear();
            return;
        }
        Map<String, String> map = f79279d;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (Intrinsics.areEqual(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (String str2 : linkedHashMap.keySet()) {
            Map<String, TimerHelper> map2 = f79278c;
            TimerHelper timerHelper = map2.get(str2);
            if (timerHelper != null) {
                timerHelper.stopTimer();
            }
            map2.remove(str2);
            f79279d.remove(str2);
        }
    }

    public final void c(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Map<String, TimerHelper> map = f79278c;
        TimerHelper timerHelper = map.get(tag);
        if (timerHelper != null) {
            timerHelper.stopTimer();
        }
        map.remove(tag);
        f79279d.remove(tag);
    }
}