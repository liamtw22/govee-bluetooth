package com.govee.base_h71xx.light71xx.model;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public interface NotifyChangePoint {
    void onBrightnessOnOffChange(@NotNull BrightnessOnOff brightnessOnOff);

    void onDiyParamsChange(@Nullable ModeDiy modeDiy);

    void onSubModeInfoChange(@NotNull LightModeInfo lightModeInfo);
}