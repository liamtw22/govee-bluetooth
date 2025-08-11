package com.govee.base_h71xx.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.govee.base2light.pact.newdetail.view.ViewBrightness;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.light71xx.delegate.widget.LightModeView;

/* loaded from: classes9.dex */
public class H71xxActivityLightBindingImpl extends H71xxActivityLightBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts A = null;

    @Nullable
    private static final SparseIntArray B;

    /* renamed from: z, reason: collision with root package name */
    private long f76945z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.top_flag, 1);
        sparseIntArray.put(R.id.tvTitle, 2);
        sparseIntArray.put(R.id.ivBack, 3);
        sparseIntArray.put(R.id.tvBrightness, 4);
        sparseIntArray.put(R.id.guideBrightness, 5);
        sparseIntArray.put(R.id.viewBrightness, 6);
        sparseIntArray.put(R.id.modeView, 7);
        sparseIntArray.put(R.id.fgContainer, 8);
    }

    public H71xxActivityLightBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, A, B));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f76945z = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f76945z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f76945z = 1L;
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

    private H71xxActivityLightBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ConstraintLayout) objArr[0], (FrameLayout) objArr[8], (View) objArr[5], (ImageView) objArr[3], (LightModeView) objArr[7], (TextView) objArr[1], (TextView) objArr[4], (TextView) objArr[2], (ViewBrightness) objArr[6]);
        this.f76945z = -1L;
        this.f76937c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}