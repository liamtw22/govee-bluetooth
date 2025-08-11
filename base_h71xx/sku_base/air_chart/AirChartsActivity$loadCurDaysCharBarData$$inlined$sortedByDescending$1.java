package com.govee.base_h71xx.sku_base.air_chart;

import com.govee.db.table.H7129ChartViewInfo;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 AirChartsActivity.kt\ncom/govee/base_h71xx/sku_base/air_chart/AirChartsActivity\n*L\n1#1,121:1\n301#2:122\n*E\n"})
/* loaded from: classes9.dex */
public final class AirChartsActivity$loadCurDaysCharBarData$$inlined$sortedByDescending$1<T> implements Comparator {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t2, T t3) {
        return ComparisonsKt.compareValues(Long.valueOf(((H7129ChartViewInfo.SubSection) t3).a()), Long.valueOf(((H7129ChartViewInfo.SubSection) t2).a()));
    }
}