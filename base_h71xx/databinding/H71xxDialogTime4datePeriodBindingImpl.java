package com.govee.base_h71xx.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.aigestudio.wheelpicker.WheelPicker;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public class H71xxDialogTime4datePeriodBindingImpl extends H71xxDialogTime4datePeriodBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts Q = null;

    @Nullable
    private static final SparseIntArray R;

    @NonNull
    private final ConstraintLayout N;
    private long P;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        R = sparseIntArray;
        sparseIntArray.put(R.id.tvTitle, 1);
        sparseIntArray.put(R.id.tvDesc, 2);
        sparseIntArray.put(R.id.tvLabelStartTime, 3);
        sparseIntArray.put(R.id.tvStartTime, 4);
        sparseIntArray.put(R.id.line4TimeStart, 5);
        sparseIntArray.put(R.id.tvLabelEndTime, 6);
        sparseIntArray.put(R.id.tvEndTime, 7);
        sparseIntArray.put(R.id.line4EndTime, 8);
        sparseIntArray.put(R.id.center_bg, 9);
        sparseIntArray.put(R.id.pickerYear, 10);
        sparseIntArray.put(R.id.pickerMonth, 11);
        sparseIntArray.put(R.id.pickerDay, 12);
        sparseIntArray.put(R.id.line_top, 13);
        sparseIntArray.put(R.id.line_bottom, 14);
        sparseIntArray.put(R.id.btnCancel, 15);
        sparseIntArray.put(R.id.btnDone, 16);
    }

    public H71xxDialogTime4datePeriodBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 17, Q, R));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.P = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.P != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.P = 1L;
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

    private H71xxDialogTime4datePeriodBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[15], (TextView) objArr[16], (TextView) objArr[9], (TextView) objArr[8], (TextView) objArr[5], (TextView) objArr[14], (TextView) objArr[13], (WheelPicker) objArr[12], (WheelPicker) objArr[11], (WheelPicker) objArr[10], (TextView) objArr[2], (TextView) objArr[7], (TextView) objArr[6], (TextView) objArr[3], (TextView) objArr[4], (TextView) objArr[1]);
        this.P = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.N = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}