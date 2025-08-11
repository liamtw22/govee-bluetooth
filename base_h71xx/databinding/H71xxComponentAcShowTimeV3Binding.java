package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public abstract class H71xxComponentAcShowTimeV3Binding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f76982c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f76983d;

    @NonNull
    public final ImageView f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f76984g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final ImageView f76985p;

    /* renamed from: v, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f76986v;

    /* renamed from: w, reason: collision with root package name */
    @NonNull
    public final ImageView f76987w;

    /* renamed from: x, reason: collision with root package name */
    @NonNull
    public final RecyclerView f76988x;

    /* renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextView f76989y;

    /* renamed from: z, reason: collision with root package name */
    @NonNull
    public final TextView f76990z;

    protected H71xxComponentAcShowTimeV3Binding(Object obj, View view, int i2, RelativeLayout relativeLayout, TextView textView, ImageView imageView, ImageView imageView2, ImageView imageView3, RelativeLayout relativeLayout2, ImageView imageView4, RecyclerView recyclerView, TextView textView2, TextView textView3) {
        super(obj, view, i2);
        this.f76982c = relativeLayout;
        this.f76983d = textView;
        this.f = imageView;
        this.f76984g = imageView2;
        this.f76985p = imageView3;
        this.f76986v = relativeLayout2;
        this.f76987w = imageView4;
        this.f76988x = recyclerView;
        this.f76989y = textView2;
        this.f76990z = textView3;
    }

    public static H71xxComponentAcShowTimeV3Binding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxComponentAcShowTimeV3Binding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxComponentAcShowTimeV3Binding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxComponentAcShowTimeV3Binding) ViewDataBinding.bind(obj, view, R.layout.h71xx_component_ac_show_time_v3);
    }

    @NonNull
    @Deprecated
    public static H71xxComponentAcShowTimeV3Binding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxComponentAcShowTimeV3Binding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_component_ac_show_time_v3, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxComponentAcShowTimeV3Binding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxComponentAcShowTimeV3Binding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxComponentAcShowTimeV3Binding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_component_ac_show_time_v3, null, false, obj);
    }
}