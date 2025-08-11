package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public abstract class H71xxLayoutFoldNotifyBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f77255c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final RecyclerView f77256d;

    @NonNull
    public final LinearLayout f;

    protected H71xxLayoutFoldNotifyBinding(Object obj, View view, int i2, ImageView imageView, RecyclerView recyclerView, LinearLayout linearLayout) {
        super(obj, view, i2);
        this.f77255c = imageView;
        this.f77256d = recyclerView;
        this.f = linearLayout;
    }

    public static H71xxLayoutFoldNotifyBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxLayoutFoldNotifyBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxLayoutFoldNotifyBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxLayoutFoldNotifyBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_layout_fold_notify);
    }

    @NonNull
    @Deprecated
    public static H71xxLayoutFoldNotifyBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxLayoutFoldNotifyBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_layout_fold_notify, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxLayoutFoldNotifyBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxLayoutFoldNotifyBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxLayoutFoldNotifyBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_layout_fold_notify, null, false, obj);
    }
}