package com.govee.base_h71xx.base.view;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes9.dex */
public final class ComponentModeSwitchLayout$initData$manager$1 extends LinearLayoutManager {
    ComponentModeSwitchLayout$initData$manager$1(Context context) {
        super(context, 0, false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return super.canScrollHorizontally() && this.f76635c.getModeAdapter().getData().size() >= 4;
    }
}