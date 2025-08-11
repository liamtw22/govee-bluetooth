package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public abstract class H71xxLayoutSetTimerModeBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f77296c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f77297d;

    @NonNull
    public final RecyclerView f;

    protected H71xxLayoutSetTimerModeBinding(Object obj, View view, int i2, RelativeLayout relativeLayout, TextView textView, RecyclerView recyclerView) {
        super(obj, view, i2);
        this.f77296c = relativeLayout;
        this.f77297d = textView;
        this.f = recyclerView;
    }

    public static H71xxLayoutSetTimerModeBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxLayoutSetTimerModeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxLayoutSetTimerModeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxLayoutSetTimerModeBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_layout_set_timer_mode);
    }

    @NonNull
    @Deprecated
    public static H71xxLayoutSetTimerModeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxLayoutSetTimerModeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_layout_set_timer_mode, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxLayoutSetTimerModeBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxLayoutSetTimerModeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxLayoutSetTimerModeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_layout_set_timer_mode, null, false, obj);
    }
}