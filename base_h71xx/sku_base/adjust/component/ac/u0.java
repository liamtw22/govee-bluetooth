package com.govee.base_h71xx.sku_base.adjust.component.ac;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/* loaded from: classes9.dex */
public final /* synthetic */ class u0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BaseViewHolder f78194d;

    public /* synthetic */ u0(BaseViewHolder baseViewHolder) {
        holder = baseViewHolder;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        TimerShowAdapter.c(this.f78193c, holder, view);
    }
}