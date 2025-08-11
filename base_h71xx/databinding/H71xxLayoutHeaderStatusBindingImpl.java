package com.govee.base_h71xx.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public class H71xxLayoutHeaderStatusBindingImpl extends H71xxLayoutHeaderStatusBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts N = null;

    @Nullable
    private static final SparseIntArray P;

    @NonNull
    private final ConstraintLayout L;
    private long M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(R.id.ivTemperature, 1);
        sparseIntArray.put(R.id.tvTemperature, 2);
        sparseIntArray.put(R.id.groupThermometer, 3);
        sparseIntArray.put(R.id.ivHumidify, 4);
        sparseIntArray.put(R.id.tvHumidify, 5);
        sparseIntArray.put(R.id.groupHum, 6);
        sparseIntArray.put(R.id.ivLudian, 7);
        sparseIntArray.put(R.id.tvLudian, 8);
        sparseIntArray.put(R.id.ivVpd, 9);
        sparseIntArray.put(R.id.tvVpd, 10);
        sparseIntArray.put(R.id.groupVpds, 11);
        sparseIntArray.put(R.id.iv_thermometer_update, 12);
        sparseIntArray.put(R.id.tv_thermometer_update, 13);
        sparseIntArray.put(R.id.groupThUpdate, 14);
    }

    public H71xxLayoutHeaderStatusBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 15, N, P));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.M = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.M != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.M = 1L;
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

    private H71xxLayoutHeaderStatusBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Group) objArr[6], (Group) objArr[14], (Group) objArr[3], (Group) objArr[11], (ImageView) objArr[4], (ImageView) objArr[7], (ImageView) objArr[1], (ImageView) objArr[12], (ImageView) objArr[9], (TextView) objArr[5], (TextView) objArr[8], (TextView) objArr[2], (TextView) objArr[13], (TextView) objArr[10]);
        this.M = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.L = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}