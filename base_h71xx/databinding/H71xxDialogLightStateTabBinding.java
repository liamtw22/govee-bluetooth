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
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.angcyo.tablayout.DslTabLayout;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public abstract class H71xxDialogLightStateTabBinding extends ViewDataBinding {

    @NonNull
    public final TextView A;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final FrameLayout f77061c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final Group f77062d;

    @NonNull
    public final ImageView f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f77063g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final DslTabLayout f77064p;

    /* renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f77065v;

    /* renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f77066w;

    /* renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f77067x;

    /* renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextView f77068y;

    /* renamed from: z, reason: collision with root package name */
    @NonNull
    public final TextView f77069z;

    protected H71xxDialogLightStateTabBinding(Object obj, View view, int i2, FrameLayout frameLayout, Group group, ImageView imageView, ConstraintLayout constraintLayout, DslTabLayout dslTabLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        super(obj, view, i2);
        this.f77061c = frameLayout;
        this.f77062d = group;
        this.f = imageView;
        this.f77063g = constraintLayout;
        this.f77064p = dslTabLayout;
        this.f77065v = textView;
        this.f77066w = textView2;
        this.f77067x = textView3;
        this.f77068y = textView4;
        this.f77069z = textView5;
        this.A = textView6;
    }

    public static H71xxDialogLightStateTabBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxDialogLightStateTabBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxDialogLightStateTabBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxDialogLightStateTabBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_dialog_light_state_tab);
    }

    @NonNull
    @Deprecated
    public static H71xxDialogLightStateTabBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxDialogLightStateTabBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_dialog_light_state_tab, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxDialogLightStateTabBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxDialogLightStateTabBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxDialogLightStateTabBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_dialog_light_state_tab, null, false, obj);
    }
}