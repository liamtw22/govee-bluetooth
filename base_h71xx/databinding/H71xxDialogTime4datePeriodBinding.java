package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.aigestudio.wheelpicker.WheelPicker;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public abstract class H71xxDialogTime4datePeriodBinding extends ViewDataBinding {

    @NonNull
    public final TextView A;

    @NonNull
    public final TextView B;

    @NonNull
    public final TextView G;

    @NonNull
    public final TextView H;

    @NonNull
    public final TextView L;

    @NonNull
    public final TextView M;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f77091c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f77092d;

    @NonNull
    public final TextView f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f77093g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f77094p;

    /* renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f77095v;

    /* renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f77096w;

    /* renamed from: x, reason: collision with root package name */
    @NonNull
    public final WheelPicker f77097x;

    /* renamed from: y, reason: collision with root package name */
    @NonNull
    public final WheelPicker f77098y;

    /* renamed from: z, reason: collision with root package name */
    @NonNull
    public final WheelPicker f77099z;

    protected H71xxDialogTime4datePeriodBinding(Object obj, View view, int i2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, WheelPicker wheelPicker, WheelPicker wheelPicker2, WheelPicker wheelPicker3, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13) {
        super(obj, view, i2);
        this.f77091c = textView;
        this.f77092d = textView2;
        this.f = textView3;
        this.f77093g = textView4;
        this.f77094p = textView5;
        this.f77095v = textView6;
        this.f77096w = textView7;
        this.f77097x = wheelPicker;
        this.f77098y = wheelPicker2;
        this.f77099z = wheelPicker3;
        this.A = textView8;
        this.B = textView9;
        this.G = textView10;
        this.H = textView11;
        this.L = textView12;
        this.M = textView13;
    }

    public static H71xxDialogTime4datePeriodBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxDialogTime4datePeriodBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxDialogTime4datePeriodBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxDialogTime4datePeriodBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_dialog_time4date_period);
    }

    @NonNull
    @Deprecated
    public static H71xxDialogTime4datePeriodBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxDialogTime4datePeriodBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_dialog_time4date_period, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxDialogTime4datePeriodBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxDialogTime4datePeriodBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxDialogTime4datePeriodBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_dialog_time4date_period, null, false, obj);
    }
}