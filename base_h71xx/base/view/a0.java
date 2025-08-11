package com.govee.base_h71xx.base.view;

import com.govee.base2home.sku.Colors;
import com.govee.ui.dialog.ColorDialog;

/* loaded from: classes9.dex */
public final /* synthetic */ class a0 implements ColorDialog.OnColorChooseListener {
    public /* synthetic */ a0() {
    }

    @Override // com.govee.ui.dialog.ColorDialog.OnColorChooseListener
    public final void onChoose(Colors colors) {
        ComponentMyColorLayout.o(this.f76782a, colors);
    }
}