package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public abstract class H71xxFragmentNightlightSceneBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final RecyclerView f77151c;

    protected H71xxFragmentNightlightSceneBinding(Object obj, View view, int i2, RecyclerView recyclerView) {
        super(obj, view, i2);
        this.f77151c = recyclerView;
    }

    public static H71xxFragmentNightlightSceneBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxFragmentNightlightSceneBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxFragmentNightlightSceneBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxFragmentNightlightSceneBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_fragment_nightlight_scene);
    }

    @NonNull
    @Deprecated
    public static H71xxFragmentNightlightSceneBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxFragmentNightlightSceneBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_fragment_nightlight_scene, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxFragmentNightlightSceneBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxFragmentNightlightSceneBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxFragmentNightlightSceneBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_fragment_nightlight_scene, null, false, obj);
    }
}