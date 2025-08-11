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
public class H71xxComponentBindAirqualityBindingImpl extends H71xxComponentBindAirqualityBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts H = null;

    @Nullable
    private static final SparseIntArray L;
    private long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R.id.container_bind_temperature_disconnect, 1);
        sparseIntArray.put(R.id.container_bind_temperature_disconnect_reason, 2);
        sparseIntArray.put(R.id.iv_bind_temperature_disconnect, 3);
        sparseIntArray.put(R.id.tv_bind_temperature_disconnect, 4);
        sparseIntArray.put(R.id.container_bind_temperature_disconnect_connecting, 5);
        sparseIntArray.put(R.id.pb_disconnect_connecting, 6);
        sparseIntArray.put(R.id.tv_disconnect_connecting, 7);
        sparseIntArray.put(R.id.container_top_bind, 8);
        sparseIntArray.put(R.id.iv_bind_temperature_icon, 9);
        sparseIntArray.put(R.id.tv_bind_temperature_title, 10);
        sparseIntArray.put(R.id.iv_bind_temperature_arrow, 11);
    }

    public H71xxComponentBindAirqualityBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, H, L));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.G = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.G = 1L;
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

    private H71xxComponentBindAirqualityBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ConstraintLayout) objArr[1], (ConstraintLayout) objArr[5], (ConstraintLayout) objArr[2], (ConstraintLayout) objArr[0], (ConstraintLayout) objArr[8], (ImageView) objArr[11], (ImageView) objArr[3], (ImageView) objArr[9], (ProgressBar) objArr[6], (SpanTextView) objArr[4], (TextView) objArr[10], (SpanTextView) objArr[7]);
        this.G = -1L;
        this.f76993g.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}