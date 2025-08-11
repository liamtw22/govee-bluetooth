package com.govee.base_h71xx.light71xx.effect;

import androidx.appcompat.app.AppCompatActivity;
import com.govee.base2home.iot.AbsCmd;
import com.govee.base2home.scenes.model.DeviceModel;
import com.govee.base2light.ble.controller.AbsController;
import com.govee.base2light.rhythm.ui.AbsRhythmColorUI;
import com.govee.base2light.rhythm.ui.AbsRhythmUI;
import com.govee.base_h71xx.light71xx.controller.LightRgbController;
import com.govee.base_h71xx.light71xx.model.LightModeInfo;
import com.govee.base_h71xx.light71xx.model.LightSubMode;
import com.govee.base_h71xx.light71xx.model.ModeColor;
import com.govee.base_h71xx.sku_base.iot.CmdMultiSync;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class NlRhythmColorUI extends AbsRhythmColorUI {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NlRhythmColorUI(@NotNull AppCompatActivity ac, @NotNull DeviceModel deviceModel, @Nullable AbsRhythmUI.OnSelectChangeListener onSelectChangeListener) {
        super(ac, deviceModel, onSelectChangeListener);
        Intrinsics.checkNotNullParameter(ac, "ac");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
    }

    private final LightRgbController S(int i2) {
        return new LightRgbController(new LightModeInfo(LightSubMode.COLOR, new ModeColor(i2, 0, 2, null), null, null, 12, null));
    }

    @Override // com.govee.base2light.rhythm.ui.AbsRhythmColorUI
    @NotNull
    protected AbsController G() {
        return S(this.M);
    }

    @Override // com.govee.base2light.rhythm.ui.AbsRhythmColorUI
    @Nullable
    protected AbsRhythmColorUI.GetColorStripInfoInterface I() {
        return null;
    }

    @Override // com.govee.base2light.rhythm.ui.AbsRhythmColorUI
    @NotNull
    protected AbsCmd J() {
        return new CmdMultiSync(S(this.M));
    }
}