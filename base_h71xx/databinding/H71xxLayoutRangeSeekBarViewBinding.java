package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.view.H71xxRangeSeekBar;

/* loaded from: classes9.dex */
public abstract class H71xxLayoutRangeSeekBarViewBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f77284c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f77285d;

    @NonNull
    public final H71xxRangeSeekBar f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f77286g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f77287p;

    protected H71xxLayoutRangeSeekBarViewBinding(Object obj, View view, int i2, ImageView imageView, ImageView imageView2, H71xxRangeSeekBar h71xxRangeSeekBar, TextView textView, TextView textView2) {
        super(obj, view, i2);
        this.f77284c = imageView;
        this.f77285d = imageView2;
        this.f = h71xxRangeSeekBar;
        this.f77286g = textView;
        this.f77287p = textView2;
    }

    public static H71xxLayoutRangeSeekBarViewBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxLayoutRangeSeekBarViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxLayoutRangeSeekBarViewBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxLayoutRangeSeekBarViewBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_layout_range_seek_bar_view);
    }

    @NonNull
    @Deprecated
    public static H71xxLayoutRangeSeekBarViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxLayoutRangeSeekBarViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_layout_range_seek_bar_view, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxLayoutRangeSeekBarViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxLayoutRangeSeekBarViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxLayoutRangeSeekBarViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_layout_range_seek_bar_view, null, false, obj);
    }
}