package com.govee.base_h71xx.sku_base.adjust.component.view;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;

/* loaded from: classes9.dex */
public final /* synthetic */ class z implements OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SetTimerModeView f78349d;

    public /* synthetic */ z(SetTimerModeView setTimerModeView) {
        this = setTimerModeView;
    }

    @Override // com.chad.library.adapter.base.listener.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        SetTimerModeView.c(modeAdapter, this, baseQuickAdapter, view, i2);
    }
}