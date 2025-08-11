package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public abstract class H71xxComponentLightIndicatorBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f77007c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f77008d;

    @NonNull
    public final ImageView f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f77009g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f77010p;

    /* renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f77011v;

    protected H71xxComponentLightIndicatorBinding(Object obj, View view, int i2, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2) {
        super(obj, view, i2);
        this.f77007c = constraintLayout;
        this.f77008d = constraintLayout2;
        this.f = imageView;
        this.f77009g = imageView2;
        this.f77010p = textView;
        this.f77011v = textView2;
    }

    public static H71xxComponentLightIndicatorBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxComponentLightIndicatorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxComponentLightIndicatorBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxComponentLightIndicatorBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_component_light_indicator);
    }

    @NonNull
    @Deprecated
    public static H71xxComponentLightIndicatorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxComponentLightIndicatorBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_component_light_indicator, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxComponentLightIndicatorBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxComponentLightIndicatorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxComponentLightIndicatorBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_component_light_indicator, null, false, obj);
    }
}