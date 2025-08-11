package com.govee.base_h71xx.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public class H71xxLayoutTimersetHeaderBindingImpl extends H71xxLayoutTimersetHeaderBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts V = null;

    @Nullable
    private static final SparseIntArray W;

    @NonNull
    private final LinearLayout S;
    private long T;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        W = sparseIntArray;
        sparseIntArray.put(R.id.line1, 2);
        sparseIntArray.put(R.id.timer_type_container, 3);
        sparseIntArray.put(R.id.timer_type, 4);
        sparseIntArray.put(R.id.type_1_choose, 5);
        sparseIntArray.put(R.id.type_1_showing, 6);
        sparseIntArray.put(R.id.type_2_choose, 7);
        sparseIntArray.put(R.id.type_2_showing, 8);
        sparseIntArray.put(R.id.timer_showing_container, 9);
        sparseIntArray.put(R.id.timer_showing, 10);
        sparseIntArray.put(R.id.repeat_container, 11);
        sparseIntArray.put(R.id.repeat_label, 12);
        sparseIntArray.put(R.id.flowContainer, 13);
        sparseIntArray.put(R.id.week_mon, 14);
        sparseIntArray.put(R.id.week_tue, 15);
        sparseIntArray.put(R.id.week_wed, 16);
        sparseIntArray.put(R.id.week_thu, 17);
        sparseIntArray.put(R.id.week_fri, 18);
        sparseIntArray.put(R.id.week_sat, 19);
        sparseIntArray.put(R.id.week_sun, 20);
    }

    public H71xxLayoutTimersetHeaderBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 21, V, W));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.T = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.T != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.T = 1L;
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

    private H71xxLayoutTimersetHeaderBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Flow) objArr[13], (View) objArr[2], (ConstraintLayout) objArr[11], (TextView) objArr[12], (LinearLayout) objArr[1], (TextView) objArr[10], (LinearLayout) objArr[9], (TextView) objArr[4], (RelativeLayout) objArr[3], (ImageView) objArr[5], (TextView) objArr[6], (ImageView) objArr[7], (TextView) objArr[8], (TextView) objArr[18], (TextView) objArr[14], (TextView) objArr[19], (TextView) objArr[20], (TextView) objArr[17], (TextView) objArr[15], (TextView) objArr[16]);
        this.T = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.S = linearLayout;
        linearLayout.setTag(null);
        this.f77333p.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}