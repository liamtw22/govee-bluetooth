package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public abstract class H71xxItemAutoScenesBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f77163c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f77164d;

    @NonNull
    public final TextView f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f77165g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f77166p;

    /* renamed from: v, reason: collision with root package name */
    @NonNull
    public final View f77167v;

    protected H71xxItemAutoScenesBinding(Object obj, View view, int i2, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, TextView textView3, View view2) {
        super(obj, view, i2);
        this.f77163c = imageView;
        this.f77164d = imageView2;
        this.f = textView;
        this.f77165g = textView2;
        this.f77166p = textView3;
        this.f77167v = view2;
    }

    public static H71xxItemAutoScenesBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxItemAutoScenesBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxItemAutoScenesBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxItemAutoScenesBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_item_auto_scenes);
    }

    @NonNull
    @Deprecated
    public static H71xxItemAutoScenesBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxItemAutoScenesBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_item_auto_scenes, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxItemAutoScenesBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxItemAutoScenesBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxItemAutoScenesBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_item_auto_scenes, null, false, obj);
    }
}