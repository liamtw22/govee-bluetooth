package com.govee.base_h71xx.sku_base.air_chart;

import com.govee.db.table.H7129ChartViewInfo;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 AirChartsActivity.kt\ncom/govee/base_h71xx/sku_base/air_chart/AirChartsActivity\n*L\n1#1,102:1\n306#2:103\n*E\n"})
/* loaded from: classes9.dex */
public final class AirChartsActivity$loadCurDaysCharBarData$$inlined$sortBy$1<T> implements Comparator {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t2, T t3) {
        return ComparisonsKt.compareValues(Long.valueOf(((H7129ChartViewInfo) t2).g()), Long.valueOf(((H7129ChartViewInfo) t3).g()));
    }
}