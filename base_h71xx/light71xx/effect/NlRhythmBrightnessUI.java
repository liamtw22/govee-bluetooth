package com.govee.base_h71xx.light71xx.effect;

import androidx.appcompat.app.AppCompatActivity;
import com.govee.base2home.iot.AbsCmd;
import com.govee.base2home.scenes.model.DeviceModel;
import com.govee.base2light.ble.controller.AbsController;
import com.govee.base2light.rhythm.ui.AbsRhythmBrightnessUI;
import com.govee.base2light.rhythm.ui.AbsRhythmUI;
import com.govee.base_h71xx.light71xx.controller.BrightnessOnOffController;
import com.govee.base_h71xx.light71xx.model.BrightnessOnOff;
import com.govee.base_h71xx.sku_base.iot.CmdMultiSync;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class NlRhythmBrightnessUI extends AbsRhythmBrightnessUI {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NlRhythmBrightnessUI(@NotNull AppCompatActivity ac, @NotNull DeviceModel deviceModel, @Nullable AbsRhythmUI.OnSelectChangeListener onSelectChangeListener) {
        super(ac, deviceModel, onSelectChangeListener);
        Intrinsics.checkNotNullParameter(ac, "ac");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
    }

    @Override // com.govee.base2light.rhythm.ui.AbsRhythmBrightnessUI
    @NotNull
    protected AbsController D() {
        return new BrightnessOnOffController(new BrightnessOnOff(0, this.S, true, 1, null));
    }

    @Override // com.govee.base2light.rhythm.ui.AbsRhythmBrightnessUI
    @NotNull
    protected AbsCmd F() {
        return new CmdMultiSync(new BrightnessOnOffController(new BrightnessOnOff(0, this.S, true, 1, null)));
    }
}