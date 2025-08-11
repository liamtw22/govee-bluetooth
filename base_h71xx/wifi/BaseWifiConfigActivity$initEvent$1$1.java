package com.govee.base_h71xx.wifi;

import com.govee.base2home.custom.wifi.WifiListViewV1;
import com.govee.base2home.custom.wifi.WifiModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class BaseWifiConfigActivity$initEvent$1$1 implements WifiListViewV1.WifiChooseListener {
    BaseWifiConfigActivity$initEvent$1$1() {
    }

    @Override // com.govee.base2home.custom.wifi.WifiListViewV1.WifiChooseListener
    public void chooseWifi(WifiModel wifiModel) {
        Intrinsics.checkNotNullParameter(wifiModel, "wifiModel");
        if (this.f79296c.isDestroyed()) {
            return;
        }
        this.f79296c.M = true;
        this.f79296c.T2(wifiModel);
    }

    @Override // com.govee.base2home.custom.wifi.WifiListViewV1.WifiChooseListener
    public void onReadWifiListOver(List<WifiModel> wifiModels) {
        Intrinsics.checkNotNullParameter(wifiModels, "wifiModels");
        this.f79296c.onReadWifiListOver(wifiModels);
    }
}