package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public abstract class H71xxLayoutHeaderHumidifierBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final Group f77261c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final Group f77262d;

    @NonNull
    public final ImageView f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f77263g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final ImageView f77264p;

    /* renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f77265v;

    /* renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f77266w;

    /* renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f77267x;

    protected H71xxLayoutHeaderHumidifierBinding(Object obj, View view, int i2, Group group, Group group2, ImageView imageView, ImageView imageView2, ImageView imageView3, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i2);
        this.f77261c = group;
        this.f77262d = group2;
        this.f = imageView;
        this.f77263g = imageView2;
        this.f77264p = imageView3;
        this.f77265v = textView;
        this.f77266w = textView2;
        this.f77267x = textView3;
    }

    public static H71xxLayoutHeaderHumidifierBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxLayoutHeaderHumidifierBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxLayoutHeaderHumidifierBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxLayoutHeaderHumidifierBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_layout_header_humidifier);
    }

    @NonNull
    @Deprecated
    public static H71xxLayoutHeaderHumidifierBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxLayoutHeaderHumidifierBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_layout_header_humidifier, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxLayoutHeaderHumidifierBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxLayoutHeaderHumidifierBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxLayoutHeaderHumidifierBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_layout_header_humidifier, null, false, obj);
    }
}