package com.govee.base_h71xx.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public class H71xxDelegateSceneModeBindingImpl extends H71xxDelegateSceneModeBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts H = null;

    @Nullable
    private static final SparseIntArray L;
    private long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R.id.rvType, 1);
        sparseIntArray.put(R.id.viewPager, 2);
        sparseIntArray.put(R.id.bottomFlag, 3);
        sparseIntArray.put(R.id.groupNetFail, 4);
        sparseIntArray.put(R.id.ivNetError, 5);
        sparseIntArray.put(R.id.tvNetError, 6);
        sparseIntArray.put(R.id.tvRetry, 7);
        sparseIntArray.put(R.id.pgbLoading, 8);
        sparseIntArray.put(R.id.groupEmpty, 9);
        sparseIntArray.put(R.id.ivEmpty, 10);
        sparseIntArray.put(R.id.tvEmpty, 11);
    }

    public H71xxDelegateSceneModeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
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

    private H71xxDelegateSceneModeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[3], (ConstraintLayout) objArr[0], (NestedScrollView) objArr[9], (NestedScrollView) objArr[4], (ImageView) objArr[10], (ImageView) objArr[5], (ProgressBar) objArr[8], (RecyclerView) objArr[1], (TextView) objArr[11], (TextView) objArr[6], (TextView) objArr[7], (ViewPager2) objArr[2]);
        this.G = -1L;
        this.f77035d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}