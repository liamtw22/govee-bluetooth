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
public abstract class H71xxLayoutBindSensorBinding extends ViewDataBinding {

    @NonNull
    public final ProgressBar A;

    @NonNull
    public final SpanTextView B;

    @NonNull
    public final TextView G;

    @NonNull
    public final SpanTextView H;

    @NonNull
    public final TextView L;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f77226c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f77227d;

    @NonNull
    public final ConstraintLayout f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f77228g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f77229p;

    /* renamed from: v, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f77230v;

    /* renamed from: w, reason: collision with root package name */
    @NonNull
    public final ImageView f77231w;

    /* renamed from: x, reason: collision with root package name */
    @NonNull
    public final ImageView f77232x;

    /* renamed from: y, reason: collision with root package name */
    @NonNull
    public final ImageView f77233y;

    /* renamed from: z, reason: collision with root package name */
    @NonNull
    public final ImageView f77234z;

    protected H71xxLayoutBindSensorBinding(Object obj, View view, int i2, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, ConstraintLayout constraintLayout6, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ProgressBar progressBar, SpanTextView spanTextView, TextView textView, SpanTextView spanTextView2, TextView textView2) {
        super(obj, view, i2);
        this.f77226c = constraintLayout;
        this.f77227d = constraintLayout2;
        this.f = constraintLayout3;
        this.f77228g = constraintLayout4;
        this.f77229p = constraintLayout5;
        this.f77230v = constraintLayout6;
        this.f77231w = imageView;
        this.f77232x = imageView2;
        this.f77233y = imageView3;
        this.f77234z = imageView4;
        this.A = progressBar;
        this.B = spanTextView;
        this.G = textView;
        this.H = spanTextView2;
        this.L = textView2;
    }

    public static H71xxLayoutBindSensorBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxLayoutBindSensorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxLayoutBindSensorBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxLayoutBindSensorBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_layout_bind_sensor);
    }

    @NonNull
    @Deprecated
    public static H71xxLayoutBindSensorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxLayoutBindSensorBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_layout_bind_sensor, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxLayoutBindSensorBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxLayoutBindSensorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxLayoutBindSensorBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_layout_bind_sensor, null, false, obj);
    }
}