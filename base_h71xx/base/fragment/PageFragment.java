package com.govee.base_h71xx.base.fragment;

import android.view.View;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public abstract class PageFragment extends BaseFragment {

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    private Function0<Unit> f76493g;

    /* renamed from: p, reason: collision with root package name */
    @Nullable
    private Function0<Unit> f76494p;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(PageFragment pageFragment) {
        Function0<Unit> function0 = pageFragment.f76494p;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(PageFragment pageFragment) {
        Function0<Unit> function0 = pageFragment.f76493g;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f141676a;
    }

    @Override // com.govee.base_h71xx.base.fragment.BaseFragment
    public void i() {
        View viewFindViewById;
        View viewG = g();
        if (viewG != null && (viewFindViewById = viewG.findViewById(R.id.dialog_btn_dismiss)) != null) {
            Ext4ViewKt.clickDelay$default(viewFindViewById, 0L, new Function0() { // from class: com.govee.base_h71xx.base.fragment.k
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PageFragment.m(this.f76505c);
                }
            }, 1, null);
        }
        View viewG2 = g();
        if (viewG2 != null) {
            Ext4ViewKt.clickDelay$default(viewG2, 0L, new Function0() { // from class: com.govee.base_h71xx.base.fragment.l
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PageFragment.n(this.f76506c);
                }
            }, 1, null);
        }
    }

    public final void o(@NotNull Function0<Unit> dismissListener) {
        Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
        this.f76494p = dismissListener;
    }

    public final void p(@NotNull Function0<Unit> clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.f76493g = clickListener;
    }
}