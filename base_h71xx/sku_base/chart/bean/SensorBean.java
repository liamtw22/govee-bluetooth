package com.govee.base_h71xx.sku_base.chart.bean;

import androidx.annotation.Keep;
import com.govee.base2newth.db.TemHum;

@Keep
/* loaded from: classes9.dex */
public class SensorBean {
    public static final int FROM_TYPE_CLOUD = 1;
    public static final int FROM_TYPE_DEVICE = 2;
    public static final int FROM_TYPE_INVALID = 3;
    public static final int FROM_TYPE_UPLOAD = 4;
    private int from;
    private int modeGear;
    private int pm25;
    private long time;

    public int getFrom() {
        return this.from;
    }

    public int getModeGear() {
        return this.modeGear;
    }

    public int getPm25() {
        return this.pm25;
    }

    public long getTime() {
        return this.time;
    }

    public int getValue(TemHum.Type type) {
        return getPm25();
    }

    public boolean isValidData() {
        return (this.from == 3 || this.pm25 == 65535) ? false : true;
    }

    public void setFrom(int i2) {
        this.from = i2;
    }

    public void setModeGear(int i2) {
        this.modeGear = i2;
    }

    public void setPm25(int i2) {
        this.pm25 = i2;
    }

    public void setTime(long j2) {
        this.time = j2;
    }
}