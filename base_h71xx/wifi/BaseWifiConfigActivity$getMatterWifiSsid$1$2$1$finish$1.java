package com.govee.base_h71xx.wifi;

import com.govee.matter.pair.Dialog4ChangeWifiRemind;
import com.govee.matter.pair.MatterInfo;
import com.ihoment.base2app.ext.ExtKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class BaseWifiConfigActivity$getMatterWifiSsid$1$2$1$finish$1 implements Dialog4ChangeWifiRemind.OnUseMatterWifiListener {
    BaseWifiConfigActivity$getMatterWifiSsid$1$2$1$finish$1() {
    }

    @Override // com.govee.matter.pair.Dialog4ChangeWifiRemind.OnUseMatterWifiListener
    public void onUseMatterWifi() {
        Dialog4ChangeWifiRemind dialog4ChangeWifiRemindZ2;
        Dialog4ChangeWifiRemind dialog4ChangeWifiRemindZ22 = baseWifiConfigActivity3.Z2();
        if (ExtKt.isTrue(dialog4ChangeWifiRemindZ22 != null ? Boolean.valueOf(dialog4ChangeWifiRemindZ22.isShowing()) : null) && (dialog4ChangeWifiRemindZ2 = baseWifiConfigActivity3.Z2()) != null) {
            dialog4ChangeWifiRemindZ2.hide();
        }
        BaseWifiConfigActivity baseWifiConfigActivity = baseWifiConfigActivity3;
        MatterInfo matterInfo = baseWifiConfigActivity.k1;
        Intrinsics.checkNotNull(matterInfo);
        baseWifiConfigActivity.M3(matterInfo.getWifiSsid(), "GoveePassword");
    }
}