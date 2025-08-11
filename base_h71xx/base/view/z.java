package com.govee.base_h71xx.base.view;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.govee.base_h71xx.light71xx.model.LightMode;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final /* synthetic */ class z implements Function1 {

    /* renamed from: d */
    public final /* synthetic */ LightMode f76865d;
    public final /* synthetic */ BaseViewHolder f;

    public /* synthetic */ z(LightMode lightMode, BaseViewHolder baseViewHolder) {
        item = lightMode;
        holder = baseViewHolder;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ComponentModeSwitchLayout$modeAdapter$2$1.c(componentModeSwitchLayout, item, holder, (ConstraintLayout) obj);
    }
}