package com.govee.base_h71xx.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.view.ComponentColorSelectLayout;
import com.govee.base_h71xx.base.view.ComponentMyColorLayout;

/* loaded from: classes9.dex */
public class H71xxFragmentNightlightColorBindingImpl extends H71xxFragmentNightlightColorBinding {

    /* renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f77126w = null;

    /* renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f77127x;

    /* renamed from: v, reason: collision with root package name */
    private long f77128v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f77127x = sparseIntArray;
        sparseIntArray.put(R.id.colorSelectLayout, 1);
        sparseIntArray.put(R.id.clColorWheel, 2);
        sparseIntArray.put(R.id.ivColorWheel, 3);
        sparseIntArray.put(R.id.myColorView, 4);
    }

    public H71xxFragmentNightlightColorBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f77126w, f77127x));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f77128v = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f77128v != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f77128v = 1L;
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

    private H71xxFragmentNightlightColorBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ConstraintLayout) objArr[2], (ComponentColorSelectLayout) objArr[1], (ConstraintLayout) objArr[0], (ImageView) objArr[3], (ComponentMyColorLayout) objArr[4]);
        this.f77128v = -1L;
        this.f.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}