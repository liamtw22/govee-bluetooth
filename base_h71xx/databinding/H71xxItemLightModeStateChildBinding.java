package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public abstract class H71xxItemLightModeStateChildBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f77186c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f77187d;

    @NonNull
    public final LinearLayout f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f77188g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f77189p;

    protected H71xxItemLightModeStateChildBinding(Object obj, View view, int i2, ImageView imageView, LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2) {
        super(obj, view, i2);
        this.f77186c = imageView;
        this.f77187d = linearLayout;
        this.f = linearLayout2;
        this.f77188g = textView;
        this.f77189p = textView2;
    }

    public static H71xxItemLightModeStateChildBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxItemLightModeStateChildBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxItemLightModeStateChildBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxItemLightModeStateChildBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_item_light_mode_state_child);
    }

    @NonNull
    @Deprecated
    public static H71xxItemLightModeStateChildBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxItemLightModeStateChildBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_item_light_mode_state_child, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxItemLightModeStateChildBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxItemLightModeStateChildBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxItemLightModeStateChildBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_item_light_mode_state_child, null, false, obj);
    }
}