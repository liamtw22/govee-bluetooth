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
public abstract class H71xxDialogHalfScreenBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f77048c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final FrameLayout f77049d;

    @NonNull
    public final ImageView f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f77050g;

    protected H71xxDialogHalfScreenBinding(Object obj, View view, int i2, ConstraintLayout constraintLayout, FrameLayout frameLayout, ImageView imageView, TextView textView) {
        super(obj, view, i2);
        this.f77048c = constraintLayout;
        this.f77049d = frameLayout;
        this.f = imageView;
        this.f77050g = textView;
    }

    public static H71xxDialogHalfScreenBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxDialogHalfScreenBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxDialogHalfScreenBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxDialogHalfScreenBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_dialog_half_screen);
    }

    @NonNull
    @Deprecated
    public static H71xxDialogHalfScreenBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxDialogHalfScreenBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_dialog_half_screen, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxDialogHalfScreenBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxDialogHalfScreenBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxDialogHalfScreenBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_dialog_half_screen, null, false, obj);
    }
}