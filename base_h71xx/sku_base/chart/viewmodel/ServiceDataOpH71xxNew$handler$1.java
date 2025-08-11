package com.govee.base_h71xx.sku_base.chart.viewmodel;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ServiceDataOpH71xxNew$handler$1 extends Handler {
    ServiceDataOpH71xxNew$handler$1(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        int i2 = msg.what;
        if (i2 != 1) {
            if (i2 != 2) {
                return;
            }
            if (this.f79047a.f79039j.isEmpty()) {
                this.f79047a.o();
                return;
            } else {
                ServiceDataOpH71xxNew serviceDataOpH71xxNew = this.f79047a;
                serviceDataOpH71xxNew.g(serviceDataOpH71xxNew.f79039j);
                return;
            }
        }
        this.f79047a.f79038i++;
        if (this.f79047a.f79038i < 12 && !this.f79047a.f79040k.isEmpty()) {
            ServiceDataOpH71xxNew serviceDataOpH71xxNew2 = this.f79047a;
            serviceDataOpH71xxNew2.n(CollectionsKt.toList(serviceDataOpH71xxNew2.f79040k));
            return;
        }
        this.f79047a.f79040k.clear();
        if (this.f79047a.f79039j.isEmpty()) {
            this.f79047a.o();
        } else {
            ServiceDataOpH71xxNew serviceDataOpH71xxNew3 = this.f79047a;
            serviceDataOpH71xxNew3.g(serviceDataOpH71xxNew3.f79039j);
        }
    }
}