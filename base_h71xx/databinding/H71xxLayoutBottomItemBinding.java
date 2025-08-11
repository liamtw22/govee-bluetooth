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
public abstract class H71xxLayoutBottomItemBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f77235c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f77236d;

    @NonNull
    public final ImageView f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f77237g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final ImageView f77238p;

    /* renamed from: v, reason: collision with root package name */
    @NonNull
    public final ImageView f77239v;

    /* renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f77240w;

    /* renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f77241x;

    /* renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextView f77242y;

    protected H71xxLayoutBottomItemBinding(Object obj, View view, int i2, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i2);
        this.f77235c = constraintLayout;
        this.f77236d = constraintLayout2;
        this.f = imageView;
        this.f77237g = imageView2;
        this.f77238p = imageView3;
        this.f77239v = imageView4;
        this.f77240w = textView;
        this.f77241x = textView2;
        this.f77242y = textView3;
    }

    public static H71xxLayoutBottomItemBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxLayoutBottomItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxLayoutBottomItemBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxLayoutBottomItemBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_layout_bottom_item);
    }

    @NonNull
    @Deprecated
    public static H71xxLayoutBottomItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxLayoutBottomItemBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_layout_bottom_item, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxLayoutBottomItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxLayoutBottomItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxLayoutBottomItemBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_layout_bottom_item, null, false, obj);
    }
}