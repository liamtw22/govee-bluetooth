package com.govee.base_h71xx.light71xx.view;

import com.govee.base2home.account.LoginActivity;
import com.govee.ui.dialog.ConfirmDialogV3;

/* loaded from: classes9.dex */
public final class NlColorFragment$saveColors$1 implements ConfirmDialogV3.DoneListener {
    NlColorFragment$saveColors$1() {
    }

    @Override // com.govee.ui.dialog.ConfirmDialogV3.DoneListener
    public void doCancel() {
    }

    @Override // com.govee.ui.dialog.ConfirmDialogV3.DoneListener
    public void doDone() {
        LoginActivity.jump2LoginAc(this.f77649a.getActivity(), "", false);
    }
}