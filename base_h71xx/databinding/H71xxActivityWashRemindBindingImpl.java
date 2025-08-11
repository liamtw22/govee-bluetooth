package com.govee.base_h71xx.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.govee.base2light.view.CountDownViewV2;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public class H71xxActivityWashRemindBindingImpl extends H71xxActivityWashRemindBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts T = null;

    @Nullable
    private static final SparseIntArray V;
    private long S;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        V = sparseIntArray;
        sparseIntArray.put(R.id.v_top_bg, 1);
        sparseIntArray.put(R.id.top_flag, 2);
        sparseIntArray.put(R.id.iv_title, 3);
        sparseIntArray.put(R.id.iv_back, 4);
        sparseIntArray.put(R.id.cl_header, 5);
        sparseIntArray.put(R.id.tv_switch, 6);
        sparseIntArray.put(R.id.iv_switch, 7);
        sparseIntArray.put(R.id.tv_remind_label, 8);
        sparseIntArray.put(R.id.cl_center, 9);
        sparseIntArray.put(R.id.countdownView, 10);
        sparseIntArray.put(R.id.tv_remain, 11);
        sparseIntArray.put(R.id.tv_remain_hour, 12);
        sparseIntArray.put(R.id.ll_remind_interval, 13);
        sparseIntArray.put(R.id.tv_interval, 14);
        sparseIntArray.put(R.id.tv_remind_desc_label, 15);
        sparseIntArray.put(R.id.ll_how_clear, 16);
        sparseIntArray.put(R.id.tv_close_tip, 17);
        sparseIntArray.put(R.id.ll_how_clear_close, 18);
        sparseIntArray.put(R.id.btn_reset, 19);
    }

    public H71xxActivityWashRemindBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 20, T, V));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.S = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.S != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.S = 1L;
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

    private H71xxActivityWashRemindBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[19], (ConstraintLayout) objArr[9], (ConstraintLayout) objArr[0], (ConstraintLayout) objArr[5], (CountDownViewV2) objArr[10], (ImageView) objArr[4], (ImageView) objArr[7], (TextView) objArr[3], (LinearLayout) objArr[16], (LinearLayout) objArr[18], (LinearLayout) objArr[13], (TextView) objArr[2], (TextView) objArr[17], (TextView) objArr[14], (TextView) objArr[11], (TextView) objArr[12], (TextView) objArr[15], (TextView) objArr[8], (TextView) objArr[6], (ImageView) objArr[1]);
        this.S = -1L;
        this.f.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}