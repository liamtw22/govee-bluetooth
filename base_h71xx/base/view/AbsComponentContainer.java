package com.govee.base_h71xx.base.view;

import android.content.Context;
import android.view.View;
import androidx.annotation.IdRes;
import com.govee.base2kt.ext.Ext4ViewKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public abstract class AbsComponentContainer {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private Context f76587a;

    /* renamed from: b, reason: collision with root package name */
    @Nullable
    private final View f76588b;

    /* renamed from: c, reason: collision with root package name */
    private final String f76589c;

    /* renamed from: d, reason: collision with root package name */
    @Nullable
    private View f76590d;

    /* renamed from: e, reason: collision with root package name */
    @Nullable
    private Function0<Unit> f76591e;

    public AbsComponentContainer(@NotNull Context context, @Nullable View view) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76587a = context;
        this.f76588b = view;
        this.f76589c = getClass().getSimpleName();
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(AbsComponentContainer absComponentContainer) {
        Function0<Unit> function0 = absComponentContainer.f76591e;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(AbsComponentContainer absComponentContainer) {
        Function0<Unit> function0 = absComponentContainer.f76591e;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f141676a;
    }

    public static /* synthetic */ void setClickAble$default(AbsComponentContainer absComponentContainer, boolean z2, float f, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setClickAble");
        }
        if ((i2 & 2) != 0) {
            f = 0.3f;
        }
        absComponentContainer.k(z2, f);
    }

    public final void c() {
        View view;
        View view2 = this.f76588b;
        if (view2 != null) {
            this.f76590d = view2.findViewById(f());
            if (i() && (view = this.f76590d) != null) {
                Ext4ViewKt.clickDelay$default(view, 0L, new Function0() { // from class: com.govee.base_h71xx.base.view.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AbsComponentContainer.d(this.f76781c);
                    }
                }, 1, null);
            }
        }
        j();
    }

    @Nullable
    public final View e() {
        return this.f76590d;
    }

    public abstract int f();

    @NotNull
    public final Context g() {
        return this.f76587a;
    }

    public final String h() {
        return this.f76589c;
    }

    public boolean i() {
        return false;
    }

    public void j() {
    }

    public void k(boolean z2, float f) {
        Ext4ViewKt.setAlphaClickByBoolean(this.f76590d, z2, f);
    }

    public final void l(@Nullable View view) {
        this.f76590d = view;
    }

    public final void m(@IdRes int i2) {
        View view;
        View view2 = this.f76588b;
        if (view2 != null) {
            this.f76590d = view2.findViewById(i2);
            if (!i() || (view = this.f76590d) == null) {
                return;
            }
            Ext4ViewKt.clickDelay$default(view, 0L, new Function0() { // from class: com.govee.base_h71xx.base.view.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AbsComponentContainer.n(this.f76785c);
                }
            }, 1, null);
        }
    }

    public final void o(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f76591e = listener;
    }

    public final void p(boolean z2) {
        View view = this.f76590d;
        if (view != null) {
            Ext4ViewKt.visibleByBoolean(view, z2);
        }
    }

    public final void q(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.f76587a = context;
    }
}