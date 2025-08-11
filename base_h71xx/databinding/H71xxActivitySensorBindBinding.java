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
import com.govee.base_h71xx.R;
import com.govee.ui.component.refresh.view.RefreshRecyclerView;

/* loaded from: classes9.dex */
public abstract class H71xxActivitySensorBindBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f76946c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f76947d;

    @NonNull
    public final ImageView f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f76948g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final ImageView f76949p;

    /* renamed from: v, reason: collision with root package name */
    @NonNull
    public final ImageView f76950v;

    /* renamed from: w, reason: collision with root package name */
    @NonNull
    public final RefreshRecyclerView f76951w;

    /* renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f76952x;

    /* renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextView f76953y;

    /* renamed from: z, reason: collision with root package name */
    @NonNull
    public final TextView f76954z;

    protected H71xxActivitySensorBindBinding(Object obj, View view, int i2, RelativeLayout relativeLayout, TextView textView, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, RefreshRecyclerView refreshRecyclerView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i2);
        this.f76946c = relativeLayout;
        this.f76947d = textView;
        this.f = imageView;
        this.f76948g = imageView2;
        this.f76949p = imageView3;
        this.f76950v = imageView4;
        this.f76951w = refreshRecyclerView;
        this.f76952x = textView2;
        this.f76953y = textView3;
        this.f76954z = textView4;
    }

    public static H71xxActivitySensorBindBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxActivitySensorBindBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxActivitySensorBindBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxActivitySensorBindBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_activity_sensor_bind);
    }

    @NonNull
    @Deprecated
    public static H71xxActivitySensorBindBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxActivitySensorBindBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_activity_sensor_bind, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxActivitySensorBindBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxActivitySensorBindBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxActivitySensorBindBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_activity_sensor_bind, null, false, obj);
    }
}