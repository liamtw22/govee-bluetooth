package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public abstract class H71xxLayoutLightModeViewBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final RecyclerView f77279c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f77280d;

    protected H71xxLayoutLightModeViewBinding(Object obj, View view, int i2, RecyclerView recyclerView, TextView textView) {
        super(obj, view, i2);
        this.f77279c = recyclerView;
        this.f77280d = textView;
    }

    public static H71xxLayoutLightModeViewBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxLayoutLightModeViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxLayoutLightModeViewBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxLayoutLightModeViewBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_layout_light_mode_view);
    }

    @NonNull
    @Deprecated
    public static H71xxLayoutLightModeViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxLayoutLightModeViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_layout_light_mode_view, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxLayoutLightModeViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxLayoutLightModeViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxLayoutLightModeViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_layout_light_mode_view, null, false, obj);
    }
}