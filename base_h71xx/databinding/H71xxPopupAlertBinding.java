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

/* loaded from: classes9.dex */
public abstract class H71xxPopupAlertBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final View f77348c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f77349d;

    @NonNull
    public final TextView f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f77350g;

    protected H71xxPopupAlertBinding(Object obj, View view, int i2, View view2, ImageView imageView, TextView textView, TextView textView2) {
        super(obj, view, i2);
        this.f77348c = view2;
        this.f77349d = imageView;
        this.f = textView;
        this.f77350g = textView2;
    }

    public static H71xxPopupAlertBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxPopupAlertBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxPopupAlertBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxPopupAlertBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_popup_alert);
    }

    @NonNull
    @Deprecated
    public static H71xxPopupAlertBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxPopupAlertBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_popup_alert, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxPopupAlertBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxPopupAlertBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxPopupAlertBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_popup_alert, null, false, obj);
    }
}