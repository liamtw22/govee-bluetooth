package com.govee.base_h71xx.sku_base.adjust.component.ac;

import com.govee.ui.dialog.ConfirmDialog;

/* loaded from: classes9.dex */
public final /* synthetic */ class l implements ConfirmDialog.DoneListener {
    public /* synthetic */ l() {
    }

    @Override // com.govee.ui.dialog.ConfirmDialog.DoneListener
    public final void doDone() {
        ThermometerUnbindAc.P1(this.f78172a);
    }
}