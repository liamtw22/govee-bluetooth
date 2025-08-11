package com.govee.base_h71xx.sku_base.adjust.component.ac;

import com.govee.ui.dialog.TimeDialogV2;

/* loaded from: classes9.dex */
public final /* synthetic */ class x implements TimeDialogV2.DoneListener {

    /* renamed from: b */
    public final /* synthetic */ TimerSetV2Ac f78209b;

    public /* synthetic */ x(TimerSetV2Ac timerSetV2Ac) {
        timerSetV2Ac = timerSetV2Ac;
    }

    @Override // com.govee.ui.dialog.TimeDialogV2.DoneListener
    public final void onDone(int i2, int i3) {
        TimerSetV2Ac.o2(timerInfoV2, timerSetV2Ac, i2, i3);
    }
}