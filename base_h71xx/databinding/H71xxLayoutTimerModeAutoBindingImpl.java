package com.govee.base_h71xx.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.custom_view.PicSeekBarV2;

/* loaded from: classes9.dex */
public class H71xxLayoutTimerModeAutoBindingImpl extends H71xxLayoutTimerModeAutoBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts Z = null;

    /* renamed from: k0, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f77329k0;

    @NonNull
    private final ConstraintLayout X;
    private long Y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f77329k0 = sparseIntArray;
        sparseIntArray.put(R.id.containerAutoOperate, 1);
        sparseIntArray.put(R.id.iv_custom_operate_bg_indicator, 2);
        sparseIntArray.put(R.id.iv_custom_operate_bg, 3);
        sparseIntArray.put(R.id.ivComfortable, 4);
        sparseIntArray.put(R.id.tvComfortable, 5);
        sparseIntArray.put(R.id.ivComfortableRemind, 6);
        sparseIntArray.put(R.id.ivComfortableSwitch, 7);
        sparseIntArray.put(R.id.groupComfortable, 8);
        sparseIntArray.put(R.id.constraintHumidify, 9);
        sparseIntArray.put(R.id.ivHumidify, 10);
        sparseIntArray.put(R.id.tv_auto_target_humidify, 11);
        sparseIntArray.put(R.id.iv_auto_target_humidify_remind, 12);
        sparseIntArray.put(R.id.ivTargetSwitch, 13);
        sparseIntArray.put(R.id.groupSeekBar, 14);
        sparseIntArray.put(R.id.autoOperateSeekBar, 15);
        sparseIntArray.put(R.id.tvMin, 16);
        sparseIntArray.put(R.id.tvMax, 17);
        sparseIntArray.put(R.id.line, 18);
        sparseIntArray.put(R.id.container_auto_close, 19);
        sparseIntArray.put(R.id.iv_auto_close, 20);
        sparseIntArray.put(R.id.tv_auto_close_title, 21);
        sparseIntArray.put(R.id.iv_auto_close_switch, 22);
        sparseIntArray.put(R.id.tv_auto_close_hint, 23);
        sparseIntArray.put(R.id.mode_remind, 24);
    }

    public H71xxLayoutTimerModeAutoBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 25, Z, f77329k0));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.Y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.Y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.Y = 1L;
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

    private H71xxLayoutTimerModeAutoBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (PicSeekBarV2) objArr[15], (ConstraintLayout) objArr[9], (RelativeLayout) objArr[19], (ConstraintLayout) objArr[1], (Group) objArr[8], (ConstraintLayout) objArr[14], (ImageView) objArr[20], (ImageView) objArr[22], (ImageView) objArr[12], (ImageView) objArr[4], (ImageView) objArr[6], (ImageView) objArr[7], (ImageView) objArr[3], (ImageView) objArr[2], (ImageView) objArr[10], (ImageView) objArr[13], (View) objArr[18], (TextView) objArr[24], (TextView) objArr[23], (TextView) objArr[21], (TextView) objArr[11], (TextView) objArr[5], (TextView) objArr[17], (TextView) objArr[16]);
        this.Y = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.X = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}