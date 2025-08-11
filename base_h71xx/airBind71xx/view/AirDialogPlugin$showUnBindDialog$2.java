package com.govee.base_h71xx.airBind71xx.view;

import com.govee.base_h71xx.airBind71xx.model.AirExpandInfo;
import com.ihoment.base2app.dialog.BaseDialog;
import com.ihoment.base2app.ext.MainThreadLiveData;

/* loaded from: classes8.dex */
public final class AirDialogPlugin$showUnBindDialog$2 implements BaseDialog.DialogLifeCycle {
    AirDialogPlugin$showUnBindDialog$2() {
    }

    @Override // com.ihoment.base2app.dialog.BaseDialog.DialogLifeCycle
    public void onDialogDismiss(String str) {
        AirExpandInfo airExpandInfo;
        MainThreadLiveData<Boolean> mainThreadLiveDataE;
        IAirDialogPlugin iAirDialogPlugin = this.f76064c.f76061d;
        if (iAirDialogPlugin != null) {
            iAirDialogPlugin.rmBindDevSp();
        }
        IAirDialogPlugin iAirDialogPlugin2 = this.f76064c.f76061d;
        if (iAirDialogPlugin2 == null || (airExpandInfo = iAirDialogPlugin2.getAirExpandInfo()) == null || (mainThreadLiveDataE = airExpandInfo.E()) == null) {
            return;
        }
        mainThreadLiveDataE.postValue(Boolean.FALSE);
    }

    @Override // com.ihoment.base2app.dialog.BaseDialog.DialogLifeCycle
    public void onDialogShow(String str) {
    }
}