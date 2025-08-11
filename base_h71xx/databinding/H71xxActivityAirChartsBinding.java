package com.govee.base_h71xx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.govee.base2light.widget.HeadBarLayout;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.sku_base.air_chart.MergeBarChartView;
import com.govee.base_h71xx.sku_base.air_chart.PmChart4Mode;
import com.govee.ui.component.NotifyHintView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* loaded from: classes9.dex */
public abstract class H71xxActivityAirChartsBinding extends ViewDataBinding {

    @NonNull
    public final ImageView A;

    @NonNull
    public final ImageView B;

    @NonNull
    public final View G;

    @NonNull
    public final NotifyHintView H;

    @NonNull
    public final SmartRefreshLayout L;

    @NonNull
    public final ImageView M;

    @NonNull
    public final ImageView N;

    @NonNull
    public final RecyclerView P;

    @NonNull
    public final RecyclerView Q;

    @NonNull
    public final NestedScrollView R;

    @NonNull
    public final PmChart4Mode S;

    @NonNull
    public final TextView T;

    @NonNull
    public final TextView V;

    @NonNull
    public final TextView V0;

    @NonNull
    public final TextView W;

    @NonNull
    public final TextView X;

    @NonNull
    public final TextView Y;

    @NonNull
    public final TextView Z;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final MergeBarChartView f76926c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f76927d;

    @NonNull
    public final ConstraintLayout f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f76928g;

    @NonNull
    public final TextView j1;

    /* renamed from: k0, reason: collision with root package name */
    @NonNull
    public final TextView f76929k0;

    @NonNull
    public final TextView k1;

    @NonNull
    public final TextView l1;

    @NonNull
    public final TextView m1;

    @NonNull
    public final ImageView n1;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f76930p;

    /* renamed from: v, reason: collision with root package name */
    @NonNull
    public final View f76931v;

    /* renamed from: w, reason: collision with root package name */
    @NonNull
    public final View f76932w;

    /* renamed from: x, reason: collision with root package name */
    @NonNull
    public final View f76933x;

    /* renamed from: y, reason: collision with root package name */
    @NonNull
    public final View f76934y;

    /* renamed from: z, reason: collision with root package name */
    @NonNull
    public final HeadBarLayout f76935z;

    protected H71xxActivityAirChartsBinding(Object obj, View view, int i2, MergeBarChartView mergeBarChartView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, View view2, View view3, View view4, View view5, HeadBarLayout headBarLayout, ImageView imageView, ImageView imageView2, View view6, NotifyHintView notifyHintView, SmartRefreshLayout smartRefreshLayout, ImageView imageView3, ImageView imageView4, RecyclerView recyclerView, RecyclerView recyclerView2, NestedScrollView nestedScrollView, PmChart4Mode pmChart4Mode, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, ImageView imageView5) {
        super(obj, view, i2);
        this.f76926c = mergeBarChartView;
        this.f76927d = constraintLayout;
        this.f = constraintLayout2;
        this.f76928g = constraintLayout3;
        this.f76930p = constraintLayout4;
        this.f76931v = view2;
        this.f76932w = view3;
        this.f76933x = view4;
        this.f76934y = view5;
        this.f76935z = headBarLayout;
        this.A = imageView;
        this.B = imageView2;
        this.G = view6;
        this.H = notifyHintView;
        this.L = smartRefreshLayout;
        this.M = imageView3;
        this.N = imageView4;
        this.P = recyclerView;
        this.Q = recyclerView2;
        this.R = nestedScrollView;
        this.S = pmChart4Mode;
        this.T = textView;
        this.V = textView2;
        this.W = textView3;
        this.X = textView4;
        this.Y = textView5;
        this.Z = textView6;
        this.f76929k0 = textView7;
        this.V0 = textView8;
        this.j1 = textView9;
        this.k1 = textView10;
        this.l1 = textView11;
        this.m1 = textView12;
        this.n1 = imageView5;
    }

    public static H71xxActivityAirChartsBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static H71xxActivityAirChartsBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        return inflate(layoutInflater, viewGroup, z2, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static H71xxActivityAirChartsBinding bind(@NonNull View view, @Nullable Object obj) {
        return (H71xxActivityAirChartsBinding) ViewDataBinding.bind(obj, view, R.layout.h71xx_activity_air_charts);
    }

    @NonNull
    @Deprecated
    public static H71xxActivityAirChartsBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2, @Nullable Object obj) {
        return (H71xxActivityAirChartsBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_activity_air_charts, viewGroup, z2, obj);
    }

    @NonNull
    public static H71xxActivityAirChartsBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static H71xxActivityAirChartsBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (H71xxActivityAirChartsBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.h71xx_activity_air_charts, null, false, obj);
    }
}