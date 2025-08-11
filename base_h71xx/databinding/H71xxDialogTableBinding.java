package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public abstract class H71xxDialogTableBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f77083c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f77084d;

    @NonNull
    public final FrameLayout f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final RecyclerView f77085g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f77086p;

    protected H71xxDialogTableBinding(Object obj, View view, int i2, TextView textView, TextView textView2, FrameLayout frameLayout, RecyclerView recyclerView, TextView textView3) {
        super(obj, view, i2);
        this.f77083c = textView;
        this.f77084d = textView2;
        this.f = frameLayout;
        this.f77085g = recyclerView;
        this.f77086p = textView3;
    }

    public static H71xxDialogTableBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxDialogTableBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxDialogTableBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxDialogTableBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_dialog_table);
    }

    @NonNull
    @Deprecated
    public static H71xxDialogTableBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxDialogTableBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_dialog_table, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxDialogTableBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxDialogTableBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxDialogTableBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_dialog_table, null, false, obj);
    }
}