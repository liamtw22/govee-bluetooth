package com.govee.base_h71xx.sku_base.iot;

import com.govee.base2home.iot.AbsCmd;
import com.govee.base2light.pact.iot.AbsIotOpV1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class IotOpH71xx extends AbsIotOpV1 {
    @Override // com.govee.base2light.pact.iot.AbsIotOpV1
    @NotNull
    protected String k() {
        return "status";
    }

    @Override // com.govee.base2light.pact.iot.AbsIotOpV1
    @NotNull
    protected AbsCmd l() {
        return new CmdStatus();
    }

    @Override // com.govee.base2light.pact.iot.AbsIotOpV1
    @NotNull
    protected String n() {
        return "ptReal";
    }

    @Override // com.govee.base2light.pact.iot.AbsIotOpV1
    @NotNull
    protected String o(@NotNull String cmd) {
        Intrinsics.checkNotNullParameter(cmd, "cmd");
        return Cmd.f79074a.a(cmd);
    }
}