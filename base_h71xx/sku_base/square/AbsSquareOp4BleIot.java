package com.govee.base_h71xx.sku_base.square;

import android.content.Context;
import com.govee.base2home.main.AbsDevice;
import com.govee.base2light.ac.diy.DiyShare;
import com.govee.base2light.ac.diy.IDiyOp;
import com.govee.base2light.ac.diy.v1.EffectCodes;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public abstract class AbsSquareOp4BleIot implements IDiyOp {
    @Nullable
    public Void a(@NotNull AbsDevice absDevice) {
        Intrinsics.checkNotNullParameter(absDevice, "absDevice");
        return null;
    }

    @Override // com.govee.base2light.ac.diy.IDiyOp
    public boolean applyDiyEffect(@Nullable Context context, @NotNull AbsDevice absDevice, @NotNull DiyShare diyShare, boolean z2) {
        Intrinsics.checkNotNullParameter(absDevice, "absDevice");
        Intrinsics.checkNotNullParameter(diyShare, "diyShare");
        return false;
    }

    @NotNull
    protected abstract int[] b();

    @Override // com.govee.base2light.ac.effect.IEffectOp, com.govee.base2light.ac.diy.ISmartRoomOp
    @NotNull
    public String getKey() {
        StringBuilder sb = new StringBuilder();
        for (int i2 : b()) {
            sb.append(i2);
            sb.append("_");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.govee.base2light.ac.diy.ISquareOp
    public /* bridge */ /* synthetic */ EffectCodes getSupportDiyEffectCode(AbsDevice absDevice) {
        return (EffectCodes) a(absDevice);
    }

    @Override // com.govee.base2light.ac.diy.ISquareOp
    @NotNull
    public String getWifiOnlineCmd() {
        return "online";
    }

    @Override // com.govee.base2light.ac.diy.ISquareOp
    public boolean isWifiLight() {
        return true;
    }

    @Override // com.govee.base2light.ac.effect.IEffectOp
    public boolean support(@NotNull AbsDevice absDevice, int i2) {
        Intrinsics.checkNotNullParameter(absDevice, "absDevice");
        int goodsType = absDevice.getGoodsType();
        for (int i3 : b()) {
            if (i3 == goodsType) {
                return true;
            }
        }
        return false;
    }

    @Override // com.govee.base2light.ac.diy.IDiyOp
    public boolean supportDiyEffect(@NotNull AbsDevice absDevice, @Nullable int[] iArr) {
        Intrinsics.checkNotNullParameter(absDevice, "absDevice");
        return false;
    }

    @Override // com.govee.base2light.ac.diy.ISquareOp
    public int supportRandomColorSize(@NotNull AbsDevice absDevice) {
        Intrinsics.checkNotNullParameter(absDevice, "absDevice");
        return -1;
    }

    @Override // com.govee.base2light.ac.diy.ISquareOp
    @NotNull
    public int[] supportScenesOpSet(@NotNull AbsDevice absDevice) {
        Intrinsics.checkNotNullParameter(absDevice, "absDevice");
        return new int[0];
    }
}