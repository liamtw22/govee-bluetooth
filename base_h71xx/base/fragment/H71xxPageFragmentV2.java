package com.govee.base_h71xx.base.fragment;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.RestrictTo;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.ui.R;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class H71xxPageFragmentV2 extends PageFragment {

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public static final Companion f76488x = new Companion(null);

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public static final String f76489y = "args_layout_resid";

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public static final String f76490z = "args_drawable_resid";

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    private final Lazy f76491v = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.fragment.i
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(H71xxPageFragmentV2.u(this.f76503c));
        }
    });

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    private final Lazy f76492w = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.fragment.j
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(H71xxPageFragmentV2.v(this.f76504c));
        }
    });

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @SuppressLint({"RestrictedApi"})
        @NotNull
        public final H71xxPageFragmentV2 a(@LayoutRes int i2, @DrawableRes int i3) {
            Bundle bundle = new Bundle();
            H71xxPageFragmentV2 h71xxPageFragmentV2 = new H71xxPageFragmentV2();
            bundle.putInt("args_layout_resid", i2);
            bundle.putInt(H71xxPageFragmentV2.f76490z, i3);
            h71xxPageFragmentV2.setArguments(bundle);
            return h71xxPageFragmentV2;
        }

        private Companion() {
        }
    }

    @RestrictTo({RestrictTo.Scope.SUBCLASSES})
    public H71xxPageFragmentV2() {
    }

    private final int s() {
        return ((Number) this.f76491v.getValue()).intValue();
    }

    private final int t() {
        return ((Number) this.f76492w.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int u(H71xxPageFragmentV2 h71xxPageFragmentV2) {
        Bundle arguments = h71xxPageFragmentV2.getArguments();
        return arguments != null ? arguments.getInt(f76490z) : R.mipmap.new_pics_govee_defualt_01;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int v(H71xxPageFragmentV2 h71xxPageFragmentV2) {
        Bundle arguments = h71xxPageFragmentV2.getArguments();
        return arguments != null ? arguments.getInt("args_layout_resid") : com.govee.base2home.R.layout.layout_placeholder;
    }

    @Override // com.govee.base_h71xx.base.fragment.BaseFragment
    public int f() {
        return t();
    }

    @Override // com.govee.base_h71xx.base.fragment.PageFragment, com.govee.base_h71xx.base.fragment.BaseFragment
    public void i() {
        ImageView imageView;
        super.i();
        View viewG = g();
        if (viewG == null || (imageView = (ImageView) viewG.findViewById(com.govee.base2home.R.id.iv_img)) == null) {
            return;
        }
        Ext4ViewKt.loadImage$default(imageView, imageView.getContext(), s(), 0, 4, (Object) null);
    }
}