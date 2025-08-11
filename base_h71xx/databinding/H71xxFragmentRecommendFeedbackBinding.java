package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public abstract class H71xxFragmentRecommendFeedbackBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f77154c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f77155d;

    @NonNull
    public final ImageView f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f77156g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final ImageView f77157p;

    /* renamed from: v, reason: collision with root package name */
    @NonNull
    public final ImageView f77158v;

    /* renamed from: w, reason: collision with root package name */
    @NonNull
    public final EditText f77159w;

    /* renamed from: x, reason: collision with root package name */
    @NonNull
    public final NestedScrollView f77160x;

    /* renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextView f77161y;

    protected H71xxFragmentRecommendFeedbackBinding(Object obj, View view, int i2, ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, EditText editText, NestedScrollView nestedScrollView, TextView textView) {
        super(obj, view, i2);
        this.f77154c = constraintLayout;
        this.f77155d = imageView;
        this.f = imageView2;
        this.f77156g = imageView3;
        this.f77157p = imageView4;
        this.f77158v = imageView5;
        this.f77159w = editText;
        this.f77160x = nestedScrollView;
        this.f77161y = textView;
    }

    public static H71xxFragmentRecommendFeedbackBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxFragmentRecommendFeedbackBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxFragmentRecommendFeedbackBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxFragmentRecommendFeedbackBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_fragment_recommend_feedback);
    }

    @NonNull
    @Deprecated
    public static H71xxFragmentRecommendFeedbackBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxFragmentRecommendFeedbackBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_fragment_recommend_feedback, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxFragmentRecommendFeedbackBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxFragmentRecommendFeedbackBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxFragmentRecommendFeedbackBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_fragment_recommend_feedback, null, false, obj);
    }
}