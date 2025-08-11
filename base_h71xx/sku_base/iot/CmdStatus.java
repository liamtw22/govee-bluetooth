package com.govee.base_h71xx.sku_base.iot;

import com.govee.base2home.iot.AbsCmd;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class CmdStatus extends AbsCmd {
    @Override // com.govee.base2home.iot.AbsCmd
    @NotNull
    public String getCmd() {
        return "status";
    }
}