package com.govee.base_h71xx.temp71xx.config;

import com.govee.base2home.pact.Protocol;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public interface ITempConfig {

    public static final class DefaultImpls {
        public static boolean needGetIotByTimer(@NotNull ITempConfig iTempConfig) {
            return false;
        }

        public static boolean needUnificationSensorUnit(@NotNull ITempConfig iTempConfig) {
            return false;
        }

        public static boolean support4MutilyChangeUnit(@NotNull ITempConfig iTempConfig) {
            return false;
        }

        public static boolean support4SensorHum(@NotNull ITempConfig iTempConfig) {
            return true;
        }

        public static boolean support4SensorTemp(@NotNull ITempConfig iTempConfig) {
            return true;
        }

        public static boolean support4ThempUnitSet(@NotNull ITempConfig iTempConfig) {
            return false;
        }

        public static boolean supportDynamicCheckBindByHeart(@NotNull ITempConfig iTempConfig) {
            return true;
        }

        @NotNull
        public static TempCaliProtocol supportTempCaliProtocol(@NotNull ITempConfig iTempConfig) {
            return TempCaliProtocol.PROTOCOL_V1;
        }
    }

    @NotNull
    String getGoodsName();

    int getGoodsType();

    @NotNull
    Protocol getProtocol();

    boolean needGetIotByTimer();

    boolean needUnificationSensorUnit();

    boolean support4MutilyChangeUnit();

    boolean support4SensorHum();

    boolean support4SensorTemp();

    boolean support4ThempUnitSet();

    boolean supportDynamicCheckBindByHeart();

    @NotNull
    TempCaliProtocol supportTempCaliProtocol();

    boolean tempCalcu4Faq();

    int unBindHintContentResId();
}