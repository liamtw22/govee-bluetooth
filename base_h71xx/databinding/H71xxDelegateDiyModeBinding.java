package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.govee.base2light.ac.diyNew.views.colors.DiyNewColorComponentView;
import com.govee.base2light.databinding.B2lightViewModeTemplateBinding;
import com.govee.base2light.pact.newdetail.view.ViewBrightness;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public abstract class H71xxDelegateDiyModeBinding extends ViewDataBinding {

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final DiyNewColorComponentView f77027c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final B2lightViewModeTemplateBinding f77028d;

    @NonNull
    public final TextView f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final ViewBrightness f77029g;

    protected H71xxDelegateDiyModeBinding(Object obj, View view, int i2, DiyNewColorComponentView diyNewColorComponentView, B2lightViewModeTemplateBinding b2lightViewModeTemplateBinding, TextView textView, ViewBrightness viewBrightness) {
        super(obj, view, i2);
        this.f77027c = diyNewColorComponentView;
        this.f77028d = b2lightViewModeTemplateBinding;
        this.f = textView;
        this.f77029g = viewBrightness;
    }

    public static H71xxDelegateDiyModeBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxDelegateDiyModeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxDelegateDiyModeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxDelegateDiyModeBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_delegate_diy_mode);
    }

    @NonNull
    @Deprecated
    public static H71xxDelegateDiyModeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxDelegateDiyModeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_delegate_diy_mode, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxDelegateDiyModeBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxDelegateDiyModeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxDelegateDiyModeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_delegate_diy_mode, null, false, obj);
    }
}