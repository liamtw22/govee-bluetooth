package com.govee.ble;

import com.govee.lifecycle.annotation.AppLifecycle;
import com.ihoment.base2app.IApplication;

@AppLifecycle
/* loaded from: classes10.dex */
public final class BleApplicationImp implements IApplication {

    /* renamed from: c, reason: collision with root package name */
    private BTStatusBroadcastReceiver f80019c;

    @Override // com.ihoment.base2app.IApplication
    public void app2Foreground() {
        BTStatusBroadcastReceiver bTStatusBroadcastReceiver = this.f80019c;
        if (bTStatusBroadcastReceiver != null) {
            bTStatusBroadcastReceiver.register();
        }
    }

    @Override // com.ihoment.base2app.IApplication
    public void close() {
        BTStatusBroadcastReceiver bTStatusBroadcastReceiver = this.f80019c;
        if (bTStatusBroadcastReceiver != null) {
            bTStatusBroadcastReceiver.unregister();
        }
    }

    @Override // com.ihoment.base2app.IApplication
    public void create() {
        BleController.getInstance().registerEventBus();
        BTStatusBroadcastReceiver bTStatusBroadcastReceiver = new BTStatusBroadcastReceiver();
        this.f80019c = bTStatusBroadcastReceiver;
        bTStatusBroadcastReceiver.register();
    }
}