package com.govee.base_h71xx.sku_base.scenes.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;

/* loaded from: classes9.dex */
public final class AbsRhythmModeUI$initRecyclerView$2 extends GridLayoutManager {
    AbsRhythmModeUI$initRecyclerView$2(AppCompatActivity appCompatActivity) {
        super(appCompatActivity, 3);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return false;
    }
}