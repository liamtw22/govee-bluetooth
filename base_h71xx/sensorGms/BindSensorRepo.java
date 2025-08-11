package com.govee.base_h71xx.sensorGms;

import com.govee.base2light.ble.controller.AbsSingleController;
import com.govee.base_h71xx.airBind71xx.model.AutoModeControllerV2;
import com.govee.base_h71xx.sku_base.ble.controller.BindTemperatureController;
import com.govee.ctlchannel.message.GMessage;
import com.govee.ctlchannel.message.ParserAdapter;
import com.govee.skubusiness.repo.BaseShareRepo;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class BindSensorRepo extends BaseShareRepo {
    @Override // com.govee.skubusiness.repo.IShareRepo
    @NotNull
    public List<GMessage<?>> delayMessages() {
        return new ArrayList();
    }

    public final void g() {
    }

    @Override // com.govee.skubusiness.repo.IShareRepo
    public void initRepoInfo() {
    }

    @Override // com.govee.skubusiness.repo.IShareRepo
    @Nullable
    public ParserAdapter<?> loadParser(byte b3, byte b5, @Nullable UUID uuid) {
        return null;
    }

    @Override // com.govee.skubusiness.repo.IShareRepo
    @NotNull
    public List<GMessage<?>> necessaryMessages() {
        return BaseShareRepo.covertController2BleMsg$default(this, new AbsSingleController[]{new BindTemperatureController(null, 1, null), new AutoModeControllerV2(null, 1, null)}, null, 2, null);
    }
}