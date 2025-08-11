package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.view.H71xxToolBar;
import com.zhy.android.percent.support.PercentRelativeLayout;

/* loaded from: classes9.dex */
public abstract class H71xxActivityAbsPactAdjustBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f76917c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final PercentRelativeLayout f76918d;

    @NonNull
    public final NestedScrollView f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final H71xxToolBar f76919g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final ImageView f76920p;

    /* renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f76921v;

    /* renamed from: w, reason: collision with root package name */
    @NonNull
    public final ImageView f76922w;

    protected H71xxActivityAbsPactAdjustBinding(Object obj, View view, int i2, ConstraintLayout constraintLayout, PercentRelativeLayout percentRelativeLayout, NestedScrollView nestedScrollView, H71xxToolBar h71xxToolBar, ImageView imageView, TextView textView, ImageView imageView2) {
        super(obj, view, i2);
        this.f76917c = constraintLayout;
        this.f76918d = percentRelativeLayout;
        this.f = nestedScrollView;
        this.f76919g = h71xxToolBar;
        this.f76920p = imageView;
        this.f76921v = textView;
        this.f76922w = imageView2;
    }

    public static H71xxActivityAbsPactAdjustBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxActivityAbsPactAdjustBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxActivityAbsPactAdjustBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxActivityAbsPactAdjustBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_activity_abs_pact_adjust);
    }

    @NonNull
    @Deprecated
    public static H71xxActivityAbsPactAdjustBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxActivityAbsPactAdjustBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_activity_abs_pact_adjust, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxActivityAbsPactAdjustBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxActivityAbsPactAdjustBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxActivityAbsPactAdjustBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_activity_abs_pact_adjust, null, false, obj);
    }
}