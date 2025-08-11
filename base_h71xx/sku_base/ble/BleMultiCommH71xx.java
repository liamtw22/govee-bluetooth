package com.govee.base_h71xx.sku_base.ble;

import com.govee.base2light.ble.comm.AbsMultipleBleComm;
import com.govee.pact_h5199.ble.H5199BleComm;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class BleMultiCommH71xx extends AbsMultipleBleComm {

    @NotNull
    public static final Companion B = new Companion(null);

    @NotNull
    private static final UUID G;

    @NotNull
    private static final UUID H;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final UUID a() {
            return BleMultiCommH71xx.H;
        }

        @NotNull
        public final UUID b() {
            return BleMultiCommH71xx.G;
        }

        private Companion() {
        }
    }

    static {
        UUID uuidFromString = UUID.fromString(H5199BleComm.f124267w);
        Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(...)");
        G = uuidFromString;
        UUID uuidFromString2 = UUID.fromString("00010203-0405-0607-0809-0a0b0c0d2b11");
        Intrinsics.checkNotNullExpressionValue(uuidFromString2, "fromString(...)");
        H = uuidFromString2;
    }

    @Override // com.govee.base2light.ble.comm.IBleComm
    @NotNull
    public UUID getCharacteristicUuid() {
        return H;
    }

    @Override // com.govee.base2light.ble.comm.IBleComm
    @NotNull
    public UUID getServiceUuid() {
        return G;
    }
}