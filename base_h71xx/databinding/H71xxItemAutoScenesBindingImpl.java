package com.govee.base_h71xx.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public class H71xxItemAutoScenesBindingImpl extends H71xxItemAutoScenesBinding {

    /* renamed from: y, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f77168y = null;

    /* renamed from: z, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f77169z;

    /* renamed from: w, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f77170w;

    /* renamed from: x, reason: collision with root package name */
    private long f77171x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f77169z = sparseIntArray;
        sparseIntArray.put(R.id.tvSceneTitle, 1);
        sparseIntArray.put(R.id.ivRemindScene, 2);
        sparseIntArray.put(R.id.ivAutoIcon, 3);
        sparseIntArray.put(R.id.tvSceneValue, 4);
        sparseIntArray.put(R.id.tvApply, 5);
        sparseIntArray.put(R.id.viewLineBottom, 6);
    }

    public H71xxItemAutoScenesBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f77168y, f77169z));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f77171x = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f77171x != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f77171x = 1L;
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

    private H71xxItemAutoScenesBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[3], (ImageView) objArr[2], (TextView) objArr[5], (TextView) objArr[1], (TextView) objArr[4], (View) objArr[6]);
        this.f77171x = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f77170w = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}