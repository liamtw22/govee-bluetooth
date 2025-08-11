package com.govee.base_h71xx.temp71xx.model;

import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public interface IThermExpand {

    public static final class DefaultImpls {
        public static void onBindTherOnlineChange(@NotNull IThermExpand iThermExpand, boolean z2) {
        }

        public static void onSensorChange(@NotNull IThermExpand iThermExpand, boolean z2) {
        }

        public static void onSensorUnitChange(@NotNull IThermExpand iThermExpand, boolean z2) {
        }
    }

    void onBindTherOnlineChange(boolean z2);

    void onSensorChange(boolean z2);

    void onSensorUnitChange(boolean z2);
}