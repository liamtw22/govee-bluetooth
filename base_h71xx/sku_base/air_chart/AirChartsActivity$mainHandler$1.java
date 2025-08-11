package com.govee.base_h71xx.sku_base.air_chart;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AirChartsActivity$mainHandler$1 extends Handler {
    AirChartsActivity$mainHandler$1(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        super.handleMessage(msg);
        this.f78434a.d3(msg.what);
    }
}