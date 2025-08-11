package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.legacy.widget.Space;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public abstract class H71xxAcPreGuide4SingleBtnBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f76908c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f76909d;

    @NonNull
    public final ImageView f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f76910g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final Space f76911p;

    /* renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f76912v;

    /* renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f76913w;

    protected H71xxAcPreGuide4SingleBtnBinding(Object obj, View view, int i2, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, ImageView imageView2, Space space, TextView textView, TextView textView2) {
        super(obj, view, i2);
        this.f76908c = constraintLayout;
        this.f76909d = constraintLayout2;
        this.f = imageView;
        this.f76910g = imageView2;
        this.f76911p = space;
        this.f76912v = textView;
        this.f76913w = textView2;
    }

    public static H71xxAcPreGuide4SingleBtnBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxAcPreGuide4SingleBtnBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxAcPreGuide4SingleBtnBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxAcPreGuide4SingleBtnBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_ac_pre_guide_4_single_btn);
    }

    @NonNull
    @Deprecated
    public static H71xxAcPreGuide4SingleBtnBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxAcPreGuide4SingleBtnBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_ac_pre_guide_4_single_btn, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxAcPreGuide4SingleBtnBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxAcPreGuide4SingleBtnBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxAcPreGuide4SingleBtnBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_ac_pre_guide_4_single_btn, null, false, obj);
    }
}