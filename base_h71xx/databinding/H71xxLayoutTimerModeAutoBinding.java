package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.custom_view.PicSeekBarV2;

/* loaded from: classes9.dex */
public abstract class H71xxLayoutTimerModeAutoBinding extends ViewDataBinding {

    @NonNull
    public final ImageView A;

    @NonNull
    public final ImageView B;

    @NonNull
    public final ImageView G;

    @NonNull
    public final ImageView H;

    @NonNull
    public final ImageView L;

    @NonNull
    public final ImageView M;

    @NonNull
    public final View N;

    @NonNull
    public final TextView P;

    @NonNull
    public final TextView Q;

    @NonNull
    public final TextView R;

    @NonNull
    public final TextView S;

    @NonNull
    public final TextView T;

    @NonNull
    public final TextView V;

    @NonNull
    public final TextView W;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final PicSeekBarV2 f77320c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f77321d;

    @NonNull
    public final RelativeLayout f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f77322g;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final Group f77323p;

    /* renamed from: v, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f77324v;

    /* renamed from: w, reason: collision with root package name */
    @NonNull
    public final ImageView f77325w;

    /* renamed from: x, reason: collision with root package name */
    @NonNull
    public final ImageView f77326x;

    /* renamed from: y, reason: collision with root package name */
    @NonNull
    public final ImageView f77327y;

    /* renamed from: z, reason: collision with root package name */
    @NonNull
    public final ImageView f77328z;

    protected H71xxLayoutTimerModeAutoBinding(Object obj, View view, int i2, PicSeekBarV2 picSeekBarV2, ConstraintLayout constraintLayout, RelativeLayout relativeLayout, ConstraintLayout constraintLayout2, Group group, ConstraintLayout constraintLayout3, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, ImageView imageView7, ImageView imageView8, ImageView imageView9, ImageView imageView10, View view2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7) {
        super(obj, view, i2);
        this.f77320c = picSeekBarV2;
        this.f77321d = constraintLayout;
        this.f = relativeLayout;
        this.f77322g = constraintLayout2;
        this.f77323p = group;
        this.f77324v = constraintLayout3;
        this.f77325w = imageView;
        this.f77326x = imageView2;
        this.f77327y = imageView3;
        this.f77328z = imageView4;
        this.A = imageView5;
        this.B = imageView6;
        this.G = imageView7;
        this.H = imageView8;
        this.L = imageView9;
        this.M = imageView10;
        this.N = view2;
        this.P = textView;
        this.Q = textView2;
        this.R = textView3;
        this.S = textView4;
        this.T = textView5;
        this.V = textView6;
        this.W = textView7;
    }

    public static H71xxLayoutTimerModeAutoBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxLayoutTimerModeAutoBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxLayoutTimerModeAutoBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxLayoutTimerModeAutoBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_layout_timer_mode_auto);
    }

    @NonNull
    @Deprecated
    public static H71xxLayoutTimerModeAutoBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxLayoutTimerModeAutoBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_layout_timer_mode_auto, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxLayoutTimerModeAutoBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxLayoutTimerModeAutoBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxLayoutTimerModeAutoBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_layout_timer_mode_auto, null, false, obj);
    }
}