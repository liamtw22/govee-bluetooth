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
public abstract class H71xxItemRhythmGearBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f77204c;

    protected H71xxItemRhythmGearBinding(Object obj, View view, int i2, TextView textView) {
        super(obj, view, i2);
        this.f77204c = textView;
    }

    public static H71xxItemRhythmGearBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxItemRhythmGearBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxItemRhythmGearBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxItemRhythmGearBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_item_rhythm_gear);
    }

    @NonNull
    @Deprecated
    public static H71xxItemRhythmGearBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxItemRhythmGearBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_item_rhythm_gear, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxItemRhythmGearBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxItemRhythmGearBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxItemRhythmGearBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_item_rhythm_gear, null, false, obj);
    }
}