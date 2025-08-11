package com.govee.base_h71xx.utils;

import androidx.exifinterface.media.ExifInterface;
import com.liveeventbus.LiveEventBus;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class LiveEventBusUtilsKt {
    public static final /* synthetic */ <T> void post(T t2, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        LiveEventBus.get(key, Object.class).g(t2);
    }

    public static final /* synthetic */ <T> void postEvent(T t2, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        LiveEventBus.get(key, Object.class).g(t2);
    }
}