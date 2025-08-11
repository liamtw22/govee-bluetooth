package com.govee.base_h71xx.base.view;

import android.view.View;
import com.govee.base2home.sku.Colors;
import com.ihoment.base2app.adapter.BaseListAdapter;

/* loaded from: classes9.dex */
public final /* synthetic */ class b0 implements BaseListAdapter.OnClickItemCallback {
    public /* synthetic */ b0() {
    }

    @Override // com.ihoment.base2app.adapter.BaseListAdapter.OnClickItemCallback
    public final void onClickItem(int i2, Object obj, View view) {
        ComponentMyColorLayout.m(this.f76786c, i2, (Colors) obj, view);
    }
}