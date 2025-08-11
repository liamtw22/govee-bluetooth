package com.govee.base_h71xx.utils.decoration;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class VerticalItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: c, reason: collision with root package name */
    private int f79287c;

    /* renamed from: d, reason: collision with root package name */
    private int f79288d;
    private boolean f;

    public VerticalItemDecoration(int i2, boolean z2) {
        this.f79288d = i2;
        this.f79287c = i2;
        this.f = z2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        if (this.f) {
            if (childAdapterPosition == 0) {
                outRect.top = this.f79288d;
            } else {
                outRect.top = this.f79287c / 2;
            }
        } else if (childAdapterPosition == 0) {
            outRect.top = 0;
        } else {
            outRect.top = this.f79287c / 2;
        }
        outRect.bottom = this.f79287c / 2;
    }

    public VerticalItemDecoration(int i2, int i3, boolean z2) {
        this.f79287c = i2;
        this.f79288d = i3;
        this.f = z2;
    }
}