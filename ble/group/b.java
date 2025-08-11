package com.govee.ble.group;

import com.govee.ble.group.BleGroupController;

/* loaded from: classes10.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ BleGroupController.ConnectModel f80113d;

    public /* synthetic */ b(BleGroupController.ConnectModel connectModel) {
        connectModel = connectModel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f80112c.m(connectModel);
    }
}