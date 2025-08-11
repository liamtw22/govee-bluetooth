package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public abstract class H71xxFragmentNightlightRhythmBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f77147c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final ScrollView f77148d;

    protected H71xxFragmentNightlightRhythmBinding(Object obj, View view, int i2, ConstraintLayout constraintLayout, ScrollView scrollView) {
        super(obj, view, i2);
        this.f77147c = constraintLayout;
        this.f77148d = scrollView;
    }

    public static H71xxFragmentNightlightRhythmBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxFragmentNightlightRhythmBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxFragmentNightlightRhythmBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxFragmentNightlightRhythmBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_fragment_nightlight_rhythm);
    }

    @NonNull
    @Deprecated
    public static H71xxFragmentNightlightRhythmBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxFragmentNightlightRhythmBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_fragment_nightlight_rhythm, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxFragmentNightlightRhythmBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxFragmentNightlightRhythmBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxFragmentNightlightRhythmBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_fragment_nightlight_rhythm, null, false, obj);
    }
}