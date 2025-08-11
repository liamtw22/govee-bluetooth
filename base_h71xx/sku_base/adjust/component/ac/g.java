package com.govee.base_h71xx.sku_base.adjust.component.ac;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.govee.base_h71xx.sku_base.adjust.component.ac.ThermometerBindAc;

/* loaded from: classes9.dex */
public final /* synthetic */ class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ThermometerBindAc.ItemModel f78162d;
    public final /* synthetic */ BaseViewHolder f;

    public /* synthetic */ g(ThermometerBindAc.ItemModel itemModel, BaseViewHolder baseViewHolder) {
        itemModel = itemModel;
        baseViewHolder = baseViewHolder;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ThermometerBindAc.Adapter.f(this.f78161c, itemModel, baseViewHolder, view);
    }
}