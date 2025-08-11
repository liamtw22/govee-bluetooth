package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public abstract class H71xxItemRhythmModeBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f77207c;

    protected H71xxItemRhythmModeBinding(Object obj, View view, int i2, TextView textView) {
        super(obj, view, i2);
        this.f77207c = textView;
    }

    public static H71xxItemRhythmModeBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxItemRhythmModeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxItemRhythmModeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxItemRhythmModeBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_item_rhythm_mode);
    }

    @NonNull
    @Deprecated
    public static H71xxItemRhythmModeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxItemRhythmModeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_item_rhythm_mode, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxItemRhythmModeBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxItemRhythmModeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxItemRhythmModeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_item_rhythm_mode, null, false, obj);
    }
}