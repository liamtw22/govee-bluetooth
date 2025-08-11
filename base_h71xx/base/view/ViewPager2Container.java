package com.govee.base_h71xx.base.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ViewPager2Container extends RelativeLayout {

    /* renamed from: c, reason: collision with root package name */
    @Nullable
    private ViewPager2 f76778c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f76779d;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    private int f76780g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ViewPager2Container(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void b(int i2, int i3, int i5) {
        ViewPager2 viewPager2 = this.f76778c;
        if ((viewPager2 != null ? viewPager2.getAdapter() : null) == null) {
            return;
        }
        if (i3 <= i5) {
            if (i5 > i3) {
                getParent().requestDisallowInterceptTouchEvent(false);
                return;
            }
            return;
        }
        ViewPager2 viewPager22 = this.f76778c;
        Integer numValueOf = viewPager22 != null ? Integer.valueOf(viewPager22.getCurrentItem()) : null;
        ViewPager2 viewPager23 = this.f76778c;
        RecyclerView.Adapter adapter = viewPager23 != null ? viewPager23.getAdapter() : null;
        Intrinsics.checkNotNull(adapter);
        int itemCount = adapter.getItemCount();
        if (numValueOf != null && numValueOf.intValue() == 0 && i2 - this.f > 0) {
            getParent().requestDisallowInterceptTouchEvent(false);
        } else {
            getParent().requestDisallowInterceptTouchEvent(numValueOf == null || numValueOf.intValue() != itemCount - 1 || i2 - this.f >= 0);
        }
    }

    private final void c(int i2, int i3, int i5) {
        ViewPager2 viewPager2 = this.f76778c;
        if ((viewPager2 != null ? viewPager2.getAdapter() : null) == null) {
            return;
        }
        ViewPager2 viewPager22 = this.f76778c;
        Integer numValueOf = viewPager22 != null ? Integer.valueOf(viewPager22.getCurrentItem()) : null;
        ViewPager2 viewPager23 = this.f76778c;
        RecyclerView.Adapter adapter = viewPager23 != null ? viewPager23.getAdapter() : null;
        Intrinsics.checkNotNull(adapter);
        int itemCount = adapter.getItemCount();
        if (i5 <= i3) {
            if (i3 > i5) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
        } else if (numValueOf != null && numValueOf.intValue() == 0 && i2 - this.f76780g > 0) {
            getParent().requestDisallowInterceptTouchEvent(false);
        } else {
            getParent().requestDisallowInterceptTouchEvent(numValueOf == null || numValueOf.intValue() != itemCount - 1 || i2 - this.f76780g >= 0);
        }
    }

    public final void a(boolean z2) {
        this.f76779d = z2;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int childCount = getChildCount();
        int i2 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            if (childAt instanceof ViewPager2) {
                this.f76778c = (ViewPager2) childAt;
                break;
            }
            i2++;
        }
        if (this.f76778c == null) {
            throw new IllegalStateException("The root child of ViewPager2Container must contains a ViewPager2");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        if (r1.getItemCount() <= 1) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0077  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(@org.jetbrains.annotations.NotNull android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            androidx.viewpager2.widget.ViewPager2 r0 = r6.f76778c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isUserInputEnabled()
            if (r0 == 0) goto L9d
            androidx.viewpager2.widget.ViewPager2 r0 = r6.f76778c
            r1 = 0
            if (r0 == 0) goto L1a
            androidx.recyclerview.widget.RecyclerView$Adapter r0 = r0.getAdapter()
            goto L1b
        L1a:
            r0 = r1
        L1b:
            r2 = 1
            if (r0 == 0) goto L30
            androidx.viewpager2.widget.ViewPager2 r0 = r6.f76778c
            if (r0 == 0) goto L26
            androidx.recyclerview.widget.RecyclerView$Adapter r1 = r0.getAdapter()
        L26:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            int r0 = r1.getItemCount()
            if (r0 > r2) goto L30
            goto L9d
        L30:
            int r0 = r7.getAction()
            if (r0 == 0) goto L80
            if (r0 == r2) goto L77
            r1 = 2
            if (r0 == r1) goto L3f
            r1 = 3
            if (r0 == r1) goto L77
            goto L98
        L3f:
            float r0 = r7.getX()
            int r0 = (int) r0
            float r1 = r7.getY()
            int r1 = (int) r1
            int r3 = r6.f
            int r3 = r0 - r3
            int r3 = java.lang.Math.abs(r3)
            int r4 = r6.f76780g
            int r4 = r1 - r4
            int r4 = java.lang.Math.abs(r4)
            androidx.viewpager2.widget.ViewPager2 r5 = r6.f76778c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            int r5 = r5.getOrientation()
            if (r5 != r2) goto L68
            r6.c(r1, r3, r4)
            goto L98
        L68:
            androidx.viewpager2.widget.ViewPager2 r1 = r6.f76778c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            int r1 = r1.getOrientation()
            if (r1 != 0) goto L98
            r6.b(r0, r3, r4)
            goto L98
        L77:
            android.view.ViewParent r0 = r6.getParent()
            r1 = 0
            r0.requestDisallowInterceptTouchEvent(r1)
            goto L98
        L80:
            float r0 = r7.getX()
            int r0 = (int) r0
            r6.f = r0
            float r0 = r7.getY()
            int r0 = (int) r0
            r6.f76780g = r0
            android.view.ViewParent r0 = r6.getParent()
            boolean r1 = r6.f76779d
            r1 = r1 ^ r2
            r0.requestDisallowInterceptTouchEvent(r1)
        L98:
            boolean r7 = super.onInterceptTouchEvent(r7)
            return r7
        L9d:
            boolean r7 = super.onInterceptTouchEvent(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.base.view.ViewPager2Container.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ViewPager2Container(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ViewPager2Container(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ViewPager2Container(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76779d = true;
    }
}