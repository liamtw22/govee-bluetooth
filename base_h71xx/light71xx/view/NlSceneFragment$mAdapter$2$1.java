package com.govee.base_h71xx.light71xx.view;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.light71xx.model.SceneItem;
import com.ihoment.base2app.util.ResUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class NlSceneFragment$mAdapter$2$1 extends BaseQuickAdapter<SceneItem, BaseViewHolder> {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ NlSceneFragment f77665a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NlSceneFragment$mAdapter$2$1(final NlSceneFragment nlSceneFragment, int i2) {
        super(i2, null, 2, 0 == true ? 1 : 0);
        this.f77665a = nlSceneFragment;
        Ext4ViewKt.onItemClickTrigger$default(this, 0L, new Function3() { // from class: com.govee.base_h71xx.light71xx.view.c0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return NlSceneFragment$mAdapter$2$1.b(nlSceneFragment, (BaseQuickAdapter) obj, (View) obj2, ((Integer) obj3).intValue());
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b(NlSceneFragment nlSceneFragment, BaseQuickAdapter adapter, View view, int i2) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Object item = adapter.getItem(i2);
        Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.govee.base_h71xx.light71xx.model.SceneItem");
        nlSceneFragment.Q((SceneItem) item);
        adapter.notifyItemChanged(i2);
        if (nlSceneFragment.U() != -1) {
            adapter.notifyItemChanged(nlSceneFragment.U());
        }
        nlSceneFragment.W(i2);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder holder, SceneItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        ImageView imageView = (ImageView) holder.getView(R.id.ivIcon);
        TextView textView = (TextView) holder.getView(R.id.tvLabel);
        textView.setText(ResUtil.getString(item.f()));
        if (this.f77665a.U() == holder.getLayoutPosition()) {
            imageView.setImageDrawable(ResUtil.getDrawable(item.h()));
            textView.setSelected(true);
        } else {
            imageView.setImageDrawable(ResUtil.getDrawable(item.i()));
            textView.setSelected(false);
        }
    }
}