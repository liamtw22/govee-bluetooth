package com.govee.base_h71xx.temp71xx.repository;

import com.govee.base2home.pact.Protocol;
import com.govee.base2light.pact.BleIotInfo;
import com.govee.base_h71xx.base.vm.BaseRepository;
import com.govee.base_h71xx.sku_base.adjust.component.bean.ThermometerSensorInfo;
import com.govee.base_h71xx.sku_base.ble.heart.HeartChangeModeParser;
import com.govee.base_h71xx.sku_base.ble.heart.IParserCallback;
import com.govee.base_h71xx.sku_base.net.SkuNet;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.govee.base_h71xx.sku_base.net.bean.ThermometerBindRequest;
import com.govee.base_h71xx.temp71xx.model.ThermHeartParser;
import com.ihoment.base2app.Cache;
import com.ihoment.base2app.network.Network;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class TempRepo extends BaseRepository {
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

    @NotNull
    public final HeartChangeModeParser b(int i2, @NotNull Protocol protocol, @NotNull IParserCallback<Integer> callback) {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (i2 == 81) {
            return new HeartChangeModeParser(5, 0, callback, 2, null);
        }
        if (i2 != 126 && i2 != 129 && i2 != 147) {
            if (i2 != 170) {
                if (i2 == 251 || i2 == 297 || i2 == 200 || i2 == 201) {
                    return new HeartChangeModeParser(-1, 0, callback, 2, null);
                }
                if (i2 != 232 && i2 != 233) {
                    if (i2 != 308 && i2 == 309) {
                        return new HeartChangeModeParser(1, 0, callback, 2, null);
                    }
                    return new HeartChangeModeParser(1, 0, callback, 2, null);
                }
            }
            return new HeartChangeModeParser(-1, 0, callback, 2, null);
        }
        return new HeartChangeModeParser(1, 0, callback, 2, null);
    }

    @NotNull
    public final ThermHeartParser c(int i2, @NotNull Protocol protocol, @NotNull IParserCallback<ThermometerSensorInfo> callback) {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (i2 == 81) {
            return new ThermHeartParser(1, 8, i2, callback);
        }
        if (i2 != 126 && i2 != 129 && i2 != 147) {
            if (i2 == 170) {
                return new ThermHeartParser(1, 5, i2, callback);
            }
            if (i2 == 251 || i2 == 297 || i2 == 200 || i2 == 201) {
                return new ThermHeartParser(0, 5, i2, callback);
            }
            if (i2 == 232 || i2 == 233) {
                return new ThermHeartParser(0, 5, i2, callback);
            }
            if (i2 != 308 && i2 == 309) {
                return new ThermHeartParser(2, 6, i2, callback);
            }
            return new ThermHeartParser(2, 6, i2, callback);
        }
        return new ThermHeartParser(2, 6, i2, callback);
    }
}