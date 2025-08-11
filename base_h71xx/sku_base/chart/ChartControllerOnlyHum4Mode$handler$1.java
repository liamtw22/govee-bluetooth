package com.govee.base_h71xx.sku_base.chart;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ChartControllerOnlyHum4Mode$handler$1 extends Handler {
    ChartControllerOnlyHum4Mode$handler$1(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        super.handleMessage(msg);
        if (!this.f78776a.f78714p && 100 == msg.what) {
            this.f78776a.F();
        }
    }
}