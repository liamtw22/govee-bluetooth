package com.govee.base_h71xx.airBind71xx.repository;

import com.govee.base2home.pact.Protocol;
import com.govee.base2light.ble.BleUtil;
import com.govee.base2light.ble.controller.AbsSingleController;
import com.govee.base2light.pact.BleIotInfo;
import com.govee.base_h71xx.airBind71xx.config.IAirBindConfig;
import com.govee.base_h71xx.airBind71xx.model.AirHeartParser;
import com.govee.base_h71xx.airBind71xx.model.AirSensorInfo;
import com.govee.base_h71xx.airBind71xx.model.AutoModeControllerV2;
import com.govee.base_h71xx.airBind71xx.model.BindEvent;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.base_h71xx.sku_base.ble.controller.BindTemperatureController;
import com.govee.base_h71xx.sku_base.ble.heart.HeartChangeModeParser;
import com.govee.base_h71xx.sku_base.ble.heart.IParserCallback;
import com.govee.base_h71xx.sku_base.net.SkuNet;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.govee.base_h71xx.sku_base.net.bean.ThermometerBindRequest;
import com.govee.ctlchannel.core.SourceType;
import com.govee.ctlchannel.message.GMessage;
import com.govee.ctlchannel.message.ParserAdapter;
import com.govee.skubusiness.repo.BaseShareRepo;
import com.ihoment.base2app.Cache;
import com.ihoment.base2app.network.Network;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes8.dex */
public final class AirBindRepoV1 extends BaseShareRepo {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private final MutableStateFlow<BindEvent> f76007c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private final StateFlow<BindEvent> f76008d;

    /* renamed from: e, reason: collision with root package name */
    @Nullable
    private Function1<? super AirSensorInfo, Unit> f76009e;

    @Nullable
    private IAirBindConfig f;

    public AirBindRepoV1() {
        MutableStateFlow<BindEvent> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.f76007c = MutableStateFlow;
        this.f76008d = FlowKt.asStateFlow(MutableStateFlow);
    }

    @Override // com.govee.skubusiness.repo.IShareRepo
    @NotNull
    public List<GMessage<?>> delayMessages() {
        return new ArrayList();
    }

    public final void g(@NotNull BleIotInfo info, @NotNull ResponseSupportDevice.Device device) {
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
    public final Function1<AirSensorInfo, Unit> h() {
        return this.f76009e;
    }

    @NotNull
    public final StateFlow<BindEvent> i() {
        return this.f76008d;
    }

    @Override // com.govee.skubusiness.repo.IShareRepo
    public void initRepoInfo() {
    }

    @Nullable
    public final HeartChangeModeParser j(int i2, @NotNull Protocol protocol, @NotNull IParserCallback<Integer> callback) {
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
    public final AirHeartParser k(int i2, @NotNull Protocol protocol, @NotNull IParserCallback<AirSensorInfo> callback) {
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

    public final void l(@Nullable Function1<? super AirSensorInfo, Unit> function1) {
        this.f76009e = function1;
    }

    @Override // com.govee.skubusiness.repo.IShareRepo
    @Nullable
    public ParserAdapter<?> loadParser(byte b3, byte b5, @Nullable UUID uuid) {
        if (b5 == BleProtocolConstants.f77953a.A()) {
            return new ParserAdapter<BindEvent>() { // from class: com.govee.base_h71xx.airBind71xx.repository.AirBindRepoV1.loadParser.1
                @Override // com.govee.ctlchannel.message.ParserAdapter, com.govee.ctlchannel.resp.IParser
                public Object transObj4Ble(byte[] bArr, byte b6, byte b7, SourceType sourceType, Continuation<? super BindEvent> continuation) {
                    byte[] bArrCopyOfRange = ArraysKt.copyOfRange(bArr, 0, 6);
                    String addressBytes = BleUtil.toAddressBytes(bArrCopyOfRange, false);
                    boolean z2 = BleUtil.getSignedInt(bArrCopyOfRange, false) != 0;
                    Intrinsics.checkNotNull(addressBytes);
                    BindEvent bindEvent = new BindEvent(z2, addressBytes, sourceType);
                    AirBindRepoV1.this.f76007c.d(bindEvent);
                    return bindEvent;
                }
            };
        }
        IAirBindConfig iAirBindConfig = this.f;
        if (iAirBindConfig == null || b5 != iAirBindConfig.getIotAirQualityReadCmd()) {
            return null;
        }
        return new ParserAdapter<AirSensorInfo>() { // from class: com.govee.base_h71xx.airBind71xx.repository.AirBindRepoV1.loadParser.2
            @Override // com.govee.ctlchannel.message.ParserAdapter, com.govee.ctlchannel.resp.IParser
            public Object transObj4Ble(byte[] bArr, byte b6, byte b7, SourceType sourceType, Continuation<? super AirSensorInfo> continuation) {
                IAirBindConfig iAirBindConfig2 = AirBindRepoV1.this.f;
                AirSensorInfo iotAirQualityBytes = iAirBindConfig2 != null ? iAirBindConfig2.parseIotAirQualityBytes(bArr) : null;
                Function1<AirSensorInfo, Unit> function1H = AirBindRepoV1.this.h();
                if (function1H != null) {
                    function1H.invoke(iotAirQualityBytes);
                }
                return iotAirQualityBytes;
            }
        };
    }

    public final void m(@NotNull IAirBindConfig skuConfig) {
        Intrinsics.checkNotNullParameter(skuConfig, "skuConfig");
        this.f = skuConfig;
    }

    @Override // com.govee.skubusiness.repo.IShareRepo
    @NotNull
    public List<GMessage<?>> necessaryMessages() {
        return BaseShareRepo.covertController2BleMsg$default(this, new AbsSingleController[]{new BindTemperatureController(null, 1, null), new AutoModeControllerV2(null, 1, null)}, null, 2, null);
    }
}