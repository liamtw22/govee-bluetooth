package com.govee.base_h71xx.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.govee.base2light.view.MusicColorListView;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.view.ComponentSeekbarLayout;
import com.govee.base_h71xx.light71xx.view.DiyModeView;

/* loaded from: classes9.dex */
public class H71xxFragmentNightlightDiyBindingImpl extends H71xxFragmentNightlightDiyBinding {

    /* renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f77144v = null;

    /* renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f77145w;

    /* renamed from: p, reason: collision with root package name */
    private long f77146p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f77145w = sparseIntArray;
        sparseIntArray.put(R.id.diyMode, 1);
        sparseIntArray.put(R.id.sklSpeed, 2);
        sparseIntArray.put(R.id.mrvColors, 3);
    }

    public H71xxFragmentNightlightDiyBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f77144v, f77145w));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f77146p = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f77146p != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f77146p = 1L;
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

    private H71xxFragmentNightlightDiyBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ConstraintLayout) objArr[0], (DiyModeView) objArr[1], (MusicColorListView) objArr[3], (ComponentSeekbarLayout) objArr[2]);
        this.f77146p = -1L;
        this.f77141c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}