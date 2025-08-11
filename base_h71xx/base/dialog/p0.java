package com.govee.base_h71xx.base.dialog;

import com.govee.base_h71xx.sku_base.adjust.component.bean.NotDisturbInfo;
import com.govee.ui.dialog.TimeDialogV1;

/* loaded from: classes9.dex */
public final /* synthetic */ class p0 implements TimeDialogV1.DoneListener {

    /* renamed from: d */
    public final /* synthetic */ NotDisturbInfo f76455d;

    public /* synthetic */ p0(NotDisturbInfo notDisturbInfo) {
        notDisturbInfo = notDisturbInfo;
    }

    @Override // com.govee.ui.dialog.TimeDialogV1.DoneListener
    public final void chooseTime(int i2, int i3, int i5, int i6) {
        LightIndicatorDialog.k(this.f76454c, notDisturbInfo, i2, i3, i5, i6);
    }
}