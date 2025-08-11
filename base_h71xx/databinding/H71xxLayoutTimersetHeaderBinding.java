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
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public abstract class H71xxLayoutTimersetHeaderBinding extends ViewDataBinding {

    @NonNull
    public final TextView A;

    @NonNull
    public final ImageView B;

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

    @NonNull
    public final TextView R;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final Flow f77330c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final View f77331d;

    @NonNull
    public final ConstraintLayout f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f77332g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final LinearLayout f77333p;

    /* renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f77334v;

    /* renamed from: w, reason: collision with root package name */
    @NonNull
    public final LinearLayout f77335w;

    /* renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f77336x;

    /* renamed from: y, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f77337y;

    /* renamed from: z, reason: collision with root package name */
    @NonNull
    public final ImageView f77338z;

    protected H71xxLayoutTimersetHeaderBinding(Object obj, View view, int i2, Flow flow, View view2, ConstraintLayout constraintLayout, TextView textView, LinearLayout linearLayout, TextView textView2, LinearLayout linearLayout2, TextView textView3, RelativeLayout relativeLayout, ImageView imageView, TextView textView4, ImageView imageView2, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12) {
        super(obj, view, i2);
        this.f77330c = flow;
        this.f77331d = view2;
        this.f = constraintLayout;
        this.f77332g = textView;
        this.f77333p = linearLayout;
        this.f77334v = textView2;
        this.f77335w = linearLayout2;
        this.f77336x = textView3;
        this.f77337y = relativeLayout;
        this.f77338z = imageView;
        this.A = textView4;
        this.B = imageView2;
        this.G = textView5;
        this.H = textView6;
        this.L = textView7;
        this.M = textView8;
        this.N = textView9;
        this.P = textView10;
        this.Q = textView11;
        this.R = textView12;
    }

    public static H71xxLayoutTimersetHeaderBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxLayoutTimersetHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxLayoutTimersetHeaderBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxLayoutTimersetHeaderBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_layout_timerset_header);
    }

    @NonNull
    @Deprecated
    public static H71xxLayoutTimersetHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxLayoutTimersetHeaderBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_layout_timerset_header, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxLayoutTimersetHeaderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxLayoutTimersetHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxLayoutTimersetHeaderBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_layout_timerset_header, null, false, obj);
    }
}