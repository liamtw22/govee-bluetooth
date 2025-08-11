package com.govee.base_h71xx.sku_base.adjust;

import com.govee.base2light.pact.ble.AbsBleOp;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class BaseCommandOp$layout$1 implements AbsBleOp.OnStatusChangeByHeartListener {
    BaseCommandOp$layout$1() {
    }

    @Override // com.govee.base2light.pact.ble.AbsBleOp.OnStatusChangeByHeartListener
    public void onActiveReporting(byte b3, byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        PlugOpCallbackManager plugOpCallbackManagerB = this.f78071a.B();
        if (plugOpCallbackManagerB != null) {
            plugOpCallbackManagerB.onActiveReporting(b3, bytes);
        }
    }

    @Override // com.govee.base2light.pact.ble.AbsBleOp.OnStatusChangeByHeartListener
    public void onStatusChange(int i2) {
        PlugOpCallbackManager plugOpCallbackManagerB = this.f78071a.B();
        if (plugOpCallbackManagerB != null) {
            plugOpCallbackManagerB.onStatusChange(i2);
        }
    }
}