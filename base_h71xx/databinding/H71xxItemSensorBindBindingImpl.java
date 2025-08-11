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

/* loaded from: classes9.dex */
public class H71xxItemSensorBindBindingImpl extends H71xxItemSensorBindBinding {

    /* renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f77214w = null;

    /* renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f77215x;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f77216p;

    /* renamed from: v, reason: collision with root package name */
    private long f77217v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f77215x = sparseIntArray;
        sparseIntArray.put(R.id.ivSKu, 1);
        sparseIntArray.put(R.id.tvContent, 2);
        sparseIntArray.put(R.id.ivChoose, 3);
        sparseIntArray.put(R.id.viewLine, 4);
    }

    public H71xxItemSensorBindBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f77214w, f77215x));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f77217v = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f77217v != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f77217v = 1L;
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

    private H71xxItemSensorBindBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[3], (ImageView) objArr[1], (TextView) objArr[2], (View) objArr[4]);
        this.f77217v = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f77216p = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}