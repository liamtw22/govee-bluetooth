package com.govee.base_h71xx.deviceitem;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;

/* loaded from: classes9.dex */
public final /* synthetic */ class q implements OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f77385d;

    public /* synthetic */ q(int i2) {
        absoluteAdapterPosition = i2;
    }

    @Override // com.chad.library.adapter.base.listener.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        Holder4H7170.g(adapter4DeviceList, absoluteAdapterPosition, baseQuickAdapter, view, i2);
    }
}