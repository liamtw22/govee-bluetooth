package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.view.ComponentColorSelectLayout;
import com.govee.base_h71xx.base.view.ComponentMyColorLayout;

/* loaded from: classes9.dex */
public abstract class H71xxFragmentNightlightColorBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f77122c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final ComponentColorSelectLayout f77123d;

    @NonNull
    public final ConstraintLayout f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f77124g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final ComponentMyColorLayout f77125p;

    protected H71xxFragmentNightlightColorBinding(Object obj, View view, int i2, ConstraintLayout constraintLayout, ComponentColorSelectLayout componentColorSelectLayout, ConstraintLayout constraintLayout2, ImageView imageView, ComponentMyColorLayout componentMyColorLayout) {
        super(obj, view, i2);
        this.f77122c = constraintLayout;
        this.f77123d = componentColorSelectLayout;
        this.f = constraintLayout2;
        this.f77124g = imageView;
        this.f77125p = componentMyColorLayout;
    }

    public static H71xxFragmentNightlightColorBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxFragmentNightlightColorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxFragmentNightlightColorBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxFragmentNightlightColorBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_fragment_nightlight_color);
    }

    @NonNull
    @Deprecated
    public static H71xxFragmentNightlightColorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxFragmentNightlightColorBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_fragment_nightlight_color, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxFragmentNightlightColorBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxFragmentNightlightColorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxFragmentNightlightColorBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_fragment_nightlight_color, null, false, obj);
    }
}