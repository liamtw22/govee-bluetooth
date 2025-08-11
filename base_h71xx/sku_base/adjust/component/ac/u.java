package com.govee.base_h71xx.sku_base.adjust.component.ac;

import com.govee.ui.dialog.TimeDialogV2;

/* loaded from: classes9.dex */
public final /* synthetic */ class u implements TimeDialogV2.DoneListener {

    /* renamed from: b */
    public final /* synthetic */ TimerSetAc f78192b;

    public /* synthetic */ u(TimerSetAc timerSetAc) {
        timerSetAc = timerSetAc;
    }

    @Override // com.govee.ui.dialog.TimeDialogV2.DoneListener
    public final void onDone(int i2, int i3) {
        TimerSetAc.i2(timerInfo, timerSetAc, i2, i3);
    }
}