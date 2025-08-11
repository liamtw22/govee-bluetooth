package com.govee.base_h71xx.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.ImageViewBindingAdapter;
import com.govee.base_h71xx.BR;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.sku_base.adjust.component.bean.TimerInfoV2;

/* loaded from: classes9.dex */
public class H71xxLayoutTimersetHeaderV2BindingImpl extends H71xxLayoutTimersetHeaderV2Binding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts V = null;

    @Nullable
    private static final SparseIntArray W;

    @NonNull
    private final LinearLayout S;
    private long T;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        W = sparseIntArray;
        sparseIntArray.put(R.id.line1, 4);
        sparseIntArray.put(R.id.timer_type_container, 5);
        sparseIntArray.put(R.id.timer_type, 6);
        sparseIntArray.put(R.id.type_1_showing, 7);
        sparseIntArray.put(R.id.type_2_showing, 8);
        sparseIntArray.put(R.id.timer_showing_container, 9);
        sparseIntArray.put(R.id.timer_showing, 10);
        sparseIntArray.put(R.id.repeat_container, 11);
        sparseIntArray.put(R.id.repeat_label, 12);
        sparseIntArray.put(R.id.week_thu, 13);
        sparseIntArray.put(R.id.week_wed, 14);
        sparseIntArray.put(R.id.week_tue, 15);
        sparseIntArray.put(R.id.week_mon, 16);
        sparseIntArray.put(R.id.week_fri, 17);
        sparseIntArray.put(R.id.week_sat, 18);
        sparseIntArray.put(R.id.week_sun, 19);
    }

    public H71xxLayoutTimersetHeaderV2BindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 20, V, W));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j2;
        boolean open;
        Drawable drawable;
        Drawable drawable2;
        synchronized (this) {
            j2 = this.T;
            this.T = 0L;
        }
        TimerInfoV2 timerInfoV2 = this.R;
        long j3 = j2 & 3;
        if (j3 != 0) {
            open = timerInfoV2 != null ? timerInfoV2.getOpen() : false;
            if (j3 != 0) {
                j2 |= open ? 40L : 20L;
            }
        } else {
            open = false;
        }
        int i2 = (24 & j2) != 0 ? com.govee.ui.R.mipmap.new_public_icon_choose_type_choose : 0;
        int i3 = (36 & j2) != 0 ? com.govee.ui.R.mipmap.new_public_icon_choose_type_unchoose : 0;
        long j5 = j2 & 3;
        if (j5 != 0) {
            int i5 = open ? i2 : i3;
            if (open) {
                i2 = i3;
            }
            drawable = ContextCompat.getDrawable(getRoot().getContext(), i5);
            drawable2 = ContextCompat.getDrawable(getRoot().getContext(), i2);
        } else {
            drawable = null;
            drawable2 = null;
        }
        if (j5 != 0) {
            ImageViewBindingAdapter.setImageDrawable(this.f77346y, drawable);
            ImageViewBindingAdapter.setImageDrawable(this.A, drawable2);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.T != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.T = 2L;
        }
        requestRebind();
    }

    @Override // com.govee.base_h71xx.databinding.H71xxLayoutTimersetHeaderV2Binding
    public void j(@Nullable TimerInfoV2 timerInfoV2) {
        this.R = timerInfoV2;
        synchronized (this) {
            this.T |= 1;
        }
        notifyPropertyChanged(BR.f75954y);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i2, Object obj, int i3) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i2, @Nullable Object obj) {
        if (BR.f75954y != i2) {
            return false;
        }
        j((TimerInfoV2) obj);
        return true;
    }

    private H71xxLayoutTimersetHeaderV2BindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[4], (RelativeLayout) objArr[11], (TextView) objArr[12], (LinearLayout) objArr[1], (TextView) objArr[10], (LinearLayout) objArr[9], (TextView) objArr[6], (RelativeLayout) objArr[5], (ImageView) objArr[2], (TextView) objArr[7], (ImageView) objArr[3], (TextView) objArr[8], (TextView) objArr[17], (TextView) objArr[16], (TextView) objArr[18], (TextView) objArr[19], (TextView) objArr[13], (TextView) objArr[15], (TextView) objArr[14]);
        this.T = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.S = linearLayout;
        linearLayout.setTag(null);
        this.f77341g.setTag(null);
        this.f77346y.setTag(null);
        this.A.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}