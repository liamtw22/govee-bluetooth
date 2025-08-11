package com.govee.base_h71xx.sensorGms.view;

import androidx.lifecycle.Observer;

/* loaded from: classes9.dex */
public final /* synthetic */ class i implements Observer {
    public /* synthetic */ i() {
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        HumidifierHeaderInfoUI.g(this.f77908c, (Boolean) obj);
    }
}