package com.govee.base_h71xx.airBind71xx.view;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.govee.base_h71xx.airBind71xx.view.AirBindAc;

/* loaded from: classes8.dex */
public final /* synthetic */ class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AirBindAc.ItemModel f76076d;
    public final /* synthetic */ BaseViewHolder f;

    public /* synthetic */ h(AirBindAc.ItemModel itemModel, BaseViewHolder baseViewHolder) {
        itemModel = itemModel;
        baseViewHolder = baseViewHolder;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AirBindAc.Adapter.f(this.f76075c, itemModel, baseViewHolder, view);
    }
}