package com.govee.base_h71xx.sensorGms.view;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;

/* loaded from: classes9.dex */
public final /* synthetic */ class r implements OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SensorBindActivity f77920d;

    public /* synthetic */ r(SensorBindActivity sensorBindActivity) {
        this = sensorBindActivity;
    }

    @Override // com.chad.library.adapter.base.listener.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        SensorBindActivity.U1(sensorBindAdapterI1, this, baseQuickAdapter, view, i2);
    }
}