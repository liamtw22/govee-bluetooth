package com.govee.base_h71xx.sensorGms.view;

import com.govee.base_h71xx.temp71xx.model.BindStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public interface ISensorViewUpdate {
    void updateBindDeviceName(@Nullable String str);

    void updateBindStatus(@NotNull BindStatus bindStatus);

    void updateTempUnit(boolean z2);

    void updateTempUnitVisible(boolean z2);
}