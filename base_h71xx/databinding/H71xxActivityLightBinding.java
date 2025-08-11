package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.govee.base2light.pact.newdetail.view.ViewBrightness;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.light71xx.delegate.widget.LightModeView;

/* loaded from: classes9.dex */
public abstract class H71xxActivityLightBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f76937c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final FrameLayout f76938d;

    @NonNull
    public final View f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f76939g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final LightModeView f76940p;

    /* renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f76941v;

    /* renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f76942w;

    /* renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f76943x;

    /* renamed from: y, reason: collision with root package name */
    @NonNull
    public final ViewBrightness f76944y;

    protected H71xxActivityLightBinding(Object obj, View view, int i2, ConstraintLayout constraintLayout, FrameLayout frameLayout, View view2, ImageView imageView, LightModeView lightModeView, TextView textView, TextView textView2, TextView textView3, ViewBrightness viewBrightness) {
        super(obj, view, i2);
        this.f76937c = constraintLayout;
        this.f76938d = frameLayout;
        this.f = view2;
        this.f76939g = imageView;
        this.f76940p = lightModeView;
        this.f76941v = textView;
        this.f76942w = textView2;
        this.f76943x = textView3;
        this.f76944y = viewBrightness;
    }

    public static H71xxActivityLightBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxActivityLightBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxActivityLightBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxActivityLightBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_activity_light);
    }

    @NonNull
    @Deprecated
    public static H71xxActivityLightBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxActivityLightBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_activity_light, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxActivityLightBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxActivityLightBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxActivityLightBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_activity_light, null, false, obj);
    }
}