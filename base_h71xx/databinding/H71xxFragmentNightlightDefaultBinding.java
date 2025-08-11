package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public abstract class H71xxFragmentNightlightDefaultBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f77129c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final RecyclerView f77130d;

    @NonNull
    public final TextView f;

    protected H71xxFragmentNightlightDefaultBinding(Object obj, View view, int i2, ConstraintLayout constraintLayout, RecyclerView recyclerView, TextView textView) {
        super(obj, view, i2);
        this.f77129c = constraintLayout;
        this.f77130d = recyclerView;
        this.f = textView;
    }

    public static H71xxFragmentNightlightDefaultBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxFragmentNightlightDefaultBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxFragmentNightlightDefaultBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxFragmentNightlightDefaultBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_fragment_nightlight_default);
    }

    @NonNull
    @Deprecated
    public static H71xxFragmentNightlightDefaultBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxFragmentNightlightDefaultBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_fragment_nightlight_default, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxFragmentNightlightDefaultBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxFragmentNightlightDefaultBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxFragmentNightlightDefaultBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_fragment_nightlight_default, null, false, obj);
    }
}