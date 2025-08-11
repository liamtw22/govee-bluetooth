package com.govee.base_h71xx.sku_base.adjust.component.ac;

import com.govee.base2home.custom.LoadingDialog;

/* loaded from: classes9.dex */
public final /* synthetic */ class s implements LoadingDialog.AutoCloseListener {
    public /* synthetic */ s() {
    }

    @Override // com.govee.base2home.custom.LoadingDialog.AutoCloseListener
    public final void autoClose() {
        TimerSetAc.a2(this.f78187a);
    }
}