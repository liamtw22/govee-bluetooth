package com.govee.base_h71xx.airBind71xx.repository;

import com.govee.base2home.pact.Protocol;
import com.govee.base2light.pact.BleIotInfo;
import com.govee.base_h71xx.airBind71xx.model.AirHeartParser;
import com.govee.base_h71xx.airBind71xx.model.AirSensorInfo;
import com.govee.base_h71xx.base.vm.BaseRepository;
import com.govee.base_h71xx.sku_base.ble.heart.HeartChangeModeParser;
import com.govee.base_h71xx.sku_base.ble.heart.IParserCallback;
import com.govee.base_h71xx.sku_base.net.SkuNet;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.govee.base_h71xx.sku_base.net.bean.ThermometerBindRequest;
import com.ihoment.base2app.Cache;
import com.ihoment.base2app.network.Network;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes8.dex */
public final class AirBindRepo extends BaseRepository {
    public final void a(@NotNull BleIotInfo info, @NotNull ResponseSupportDevice.Device device) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(device, "device");
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        sb.append(jCurrentTimeMillis);
        String string = sb.toString();
        String sku = info.sku;
        Intrinsics.checkNotNullExpressionValue(sku, "sku");
        String device2 = info.device;
        Intrinsics.checkNotNullExpressionValue(device2, "device");
        ThermometerBindRequest thermometerBindRequest = new ThermometerBindRequest(string, sku, device2, device.getSku(), device.getDevice());
        ((SkuNet) Cache.get(SkuNet.class)).bindThermometer(thermometerBindRequest).enqueue(new Network.IHCallBack(thermometerBindRequest));
    }

    @Nullable
    public final HeartChangeModeParser b(int i2, @NotNull Protocol protocol, @NotNull IParserCallback<Integer> callback) {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (i2 != 72 && i2 != 79 && i2 != 118 && i2 != 160) {
            switch (i2) {
                case 223:
                case 224:
                case 225:
                case 226:
                    break;
                default:
                    return null;
            }
        }
        return new HeartChangeModeParser(1, 0, callback, 2, null);
    }

    @Nullable
    public final AirHeartParser c(int i2, @NotNull Protocol protocol, @NotNull IParserCallback<AirSensorInfo> callback) {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (i2 != 72 && i2 != 79 && i2 != 118 && i2 != 160) {
            switch (i2) {
                case 223:
                case 224:
                case 225:
                case 226:
                    break;
                default:
                    return null;
            }
        }
        return new AirHeartParser(2, 6, callback, i2);
    }
}