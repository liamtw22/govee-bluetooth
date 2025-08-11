package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public abstract class H71xxDelegateSceneModeBinding extends ViewDataBinding {

    @NonNull
    public final TextView A;

    @NonNull
    public final ViewPager2 B;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f77034c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f77035d;

    @NonNull
    public final NestedScrollView f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final NestedScrollView f77036g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final ImageView f77037p;

    /* renamed from: v, reason: collision with root package name */
    @NonNull
    public final ImageView f77038v;

    /* renamed from: w, reason: collision with root package name */
    @NonNull
    public final ProgressBar f77039w;

    /* renamed from: x, reason: collision with root package name */
    @NonNull
    public final RecyclerView f77040x;

    /* renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextView f77041y;

    /* renamed from: z, reason: collision with root package name */
    @NonNull
    public final TextView f77042z;

    protected H71xxDelegateSceneModeBinding(Object obj, View view, int i2, TextView textView, ConstraintLayout constraintLayout, NestedScrollView nestedScrollView, NestedScrollView nestedScrollView2, ImageView imageView, ImageView imageView2, ProgressBar progressBar, RecyclerView recyclerView, TextView textView2, TextView textView3, TextView textView4, ViewPager2 viewPager2) {
        super(obj, view, i2);
        this.f77034c = textView;
        this.f77035d = constraintLayout;
        this.f = nestedScrollView;
        this.f77036g = nestedScrollView2;
        this.f77037p = imageView;
        this.f77038v = imageView2;
        this.f77039w = progressBar;
        this.f77040x = recyclerView;
        this.f77041y = textView2;
        this.f77042z = textView3;
        this.A = textView4;
        this.B = viewPager2;
    }

    public static H71xxDelegateSceneModeBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxDelegateSceneModeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxDelegateSceneModeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxDelegateSceneModeBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_delegate_scene_mode);
    }

    @NonNull
    @Deprecated
    public static H71xxDelegateSceneModeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxDelegateSceneModeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_delegate_scene_mode, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxDelegateSceneModeBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxDelegateSceneModeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxDelegateSceneModeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_delegate_scene_mode, null, false, obj);
    }
}