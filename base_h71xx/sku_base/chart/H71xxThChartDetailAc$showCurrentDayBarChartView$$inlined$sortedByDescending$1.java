package com.govee.base_h71xx.sku_base.chart;

import com.govee.db.table.H7129ChartViewInfo;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 H71xxThChartDetailAc.kt\ncom/govee/base_h71xx/sku_base/chart/H71xxThChartDetailAc\n*L\n1#1,121:1\n607#2:122\n*E\n"})
/* loaded from: classes9.dex */
public final class H71xxThChartDetailAc$showCurrentDayBarChartView$$inlined$sortedByDescending$1<T> implements Comparator {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t2, T t3) {
        return ComparisonsKt.compareValues(Long.valueOf(((H7129ChartViewInfo.SubSection) t3).c()), Long.valueOf(((H7129ChartViewInfo.SubSection) t2).c()));
    }
}