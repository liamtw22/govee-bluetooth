package com.govee.base_h71xx.base.view;

import androidx.recyclerview.widget.GridLayoutManager;
import com.govee.base2home.sku.Colors;

/* loaded from: classes9.dex */
public final class ComponentMyColorLayout$init$2 extends GridLayoutManager.SpanSizeLookup {

    /* renamed from: b */
    final /* synthetic */ GridLayoutManager f76654b;

    ComponentMyColorLayout$init$2(GridLayoutManager gridLayoutManager) {
        gridLayoutManager = gridLayoutManager;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
    public int getSpanSize(int i2) {
        if (((Colors) this.f76653a.f76645x.get(i2)).viewType == 0) {
            return 1;
        }
        return gridLayoutManager.getSpanCount();
    }
}