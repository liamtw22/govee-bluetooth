package com.govee.base_h71xx.light71xx.effect;

import androidx.appcompat.app.AppCompatActivity;
import com.govee.base2home.iot.AbsCmd;
import com.govee.base2home.scenes.model.DeviceModel;
import com.govee.base2light.ble.comm.MultipleBleBytes;
import com.govee.base2light.ble.controller.AbsController;
import com.govee.base2light.rhythm.ui.AbsRhythmSimpleDiyUI;
import com.govee.base2light.rhythm.ui.AbsRhythmUI;
import com.govee.base_h71xx.light71xx.controller.DiyMultipleControl;
import com.govee.base_h71xx.light71xx.controller.LightRgbController;
import com.govee.base_h71xx.light71xx.model.LightModeInfo;
import com.govee.base_h71xx.light71xx.model.LightSubMode;
import com.govee.base_h71xx.light71xx.repository.LightRgbRepository;
import com.govee.base_h71xx.sku_base.iot.CmdMultiSync;
import com.govee.data.SkuCons;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class NlRhythmDiyUI extends AbsRhythmSimpleDiyUI {

    @NotNull
    private final ArrayList<String> P;

    @NotNull
    private final Lazy Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NlRhythmDiyUI(@NotNull AppCompatActivity ac, @NotNull DeviceModel deviceModel, @Nullable AbsRhythmUI.OnSelectChangeListener onSelectChangeListener) {
        super(ac, deviceModel, onSelectChangeListener);
        Intrinsics.checkNotNullParameter(ac, "ac");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        this.P = CollectionsKt.arrayListOf(SkuCons.f86332v, SkuCons.f86333w, SkuCons.f86334x, SkuCons.f86335y, SkuCons.f86336z, SkuCons.f86313e, SkuCons.A, SkuCons.B, SkuCons.C, SkuCons.f86321k, SkuCons.S, SkuCons.F);
        this.Q = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.effect.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NlRhythmDiyUI.I();
            }
        });
    }

    private final AbsCmd G() {
        if (!this.P.contains(this.f66656z.getSku())) {
            return new CmdMultiSync(new LightRgbController(new LightModeInfo(LightSubMode.DIY, null, null, null, 14, null)));
        }
        List<byte[]> multipleWriteBytesV1 = MultipleBleBytes.getMultipleWriteBytesV1(new DiyMultipleControl(LightRgbRepository.loadLocalDiyParams$default(H(), this.f66656z.getSku(), null, 2, null)));
        LightRgbController lightRgbController = new LightRgbController(new LightModeInfo(LightSubMode.DIY, null, null, null, 14, null));
        if (multipleWriteBytesV1 != null) {
            multipleWriteBytesV1.add(lightRgbController.getValue());
        }
        Intrinsics.checkNotNull(multipleWriteBytesV1);
        return new CmdMultiSync(multipleWriteBytesV1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LightRgbRepository I() {
        return new LightRgbRepository();
    }

    @Override // com.govee.base2light.rhythm.ui.AbsRhythmSimpleDiyUI
    @NotNull
    protected AbsController B() {
        return new LightRgbController(new LightModeInfo(LightSubMode.DIY, null, null, null, 14, null));
    }

    @Override // com.govee.base2light.rhythm.ui.AbsRhythmSimpleDiyUI
    @NotNull
    protected AbsCmd D() {
        return G();
    }

    @NotNull
    public final LightRgbRepository H() {
        return (LightRgbRepository) this.Q.getValue();
    }
}