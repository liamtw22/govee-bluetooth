package com.govee.base_h71xx.base.view;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.light71xx.model.LightMode;
import com.ihoment.base2app.util.ResUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ComponentModeSwitchLayout$modeAdapter$2$1 extends BaseQuickAdapter<LightMode, BaseViewHolder> {

    /* renamed from: a, reason: collision with root package name */
    private ImageView f76636a;

    /* renamed from: b, reason: collision with root package name */
    private LightMode f76637b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ ComponentModeSwitchLayout f76638c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ComponentModeSwitchLayout$modeAdapter$2$1(ComponentModeSwitchLayout componentModeSwitchLayout, int i2) {
        super(i2, null, 2, 0 == true ? 1 : 0);
        this.f76638c = componentModeSwitchLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(ComponentModeSwitchLayout componentModeSwitchLayout, LightMode lightMode, BaseViewHolder baseViewHolder, ConstraintLayout it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        componentModeSwitchLayout.c(lightMode, baseViewHolder.getLayoutPosition());
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void convert(final BaseViewHolder holder, final LightMode item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        ImageView imageView = (ImageView) holder.getView(R.id.ivIcon);
        TextView textView = (TextView) holder.getView(R.id.tvLabel);
        ConstraintLayout constraintLayout = (ConstraintLayout) holder.getView(R.id.itemContainer);
        textView.setText(ResUtil.getText(item.h()));
        if (getData().size() > 3) {
            if (this.f76638c.f76631d == holder.getLayoutPosition()) {
                imageView.setImageDrawable(ResUtil.getDrawable(item.k()));
                this.f76637b = item;
                this.f76636a = imageView;
            } else {
                imageView.setImageDrawable(ResUtil.getDrawable(item.m()));
            }
        } else if (this.f76638c.f76631d == holder.getLayoutPosition()) {
            imageView.setImageDrawable(ResUtil.getDrawable(item.j()));
            this.f76637b = item;
            this.f76636a = imageView;
        } else {
            imageView.setImageDrawable(ResUtil.getDrawable(item.l()));
        }
        final ComponentModeSwitchLayout componentModeSwitchLayout = this.f76638c;
        Ext4ViewKt.clickWithTrigger$default(constraintLayout, 0L, new Function1() { // from class: com.govee.base_h71xx.base.view.z
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ComponentModeSwitchLayout$modeAdapter$2$1.c(componentModeSwitchLayout, item, holder, (ConstraintLayout) obj);
            }
        }, 1, null);
    }

    public final ImageView d() {
        return this.f76636a;
    }

    public final LightMode e() {
        return this.f76637b;
    }

    public final void f(ImageView imageView) {
        this.f76636a = imageView;
    }

    public final void g(LightMode lightMode) {
        this.f76637b = lightMode;
    }
}