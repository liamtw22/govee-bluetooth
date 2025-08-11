package com.govee.base_h71xx.temp71xx.model;

import com.govee.base_h71xx.sku_base.adjust.component.bean.ThermometerSensorInfo;
import com.govee.base_h71xx.sku_base.ble.heart.HeartParser;
import com.govee.base_h71xx.sku_base.ble.heart.IParserCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class ThermHeartParser extends HeartParser<ThermometerSensorInfo> {

    /* renamed from: g, reason: collision with root package name */
    private final int f79182g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThermHeartParser(int i2, int i3, int i5, @NotNull IParserCallback<ThermometerSensorInfo> callback) {
        super(i2, i3, callback);
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f79182g = i5;
    }

    public final int j() {
        return this.f79182g;
    }

    @Override // com.govee.base_h71xx.sku_base.ble.heart.HeartParser, com.govee.base_h71xx.sku_base.ble.heart.IHeartSegment
    @NotNull
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public ThermometerSensorInfo parse2Obj(@NotNull byte[] validBytes) {
        Intrinsics.checkNotNullParameter(validBytes, "validBytes");
        int i2 = this.f79182g;
        return 81 == i2 ? ThermometerSensorInfo.f78239g.e(validBytes) : (170 == i2 || 201 == i2 || 297 == i2 || 200 == i2 || 232 == i2 || 233 == i2 || 251 == i2) ? ThermometerSensorInfo.f78239g.f(validBytes) : ThermometerSensorInfo.f78239g.d(validBytes);
    }
}