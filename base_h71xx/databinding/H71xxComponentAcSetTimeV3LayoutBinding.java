package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.view.TimerSetHeader;

/* loaded from: classes9.dex */
public abstract class H71xxComponentAcSetTimeV3LayoutBinding extends ViewDataBinding {

    @NonNull
    public final TextView A;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f76973c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f76974d;

    @NonNull
    public final TextView f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f76975g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final ImageView f76976p;

    /* renamed from: v, reason: collision with root package name */
    @NonNull
    public final ImageView f76977v;

    /* renamed from: w, reason: collision with root package name */
    @NonNull
    public final LinearLayout f76978w;

    /* renamed from: x, reason: collision with root package name */
    @NonNull
    public final TimerSetHeader f76979x;

    /* renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextView f76980y;

    /* renamed from: z, reason: collision with root package name */
    @NonNull
    public final TextView f76981z;

    protected H71xxComponentAcSetTimeV3LayoutBinding(Object obj, View view, int i2, RelativeLayout relativeLayout, TextView textView, TextView textView2, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout, TimerSetHeader timerSetHeader, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i2);
        this.f76973c = relativeLayout;
        this.f76974d = textView;
        this.f = textView2;
        this.f76975g = imageView;
        this.f76976p = imageView2;
        this.f76977v = imageView3;
        this.f76978w = linearLayout;
        this.f76979x = timerSetHeader;
        this.f76980y = textView3;
        this.f76981z = textView4;
        this.A = textView5;
    }

    public static H71xxComponentAcSetTimeV3LayoutBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxComponentAcSetTimeV3LayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxComponentAcSetTimeV3LayoutBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxComponentAcSetTimeV3LayoutBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_component_ac_set_time_v3_layout);
    }

    @NonNull
    @Deprecated
    public static H71xxComponentAcSetTimeV3LayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxComponentAcSetTimeV3LayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_component_ac_set_time_v3_layout, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxComponentAcSetTimeV3LayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxComponentAcSetTimeV3LayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxComponentAcSetTimeV3LayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_component_ac_set_time_v3_layout, null, false, obj);
    }
}