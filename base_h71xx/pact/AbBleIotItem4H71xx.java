package com.govee.base_h71xx.pact;

import com.govee.base2home.main.AbsDevice;
import com.govee.base_h71xx.pact.AbsDeviceModel4BleIotH71xx;
import com.govee.kt.ui.device.IItem;
import com.govee.kt.ui.device.base.AbsBleIotItem;
import com.govee.kt.ui.device.base.IModel;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public abstract class AbBleIotItem4H71xx<T extends AbsDeviceModel4BleIotH71xx> extends AbsBleIotItem {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbBleIotItem4H71xx(@NotNull AbsDevice device) {
        super(device);
        Intrinsics.checkNotNullParameter(device, "device");
    }

    @Override // com.govee.kt.ui.device.base.AbsLightItem
    @NotNull
    public IItem Q(@NotNull AbsDevice device) {
        Intrinsics.checkNotNullParameter(device, "device");
        return new Item4H71xx();
    }

    @Override // com.govee.kt.ui.device.base.AbsBleIotItem
    public void U(boolean z2) {
        IItem iItemL = l();
        Item4H71xx item4H71xx = iItemL instanceof Item4H71xx ? (Item4H71xx) iItemL : null;
        if (item4H71xx == null) {
            return;
        }
        IModel iModelN = N();
        AbsDeviceModel4BleIotH71xx absDeviceModel4BleIotH71xx = iModelN instanceof AbsDeviceModel4BleIotH71xx ? (AbsDeviceModel4BleIotH71xx) iModelN : null;
        if (absDeviceModel4BleIotH71xx == null) {
            return;
        }
        if (item4H71xx.V(absDeviceModel4BleIotH71xx.C0())) {
            Y(true);
        }
        if (item4H71xx.U(absDeviceModel4BleIotH71xx.B0())) {
            Y(true);
        }
        super.U(z2);
    }
}