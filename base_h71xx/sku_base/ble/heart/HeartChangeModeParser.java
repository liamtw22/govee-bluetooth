package com.govee.base_h71xx.sku_base.ble.heart;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class HeartChangeModeParser extends HeartParser<Integer> {
    public /* synthetic */ HeartChangeModeParser(int i2, int i3, IParserCallback iParserCallback, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, (i5 & 2) != 0 ? 1 : i3, iParserCallback);
    }

    @Override // com.govee.base_h71xx.sku_base.ble.heart.HeartParser
    public void i(@Nullable Object obj) {
        if (!(obj instanceof Integer) || Intrinsics.areEqual(obj, (Object) 0)) {
            return;
        }
        super.i(obj);
    }

    @Override // com.govee.base_h71xx.sku_base.ble.heart.HeartParser, com.govee.base_h71xx.sku_base.ble.heart.IHeartSegment
    @NotNull
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public Integer parse2Obj(@NotNull byte[] validBytes) {
        Intrinsics.checkNotNullParameter(validBytes, "validBytes");
        return Integer.valueOf(h() >= 0 ? validBytes[0] : (byte) -1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeartChangeModeParser(int i2, int i3, @NotNull IParserCallback<Integer> callback) {
        super(i2, i3, callback);
        Intrinsics.checkNotNullParameter(callback, "callback");
    }
}