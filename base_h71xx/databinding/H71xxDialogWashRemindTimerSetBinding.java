package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import cn.carbswang.android.numberpickerview.library.NumberPickerView;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public abstract class H71xxDialogWashRemindTimerSetBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f77100c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f77101d;

    @NonNull
    public final NumberPickerView f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f77102g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f77103p;

    protected H71xxDialogWashRemindTimerSetBinding(Object obj, View view, int i2, TextView textView, TextView textView2, NumberPickerView numberPickerView, TextView textView3, TextView textView4) {
        super(obj, view, i2);
        this.f77100c = textView;
        this.f77101d = textView2;
        this.f = numberPickerView;
        this.f77102g = textView3;
        this.f77103p = textView4;
    }

    public static H71xxDialogWashRemindTimerSetBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxDialogWashRemindTimerSetBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxDialogWashRemindTimerSetBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxDialogWashRemindTimerSetBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_dialog_wash_remind_timer_set);
    }

    @NonNull
    @Deprecated
    public static H71xxDialogWashRemindTimerSetBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxDialogWashRemindTimerSetBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_dialog_wash_remind_timer_set, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxDialogWashRemindTimerSetBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxDialogWashRemindTimerSetBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxDialogWashRemindTimerSetBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_dialog_wash_remind_timer_set, null, false, obj);
    }
}