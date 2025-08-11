package com.govee.base_h71xx.sku_base.adjust.component.ac;

import com.govee.base2home.custom.LoadingDialog;

/* loaded from: classes9.dex */
public final /* synthetic */ class t implements LoadingDialog.AutoCloseListener {
    public /* synthetic */ t() {
    }

    @Override // com.govee.base2home.custom.LoadingDialog.AutoCloseListener
    public final void autoClose() {
        TimerSetAc.X1(this.f78189a);
    }
}