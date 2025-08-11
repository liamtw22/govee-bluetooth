package com.govee.base_h71xx.airBind71xx.model;

import com.govee.base_h71xx.sku_base.ble.heart.HeartParser;
import com.govee.base_h71xx.sku_base.ble.heart.IParserCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public final class AirHeartParser extends HeartParser<AirSensorInfo> {

    /* renamed from: g, reason: collision with root package name */
    private int f75979g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AirHeartParser(int i2, int i3, @NotNull IParserCallback<AirSensorInfo> callback, int i5) {
        super(i2, i3, callback);
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f75979g = i5;
    }

    public final int j() {
        return this.f75979g;
    }

    @Override // com.govee.base_h71xx.sku_base.ble.heart.HeartParser, com.govee.base_h71xx.sku_base.ble.heart.IHeartSegment
    @NotNull
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public AirSensorInfo parse2Obj(@NotNull byte[] validBytes) {
        Intrinsics.checkNotNullParameter(validBytes, "validBytes");
        int i2 = this.f75979g;
        if (i2 == 79) {
            return AirSensorInfo.f75980g.c(validBytes);
        }
        switch (i2) {
            case 223:
            case 224:
            case 225:
            case 226:
                return AirSensorInfo.f75980g.b(validBytes);
            default:
                return AirSensorInfo.f75980g.a(validBytes);
        }
    }

    public final void m(int i2) {
        this.f75979g = i2;
    }
}