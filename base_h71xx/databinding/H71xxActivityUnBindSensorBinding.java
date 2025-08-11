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
import com.zhy.android.percent.support.PercentLinearLayout;

/* loaded from: classes9.dex */
public abstract class H71xxActivityUnBindSensorBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f76955c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f76956d;

    @NonNull
    public final ImageView f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final PercentLinearLayout f76957g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final ImageView f76958p;

    /* renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f76959v;

    /* renamed from: w, reason: collision with root package name */
    @NonNull
    public final ImageView f76960w;

    /* renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f76961x;

    /* renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextView f76962y;

    /* renamed from: z, reason: collision with root package name */
    @NonNull
    public final TextView f76963z;

    protected H71xxActivityUnBindSensorBinding(Object obj, View view, int i2, RelativeLayout relativeLayout, TextView textView, ImageView imageView, PercentLinearLayout percentLinearLayout, ImageView imageView2, TextView textView2, ImageView imageView3, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i2);
        this.f76955c = relativeLayout;
        this.f76956d = textView;
        this.f = imageView;
        this.f76957g = percentLinearLayout;
        this.f76958p = imageView2;
        this.f76959v = textView2;
        this.f76960w = imageView3;
        this.f76961x = textView3;
        this.f76962y = textView4;
        this.f76963z = textView5;
    }

    public static H71xxActivityUnBindSensorBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxActivityUnBindSensorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxActivityUnBindSensorBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxActivityUnBindSensorBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_activity_un_bind_sensor);
    }

    @NonNull
    @Deprecated
    public static H71xxActivityUnBindSensorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxActivityUnBindSensorBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_activity_un_bind_sensor, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxActivityUnBindSensorBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxActivityUnBindSensorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxActivityUnBindSensorBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_activity_un_bind_sensor, null, false, obj);
    }
}