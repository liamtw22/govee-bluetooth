package com.govee.base_h71xx.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.view.TimerSetHeader;

/* loaded from: classes9.dex */
public class H71xxComponentAcSetTimeV3LayoutBindingImpl extends H71xxComponentAcSetTimeV3LayoutBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts G = null;

    @Nullable
    private static final SparseIntArray H;
    private long B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.top_flag, 1);
        sparseIntArray.put(R.id.bg_top, 2);
        sparseIntArray.put(R.id.bg_2, 3);
        sparseIntArray.put(R.id.title, 4);
        sparseIntArray.put(R.id.btn_back, 5);
        sparseIntArray.put(R.id.btn_sure, 6);
        sparseIntArray.put(R.id.header, 7);
        sparseIntArray.put(R.id.flFunctional, 8);
        sparseIntArray.put(R.id.bg_round_2_bottom_flag, 9);
        sparseIntArray.put(R.id.tv_delete, 10);
    }

    public H71xxComponentAcSetTimeV3LayoutBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, G, H));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.B = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.B = 1L;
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

    private H71xxComponentAcSetTimeV3LayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RelativeLayout) objArr[0], (TextView) objArr[3], (TextView) objArr[9], (ImageView) objArr[2], (ImageView) objArr[5], (ImageView) objArr[6], (LinearLayout) objArr[8], (TimerSetHeader) objArr[7], (TextView) objArr[4], (TextView) objArr[1], (TextView) objArr[10]);
        this.B = -1L;
        this.f76973c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}