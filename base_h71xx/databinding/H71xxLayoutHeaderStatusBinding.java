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
public abstract class H71xxLayoutHeaderStatusBinding extends ViewDataBinding {

    @NonNull
    public final TextView A;

    @NonNull
    public final TextView B;

    @NonNull
    public final TextView G;

    @NonNull
    public final TextView H;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final Group f77270c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final Group f77271d;

    @NonNull
    public final Group f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final Group f77272g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final ImageView f77273p;

    /* renamed from: v, reason: collision with root package name */
    @NonNull
    public final ImageView f77274v;

    /* renamed from: w, reason: collision with root package name */
    @NonNull
    public final ImageView f77275w;

    /* renamed from: x, reason: collision with root package name */
    @NonNull
    public final ImageView f77276x;

    /* renamed from: y, reason: collision with root package name */
    @NonNull
    public final ImageView f77277y;

    /* renamed from: z, reason: collision with root package name */
    @NonNull
    public final TextView f77278z;

    protected H71xxLayoutHeaderStatusBinding(Object obj, View view, int i2, Group group, Group group2, Group group3, Group group4, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i2);
        this.f77270c = group;
        this.f77271d = group2;
        this.f = group3;
        this.f77272g = group4;
        this.f77273p = imageView;
        this.f77274v = imageView2;
        this.f77275w = imageView3;
        this.f77276x = imageView4;
        this.f77277y = imageView5;
        this.f77278z = textView;
        this.A = textView2;
        this.B = textView3;
        this.G = textView4;
        this.H = textView5;
    }

    public static H71xxLayoutHeaderStatusBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxLayoutHeaderStatusBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxLayoutHeaderStatusBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxLayoutHeaderStatusBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_layout_header_status);
    }

    @NonNull
    @Deprecated
    public static H71xxLayoutHeaderStatusBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxLayoutHeaderStatusBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_layout_header_status, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxLayoutHeaderStatusBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxLayoutHeaderStatusBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxLayoutHeaderStatusBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_layout_header_status, null, false, obj);
    }
}