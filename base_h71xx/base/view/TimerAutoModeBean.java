package com.govee.base_h71xx.base.view;

import androidx.annotation.Keep;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class TimerAutoModeBean {
    private boolean autoClose;
    private int humidifyValue;
    private boolean isTargetSwitch;
    private boolean switchComfortable;

    public TimerAutoModeBean() {
        this(false, 0, false, false, 15, null);
    }

    public static /* synthetic */ TimerAutoModeBean copy$default(TimerAutoModeBean timerAutoModeBean, boolean z2, int i2, boolean z5, boolean z6, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = timerAutoModeBean.isTargetSwitch;
        }
        if ((i3 & 2) != 0) {
            i2 = timerAutoModeBean.humidifyValue;
        }
        if ((i3 & 4) != 0) {
            z5 = timerAutoModeBean.autoClose;
        }
        if ((i3 & 8) != 0) {
            z6 = timerAutoModeBean.switchComfortable;
        }
        return timerAutoModeBean.copy(z2, i2, z5, z6);
    }

    public final boolean component1() {
        return this.isTargetSwitch;
    }

    public final int component2() {
        return this.humidifyValue;
    }

    public final boolean component3() {
        return this.autoClose;
    }

    public final boolean component4() {
        return this.switchComfortable;
    }

    @NotNull
    public final TimerAutoModeBean copy(boolean z2, int i2, boolean z5, boolean z6) {
        return new TimerAutoModeBean(z2, i2, z5, z6);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimerAutoModeBean)) {
            return false;
        }
        TimerAutoModeBean timerAutoModeBean = (TimerAutoModeBean) obj;
        return this.isTargetSwitch == timerAutoModeBean.isTargetSwitch && this.humidifyValue == timerAutoModeBean.humidifyValue && this.autoClose == timerAutoModeBean.autoClose && this.switchComfortable == timerAutoModeBean.switchComfortable;
    }

    public final boolean getAutoClose() {
        return this.autoClose;
    }

    public final int getHumidifyModeValue() {
        if (this.isTargetSwitch) {
            return this.humidifyValue;
        }
        return 0;
    }

    public final int getHumidifyValue() {
        return this.humidifyValue;
    }

    public final int getModeAutoCloseByte() {
        int humidifyModeValue = getHumidifyModeValue();
        return this.autoClose ? humidifyModeValue | 128 : humidifyModeValue;
    }

    public final boolean getSwitchComfortable() {
        return this.switchComfortable;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.isTargetSwitch) * 31) + Integer.hashCode(this.humidifyValue)) * 31) + Boolean.hashCode(this.autoClose)) * 31) + Boolean.hashCode(this.switchComfortable);
    }

    public final boolean isTargetSwitch() {
        return this.isTargetSwitch;
    }

    public final void setAutoClose(boolean z2) {
        this.autoClose = z2;
    }

    public final void setHumidifyValue(int i2) {
        this.humidifyValue = i2;
    }

    public final void setSwitchComfortable(boolean z2) {
        this.switchComfortable = z2;
    }

    public final void setTargetSwitch(boolean z2) {
        this.isTargetSwitch = z2;
    }

    @NotNull
    public String toString() {
        return "TimerAutoModeBean(isTargetSwitch=" + this.isTargetSwitch + ", humidifyValue=" + this.humidifyValue + ", autoClose=" + this.autoClose + ", switchComfortable=" + this.switchComfortable + ")";
    }

    public TimerAutoModeBean(boolean z2, int i2, boolean z5, boolean z6) {
        this.isTargetSwitch = z2;
        this.humidifyValue = i2;
        this.autoClose = z5;
        this.switchComfortable = z6;
    }

    public /* synthetic */ TimerAutoModeBean(boolean z2, int i2, boolean z5, boolean z6, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z2, (i3 & 2) != 0 ? 50 : i2, (i3 & 4) != 0 ? true : z5, (i3 & 8) != 0 ? false : z6);
    }
}