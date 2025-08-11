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
import com.govee.base_h71xx.R;
import com.govee.ui.component.View4NetStatus;

/* loaded from: classes9.dex */
public abstract class AcSharedSettingBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f76900c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f76901d;

    @NonNull
    public final ConstraintLayout f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final View4NetStatus f76902g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f76903p;

    /* renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f76904v;

    protected AcSharedSettingBinding(Object obj, View view, int i2, ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, View4NetStatus view4NetStatus, TextView textView, TextView textView2) {
        super(obj, view, i2);
        this.f76900c = constraintLayout;
        this.f76901d = imageView;
        this.f = constraintLayout2;
        this.f76902g = view4NetStatus;
        this.f76903p = textView;
        this.f76904v = textView2;
    }

    public static AcSharedSettingBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static AcSharedSettingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static AcSharedSettingBinding bind(@NonNull View view, @Nullable Object obj) {
        return (AcSharedSettingBinding) ViewDataBinding.bind(obj, view, R.layout.ac_shared_setting);
    }

    @NonNull
    @Deprecated
    public static AcSharedSettingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (AcSharedSettingBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ac_shared_setting, viewGroup, z2, obj);
    }

    @NonNull
    public static AcSharedSettingBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static AcSharedSettingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (AcSharedSettingBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ac_shared_setting, null, false, obj);
    }
}