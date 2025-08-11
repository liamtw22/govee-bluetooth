package com.govee.base_h71xx.sku_base.adjust.component.ac;

import com.govee.base_h71xx.base.view.TimerSetHeader;

/* loaded from: classes9.dex */
public final class TimerSetV3Ac$initData$1 implements TimerSetHeader.ICallBack {

    /* renamed from: a */
    final /* synthetic */ TimerSetV3Ac<VM> f78136a;

    TimerSetV3Ac$initData$1(TimerSetV3Ac<VM> timerSetV3Ac) {
        this.f78136a = timerSetV3Ac;
    }

    @Override // com.govee.base_h71xx.base.view.TimerSetHeader.ICallBack
    public void timerSwitch(boolean z2) {
        this.f78136a.p2();
    }
}