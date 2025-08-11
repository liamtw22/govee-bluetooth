package com.govee.base_h71xx.base.dialog;

import android.content.DialogInterface;
import android.view.KeyEvent;
import com.govee.base_h71xx.base.dialog.BaseDialog;

/* loaded from: classes9.dex */
public final /* synthetic */ class e implements DialogInterface.OnKeyListener {
    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
        return BaseDialog.BaseBuilder.q(dialogInterface, i2, keyEvent);
    }
}