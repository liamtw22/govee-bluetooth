package com.govee.base_h71xx.utils.decoration;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
import com.govee.ui.R;
import com.ihoment.base2app.util.ResUtil;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class ItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: c, reason: collision with root package name */
    private int f79284c;

    /* renamed from: d, reason: collision with root package name */
    private int f79285d;
    private final int f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private final Paint f79286g;

    public /* synthetic */ ItemDecoration(Context context, int i2, int i3, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i5 & 2) != 0 ? 2 : i2, (i5 & 4) != 0 ? R.color.ui_split_line_style_1_1 : i3);
    }

    public final int a() {
        return this.f79285d;
    }

    public final int b() {
        return this.f79284c;
    }

    public final void c(int i2) {
        this.f79285d = i2;
    }

    public final void d(int i2) {
        this.f79284c = i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(@NotNull Canvas c2, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(c2, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.onDraw(c2, parent, state);
        int childCount = parent.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            c2.drawRect(0.0f, parent.getChildAt(i2).getBottom(), parent.getWidth(), this.f + r1, this.f79286g);
        }
    }

    public ItemDecoration(@NotNull Context context, int i2, int i3) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f79284c = i2;
        this.f79285d = i3;
        this.f = i2;
        Paint paint = new Paint(5);
        this.f79286g = paint;
        paint.setColor(ResUtil.getColor(this.f79285d));
    }
}