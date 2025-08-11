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
public abstract class H71xxItemLightSceneBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f77193c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f77194d;

    protected H71xxItemLightSceneBinding(Object obj, View view, int i2, ImageView imageView, TextView textView) {
        super(obj, view, i2);
        this.f77193c = imageView;
        this.f77194d = textView;
    }

    public static H71xxItemLightSceneBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxItemLightSceneBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxItemLightSceneBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxItemLightSceneBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_item_light_scene);
    }

    @NonNull
    @Deprecated
    public static H71xxItemLightSceneBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxItemLightSceneBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_item_light_scene, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxItemLightSceneBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxItemLightSceneBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxItemLightSceneBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_item_light_scene, null, false, obj);
    }
}