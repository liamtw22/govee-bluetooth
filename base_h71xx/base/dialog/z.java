package com.govee.base_h71xx.base.dialog;

import android.view.View;
import com.govee.base_h71xx.base.dialog.FilterExpiringDialog;

/* loaded from: classes9.dex */
public final /* synthetic */ class z implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BaseDialog f76476d;

    public /* synthetic */ z(BaseDialog baseDialog) {
        baseDialog = baseDialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FilterExpiringDialog.Builder.W(this.f76475c, baseDialog, view);
    }
}