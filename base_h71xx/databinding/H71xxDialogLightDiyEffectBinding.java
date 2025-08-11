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
import androidx.recyclerview.widget.RecyclerView;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public abstract class H71xxDialogLightDiyEffectBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f77054c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final RecyclerView f77055d;

    @NonNull
    public final ImageView f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f77056g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f77057p;

    protected H71xxDialogLightDiyEffectBinding(Object obj, View view, int i2, ConstraintLayout constraintLayout, RecyclerView recyclerView, ImageView imageView, TextView textView, TextView textView2) {
        super(obj, view, i2);
        this.f77054c = constraintLayout;
        this.f77055d = recyclerView;
        this.f = imageView;
        this.f77056g = textView;
        this.f77057p = textView2;
    }

    public static H71xxDialogLightDiyEffectBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxDialogLightDiyEffectBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxDialogLightDiyEffectBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxDialogLightDiyEffectBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_dialog_light_diy_effect);
    }

    @NonNull
    @Deprecated
    public static H71xxDialogLightDiyEffectBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxDialogLightDiyEffectBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_dialog_light_diy_effect, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxDialogLightDiyEffectBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxDialogLightDiyEffectBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxDialogLightDiyEffectBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_dialog_light_diy_effect, null, false, obj);
    }
}