package com.govee.base_h71xx.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;

/* loaded from: classes9.dex */
public class H71xxLayoutHeaderHumidifierBindingImpl extends H71xxLayoutHeaderHumidifierBinding {

    @Nullable
    private static final SparseIntArray A = null;

    /* renamed from: z, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f77268z = null;

    /* renamed from: y, reason: collision with root package name */
    private long f77269y;

    public H71xxLayoutHeaderHumidifierBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View[] viewArr) {
        this(dataBindingComponent, viewArr, ViewDataBinding.mapBindings(dataBindingComponent, viewArr, 8, f77268z, A));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f77269y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f77269y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f77269y = 1L;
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

    private H71xxLayoutHeaderHumidifierBindingImpl(DataBindingComponent dataBindingComponent, View[] viewArr, Object[] objArr) {
        super(dataBindingComponent, viewArr[0], 0, (Group) objArr[7], (Group) objArr[4], (ImageView) objArr[0], (ImageView) objArr[5], (ImageView) objArr[2], (TextView) objArr[1], (TextView) objArr[6], (TextView) objArr[3]);
        this.f77269y = -1L;
        this.f77261c.setTag(null);
        this.f77262d.setTag(null);
        this.f.setTag(null);
        this.f77263g.setTag(null);
        this.f77264p.setTag(null);
        this.f77265v.setTag(null);
        this.f77266w.setTag(null);
        this.f77267x.setTag(null);
        setRootTag(viewArr);
        invalidateAll();
    }
}