package com.govee.base_h71xx.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.govee.base_h71xx.R;
import com.govee.ui.component.refresh.view.RefreshRecyclerView;

/* loaded from: classes9.dex */
public class H71xxActivitySensorBindBindingImpl extends H71xxActivitySensorBindBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts B = null;

    @Nullable
    private static final SparseIntArray G;
    private long A;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R.id.top_flag, 1);
        sparseIntArray.put(R.id.bg_top, 2);
        sparseIntArray.put(R.id.bg_2, 3);
        sparseIntArray.put(R.id.title, 4);
        sparseIntArray.put(R.id.iv_what, 5);
        sparseIntArray.put(R.id.btnBack, 6);
        sparseIntArray.put(R.id.btnOk, 7);
        sparseIntArray.put(R.id.refreshView, 8);
        sparseIntArray.put(R.id.tvNoDevice, 9);
    }

    public H71xxActivitySensorBindBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, B, G));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.A = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.A = 1L;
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

    private H71xxActivitySensorBindBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RelativeLayout) objArr[0], (TextView) objArr[3], (ImageView) objArr[2], (ImageView) objArr[6], (ImageView) objArr[7], (ImageView) objArr[5], (RefreshRecyclerView) objArr[8], (TextView) objArr[4], (TextView) objArr[1], (TextView) objArr[9]);
        this.A = -1L;
        this.f76946c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}