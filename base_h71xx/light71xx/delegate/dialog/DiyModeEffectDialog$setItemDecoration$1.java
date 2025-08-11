package com.govee.base_h71xx.light71xx.delegate.dialog;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.govee.base2kt.ext.Ext4NumberKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class DiyModeEffectDialog$setItemDecoration$1 extends RecyclerView.ItemDecoration {
    DiyModeEffectDialog$setItemDecoration$1() {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
        outRect.top = Ext4NumberKt.getDp4Int(20);
    }
}