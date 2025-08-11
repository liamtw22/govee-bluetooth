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

/* loaded from: classes9.dex */
public abstract class H71xxLayoutSettingWashRemindBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f77301c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f77302d;

    @NonNull
    public final ImageView f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f77303g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f77304p;

    protected H71xxLayoutSettingWashRemindBinding(Object obj, View view, int i2, ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2) {
        super(obj, view, i2);
        this.f77301c = constraintLayout;
        this.f77302d = imageView;
        this.f = imageView2;
        this.f77303g = textView;
        this.f77304p = textView2;
    }

    public static H71xxLayoutSettingWashRemindBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxLayoutSettingWashRemindBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxLayoutSettingWashRemindBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxLayoutSettingWashRemindBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_layout_setting_wash_remind);
    }

    @NonNull
    @Deprecated
    public static H71xxLayoutSettingWashRemindBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxLayoutSettingWashRemindBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_layout_setting_wash_remind, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxLayoutSettingWashRemindBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxLayoutSettingWashRemindBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxLayoutSettingWashRemindBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_layout_setting_wash_remind, null, false, obj);
    }
}