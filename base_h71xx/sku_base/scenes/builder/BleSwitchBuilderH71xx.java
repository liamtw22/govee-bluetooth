package com.govee.base_h71xx.sku_base.scenes.builder;

import com.govee.base2home.scenes.IBleCmd;
import com.govee.base2home.scenes.builder.model.SwitchModel;
import com.govee.base2light.ble.controller.SwitchController;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class BleSwitchBuilderH71xx extends BleCmdBuilderH71xx<SwitchModel> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BleSwitchBuilderH71xx(@NotNull String[] supportKeysArray, @NotNull UUID pServiceUuid, @NotNull UUID pCharacteristicUUID) {
        super(supportKeysArray, pServiceUuid, pCharacteristicUUID);
        Intrinsics.checkNotNullParameter(supportKeysArray, "supportKeysArray");
        Intrinsics.checkNotNullParameter(pServiceUuid, "pServiceUuid");
        Intrinsics.checkNotNullParameter(pCharacteristicUUID, "pCharacteristicUUID");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] k(SwitchModel switchModel) {
        return new SwitchController(switchModel.f34211g).getValue();
    }

    @Override // com.govee.base2home.scenes.builder.BleCmdBuilder
    @NotNull
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public IBleCmd d(@NotNull final SwitchModel switchModel) {
        Intrinsics.checkNotNullParameter(switchModel, "switchModel");
        return new IBleCmd() { // from class: com.govee.base_h71xx.sku_base.scenes.builder.a
            @Override // com.govee.base2home.scenes.IBleCmd
            public final byte[] getBleCmd() {
                return BleSwitchBuilderH71xx.k(switchModel);
            }
        };
    }
}