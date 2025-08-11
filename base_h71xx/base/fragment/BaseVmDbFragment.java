package com.govee.base_h71xx.base.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.govee.base2home.custom.LoadingDialog;
import com.govee.base_h71xx.base.vm.BaseViewModel71xx;
import com.ihoment.base2app.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public abstract class BaseVmDbFragment<VM extends BaseViewModel71xx, DB extends ViewDataBinding> extends BaseVmFragment<VM> {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    private String f76479p = "BaseVmDbFragment";

    /* renamed from: v, reason: collision with root package name */
    public DB f76480v;

    @Override // com.govee.base_h71xx.base.fragment.BaseVmFragment
    public void I(long j2) {
        LoadingDialog.createDialog(getActivity(), R.style.DialogDim, j2).setEventKey(L()).show();
    }

    @NotNull
    public final DB K() {
        DB db = this.f76480v;
        if (db != null) {
            return db;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mDatabind");
        return null;
    }

    @NotNull
    public String L() {
        return this.f76479p;
    }

    public final void M(@NotNull DB db) {
        Intrinsics.checkNotNullParameter(db, "<set-?>");
        this.f76480v = db;
    }

    public void N(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f76479p = str;
    }

    @Override // com.govee.base_h71xx.base.fragment.BaseVmFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        M(DataBindingUtil.inflate(inflater, x(), viewGroup, false));
        K().setLifecycleOwner(this);
        return K().getRoot();
    }

    @Override // com.govee.base_h71xx.base.fragment.BaseVmFragment
    public void p() {
    }

    @Override // com.govee.base_h71xx.base.fragment.BaseVmFragment
    public void u() {
        LoadingDialog.hideDialog(L());
    }

    @Override // com.govee.base_h71xx.base.fragment.BaseVmFragment
    public void v() {
    }

    @Override // com.govee.base_h71xx.base.fragment.BaseVmFragment
    public void y() {
    }
}