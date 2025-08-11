package com.govee.base_h71xx.sku_base.chart.viewmodel;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class Chart4BleViewModel$handler$1 extends Handler {
    Chart4BleViewModel$handler$1(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        super.handleMessage(msg);
        this.f78968a.m(msg.what);
    }
}