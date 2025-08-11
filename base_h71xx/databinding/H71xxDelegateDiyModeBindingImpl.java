package com.govee.base_h71xx.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import com.govee.base2light.R;
import com.govee.base2light.ac.diyNew.views.colors.DiyNewColorComponentView;
import com.govee.base2light.databinding.B2lightViewModeTemplateBinding;
import com.govee.base2light.pact.newdetail.view.ViewBrightness;
import com.govee.base_h71xx.BR;

/* loaded from: classes9.dex */
public class H71xxDelegateDiyModeBindingImpl extends H71xxDelegateDiyModeBinding {

    /* renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f77030w;

    /* renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f77031x;

    /* renamed from: p, reason: collision with root package name */
    @NonNull
    private final LinearLayout f77032p;

    /* renamed from: v, reason: collision with root package name */
    private long f77033v;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(5);
        f77030w = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"b2light_view_mode_template"}, new int[]{1}, new int[]{R.layout.b2light_view_mode_template});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f77031x = sparseIntArray;
        sparseIntArray.put(com.govee.base_h71xx.R.id.diyColorView, 2);
        sparseIntArray.put(com.govee.base_h71xx.R.id.tvSpeedLabel, 3);
        sparseIntArray.put(com.govee.base_h71xx.R.id.viewSpeed, 4);
    }

    public H71xxDelegateDiyModeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f77030w, f77031x));
    }

    private boolean h(B2lightViewModeTemplateBinding b2lightViewModeTemplateBinding, int i2) {
        if (i2 != BR.f75932b) {
            return false;
        }
        synchronized (this) {
            this.f77033v |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f77033v = 0L;
        }
        ViewDataBinding.executeBindingsOn(this.f77028d);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.f77033v != 0) {
                    return true;
                }
                return this.f77028d.hasPendingBindings();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f77033v = 2L;
        }
        this.f77028d.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i2, Object obj, int i3) {
        if (i2 != 0) {
            return false;
        }
        return h((B2lightViewModeTemplateBinding) obj, i3);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f77028d.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i2, @Nullable Object obj) {
        return true;
    }

    private H71xxDelegateDiyModeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (DiyNewColorComponentView) objArr[2], (B2lightViewModeTemplateBinding) objArr[1], (TextView) objArr[3], (ViewBrightness) objArr[4]);
        this.f77033v = -1L;
        setContainedBinding(this.f77028d);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f77032p = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}