package com.govee.base_h71xx.moudule.pact;

import com.govee.base2home.pact.Protocol;
import com.govee.pact_h5199.ble.H5199BleComm;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public interface ISupport {

    public static final class DefaultImpls {
        public static int check2WifiDeviceRunModeVersion(@NotNull ISupport iSupport) {
            return 1;
        }

        @NotNull
        public static UUID getCharacteristicUuid(@NotNull ISupport iSupport) {
            UUID uuidFromString = UUID.fromString("00010203-0405-0607-0809-0a0b0c0d2b11");
            Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(...)");
            return uuidFromString;
        }

        @NotNull
        public static UUID getServiceUuid(@NotNull ISupport iSupport) {
            UUID uuidFromString = UUID.fromString(H5199BleComm.f124267w);
            Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(...)");
            return uuidFromString;
        }

        @NotNull
        public static int[] getWifiInputLimit(@NotNull ISupport iSupport) {
            return new int[]{32, 64};
        }
    }

    int check2WifiDeviceRunModeVersion();

    @NotNull
    UUID getCharacteristicUuid();

    @NotNull
    String getDefDeviceName();

    @NotNull
    UUID getServiceUuid();

    @NotNull
    int[] getWifiInputLimit();

    boolean supportPact(int i2, @NotNull Protocol protocol);
}