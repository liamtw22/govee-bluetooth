package com.govee.base_h71xx.base.dialog;

import android.view.View;
import com.govee.base_h71xx.base.dialog.FilterExpiredDialog;

/* loaded from: classes9.dex */
public final /* synthetic */ class w implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BaseDialog f76470d;

    public /* synthetic */ w(BaseDialog baseDialog) {
        baseDialog = baseDialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FilterExpiredDialog.Builder.X(this.f76469c, baseDialog, view);
    }
}