package com.govee.base_h71xx.sku_base.adjust.component.ac;

import com.govee.base2home.custom.LoadingDialog;

/* loaded from: classes9.dex */
public final /* synthetic */ class l0 implements LoadingDialog.AutoCloseListener {
    public /* synthetic */ l0() {
    }

    @Override // com.govee.base2home.custom.LoadingDialog.AutoCloseListener
    public final void autoClose() {
        TimerSetV3Ac.C2(this.f78173a);
    }
}