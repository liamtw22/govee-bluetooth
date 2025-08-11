package com.govee.base_h71xx.sku_base.chart.viewmodel;

import androidx.lifecycle.Observer;

/* loaded from: classes9.dex */
public final /* synthetic */ class b implements Observer {
    public /* synthetic */ b() {
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Chart4BleViewModel.l(this.f79048c, ((Boolean) obj).booleanValue());
    }
}