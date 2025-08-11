package com.govee.base_h71xx.temp71xx.viewModel;

import androidx.lifecycle.Observer;
import com.govee.base_h71xx.temp71xx.model.TempUnitChangeEvent;

/* loaded from: classes9.dex */
public final /* synthetic */ class b implements Observer {
    public /* synthetic */ b() {
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        TempCtrShareVm.k0(this.f79249c, (TempUnitChangeEvent) obj);
    }
}