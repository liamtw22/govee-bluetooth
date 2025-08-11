package com.govee.base_h71xx.sku_base.air_chart;

import android.util.ArrayMap;
import com.govee.base2newth.chart.IntervalType;
import com.govee.base2newth.chart.square.ChartValueType;

/* loaded from: classes9.dex */
public interface IChartOpH7129<T> {
    void destroy();

    boolean initChartWidth();

    boolean isChartMoving();

    void setIntervalType(IntervalType intervalType);

    default void setType(IntervalType intervalType, ChartValueType chartValueType) {
    }

    void updateRealData(ArrayMap<Long, T> arrayMap, long j2, long j3);
}