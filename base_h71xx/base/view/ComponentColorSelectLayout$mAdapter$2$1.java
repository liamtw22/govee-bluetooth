package com.govee.base_h71xx.base.view;

import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.ui.R;
import com.govee.ui.component.ColorItemView;
import com.govee.ui.component.ColorSeekbarV1;
import com.ihoment.base2app.util.ResUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ComponentColorSelectLayout$mAdapter$2$1 extends BaseQuickAdapter<Integer, BaseViewHolder> {

    /* renamed from: a, reason: collision with root package name */
    private ColorItemView f76625a;

    /* renamed from: b, reason: collision with root package name */
    private Integer f76626b;

    /* renamed from: c, reason: collision with root package name */
    private final int f76627c;

    /* renamed from: d, reason: collision with root package name */
    private final int f76628d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ ComponentColorSelectLayout f76629e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ComponentColorSelectLayout$mAdapter$2$1(ComponentColorSelectLayout componentColorSelectLayout, int i2) {
        super(i2, null, 2, 0 == true ? 1 : 0);
        this.f76629e = componentColorSelectLayout;
        this.f76627c = ResUtil.getColor(R.color.FF88B9FF);
        this.f76628d = ResUtil.getColor(R.color.transparent);
    }

    private final void b(ColorItemView colorItemView, boolean z2, int i2) {
        colorItemView.e(z2 ? this.f76627c : this.f76628d, i2 == ResUtil.getColor(R.color.white) && !z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(ComponentColorSelectLayout$mAdapter$2$1 componentColorSelectLayout$mAdapter$2$1, ComponentColorSelectLayout componentColorSelectLayout, BaseViewHolder baseViewHolder, ColorItemView colorItemView, int i2, ColorItemView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Integer num = componentColorSelectLayout$mAdapter$2$1.f76626b;
        if (num != null) {
            int iIntValue = num.intValue();
            ColorItemView colorItemView2 = componentColorSelectLayout$mAdapter$2$1.f76625a;
            if (colorItemView2 != null) {
                componentColorSelectLayout$mAdapter$2$1.b(colorItemView2, false, iIntValue);
            }
        }
        componentColorSelectLayout.f76615g = baseViewHolder.getLayoutPosition();
        componentColorSelectLayout$mAdapter$2$1.b(colorItemView, true, i2);
        componentColorSelectLayout$mAdapter$2$1.f76626b = Integer.valueOf(i2);
        componentColorSelectLayout$mAdapter$2$1.f76625a = colorItemView;
        componentColorSelectLayout.o(1, i2);
        ColorSeekbarV1 mColorSeekbar = componentColorSelectLayout.getMColorSeekbar();
        if (mColorSeekbar != null) {
            mColorSeekbar.setColor(i2);
        }
        TextView mAnimColorIndicator = componentColorSelectLayout.getMAnimColorIndicator();
        if (mAnimColorIndicator != null) {
            mAnimColorIndicator.setVisibility(4);
        }
        return Unit.f141676a;
    }

    protected void c(final BaseViewHolder holder, final int i2) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final ColorItemView colorItemView = (ColorItemView) holder.getView(com.govee.base_h71xx.R.id.colorItemView);
        colorItemView.setInsideColor(i2);
        if (i2 == ResUtil.getColor(R.color.white)) {
            colorItemView.f(ResUtil.getColor(R.color.transparent), true, ResUtil.getColor(R.color.ui_color_block_normal_style_2_stroke));
        } else {
            int i3 = R.color.transparent;
            colorItemView.f(ResUtil.getColor(i3), false, ResUtil.getColor(i3));
        }
        if (this.f76629e.f76615g == holder.getLayoutPosition()) {
            b(colorItemView, true, i2);
            this.f76626b = Integer.valueOf(i2);
            this.f76625a = colorItemView;
        } else {
            b(colorItemView, false, i2);
        }
        final ComponentColorSelectLayout componentColorSelectLayout = this.f76629e;
        Ext4ViewKt.clickWithTrigger$default(colorItemView, 0L, new Function1() { // from class: com.govee.base_h71xx.base.view.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ComponentColorSelectLayout$mAdapter$2$1.d(this.f76852c, componentColorSelectLayout, holder, colorItemView, i2, (ColorItemView) obj);
            }
        }, 1, null);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public /* bridge */ /* synthetic */ void convert(BaseViewHolder baseViewHolder, Integer num) {
        c(baseViewHolder, num.intValue());
    }

    public final int e() {
        return this.f76627c;
    }

    public final int f() {
        return this.f76628d;
    }

    public final Integer g() {
        return this.f76626b;
    }

    public final ColorItemView h() {
        return this.f76625a;
    }

    public final void i(Integer num) {
        this.f76626b = num;
    }

    public final void j(ColorItemView colorItemView) {
        this.f76625a = colorItemView;
    }
}