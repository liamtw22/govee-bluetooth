package com.govee.base_h71xx.airBind71xx.viewModel;

import androidx.activity.ComponentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.govee.base2home.analytics.ParamFixedValue;
import com.govee.base2home.pact.Protocol;
import com.govee.base2kt.utils.BleUtils;
import com.govee.base_h71xx.airBind71xx.config.AirBindEventMgr;
import com.govee.base_h71xx.airBind71xx.config.IAirBindConfig;
import com.govee.base_h71xx.airBind71xx.model.AirExpandInfo;
import com.govee.base_h71xx.airBind71xx.model.AirSensorInfo;
import com.govee.base_h71xx.airBind71xx.model.AirValueEvent;
import com.govee.base_h71xx.airBind71xx.model.EventBusExKt;
import com.govee.base_h71xx.airBind71xx.model.IotAirQualityReadController;
import com.govee.base_h71xx.airBind71xx.repository.AirBindKVImpl;
import com.govee.base_h71xx.airBind71xx.repository.AirBindRepoV1;
import com.govee.base_h71xx.airBind71xx.utils.AirDevCalcuUtils;
import com.govee.base_h71xx.airBind71xx.utils.IotGetAirValueHelper;
import com.govee.base_h71xx.airBind71xx.view.AirDialogPlugin;
import com.govee.base_h71xx.airBind71xx.view.IAirDialogPlugin;
import com.govee.base_h71xx.airBind71xx.viewModel.AirBindHelper;
import com.govee.base_h71xx.base.utils.KtExKt;
import com.govee.base_h71xx.sku_base.adjust.BaseCommandOp;
import com.govee.base_h71xx.sku_base.ble.controller.BindTemperatureController;
import com.govee.base_h71xx.sku_base.ble.controller.UnbindTemperatureController;
import com.govee.base_h71xx.sku_base.ble.heart.HeartPluginImpl;
import com.govee.base_h71xx.sku_base.ble.heart.HeartPluginRouter;
import com.govee.base_h71xx.sku_base.ble.heart.IParserCallback;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.govee.base_h71xx.utils.RecordUtilsKt;
import com.govee.base_h71xx.utils.UtlisKt;
import com.govee.ctlchannel.message.Gmsg4Controller;
import com.govee.ctlchannel.req.IReq;
import com.govee.ctlchannel.resp.ApiResponse;
import com.govee.mvvm.base.viewmodel.BaseViewModel;
import com.govee.skubusiness.viewmodel.BaseSkuSharedViewModel;
import com.govee.skubusiness.viewmodel.BaseSkuSubViewModel;
import com.govee.ui.R;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.ResUtil;
import com.liveeventbus.LiveEventBus;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Dispatchers;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nAirBindShareVmV1.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AirBindShareVmV1.kt\ncom/govee/base_h71xx/airBind71xx/viewModel/AirBindShareVmV1\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n+ 3 LiveEventBusUtils.kt\ncom/govee/base_h71xx/utils/LiveEventBusUtilsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,497:1\n32#2,4:498\n18#2,4:502\n32#2,4:506\n46#2,4:510\n32#2,4:514\n18#2,4:521\n18#2,4:525\n18#2,4:529\n18#2,4:533\n18#2,4:537\n32#2,4:541\n32#2,4:545\n12#3,2:518\n1#4:520\n*S KotlinDebug\n*F\n+ 1 AirBindShareVmV1.kt\ncom/govee/base_h71xx/airBind71xx/viewModel/AirBindShareVmV1\n*L\n225#1:498,4\n303#1:502,4\n381#1:506,4\n396#1:510,4\n405#1:514,4\n492#1:521,4\n283#1:525,4\n354#1:529,4\n331#1:533,4\n369#1:537,4\n409#1:541,4\n419#1:545,4\n447#1:518,2\n*E\n"})
/* loaded from: classes8.dex */
public final class AirBindShareVmV1 extends BaseSkuSubViewModel<AirBindRepoV1> implements IAirDialogPlugin, IParserCallback<Object> {

    @NotNull
    public static final Companion R = new Companion(null);
    private boolean H;

    @Nullable
    private AirBindHelper L;

    @Nullable
    private ResponseSupportDevice.Device M;
    private boolean N;
    private IAirBindConfig P;

    @NotNull
    private IotGetAirValueHelper B = new IotGetAirValueHelper();

    @NotNull
    private AtomicBoolean G = new AtomicBoolean(false);

    @NotNull
    private final AirExpandInfo Q = new AirExpandInfo() { // from class: com.govee.base_h71xx.airBind71xx.viewModel.AirBindShareVmV1$mAirExpandInfo$1
        @Override // com.govee.base_h71xx.airBind71xx.model.AirExpandInfo, com.govee.base_h71xx.airBind71xx.model.IAirExpend
        public void onSensorChange(boolean z2) {
            super.onSensorChange(z2);
            if (z2 && I()) {
                SafeLog.Companion companion = SafeLog.Companion;
                String strH = H();
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.e(strH, "如果是绑定切换到未绑定，可能是另一个手机解绑的");
                }
                this.f76111n.V();
            }
        }
    };

    @SourceDebugExtension({"SMAP\nAirBindShareVmV1.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AirBindShareVmV1.kt\ncom/govee/base_h71xx/airBind71xx/viewModel/AirBindShareVmV1$Companion\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,497:1\n18#2,4:498\n*S KotlinDebug\n*F\n+ 1 AirBindShareVmV1.kt\ncom/govee/base_h71xx/airBind71xx/viewModel/AirBindShareVmV1$Companion\n*L\n70#1:498,4\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AirBindShareVmV1 a(@NotNull BaseSkuSharedViewModel<?, ?> baseSkuVm, @NotNull ComponentActivity activity, @NotNull IAirBindConfig skuConfig) {
            Intrinsics.checkNotNullParameter(baseSkuVm, "baseSkuVm");
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(skuConfig, "skuConfig");
            AirBindShareVmV1 airBindShareVmV1 = (AirBindShareVmV1) new ViewModelProvider(activity).get(AirBindShareVmV1.class);
            if (airBindShareVmV1.N) {
                return airBindShareVmV1;
            }
            airBindShareVmV1.T(skuConfig, HeartPluginImpl.f78637d.a(activity));
            new AirDialogPlugin().e(activity, airBindShareVmV1, skuConfig);
            airBindShareVmV1.A(baseSkuVm);
            SafeLog.Companion companion = SafeLog.Companion;
            if (!LogInfra.openLog() && !SafeLog.BLE_BROADCAST_LOG_OPEN) {
                return airBindShareVmV1;
            }
            LogInfra.Log.d("NlCtrShareVmNew", "注册NlCtrShareVmNew到共享vm");
            return airBindShareVmV1;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O() {
        this.B.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P(String str) {
        AirBindHelper airBindHelper = this.L;
        if (airBindHelper != null) {
            airBindHelper.a(str);
        }
    }

    private final AirDevCalcuUtils R() {
        AirDevCalcuUtils value = AirDevCalcuUtils.parseValue(this.Q.i() ? this.Q.r() : this.Q.s());
        AirSensorInfo value2 = this.Q.x().getValue();
        if (value2 != null && value2.p()) {
            w();
            AirValueEvent airValueEvent = new AirValueEvent(value.a());
            String sku = w().sku;
            Intrinsics.checkNotNullExpressionValue(sku, "sku");
            String device = w().device;
            Intrinsics.checkNotNullExpressionValue(device, "device");
            LiveEventBus.get(EventBusExKt.airBindValueKey(sku, device), AirValueEvent.class).g(airValueEvent);
        }
        return value;
    }

    private final void U(byte[] bArr) {
        IAirBindConfig iAirBindConfig = this.P;
        if (iAirBindConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSkuConfig");
            iAirBindConfig = null;
        }
        W(iAirBindConfig.parseIotAirQualityBytes(bArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void W(AirSensorInfo airSensorInfo) {
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.v(strG, "刷新传递最新空气质量信息 " + KtExKt.toJson(airSensorInfo));
        }
        this.Q.W(airSensorInfo);
        if (this.Q.x().hasActiveObservers()) {
            return;
        }
        R();
    }

    private final void X() {
        Q().p(new Function1() { // from class: com.govee.base_h71xx.airBind71xx.viewModel.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AirBindShareVmV1.Y(this.f76136c, (ResponseSupportDevice.Device) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y(final AirBindShareVmV1 airBindShareVmV1, ResponseSupportDevice.Device bindDev) {
        Intrinsics.checkNotNullParameter(bindDev, "bindDev");
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = airBindShareVmV1.g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(strG, "执行绑定设备 :" + bindDev.getBleAddress());
        }
        airBindShareVmV1.M = bindDev;
        airBindShareVmV1.Q.X(bindDev);
        final BindTemperatureController bindTemperatureController = new BindTemperatureController(bindDev.getBleAddress());
        airBindShareVmV1.sendMessage(new Gmsg4Controller<Object>(airBindShareVmV1, bindTemperatureController) { // from class: com.govee.base_h71xx.airBind71xx.viewModel.AirBindShareVmV1$registerBindDevListener$1$msg$1
            {
                IAirBindConfig iAirBindConfig = null;
                IAirBindConfig iAirBindConfig2 = airBindShareVmV1.P;
                if (iAirBindConfig2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSkuConfig");
                } else {
                    iAirBindConfig = iAirBindConfig2;
                }
                e0(iAirBindConfig.isMultiSync());
            }

            @Override // com.govee.ctlchannel.message.GMessage, com.govee.ctlchannel.req.IReq
            public byte[] checkSameHeadBytesIot() {
                return getSendBytes().length == 0 ? new byte[0] : ArraysKt.plus(ArraysKt.plus(new byte[0], (byte) -86), (byte) 8);
            }
        }, new Function2() { // from class: com.govee.base_h71xx.airBind71xx.viewModel.u
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AirBindShareVmV1.Z(this.f76137c, ((Boolean) obj).booleanValue(), (ApiResponse) obj2);
            }
        });
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z(AirBindShareVmV1 airBindShareVmV1, boolean z2, ApiResponse apiResponse) {
        Intrinsics.checkNotNullParameter(apiResponse, "<unused var>");
        if (z2) {
            SafeLog.Companion companion = SafeLog.Companion;
            String strG = airBindShareVmV1.g();
            Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(strG, "绑定设备成功回调");
            }
            airBindShareVmV1.h0();
            airBindShareVmV1.Q.w().postValue(Boolean.TRUE);
            airBindShareVmV1.Q().k(true, "");
        } else {
            airBindShareVmV1.Q().k(false, ResUtil.getString(R.string.h721214_iot_disconnect));
        }
        airBindShareVmV1.M = null;
        return Unit.f141676a;
    }

    private final void a0() {
        Q().q(new Function1() { // from class: com.govee.base_h71xx.airBind71xx.viewModel.s
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AirBindShareVmV1.b0(this.f76135c, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b0(AirBindShareVmV1 airBindShareVmV1, String unBindBleAddress) {
        Intrinsics.checkNotNullParameter(unBindBleAddress, "unBindBleAddress");
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = airBindShareVmV1.g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(strG, "onSendUnbindThEvent() bleAddress = " + unBindBleAddress);
        }
        airBindShareVmV1.c0(true);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c0(final boolean z2) {
        BaseSkuSubViewModel.sendController$default(this, new UnbindTemperatureController(), false, null, null, new Function2() { // from class: com.govee.base_h71xx.airBind71xx.viewModel.r
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AirBindShareVmV1.d0(z2, this, ((Boolean) obj).booleanValue(), (ApiResponse) obj2);
            }
        }, 14, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d0(boolean z2, AirBindShareVmV1 airBindShareVmV1, boolean z5, ApiResponse apiResponse) {
        Intrinsics.checkNotNullParameter(apiResponse, "<unused var>");
        if (z5) {
            airBindShareVmV1.Q.w().postValue(Boolean.FALSE);
            SafeLog.Companion companion = SafeLog.Companion;
            String strG = airBindShareVmV1.g();
            Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(strG, "蓝牙解除绑定设备成功回调");
            }
            airBindShareVmV1.Q.Z();
            IAirBindConfig iAirBindConfig = airBindShareVmV1.P;
            if (iAirBindConfig == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSkuConfig");
                iAirBindConfig = null;
            }
            if (!iAirBindConfig.supportSensorSelf()) {
                airBindShareVmV1.O();
            }
            airBindShareVmV1.Q().m(true, "");
        } else if (z2) {
            airBindShareVmV1.Q().m(false, ResUtil.getString(R.string.h721214_iot_disconnect));
        } else {
            airBindShareVmV1.G.set(true);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e0() {
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(strG, "---------startIotTimer iot:" + u().hasIotConnected());
        }
        if (this.B.f()) {
            return;
        }
        this.B.h(new Function0() { // from class: com.govee.base_h71xx.airBind71xx.viewModel.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AirBindShareVmV1.f0(this.f76131c);
            }
        });
        this.B.i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f0(final AirBindShareVmV1 airBindShareVmV1) {
        if (!airBindShareVmV1.u().hasIotConnected() || airBindShareVmV1.u().hasBleConnected()) {
            SafeLog.Companion companion = SafeLog.Companion;
            String strG = airBindShareVmV1.g();
            Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.w(strG, "---------cancelTimer by disconnect");
            }
            airBindShareVmV1.B.d();
        } else {
            SafeLog.Companion companion2 = SafeLog.Companion;
            String strG2 = airBindShareVmV1.g();
            Intrinsics.checkNotNullExpressionValue(strG2, "<get-TAG>(...)");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.w(strG2, "read IotAirQualityReadController");
            }
            IAirBindConfig iAirBindConfig = airBindShareVmV1.P;
            if (iAirBindConfig == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSkuConfig");
                iAirBindConfig = null;
            }
            BaseSkuSubViewModel.sendController$default(airBindShareVmV1, new IotAirQualityReadController(iAirBindConfig.getIotAirQualityReadCmd()), false, IReq.SendType.ONLYIOT, null, new Function2() { // from class: com.govee.base_h71xx.airBind71xx.viewModel.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AirBindShareVmV1.g0(this.f76132c, ((Boolean) obj).booleanValue(), (ApiResponse) obj2);
                }
            }, 10, null);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g0(AirBindShareVmV1 airBindShareVmV1, boolean z2, ApiResponse resp) {
        Intrinsics.checkNotNullParameter(resp, "resp");
        if (z2) {
            BleUtils.Companion companion = BleUtils.f35496a;
            Object objL = resp.l();
            Intrinsics.checkNotNull(objL, "null cannot be cast to non-null type kotlin.ByteArray");
            airBindShareVmV1.U(companion.j0((byte[]) objL));
        }
        return Unit.f141676a;
    }

    private final void h0() {
        ResponseSupportDevice.Device device = this.M;
        if (device != null) {
            AirBindKVImpl airBindKVImplA = AirBindKVImpl.Companion.a();
            String sku = w().sku;
            Intrinsics.checkNotNullExpressionValue(sku, "sku");
            String device2 = w().device;
            Intrinsics.checkNotNullExpressionValue(device2, "device");
            airBindKVImplA.saveBindDevice(sku, device2, device);
            Q().l();
        }
        ResponseSupportDevice.Device device3 = this.M;
        if (device3 != null) {
            SafeLog.Companion companion = SafeLog.Companion;
            String strG = g();
            Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(strG, "-------绑定温度计成功后---bindAirDev");
            }
            x().g(w(), device3);
        }
        String sku2 = w().sku;
        Intrinsics.checkNotNullExpressionValue(sku2, "sku");
        RecordUtilsKt.recordUseCount(sku2, ParamFixedValue.O4);
        if (!u().hasIotConnected() || u().hasBleConnected()) {
            return;
        }
        IAirBindConfig iAirBindConfig = this.P;
        if (iAirBindConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSkuConfig");
            iAirBindConfig = null;
        }
        if (iAirBindConfig.supportSensorQueryTimer()) {
            e0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i0(boolean z2) {
        if (z2) {
            this.H = true;
            if (this.G.get()) {
                SafeLog.Companion companion = SafeLog.Companion;
                String strG = g();
                Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.w(strG, "---------updateUiVisible:解除已删除的温度计绑定");
                }
                this.G.set(false);
                c0(true);
            }
        }
    }

    @Override // com.govee.skubusiness.viewmodel.BaseSkuSubViewModel
    public void D() {
        AirBindRepoV1 airBindRepoV1X = x();
        IAirBindConfig iAirBindConfig = this.P;
        if (iAirBindConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSkuConfig");
            iAirBindConfig = null;
        }
        airBindRepoV1X.m(iAirBindConfig);
        super.D();
        this.Q.T(w().sku);
        this.Q.S(w().device);
        AirBindKVImpl airBindKVImplA = AirBindKVImpl.Companion.a();
        String sku = w().sku;
        Intrinsics.checkNotNullExpressionValue(sku, "sku");
        String device = w().device;
        Intrinsics.checkNotNullExpressionValue(device, "device");
        ResponseSupportDevice.Device bindDevice = airBindKVImplA.getBindDevice(sku, device);
        if (bindDevice != null && this.Q.t() == null) {
            SafeLog.Companion companion = SafeLog.Companion;
            String strG = g();
            Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.w(strG, "刷新当前绑定温度计");
            }
            this.Q.u().postValue(bindDevice);
        }
        X();
        a0();
        AirBindHelper airBindHelper = new AirBindHelper(w(), new AirBindHelper.AirBindCheckCallback() { // from class: com.govee.base_h71xx.airBind71xx.viewModel.AirBindShareVmV1$registerSubRepo$2
            @Override // com.govee.base_h71xx.airBind71xx.viewModel.AirBindHelper.AirBindCheckCallback
            public void onCurBindDevice(ResponseSupportDevice.Device device2) {
                if (device2 != null) {
                    AirBindShareVmV1 airBindShareVmV1 = this.f76112a;
                    SafeLog.Companion companion2 = SafeLog.Companion;
                    String strG2 = airBindShareVmV1.g();
                    Intrinsics.checkNotNullExpressionValue(strG2, "<get-TAG>(...)");
                    if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                        LogInfra.Log.w(strG2, "air mac校验成功 checkBindThDevice：" + device2.getBleAddress());
                    }
                    airBindShareVmV1.S().a0(device2);
                    airBindShareVmV1.Q().l();
                    if (!airBindShareVmV1.u().hasIotConnected() || airBindShareVmV1.u().hasBleConnected()) {
                        return;
                    }
                    IAirBindConfig iAirBindConfig2 = airBindShareVmV1.P;
                    if (iAirBindConfig2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSkuConfig");
                        iAirBindConfig2 = null;
                    }
                    if (iAirBindConfig2.supportSensorQueryTimer()) {
                        airBindShareVmV1.e0();
                    }
                }
            }

            @Override // com.govee.base_h71xx.airBind71xx.viewModel.AirBindHelper.AirBindCheckCallback
            public void onNeedUnbindTh(String bleAddress) {
                Intrinsics.checkNotNullParameter(bleAddress, "bleAddress");
                UtlisKt.logi(BaseCommandOp.f78049q, "需要通知设备解绑 bleAddress = " + bleAddress);
                AirBindShareVmV1 airBindShareVmV1 = this.f76112a;
                airBindShareVmV1.c0(airBindShareVmV1.H);
            }

            @Override // com.govee.base_h71xx.airBind71xx.viewModel.AirBindHelper.AirBindCheckCallback
            public void showUnbindDialog() {
                this.f76112a.S().E().postValue(Boolean.TRUE);
            }
        });
        this.L = airBindHelper;
        String sku2 = w().sku;
        Intrinsics.checkNotNullExpressionValue(sku2, "sku");
        String device2 = w().device;
        Intrinsics.checkNotNullExpressionValue(device2, "device");
        airBindHelper.g(sku2, device2);
    }

    @NotNull
    public final AirBindEventMgr Q() {
        AirBindEventMgr.Companion companion = AirBindEventMgr.f75958x;
        String sku = w().sku;
        Intrinsics.checkNotNullExpressionValue(sku, "sku");
        String device = w().device;
        Intrinsics.checkNotNullExpressionValue(device, "device");
        return companion.getInstance(sku, device);
    }

    @NotNull
    public final AirExpandInfo S() {
        return this.Q;
    }

    public final void T(@NotNull IAirBindConfig skuConfig, @NotNull HeartPluginImpl heartPlugin) {
        Intrinsics.checkNotNullParameter(skuConfig, "skuConfig");
        Intrinsics.checkNotNullParameter(heartPlugin, "heartPlugin");
        this.P = skuConfig;
        if (this.N) {
            return;
        }
        this.N = true;
        AirBindRepoV1 airBindRepoV1X = x();
        int goodsType = skuConfig.getGoodsType();
        Protocol protocol = skuConfig.getProtocol();
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.govee.base_h71xx.sku_base.ble.heart.IParserCallback<com.govee.base_h71xx.airBind71xx.model.AirSensorInfo>");
        heartPlugin.registerParser(airBindRepoV1X.k(goodsType, protocol, this));
        heartPlugin.registerParser(x().j(skuConfig.getGoodsType(), skuConfig.getProtocol(), this));
        HeartPluginRouter.f78639a.e(skuConfig.getGoodsType(), skuConfig.getProtocol(), heartPlugin);
    }

    public final void V() {
        BaseSkuSubViewModel.sendController$default(this, new BindTemperatureController(null, 1, null), false, null, null, null, 30, null);
    }

    @Override // com.govee.base_h71xx.airBind71xx.view.IAirDialogPlugin
    @NotNull
    public AirExpandInfo getAirExpandInfo() {
        return this.Q;
    }

    @Override // com.govee.mvvm.base.viewmodel.BaseViewModel, androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.B.g();
        HeartPluginRouter.f78639a.c();
        AirBindHelper airBindHelper = this.L;
        if (airBindHelper != null) {
            airBindHelper.b();
        }
        this.Q.F().removeCallbacksAndMessages(null);
        EventBus eventBus = EventBus.getDefault();
        EventBus eventBus2 = eventBus.l(this) ? eventBus : null;
        if (eventBus2 != null) {
            eventBus2.x(this);
        }
    }

    @Override // com.govee.base_h71xx.sku_base.ble.heart.IParserCallback
    public void onModelBack(@Nullable Object obj) {
        if (obj instanceof AirSensorInfo) {
            W((AirSensorInfo) obj);
            return;
        }
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(strG, "----------->onModelBack " + obj);
        }
    }

    @Override // com.govee.base_h71xx.airBind71xx.view.IAirDialogPlugin
    public void rmBindDevSp() {
        AirBindKVImpl airBindKVImplA = AirBindKVImpl.Companion.a();
        String sku = w().sku;
        Intrinsics.checkNotNullExpressionValue(sku, "sku");
        String device = w().device;
        Intrinsics.checkNotNullExpressionValue(device, "device");
        airBindKVImplA.removeBindDevice(sku, device);
    }

    @Override // com.govee.skubusiness.viewmodel.BaseSkuSubViewModel
    public void z() {
        super.z();
        String strG = g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        BaseViewModel.scopeLaunchLog$default(this, strG, "uiStateFlow", null, new AirBindShareVmV1$initObserver$1(this, null), 4, null);
        IAirBindConfig iAirBindConfig = this.P;
        if (iAirBindConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSkuConfig");
            iAirBindConfig = null;
        }
        if (iAirBindConfig.supportSensorQueryTimer()) {
            IAirBindConfig iAirBindConfig2 = this.P;
            if (iAirBindConfig2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSkuConfig");
                iAirBindConfig2 = null;
            }
            if (iAirBindConfig2.supportSensorSelf()) {
                String strG2 = g();
                Intrinsics.checkNotNullExpressionValue(strG2, "<get-TAG>(...)");
                o(strG2, "iotStatus", Dispatchers.getMain(), new AirBindShareVmV1$initObserver$2(this, null));
                String strG3 = g();
                Intrinsics.checkNotNullExpressionValue(strG3, "<get-TAG>(...)");
                o(strG3, "bleStatus", Dispatchers.getMain(), new AirBindShareVmV1$initObserver$3(this, null));
            }
        }
        String strG4 = g();
        Intrinsics.checkNotNullExpressionValue(strG4, "<get-TAG>(...)");
        BaseViewModel.scopeLaunchLog$default(this, strG4, "heartBytesFlow", null, new AirBindShareVmV1$initObserver$4(this, null), 4, null);
        x().l(new Function1<AirSensorInfo, Unit>() { // from class: com.govee.base_h71xx.airBind71xx.viewModel.AirBindShareVmV1$initObserver$5
            public void a(AirSensorInfo airSensorInfo) {
                if (airSensorInfo != null) {
                    this.f76109c.W(airSensorInfo);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AirSensorInfo airSensorInfo) {
                a(airSensorInfo);
                return Unit.f141676a;
            }
        });
        String strG5 = g();
        Intrinsics.checkNotNullExpressionValue(strG5, "<get-TAG>(...)");
        BaseViewModel.scopeLaunchLog$default(this, strG5, "bindStatusFlow", null, new AirBindShareVmV1$initObserver$6(this, null), 4, null);
    }
}