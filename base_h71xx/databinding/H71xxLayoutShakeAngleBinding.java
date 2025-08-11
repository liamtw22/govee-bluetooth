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
import com.govee.base_h71xx.base.view.ProtractorView;

/* loaded from: classes9.dex */
public abstract class H71xxLayoutShakeAngleBinding extends ViewDataBinding {

    @NonNull
    public final View A;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final Group f77308c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f77309d;

    @NonNull
    public final ProtractorView f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f77310g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f77311p;

    /* renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f77312v;

    /* renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f77313w;

    /* renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f77314x;

    /* renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextView f77315y;

    /* renamed from: z, reason: collision with root package name */
    @NonNull
    public final TextView f77316z;

    protected H71xxLayoutShakeAngleBinding(Object obj, View view, int i2, Group group, ImageView imageView, ProtractorView protractorView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, View view2) {
        super(obj, view, i2);
        this.f77308c = group;
        this.f77309d = imageView;
        this.f = protractorView;
        this.f77310g = textView;
        this.f77311p = textView2;
        this.f77312v = textView3;
        this.f77313w = textView4;
        this.f77314x = textView5;
        this.f77315y = textView6;
        this.f77316z = textView7;
        this.A = view2;
    }

    public static H71xxLayoutShakeAngleBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxLayoutShakeAngleBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxLayoutShakeAngleBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxLayoutShakeAngleBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_layout_shake_angle);
    }

    @NonNull
    @Deprecated
    public static H71xxLayoutShakeAngleBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxLayoutShakeAngleBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_layout_shake_angle, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxLayoutShakeAngleBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxLayoutShakeAngleBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxLayoutShakeAngleBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_layout_shake_angle, null, false, obj);
    }
}