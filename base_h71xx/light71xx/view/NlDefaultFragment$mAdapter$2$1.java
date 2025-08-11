package com.govee.base_h71xx.light71xx.view;

import android.text.SpannableString;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.light71xx.view.NlDefaultFragment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class NlDefaultFragment$mAdapter$2$1 extends BaseQuickAdapter<NlDefaultFragment.TableItem, BaseViewHolder> {
    NlDefaultFragment$mAdapter$2$1(int i2) {
        super(i2, null, 2, null);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder holder, NlDefaultFragment.TableItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        SpannableString spannableStringA = item.a();
        if (spannableStringA != null) {
            ((TextView) holder.getView(R.id.table_title)).setText(spannableStringA);
        }
        String strB = item.b();
        if (strB != null) {
            ((TextView) holder.getView(R.id.table_title)).setText(strB);
        }
    }
}