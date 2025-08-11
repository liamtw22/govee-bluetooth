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
public abstract class H71xxComponentTimerBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f77022c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f77023d;

    @NonNull
    public final TextView f;

    protected H71xxComponentTimerBinding(Object obj, View view, int i2, ConstraintLayout constraintLayout, ImageView imageView, TextView textView) {
        super(obj, view, i2);
        this.f77022c = constraintLayout;
        this.f77023d = imageView;
        this.f = textView;
    }

    public static H71xxComponentTimerBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxComponentTimerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxComponentTimerBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxComponentTimerBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_component_timer);
    }

    @NonNull
    @Deprecated
    public static H71xxComponentTimerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxComponentTimerBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_component_timer, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxComponentTimerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxComponentTimerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxComponentTimerBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_component_timer, null, false, obj);
    }
}