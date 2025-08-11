package com.govee.base_h71xx.base.dialog;

import android.view.View;
import com.govee.base_h71xx.base.dialog.ConfirmDialog;

/* loaded from: classes9.dex */
public final /* synthetic */ class u implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BaseDialog f76466d;

    public /* synthetic */ u(BaseDialog baseDialog) {
        baseDialog = baseDialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ConfirmDialog.Builder.Z(this.f76465c, baseDialog, view);
    }
}