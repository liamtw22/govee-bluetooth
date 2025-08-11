package com.govee.base_h71xx.temp71xx.view;

import androidx.lifecycle.MutableLiveData;
import com.govee.base_h71xx.temp71xx.model.ThermExpandInfo;
import com.govee.base_h71xx.temp71xx.viewModel.TempCtrShareVm;
import com.ihoment.base2app.dialog.BaseDialog;

/* loaded from: classes9.dex */
public final class ThDialogPlugin$showUnBindDialog$2 implements BaseDialog.DialogLifeCycle {
    ThDialogPlugin$showUnBindDialog$2() {
    }

    @Override // com.ihoment.base2app.dialog.BaseDialog.DialogLifeCycle
    public void onDialogDismiss(String str) {
        ThermExpandInfo thermExpandInfoD0;
        MutableLiveData<Boolean> mutableLiveDataX;
        TempCtrShareVm tempCtrShareVmD = this.f79227c.d();
        if (tempCtrShareVmD != null) {
            tempCtrShareVmD.rmBindDevSp();
        }
        TempCtrShareVm tempCtrShareVmD2 = this.f79227c.d();
        if (tempCtrShareVmD2 == null || (thermExpandInfoD0 = tempCtrShareVmD2.d0()) == null || (mutableLiveDataX = thermExpandInfoD0.x()) == null) {
            return;
        }
        mutableLiveDataX.postValue(Boolean.FALSE);
    }

    @Override // com.ihoment.base2app.dialog.BaseDialog.DialogLifeCycle
    public void onDialogShow(String str) {
    }
}