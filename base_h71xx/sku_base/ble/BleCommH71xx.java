package com.govee.base_h71xx.sku_base.ble;

import com.govee.base2light.ble.comm.AbsBleComm;
import com.govee.base2light.ble.controller.HeartController;
import com.govee.pact_h5199.ble.H5199BleComm;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class BleCommH71xx extends AbsBleComm {

    @NotNull
    public static final Companion N = new Companion(null);

    @NotNull
    private static final UUID P;

    @NotNull
    private static final UUID Q;

    @NotNull
    private final HeartController L;
    private final boolean M;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final UUID a() {
            return BleCommH71xx.Q;
        }

        @NotNull
        public final UUID b() {
            return BleCommH71xx.P;
        }

        private Companion() {
        }
    }

    static {
        UUID uuidFromString = UUID.fromString(H5199BleComm.f124267w);
        Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(...)");
        P = uuidFromString;
        UUID uuidFromString2 = UUID.fromString("00010203-0405-0607-0809-0a0b0c0d2b11");
        Intrinsics.checkNotNullExpressionValue(uuidFromString2, "fromString(...)");
        Q = uuidFromString2;
    }

    public /* synthetic */ BleCommH71xx(HeartController heartController, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(heartController, (i2 & 2) != 0 ? false : z2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.govee.base2light.ble.comm.AbsBleComm
    @NotNull
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public HeartController k() {
        return this.L;
    }

    public final boolean C() {
        return this.M;
    }

    @Override // com.govee.base2light.ble.comm.IBleComm
    @NotNull
    public UUID getCharacteristicUuid() {
        return Q;
    }

    @Override // com.govee.base2light.ble.comm.IBleComm
    @NotNull
    public UUID getServiceUuid() {
        return P;
    }

    @Override // com.govee.base2light.ble.comm.AbsBleComm
    @NotNull
    public Boolean q() {
        return Boolean.valueOf(this.M);
    }

    public BleCommH71xx(@NotNull HeartController heartCtler, boolean z2) {
        Intrinsics.checkNotNullParameter(heartCtler, "heartCtler");
        this.L = heartCtler;
        this.M = z2;
    }
}