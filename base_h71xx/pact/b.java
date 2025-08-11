package com.govee.base_h71xx.pact;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;

/* loaded from: classes9.dex */
public final /* synthetic */ class b implements OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f77759d;

    public /* synthetic */ b(int i2) {
        absoluteAdapterPosition = i2;
    }

    @Override // com.chad.library.adapter.base.listener.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        LightHolder4Sensor.g(adapter4DeviceList, absoluteAdapterPosition, baseQuickAdapter, view, i2);
    }
}