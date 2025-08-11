package com.govee.base_h71xx.base.dialog;

import android.view.View;
import com.govee.base_h71xx.base.dialog.ConfirmDialog;

/* loaded from: classes9.dex */
public final /* synthetic */ class t implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ConfirmDialog.Builder f76462d;

    public /* synthetic */ t(ConfirmDialog.Builder builder) {
        this = builder;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ConfirmDialog.Builder.Y(baseDialog, this, view);
    }
}