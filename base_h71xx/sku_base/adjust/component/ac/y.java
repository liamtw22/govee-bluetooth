package com.govee.base_h71xx.sku_base.adjust.component.ac;

import com.govee.base2home.custom.LoadingDialog;

/* loaded from: classes9.dex */
public final /* synthetic */ class y implements LoadingDialog.AutoCloseListener {
    public /* synthetic */ y() {
    }

    @Override // com.govee.base2home.custom.LoadingDialog.AutoCloseListener
    public final void autoClose() {
        TimerSetV2Ac.b2(this.f78212a);
    }
}