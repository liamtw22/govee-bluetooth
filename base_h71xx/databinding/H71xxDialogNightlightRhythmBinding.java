package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public abstract class H71xxDialogNightlightRhythmBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final View f77076c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f77077d;

    @NonNull
    public final FrameLayout f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f77078g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f77079p;

    protected H71xxDialogNightlightRhythmBinding(Object obj, View view, int i2, View view2, ConstraintLayout constraintLayout, FrameLayout frameLayout, ImageView imageView, TextView textView) {
        super(obj, view, i2);
        this.f77076c = view2;
        this.f77077d = constraintLayout;
        this.f = frameLayout;
        this.f77078g = imageView;
        this.f77079p = textView;
    }

    public static H71xxDialogNightlightRhythmBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxDialogNightlightRhythmBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxDialogNightlightRhythmBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxDialogNightlightRhythmBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_dialog_nightlight_rhythm);
    }

    @NonNull
    @Deprecated
    public static H71xxDialogNightlightRhythmBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxDialogNightlightRhythmBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_dialog_nightlight_rhythm, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxDialogNightlightRhythmBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxDialogNightlightRhythmBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxDialogNightlightRhythmBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_dialog_nightlight_rhythm, null, false, obj);
    }
}