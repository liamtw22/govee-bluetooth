package com.govee.base_h71xx.base.view;

import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.govee.ui.component.ColorItemView;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final /* synthetic */ class w implements Function1 {

    /* renamed from: d */
    public final /* synthetic */ ComponentColorSelectLayout f76853d;
    public final /* synthetic */ BaseViewHolder f;

    /* renamed from: g */
    public final /* synthetic */ ColorItemView f76854g;

    /* renamed from: p */
    public final /* synthetic */ int f76855p;

    public /* synthetic */ w(ComponentColorSelectLayout componentColorSelectLayout, BaseViewHolder baseViewHolder, ColorItemView colorItemView, int i2) {
        componentColorSelectLayout = componentColorSelectLayout;
        holder = baseViewHolder;
        colorItemView = colorItemView;
        i2 = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ComponentColorSelectLayout$mAdapter$2$1.d(this.f76852c, componentColorSelectLayout, holder, colorItemView, i2, (ColorItemView) obj);
    }
}