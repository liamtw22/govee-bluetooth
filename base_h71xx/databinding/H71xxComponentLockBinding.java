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
public abstract class H71xxComponentLockBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f77015c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f77016d;

    @NonNull
    public final ImageView f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f77017g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f77018p;

    protected H71xxComponentLockBinding(Object obj, View view, int i2, ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, TextView textView) {
        super(obj, view, i2);
        this.f77015c = constraintLayout;
        this.f77016d = imageView;
        this.f = imageView2;
        this.f77017g = imageView3;
        this.f77018p = textView;
    }

    public static H71xxComponentLockBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxComponentLockBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxComponentLockBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxComponentLockBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_component_lock);
    }

    @NonNull
    @Deprecated
    public static H71xxComponentLockBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxComponentLockBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_component_lock, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxComponentLockBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxComponentLockBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxComponentLockBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_component_lock, null, false, obj);
    }
}