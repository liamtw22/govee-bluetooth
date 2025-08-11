package com.govee.base_h71xx.pact;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemLongClickListener;

/* loaded from: classes9.dex */
public final /* synthetic */ class c implements OnItemLongClickListener {

    /* renamed from: b */
    public final /* synthetic */ int f77761b;

    public /* synthetic */ c(int i2) {
        absoluteAdapterPosition = i2;
    }

    @Override // com.chad.library.adapter.base.listener.OnItemLongClickListener
    public final boolean onItemLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        return LightHolder4Sensor.h(adapter4DeviceList, absoluteAdapterPosition, baseQuickAdapter, view, i2);
    }
}