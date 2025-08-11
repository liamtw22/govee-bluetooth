package com.govee.base_h71xx.base.view;

import android.view.View;
import android.widget.ImageView;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.ui.R;
import com.ihoment.base2app.util.ResUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public abstract class AbsComponentSwitch {

    /* renamed from: a, reason: collision with root package name */
    @Nullable
    private final View f76592a;

    /* renamed from: b, reason: collision with root package name */
    private final String f76593b = getClass().getSimpleName();

    /* renamed from: c, reason: collision with root package name */
    @Nullable
    private View f76594c;

    /* renamed from: d, reason: collision with root package name */
    @Nullable
    private ImageView f76595d;

    /* renamed from: e, reason: collision with root package name */
    @Nullable
    private Function1<? super Boolean, Unit> f76596e;
    private boolean f;

    public AbsComponentSwitch(@Nullable View view) {
        this.f76592a = view;
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(AbsComponentSwitch absComponentSwitch) {
        Function1<? super Boolean, Unit> function1 = absComponentSwitch.f76596e;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(!absComponentSwitch.f));
        }
        return Unit.f141676a;
    }

    public static /* synthetic */ void setClickAble$default(AbsComponentSwitch absComponentSwitch, boolean z2, float f, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setClickAble");
        }
        if ((i2 & 2) != 0) {
            f = 0.3f;
        }
        absComponentSwitch.m(z2, f);
    }

    public final void b() {
        View view = this.f76592a;
        if (view != null) {
            this.f76594c = view.findViewById(f());
            ImageView imageView = (ImageView) view.findViewById(i());
            this.f76595d = imageView;
            if (imageView != null) {
                Ext4ViewKt.clickDelay$default(imageView, 0L, new Function0() { // from class: com.govee.base_h71xx.base.view.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AbsComponentSwitch.c(this.f76789c);
                    }
                }, 1, null);
            }
        }
        l();
    }

    @Nullable
    public final View d() {
        return this.f76594c;
    }

    @Nullable
    protected final Function1<Boolean, Unit> e() {
        return this.f76596e;
    }

    public abstract int f();

    @Nullable
    public final ImageView g() {
        return this.f76595d;
    }

    @Nullable
    public final View h() {
        return this.f76592a;
    }

    public abstract int i();

    public final String j() {
        return this.f76593b;
    }

    protected final boolean k() {
        return this.f;
    }

    public void l() {
    }

    public final void m(boolean z2, float f) {
        Ext4ViewKt.setAlphaClickByBoolean(this.f76594c, z2, f);
    }

    public final void n(@Nullable View view) {
        this.f76594c = view;
    }

    protected final void o(@Nullable Function1<? super Boolean, Unit> function1) {
        this.f76596e = function1;
    }

    public final void p(boolean z2) {
        View view = this.f76594c;
        if (view != null) {
            Ext4ViewKt.visibleByBoolean(view, z2);
        }
    }

    public final void q(@Nullable ImageView imageView) {
        this.f76595d = imageView;
    }

    public final void r(@NotNull Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f76596e = listener;
    }

    protected final void s(boolean z2) {
        this.f = z2;
    }

    public final void t(boolean z2) {
        this.f = z2;
        ImageView imageView = this.f76595d;
        if (imageView != null) {
            imageView.setImageDrawable(ResUtil.getDrawable(z2 ? R.mipmap.new_public_btn_switch_on : R.mipmap.new_public_btn_switch_off));
        }
    }
}