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
public abstract class H71xxLayoutConnectStatusBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f77249c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f77250d;

    @NonNull
    public final TextView f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f77251g;

    protected H71xxLayoutConnectStatusBinding(Object obj, View view, int i2, ConstraintLayout constraintLayout, ImageView imageView, TextView textView, TextView textView2) {
        super(obj, view, i2);
        this.f77249c = constraintLayout;
        this.f77250d = imageView;
        this.f = textView;
        this.f77251g = textView2;
    }

    public static H71xxLayoutConnectStatusBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxLayoutConnectStatusBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxLayoutConnectStatusBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxLayoutConnectStatusBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_layout_connect_status);
    }

    @NonNull
    @Deprecated
    public static H71xxLayoutConnectStatusBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxLayoutConnectStatusBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_layout_connect_status, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxLayoutConnectStatusBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxLayoutConnectStatusBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxLayoutConnectStatusBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_layout_connect_status, null, false, obj);
    }
}