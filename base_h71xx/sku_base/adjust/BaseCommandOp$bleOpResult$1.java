package com.govee.base_h71xx.sku_base.adjust;

import com.govee.base2light.pact.ble.IBleOpResult;
import com.govee.base_h71xx.sku_base.constant.BusKey;
import com.govee.base_h71xx.utils.UtlisKt;
import com.liveeventbus.LiveEventBus;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nBaseCommandOp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseCommandOp.kt\ncom/govee/base_h71xx/sku_base/adjust/BaseCommandOp$bleOpResult$1\n+ 2 LiveEventBusUtils.kt\ncom/govee/base_h71xx/utils/LiveEventBusUtilsKt\n*L\n1#1,626:1\n12#2,2:627\n*S KotlinDebug\n*F\n+ 1 BaseCommandOp.kt\ncom/govee/base_h71xx/sku_base/adjust/BaseCommandOp$bleOpResult$1\n*L\n105#1:627,2\n*E\n"})
/* loaded from: classes9.dex */
public final class BaseCommandOp$bleOpResult$1 implements IBleOpResult {
    BaseCommandOp$bleOpResult$1() {
    }

    @Override // com.govee.base2light.pact.ble.IBleOpResult
    public void bleWrite(byte b3, boolean z2) {
        this.f78069a.t().bleWrite(b3, z2);
        PlugOpCallbackManager plugOpCallbackManagerB = this.f78069a.B();
        if (plugOpCallbackManagerB != null) {
            plugOpCallbackManagerB.bleWrite(b3, z2);
        }
        UtlisKt.logi(BaseCommandOp.f78049q, "bleWrite() proCommandType = " + ((int) b3) + " ; result = " + z2);
        BaseCommandOp.m(this.f78069a, false, 1, null);
    }

    @Override // com.govee.base2light.pact.ble.IBleOpResult
    public void infoOver() {
        this.f78069a.T(1);
        BaseCommandOp.m(this.f78069a, false, 1, null);
    }

    @Override // com.govee.base2light.pact.ble.IBleOpResult
    public void noConnect() {
        this.f78069a.T(2);
        LiveEventBus.get(BusKey.f79072d, Boolean.class).g(Boolean.FALSE);
        this.f78069a.k();
        BaseCommandOp.m(this.f78069a, false, 1, null);
    }

    @Override // com.govee.base2light.pact.ble.IBleOpResult
    public void onOffChange() {
        this.f78069a.E();
    }
}