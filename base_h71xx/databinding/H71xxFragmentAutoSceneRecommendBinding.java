package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public abstract class H71xxFragmentAutoSceneRecommendBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final Group f77113c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f77114d;

    @NonNull
    public final ImageView f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final NestedScrollView f77115g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f77116p;

    /* renamed from: v, reason: collision with root package name */
    @NonNull
    public final TabLayout f77117v;

    /* renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f77118w;

    /* renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f77119x;

    /* renamed from: y, reason: collision with root package name */
    @NonNull
    public final ViewPager2 f77120y;

    protected H71xxFragmentAutoSceneRecommendBinding(Object obj, View view, int i2, Group group, ImageView imageView, ImageView imageView2, NestedScrollView nestedScrollView, ConstraintLayout constraintLayout, TabLayout tabLayout, TextView textView, TextView textView2, ViewPager2 viewPager2) {
        super(obj, view, i2);
        this.f77113c = group;
        this.f77114d = imageView;
        this.f = imageView2;
        this.f77115g = nestedScrollView;
        this.f77116p = constraintLayout;
        this.f77117v = tabLayout;
        this.f77118w = textView;
        this.f77119x = textView2;
        this.f77120y = viewPager2;
    }

    public static H71xxFragmentAutoSceneRecommendBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxFragmentAutoSceneRecommendBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxFragmentAutoSceneRecommendBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxFragmentAutoSceneRecommendBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_fragment_auto_scene_recommend);
    }

    @NonNull
    @Deprecated
    public static H71xxFragmentAutoSceneRecommendBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxFragmentAutoSceneRecommendBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_fragment_auto_scene_recommend, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxFragmentAutoSceneRecommendBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxFragmentAutoSceneRecommendBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxFragmentAutoSceneRecommendBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_fragment_auto_scene_recommend, null, false, obj);
    }
}