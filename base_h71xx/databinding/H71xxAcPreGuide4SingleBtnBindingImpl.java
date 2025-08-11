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
import androidx.legacy.widget.Space;
import com.govee.base_h71xx.R;

/* loaded from: classes9.dex */
public class H71xxAcPreGuide4SingleBtnBindingImpl extends H71xxAcPreGuide4SingleBtnBinding {

    /* renamed from: y, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f76914y = null;

    /* renamed from: z, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f76915z;

    /* renamed from: x, reason: collision with root package name */
    private long f76916x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f76915z = sparseIntArray;
        sparseIntArray.put(R.id.sp_top_adjust_holder, 1);
        sparseIntArray.put(R.id.iv_back_btn_4_pre_guide, 2);
        sparseIntArray.put(R.id.cl_content_container_4_pre_guide, 3);
        sparseIntArray.put(R.id.iv_remind_img_4_pre_guide, 4);
        sparseIntArray.put(R.id.tv_remind_text_4_pre_guide, 5);
        sparseIntArray.put(R.id.tv_continue_4_pre_guide, 6);
    }

    public H71xxAcPreGuide4SingleBtnBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f76914y, f76915z));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f76916x = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f76916x != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f76916x = 1L;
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

    private H71xxAcPreGuide4SingleBtnBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ConstraintLayout) objArr[0], (ConstraintLayout) objArr[3], (ImageView) objArr[2], (ImageView) objArr[4], (Space) objArr[1], (TextView) objArr[6], (TextView) objArr[5]);
        this.f76916x = -1L;
        this.f76908c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}