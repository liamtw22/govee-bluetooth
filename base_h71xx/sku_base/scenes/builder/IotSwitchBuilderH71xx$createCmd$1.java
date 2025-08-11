package com.govee.base_h71xx.sku_base.scenes.builder;

import com.govee.base2home.iot.protype.IotMsgProType;
import com.govee.base2home.iot.protype.v2.IotMsgV2;
import com.govee.base2home.scenes.BaseCmd;
import com.govee.base2home.scenes.ICmdCallBack;
import com.ihoment.base2app.util.JsonUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class IotSwitchBuilderH71xx$createCmd$1 extends BaseCmd {

    /* renamed from: a */
    final /* synthetic */ String[] f79102a;

    /* renamed from: b */
    final /* synthetic */ String f79103b;

    IotSwitchBuilderH71xx$createCmd$1(String[] strArr, String str) {
        strArrH = strArr;
        str = str;
    }

    @Override // com.govee.base2home.scenes.BaseCmd, com.govee.base2home.scenes.ICmd
    public String getIotCmd() {
        String str = strArrH[1];
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        return str;
    }

    @Override // com.govee.base2home.scenes.BaseCmd, com.govee.base2home.scenes.ICmd
    public IotMsgProType getIotProType() {
        return IotMsgProType.V2;
    }

    @Override // com.govee.base2home.scenes.BaseCmd, com.govee.base2home.scenes.ICmd
    public boolean parseMsg(String jsonStr, ICmdCallBack callBack) {
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        IotMsgV2 iotMsgV2 = (IotMsgV2) JsonUtil.fromJson(jsonStr, IotMsgV2.class);
        if (iotMsgV2 == null || !Intrinsics.areEqual(str, iotMsgV2.transaction)) {
            return false;
        }
        callBack.onResult(Intrinsics.areEqual("status", iotMsgV2.getCmd()));
        return true;
    }
}