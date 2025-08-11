package com.govee.base_h71xx.airBind71xx.config;

import com.govee.base2home.pact.Protocol;
import com.govee.base_h71xx.airBind71xx.model.AirSensorInfo;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public interface IAirBindConfig {

    public static final class DefaultImpls {
        public static byte getIotAirQualityReadCmd(@NotNull IAirBindConfig iAirBindConfig) {
            return BleProtocolConstants.f77953a.X0();
        }

        public static boolean isMultiSync(@NotNull IAirBindConfig iAirBindConfig) {
            return true;
        }

        public static boolean needLoadAutoByPlugin(@NotNull IAirBindConfig iAirBindConfig) {
            return false;
        }

        public static boolean supportAirBindVersion(@NotNull IAirBindConfig iAirBindConfig, @NotNull String mcuVersion) {
            Intrinsics.checkNotNullParameter(mcuVersion, "mcuVersion");
            return true;
        }

        public static boolean supportSensorQueryTimer(@NotNull IAirBindConfig iAirBindConfig) {
            return false;
        }

        public static boolean supportSensorSelf(@NotNull IAirBindConfig iAirBindConfig) {
            return false;
        }
    }

    @NotNull
    String getGoodsName();

    int getGoodsType();

    byte getIotAirQualityReadCmd();

    @NotNull
    Protocol getProtocol();

    boolean isMultiSync();

    int maxEfficientArea();

    int minEfficientArea();

    boolean needLoadAutoByPlugin();

    @NotNull
    AirSensorInfo parseIotAirQualityBytes(@NotNull byte[] bArr);

    boolean supportAirBindVersion(@NotNull String str);

    boolean supportSensorQueryTimer();

    boolean supportSensorSelf();

    int unBindHintContentResId();
}