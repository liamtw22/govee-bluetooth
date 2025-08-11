package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.govee.base_h71xx.R;
import com.govee.ui.component.SettingItemView;

/* loaded from: classes9.dex */
public abstract class H71xxLayoutShopAccessoryBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final SettingItemView f77317c;

    protected H71xxLayoutShopAccessoryBinding(Object obj, View view, int i2, SettingItemView settingItemView) {
        super(obj, view, i2);
        this.f77317c = settingItemView;
    }

    public static H71xxLayoutShopAccessoryBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxLayoutShopAccessoryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxLayoutShopAccessoryBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxLayoutShopAccessoryBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_layout_shop_accessory);
    }

    @NonNull
    @Deprecated
    public static H71xxLayoutShopAccessoryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxLayoutShopAccessoryBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_layout_shop_accessory, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxLayoutShopAccessoryBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxLayoutShopAccessoryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxLayoutShopAccessoryBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_layout_shop_accessory, null, false, obj);
    }
}