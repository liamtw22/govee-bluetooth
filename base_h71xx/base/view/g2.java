package com.govee.base_h71xx.base.view;

import com.govee.ui.dialog.TimeDialogV2;

/* loaded from: classes9.dex */
public final /* synthetic */ class g2 implements TimeDialogV2.DoneListener {

    /* renamed from: b */
    public final /* synthetic */ TimerSetHeader f76807b;

    public /* synthetic */ g2(TimerSetHeader timerSetHeader) {
        timerSetHeader = timerSetHeader;
    }

    @Override // com.govee.ui.dialog.TimeDialogV2.DoneListener
    public final void onDone(int i2, int i3) {
        TimerSetHeader.l(timerInfoV2, timerSetHeader, i2, i3);
    }
}