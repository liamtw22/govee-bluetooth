package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.govee.base2home.main.about.SpanTextView;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public abstract class H71xxComponentBindAirqualityBinding extends ViewDataBinding {

    @NonNull
    public final TextView A;

    @NonNull
    public final SpanTextView B;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f76991c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f76992d;

    @NonNull
    public final ConstraintLayout f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f76993g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f76994p;

    /* renamed from: v, reason: collision with root package name */
    @NonNull
    public final ImageView f76995v;

    /* renamed from: w, reason: collision with root package name */
    @NonNull
    public final ImageView f76996w;

    /* renamed from: x, reason: collision with root package name */
    @NonNull
    public final ImageView f76997x;

    /* renamed from: y, reason: collision with root package name */
    @NonNull
    public final ProgressBar f76998y;

    /* renamed from: z, reason: collision with root package name */
    @NonNull
    public final SpanTextView f76999z;

    protected H71xxComponentBindAirqualityBinding(Object obj, View view, int i2, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, ImageView imageView, ImageView imageView2, ImageView imageView3, ProgressBar progressBar, SpanTextView spanTextView, TextView textView, SpanTextView spanTextView2) {
        super(obj, view, i2);
        this.f76991c = constraintLayout;
        this.f76992d = constraintLayout2;
        this.f = constraintLayout3;
        this.f76993g = constraintLayout4;
        this.f76994p = constraintLayout5;
        this.f76995v = imageView;
        this.f76996w = imageView2;
        this.f76997x = imageView3;
        this.f76998y = progressBar;
        this.f76999z = spanTextView;
        this.A = textView;
        this.B = spanTextView2;
    }

    public static H71xxComponentBindAirqualityBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxComponentBindAirqualityBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxComponentBindAirqualityBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxComponentBindAirqualityBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_component_bind_airquality);
    }

    @NonNull
    @Deprecated
    public static H71xxComponentBindAirqualityBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxComponentBindAirqualityBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_component_bind_airquality, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxComponentBindAirqualityBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxComponentBindAirqualityBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxComponentBindAirqualityBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_component_bind_airquality, null, false, obj);
    }
}