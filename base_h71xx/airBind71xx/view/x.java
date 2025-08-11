package com.govee.base_h71xx.airBind71xx.view;

import com.govee.ui.dialog.ConfirmDialog;

/* loaded from: classes8.dex */
public final /* synthetic */ class x implements ConfirmDialog.DoneListener {

    /* renamed from: b */
    public final /* synthetic */ String f76092b;

    /* renamed from: c */
    public final /* synthetic */ String f76093c;

    public /* synthetic */ x(String str, String str2) {
        str = str;
        str2 = str2;
    }

    @Override // com.govee.ui.dialog.ConfirmDialog.DoneListener
    public final void doDone() {
        AirUnBindAc.Q1(this.f76091a, str, str2);
    }
}