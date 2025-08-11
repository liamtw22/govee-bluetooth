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
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.sku_base.adjust.component.bean.TimerInfoV2;

/* loaded from: classes9.dex */
public abstract class H71xxLayoutTimersetHeaderV2Binding extends ViewDataBinding {

    @NonNull
    public final ImageView A;

    @NonNull
    public final TextView B;

    @NonNull
    public final TextView G;

    @NonNull
    public final TextView H;

    @NonNull
    public final TextView L;

    @NonNull
    public final TextView M;

    @NonNull
    public final TextView N;

    @NonNull
    public final TextView P;

    @NonNull
    public final TextView Q;

    @Bindable
    protected TimerInfoV2 R;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final View f77339c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f77340d;

    @NonNull
    public final TextView f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final LinearLayout f77341g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f77342p;

    /* renamed from: v, reason: collision with root package name */
    @NonNull
    public final LinearLayout f77343v;

    /* renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f77344w;

    /* renamed from: x, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f77345x;

    /* renamed from: y, reason: collision with root package name */
    @NonNull
    public final ImageView f77346y;

    /* renamed from: z, reason: collision with root package name */
    @NonNull
    public final TextView f77347z;

    protected H71xxLayoutTimersetHeaderV2Binding(Object obj, View view, int i2, View view2, RelativeLayout relativeLayout, TextView textView, LinearLayout linearLayout, TextView textView2, LinearLayout linearLayout2, TextView textView3, RelativeLayout relativeLayout2, ImageView imageView, TextView textView4, ImageView imageView2, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12) {
        super(obj, view, i2);
        this.f77339c = view2;
        this.f77340d = relativeLayout;
        this.f = textView;
        this.f77341g = linearLayout;
        this.f77342p = textView2;
        this.f77343v = linearLayout2;
        this.f77344w = textView3;
        this.f77345x = relativeLayout2;
        this.f77346y = imageView;
        this.f77347z = textView4;
        this.A = imageView2;
        this.B = textView5;
        this.G = textView6;
        this.H = textView7;
        this.L = textView8;
        this.M = textView9;
        this.N = textView10;
        this.P = textView11;
        this.Q = textView12;
    }

    public static H71xxLayoutTimersetHeaderV2Binding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxLayoutTimersetHeaderV2Binding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public TimerInfoV2 h() {
        return this.R;
    }

    public abstract void j(@Nullable TimerInfoV2 timerInfoV2);

    @Deprecated
    public static H71xxLayoutTimersetHeaderV2Binding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxLayoutTimersetHeaderV2Binding) ViewDataBinding.bind(obj, view, R.layout.h71xx_layout_timerset_header_v2);
    }

    @NonNull
    @Deprecated
    public static H71xxLayoutTimersetHeaderV2Binding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxLayoutTimersetHeaderV2Binding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_layout_timerset_header_v2, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxLayoutTimersetHeaderV2Binding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxLayoutTimersetHeaderV2Binding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxLayoutTimersetHeaderV2Binding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_layout_timerset_header_v2, null, false, obj);
    }
}