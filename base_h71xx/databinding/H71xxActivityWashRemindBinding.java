package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.govee.base2light.view.CountDownViewV2;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public abstract class H71xxActivityWashRemindBinding extends ViewDataBinding {

    @NonNull
    public final LinearLayout A;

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

    @NonNull
    public final TextView N;

    @NonNull
    public final TextView P;

    @NonNull
    public final TextView Q;

    @NonNull
    public final ImageView R;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f76964c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f76965d;

    @NonNull
    public final ConstraintLayout f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f76966g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final CountDownViewV2 f76967p;

    /* renamed from: v, reason: collision with root package name */
    @NonNull
    public final ImageView f76968v;

    /* renamed from: w, reason: collision with root package name */
    @NonNull
    public final ImageView f76969w;

    /* renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f76970x;

    /* renamed from: y, reason: collision with root package name */
    @NonNull
    public final LinearLayout f76971y;

    /* renamed from: z, reason: collision with root package name */
    @NonNull
    public final LinearLayout f76972z;

    protected H71xxActivityWashRemindBinding(Object obj, View view, int i2, TextView textView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, CountDownViewV2 countDownViewV2, ImageView imageView, ImageView imageView2, TextView textView2, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, ImageView imageView3) {
        super(obj, view, i2);
        this.f76964c = textView;
        this.f76965d = constraintLayout;
        this.f = constraintLayout2;
        this.f76966g = constraintLayout3;
        this.f76967p = countDownViewV2;
        this.f76968v = imageView;
        this.f76969w = imageView2;
        this.f76970x = textView2;
        this.f76971y = linearLayout;
        this.f76972z = linearLayout2;
        this.A = linearLayout3;
        this.B = textView3;
        this.G = textView4;
        this.H = textView5;
        this.L = textView6;
        this.M = textView7;
        this.N = textView8;
        this.P = textView9;
        this.Q = textView10;
        this.R = imageView3;
    }

    public static H71xxActivityWashRemindBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxActivityWashRemindBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxActivityWashRemindBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxActivityWashRemindBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_activity_wash_remind);
    }

    @NonNull
    @Deprecated
    public static H71xxActivityWashRemindBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxActivityWashRemindBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_activity_wash_remind, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxActivityWashRemindBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxActivityWashRemindBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxActivityWashRemindBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_activity_wash_remind, null, false, obj);
    }
}