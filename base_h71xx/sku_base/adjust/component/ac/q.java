package com.govee.base_h71xx.sku_base.adjust.component.ac;

import com.govee.ui.dialog.ConfirmDialog;

/* loaded from: classes9.dex */
public final /* synthetic */ class q implements ConfirmDialog.DoneListener {
    public /* synthetic */ q() {
    }

    @Override // com.govee.ui.dialog.ConfirmDialog.DoneListener
    public final void doDone() {
        TimerSetAc.W1(this.f78182a);
    }
}