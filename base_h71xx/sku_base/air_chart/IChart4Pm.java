package com.govee.base_h71xx.sku_base.air_chart;

import android.view.MotionEvent;
import android.view.View;
import com.govee.base2newth.chart.IChartView;
import com.govee.base2newth.chart.IntervalType;
import com.govee.base2newth.chart.Pair4PointMode;
import com.govee.base2newth.chart.ThPoint;
import com.govee.base2newth.chart.TimeLine;
import com.govee.base2newth.db.TemHum;
import java.util.List;

/* loaded from: classes9.dex */
public interface IChart4Pm {
    void associatedView(View view);

    boolean dataPrepared();

    List<Pair4PointMode> getCurvePathModePoints(TemHum.Type type);

    IntervalType getIntervalType();

    default int getModeColor(Integer num) {
        return -1;
    }

    default String getModeShow(int i2) {
        return "";
    }

    int getPointInTimeX(long j2);

    ThPoint getPointValue(long j2, TemHum.Type type);

    List<TimeLine> getTimeLineSet();

    void initChartWidth(int i2, int i3, int i5, int i6);

    boolean noData();

    boolean onTouchEvent(IChartView iChartView, MotionEvent motionEvent);
}