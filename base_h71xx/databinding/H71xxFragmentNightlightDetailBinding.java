package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.govee.base2home.custom.NestedScrollViewV1;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.view.ComponentModeSwitchLayout;
import com.govee.base_h71xx.base.view.ComponentSeekbarLayout;

/* loaded from: classes9.dex */
public abstract class H71xxFragmentNightlightDetailBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f77134c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final FrameLayout f77135d;

    @NonNull
    public final ComponentModeSwitchLayout f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final NestedScrollViewV1 f77136g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final ComponentSeekbarLayout f77137p;

    protected H71xxFragmentNightlightDetailBinding(Object obj, View view, int i2, ConstraintLayout constraintLayout, FrameLayout frameLayout, ComponentModeSwitchLayout componentModeSwitchLayout, NestedScrollViewV1 nestedScrollViewV1, ComponentSeekbarLayout componentSeekbarLayout) {
        super(obj, view, i2);
        this.f77134c = constraintLayout;
        this.f77135d = frameLayout;
        this.f = componentModeSwitchLayout;
        this.f77136g = nestedScrollViewV1;
        this.f77137p = componentSeekbarLayout;
    }

    public static H71xxFragmentNightlightDetailBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxFragmentNightlightDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxFragmentNightlightDetailBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxFragmentNightlightDetailBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_fragment_nightlight_detail);
    }

    @NonNull
    @Deprecated
    public static H71xxFragmentNightlightDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxFragmentNightlightDetailBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_fragment_nightlight_detail, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxFragmentNightlightDetailBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxFragmentNightlightDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxFragmentNightlightDetailBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_fragment_nightlight_detail, null, false, obj);
    }
}