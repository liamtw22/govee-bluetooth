package com.govee.base_h71xx.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.govee.base2home.main.about.SpanTextView;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public class H71xxLayoutBindSensorBindingImpl extends H71xxLayoutBindSensorBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts N = null;

    @Nullable
    private static final SparseIntArray P;
    private long M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(R.id.bindDisConnectContainer, 1);
        sparseIntArray.put(R.id.disConnectReason, 2);
        sparseIntArray.put(R.id.iv_bind_temperature_disconnect, 3);
        sparseIntArray.put(R.id.tvBindDisConnect, 4);
        sparseIntArray.put(R.id.disConnectConnecting, 5);
        sparseIntArray.put(R.id.pb_disconnect_connecting, 6);
        sparseIntArray.put(R.id.tv_disconnect_connecting, 7);
        sparseIntArray.put(R.id.container_top_bind, 8);
        sparseIntArray.put(R.id.ivBindTempIcon, 9);
        sparseIntArray.put(R.id.tvBindTempTitle, 10);
        sparseIntArray.put(R.id.ivBindTempArrow, 11);
        sparseIntArray.put(R.id.bindConnectContainer, 12);
        sparseIntArray.put(R.id.ivTemperatureUnits, 13);
        sparseIntArray.put(R.id.tv_temperature_units, 14);
    }

    public H71xxLayoutBindSensorBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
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

    private H71xxLayoutBindSensorBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ConstraintLayout) objArr[12], (ConstraintLayout) objArr[1], (ConstraintLayout) objArr[0], (ConstraintLayout) objArr[8], (ConstraintLayout) objArr[5], (ConstraintLayout) objArr[2], (ImageView) objArr[11], (ImageView) objArr[9], (ImageView) objArr[3], (ImageView) objArr[13], (ProgressBar) objArr[6], (SpanTextView) objArr[4], (TextView) objArr[10], (SpanTextView) objArr[7], (TextView) objArr[14]);
        this.M = -1L;
        this.f.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}