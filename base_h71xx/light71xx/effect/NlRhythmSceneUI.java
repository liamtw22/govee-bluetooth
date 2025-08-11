package com.govee.base_h71xx.light71xx.effect;

import androidx.appcompat.app.AppCompatActivity;
import com.govee.base2home.iot.AbsCmd;
import com.govee.base2home.scenes.model.DeviceModel;
import com.govee.base2light.ble.controller.AbsController;
import com.govee.base2light.rhythm.ui.AbsRhythmSceneUI;
import com.govee.base2light.rhythm.ui.AbsRhythmUI;
import com.govee.base2light.rhythm.ui.EffectChooseDialog;
import com.govee.base_h71xx.light71xx.controller.LightRgbController;
import com.govee.base_h71xx.light71xx.model.LightModeInfo;
import com.govee.base_h71xx.light71xx.model.LightSubMode;
import com.govee.base_h71xx.light71xx.model.ModeScene;
import com.govee.base_h71xx.sku_base.iot.CmdMultiSync;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class NlRhythmSceneUI extends AbsRhythmSceneUI {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NlRhythmSceneUI(@NotNull AppCompatActivity ac, @NotNull DeviceModel deviceModel, @NotNull List<? extends EffectChooseDialog.ScenesItem> scenesItems, @Nullable AbsRhythmUI.OnSelectChangeListener onSelectChangeListener) {
        super(ac, deviceModel, onSelectChangeListener);
        Intrinsics.checkNotNullParameter(ac, "ac");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(scenesItems, "scenesItems");
        Z(scenesItems, false);
    }

    private final LightRgbController e0(int i2) {
        return new LightRgbController(new LightModeInfo(LightSubMode.SCENE, null, new ModeScene(i2), null, 10, null));
    }

    @Override // com.govee.base2light.rhythm.ui.AbsRhythmSceneUI
    @Nullable
    protected List<String> K() {
        return null;
    }

    @Override // com.govee.base2light.rhythm.ui.AbsRhythmSceneUI
    @NotNull
    protected AbsController L() {
        return e0(this.M);
    }

    @Override // com.govee.base2light.rhythm.ui.AbsRhythmSceneUI
    @NotNull
    protected AbsCmd P() {
        return new CmdMultiSync(e0(this.M));
    }
}