package com.govee.base_h71xx.sku_base.scenes.builder;

import com.govee.base2home.iot.protype.IotMsgProType;
import com.govee.base2home.iot.protype.v2.IotMsgV2;
import com.govee.base2home.scenes.BaseCmd;
import com.govee.base2home.scenes.ICmd;
import com.govee.base2home.scenes.ICmdCallBack;
import com.govee.base2home.scenes.builder.CmdBuilder;
import com.govee.base2home.scenes.builder.model.SwitchModel;
import com.govee.base_h71xx.sku_base.iot.CmdTurn;
import com.ihoment.base2app.util.JsonUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class IotSwitchBuilderH71xx extends IotCmdBuilderH71xx<SwitchModel> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IotSwitchBuilderH71xx(@NotNull String[] supportKeysArray) {
        super(supportKeysArray);
        Intrinsics.checkNotNullParameter(supportKeysArray, "supportKeysArray");
    }

    @Override // com.govee.base2home.scenes.builder.CmdBuilder
    @NotNull
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public ICmd d(@NotNull SwitchModel mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        final String[] strArrH = CmdBuilder.h(new CmdTurn(mode.f34211g), mode.f34197a);
        final String str = strArrH[0];
        return new BaseCmd() { // from class: com.govee.base_h71xx.sku_base.scenes.builder.IotSwitchBuilderH71xx$createCmd$1
            @Override // com.govee.base2home.scenes.BaseCmd, com.govee.base2home.scenes.ICmd
            public String getIotCmd() {
                String str2 = strArrH[1];
                Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
                return str2;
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
        };
    }
}