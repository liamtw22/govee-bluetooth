package com.govee.base_h71xx.base.fragment;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.LayoutRes;
import androidx.annotation.RestrictTo;
import com.govee.base2home.R;
import com.govee.base2kt.ext.Ext4ViewKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class H71xxPageFragment extends PageFragment {

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public static final Companion f76485w = new Companion(null);

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public static final String f76486x = "args_layout_resid";

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    private final Lazy f76487v = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.fragment.h
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(H71xxPageFragment.s(this.f76502c));
        }
    });

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @SuppressLint({"RestrictedApi"})
        @NotNull
        public final H71xxPageFragment a(@LayoutRes int i2) {
            Bundle bundle = new Bundle();
            H71xxPageFragment h71xxPageFragment = new H71xxPageFragment();
            bundle.putInt("args_layout_resid", i2);
            h71xxPageFragment.setArguments(bundle);
            return h71xxPageFragment;
        }

        private Companion() {
        }
    }

    @RestrictTo({RestrictTo.Scope.SUBCLASSES})
    public H71xxPageFragment() {
    }

    private final int r() {
        return ((Number) this.f76487v.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int s(H71xxPageFragment h71xxPageFragment) {
        Bundle arguments = h71xxPageFragment.getArguments();
        return arguments != null ? arguments.getInt("args_layout_resid") : R.layout.layout_placeholder;
    }

    @Override // com.govee.base_h71xx.base.fragment.BaseFragment
    public int f() {
        return r();
    }

    @Override // com.govee.base_h71xx.base.fragment.PageFragment, com.govee.base_h71xx.base.fragment.BaseFragment
    public void i() {
        ImageView imageView;
        super.i();
        View viewG = g();
        if (viewG == null || (imageView = (ImageView) viewG.findViewById(R.id.iv_img)) == null || imageView.getDrawable() == null) {
            return;
        }
        Context context = imageView.getContext();
        Drawable drawable = imageView.getDrawable();
        Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
        Ext4ViewKt.loadImage$default(imageView, context, drawable, 0, 4, (Object) null);
    }
}