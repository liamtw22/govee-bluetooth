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
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public abstract class H71xxDialogNightlightDetailBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f77070c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final FrameLayout f77071d;

    @NonNull
    public final ImageView f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f77072g;

    protected H71xxDialogNightlightDetailBinding(Object obj, View view, int i2, ConstraintLayout constraintLayout, FrameLayout frameLayout, ImageView imageView, TextView textView) {
        super(obj, view, i2);
        this.f77070c = constraintLayout;
        this.f77071d = frameLayout;
        this.f = imageView;
        this.f77072g = textView;
    }

    public static H71xxDialogNightlightDetailBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxDialogNightlightDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxDialogNightlightDetailBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxDialogNightlightDetailBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_dialog_nightlight_detail);
    }

    @NonNull
    @Deprecated
    public static H71xxDialogNightlightDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxDialogNightlightDetailBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_dialog_nightlight_detail, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxDialogNightlightDetailBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxDialogNightlightDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxDialogNightlightDetailBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_dialog_nightlight_detail, null, false, obj);
    }
}