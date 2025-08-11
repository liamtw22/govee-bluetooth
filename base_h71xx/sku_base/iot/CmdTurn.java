package com.govee.base_h71xx.sku_base.iot;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.govee.base2home.iot.AbsCmd;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Keep
/* loaded from: classes9.dex */
public final class CmdTurn extends AbsCmd {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final int cmd_turn_off = 0;
    private static final int cmd_turn_on = 1;

    @SerializedName("val")
    private int state;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public CmdTurn(boolean z2) {
        this.state = z2 ? 1 : 0;
    }

    @Override // com.govee.base2home.iot.AbsCmd
    @NotNull
    public String getCmd() {
        return "turn";
    }

    public final int getState() {
        return this.state;
    }

    public final void setState(int i2) {
        this.state = i2;
    }
}