package com.govee.base_h71xx.sku_base.adjust.component.view;

import com.govee.ui.dialog.TimeDialogV10;

/* loaded from: classes9.dex */
public final /* synthetic */ class f implements TimeDialogV10.DoneListener {

    /* renamed from: a */
    public final /* synthetic */ boolean f78328a;

    /* renamed from: b */
    public final /* synthetic */ ComponentDelayOff f78329b;

    public /* synthetic */ f(boolean z2, ComponentDelayOff componentDelayOff) {
        z2 = z2;
        this = componentDelayOff;
    }

    @Override // com.govee.ui.dialog.TimeDialogV10.DoneListener
    public final void onDone(int i2, int i3) {
        ComponentDelayOff.B(z2, this, i2, i3);
    }
}