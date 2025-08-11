package com.govee.base_h71xx.light71xx.delegate.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ihoment.base2app.util.AppUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class LightModeView$initRv$2$1 extends RecyclerView.ItemDecoration {
    LightModeView$initRv$2$1() {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
        outRect.left = (AppUtil.getScreenWidth() * 8) / 375;
        outRect.right = (AppUtil.getScreenWidth() * 8) / 375;
        outRect.bottom = (AppUtil.getScreenWidth() * 10) / 375;
    }
}