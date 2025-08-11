package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public abstract class H71xxFragmentAutoSceneListBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f77108c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final RecyclerView f77109d;

    @NonNull
    public final TextView f;

    protected H71xxFragmentAutoSceneListBinding(Object obj, View view, int i2, ConstraintLayout constraintLayout, RecyclerView recyclerView, TextView textView) {
        super(obj, view, i2);
        this.f77108c = constraintLayout;
        this.f77109d = recyclerView;
        this.f = textView;
    }

    public static H71xxFragmentAutoSceneListBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxFragmentAutoSceneListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxFragmentAutoSceneListBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxFragmentAutoSceneListBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_fragment_auto_scene_list);
    }

    @NonNull
    @Deprecated
    public static H71xxFragmentAutoSceneListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxFragmentAutoSceneListBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_fragment_auto_scene_list, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxFragmentAutoSceneListBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxFragmentAutoSceneListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxFragmentAutoSceneListBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_fragment_auto_scene_list, null, false, obj);
    }
}