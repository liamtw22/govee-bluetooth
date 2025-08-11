package com.govee.base_h71xx.utils.decoration;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.govee.base_h71xx.utils.UtlisKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class GridSpacingItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: c, reason: collision with root package name */
    private final int f79282c;

    /* renamed from: d, reason: collision with root package name */
    private final int f79283d;
    private final boolean f;

    public GridSpacingItemDecoration(int i2, int i3, boolean z2) {
        this.f79282c = i2;
        this.f79283d = i3;
        this.f = z2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        int i2 = this.f79282c;
        int i3 = childAdapterPosition % i2;
        if (!this.f) {
            int i5 = this.f79283d;
            outRect.left = (i3 * i5) / i2;
            outRect.right = i5 - (((i3 + 1) * i5) / i2);
            if (childAdapterPosition >= i2) {
                outRect.top = i5;
                return;
            }
            return;
        }
        int i6 = this.f79283d;
        int i7 = i6 - ((i3 * i6) / i2);
        outRect.left = i7;
        int i8 = ((i3 + 1) * i6) / i2;
        outRect.right = i8;
        if (childAdapterPosition < i2) {
            outRect.top = i6;
        }
        outRect.bottom = i6;
        UtlisKt.logd("GridSpacingItemDecoration", "position: " + childAdapterPosition + "  >> top: " + outRect.top + ";bottom: " + i6 + ";left: " + i7 + ";right: " + i8);
    }
}