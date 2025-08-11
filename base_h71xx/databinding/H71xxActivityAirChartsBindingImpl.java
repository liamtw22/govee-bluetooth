package com.govee.base_h71xx.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.govee.base2light.widget.HeadBarLayout;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.sku_base.air_chart.MergeBarChartView;
import com.govee.base_h71xx.sku_base.air_chart.PmChart4Mode;
import com.govee.ui.component.NotifyHintView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* loaded from: classes9.dex */
public class H71xxActivityAirChartsBindingImpl extends H71xxActivityAirChartsBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts p1 = null;

    /* renamed from: q1, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f76936q1;
    private long o1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f76936q1 = sparseIntArray;
        sparseIntArray.put(R.id.v_top_bg, 1);
        sparseIntArray.put(R.id.headerLayout, 2);
        sparseIntArray.put(R.id.refreshLayout, 3);
        sparseIntArray.put(R.id.notify_hint, 4);
        sparseIntArray.put(R.id.group_container, 5);
        sparseIntArray.put(R.id.tvCurDay, 6);
        sparseIntArray.put(R.id.tvNear7Day, 7);
        sparseIntArray.put(R.id.tvNear30Day, 8);
        sparseIntArray.put(R.id.scrollContainer, 9);
        sparseIntArray.put(R.id.tvAirQualityTitle, 10);
        sparseIntArray.put(R.id.ivAirQualityTitleRemind, 11);
        sparseIntArray.put(R.id.rvPm25ColorLabel, 12);
        sparseIntArray.put(R.id.rvPm25ColorBarrier, 13);
        sparseIntArray.put(R.id.ttc_pm25_tendency_chart, 14);
        sparseIntArray.put(R.id.tvStartTime, 15);
        sparseIntArray.put(R.id.tvEndTime, 16);
        sparseIntArray.put(R.id.line, 17);
        sparseIntArray.put(R.id.tvAirQualityTitle2, 18);
        sparseIntArray.put(R.id.rvPm25ColorLabel2, 19);
        sparseIntArray.put(R.id.rvPm25ColorBarrier2, 20);
        sparseIntArray.put(R.id.barChartView, 21);
        sparseIntArray.put(R.id.tvStartTime2, 22);
        sparseIntArray.put(R.id.tvEndTime2, 23);
        sparseIntArray.put(R.id.clsGuideStep1, 24);
        sparseIntArray.put(R.id.guideStep1Bg1, 25);
        sparseIntArray.put(R.id.guideStep1Bg2, 26);
        sparseIntArray.put(R.id.ivArrowStep1, 27);
        sparseIntArray.put(R.id.tvNextStep1, 28);
        sparseIntArray.put(R.id.clsGuideStep2, 29);
        sparseIntArray.put(R.id.guideStep2Bg1, 30);
        sparseIntArray.put(R.id.tvStepsTemp, 31);
        sparseIntArray.put(R.id.guideStep2Bg2, 32);
        sparseIntArray.put(R.id.tvNextStep2, 33);
    }

    public H71xxActivityAirChartsBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 34, p1, f76936q1));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.o1 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.o1 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.o1 = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i2, Object obj, int i3) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i2, @Nullable Object obj) {
        return true;
    }

    private H71xxActivityAirChartsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (MergeBarChartView) objArr[21], (ConstraintLayout) objArr[0], (ConstraintLayout) objArr[24], (ConstraintLayout) objArr[29], (ConstraintLayout) objArr[5], (View) objArr[25], (View) objArr[26], (View) objArr[30], (View) objArr[32], (HeadBarLayout) objArr[2], (ImageView) objArr[11], (ImageView) objArr[27], (View) objArr[17], (NotifyHintView) objArr[4], (SmartRefreshLayout) objArr[3], (ImageView) objArr[13], (ImageView) objArr[20], (RecyclerView) objArr[12], (RecyclerView) objArr[19], (NestedScrollView) objArr[9], (PmChart4Mode) objArr[14], (TextView) objArr[10], (TextView) objArr[18], (TextView) objArr[6], (TextView) objArr[16], (TextView) objArr[23], (TextView) objArr[8], (TextView) objArr[7], (TextView) objArr[28], (TextView) objArr[33], (TextView) objArr[15], (TextView) objArr[22], (TextView) objArr[31], (ImageView) objArr[1]);
        this.o1 = -1L;
        this.f76927d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}