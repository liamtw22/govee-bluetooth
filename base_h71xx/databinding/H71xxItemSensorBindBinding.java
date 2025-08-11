package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public abstract class H71xxItemSensorBindBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f77211c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f77212d;

    @NonNull
    public final TextView f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final View f77213g;

    protected H71xxItemSensorBindBinding(Object obj, View view, int i2, ImageView imageView, ImageView imageView2, TextView textView, View view2) {
        super(obj, view, i2);
        this.f77211c = imageView;
        this.f77212d = imageView2;
        this.f = textView;
        this.f77213g = view2;
    }

    public static H71xxItemSensorBindBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxItemSensorBindBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxItemSensorBindBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxItemSensorBindBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_item_sensor_bind);
    }

    @NonNull
    @Deprecated
    public static H71xxItemSensorBindBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxItemSensorBindBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_item_sensor_bind, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxItemSensorBindBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxItemSensorBindBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxItemSensorBindBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_item_sensor_bind, null, false, obj);
    }
}