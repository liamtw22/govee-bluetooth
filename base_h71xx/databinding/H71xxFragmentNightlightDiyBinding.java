package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.govee.base2light.view.MusicColorListView;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.view.ComponentSeekbarLayout;
import com.govee.base_h71xx.light71xx.view.DiyModeView;

/* loaded from: classes9.dex */
public abstract class H71xxFragmentNightlightDiyBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f77141c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final DiyModeView f77142d;

    @NonNull
    public final MusicColorListView f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final ComponentSeekbarLayout f77143g;

    protected H71xxFragmentNightlightDiyBinding(Object obj, View view, int i2, ConstraintLayout constraintLayout, DiyModeView diyModeView, MusicColorListView musicColorListView, ComponentSeekbarLayout componentSeekbarLayout) {
        super(obj, view, i2);
        this.f77141c = constraintLayout;
        this.f77142d = diyModeView;
        this.f = musicColorListView;
        this.f77143g = componentSeekbarLayout;
    }

    public static H71xxFragmentNightlightDiyBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxFragmentNightlightDiyBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxFragmentNightlightDiyBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxFragmentNightlightDiyBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_fragment_nightlight_diy);
    }

    @NonNull
    @Deprecated
    public static H71xxFragmentNightlightDiyBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxFragmentNightlightDiyBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_fragment_nightlight_diy, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxFragmentNightlightDiyBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxFragmentNightlightDiyBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxFragmentNightlightDiyBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_fragment_nightlight_diy, null, false, obj);
    }
}