package com.govee.base_h71xx.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.govee.base2home.custom.NestedScrollViewV1;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.view.ComponentModeSwitchLayout;
import com.govee.base_h71xx.base.view.ComponentSeekbarLayout;

/* loaded from: classes9.dex */
public class H71xxFragmentNightlightDetailBindingImpl extends H71xxFragmentNightlightDetailBinding {

    /* renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f77138w = null;

    /* renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f77139x;

    /* renamed from: v, reason: collision with root package name */
    private long f77140v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f77139x = sparseIntArray;
        sparseIntArray.put(R.id.container, 1);
        sparseIntArray.put(R.id.sklBrightness, 2);
        sparseIntArray.put(R.id.layoutModeSwitch, 3);
        sparseIntArray.put(R.id.fgContainer, 4);
    }

    public H71xxFragmentNightlightDetailBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f77138w, f77139x));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f77140v = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f77140v != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f77140v = 1L;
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

    private H71xxFragmentNightlightDetailBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ConstraintLayout) objArr[1], (FrameLayout) objArr[4], (ComponentModeSwitchLayout) objArr[3], (NestedScrollViewV1) objArr[0], (ComponentSeekbarLayout) objArr[2]);
        this.f77140v = -1L;
        this.f77136g.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}