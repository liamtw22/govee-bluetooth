package com.govee.base_h71xx.sku_base.air_chart;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ChartController4PmMode$handler$1 extends Handler {
    ChartController4PmMode$handler$1(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        super.handleMessage(msg);
        if (!this.f78456a.f && 100 == msg.what) {
            this.f78456a.u();
        }
    }
}