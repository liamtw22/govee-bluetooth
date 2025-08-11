package com.govee.base_h71xx.airBind71xx.model;

import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public interface IAirExpend {

    public static final class DefaultImpls {
        public static void onSensorChange(@NotNull IAirExpend iAirExpend, boolean z2) {
        }
    }

    void onSensorChange(boolean z2);
}