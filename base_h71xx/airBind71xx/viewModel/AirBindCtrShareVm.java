package com.govee.base_h71xx.airBind71xx.viewModel;

import androidx.activity.ComponentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.govee.base2home.BaseViewModel;
import com.govee.base2home.analytics.ParamFixedValue;
import com.govee.base2home.pact.Protocol;
import com.govee.base2light.ble.AbsBle;
import com.govee.base2light.ble.BleUtil;
import com.govee.base2light.ble.controller.AbsSingleController;
import com.govee.base2light.pact.BleIotInfo;
import com.govee.base2light.pact.ble.AbsBleOp;
import com.govee.base2light.pact.ble.IBleOpResult;
import com.govee.base2light.pact.iot.AbsIotOpV1;
import com.govee.base_h71xx.airBind71xx.config.AirBindEventMgr;
import com.govee.base_h71xx.airBind71xx.config.IAirBindConfig;
import com.govee.base_h71xx.airBind71xx.model.AirExpandInfo;
import com.govee.base_h71xx.airBind71xx.model.AirSensorInfo;
import com.govee.base_h71xx.airBind71xx.model.AirValueEvent;
import com.govee.base_h71xx.airBind71xx.model.AutoModeController;
import com.govee.base_h71xx.airBind71xx.model.AutoModeControllerV2;
import com.govee.base_h71xx.airBind71xx.model.AutoModeControllerV3;
import com.govee.base_h71xx.airBind71xx.model.AutoModeEvent;
import com.govee.base_h71xx.airBind71xx.model.EventBusExKt;
import com.govee.base_h71xx.airBind71xx.model.IotAirQualityReadController;
import com.govee.base_h71xx.airBind71xx.model.ModeAuto;
import com.govee.base_h71xx.airBind71xx.repository.AirBindKVImpl;
import com.govee.base_h71xx.airBind71xx.repository.AirBindRepo;
import com.govee.base_h71xx.airBind71xx.utils.AirDevCalcuUtils;
import com.govee.base_h71xx.airBind71xx.utils.IotGetAirValueHelper;
import com.govee.base_h71xx.airBind71xx.view.AirDialogPlugin;
import com.govee.base_h71xx.airBind71xx.view.IAirDialogPlugin;
import com.govee.base_h71xx.airBind71xx.viewModel.AirBindHelper;
import com.govee.base_h71xx.base.utils.KtExKt;
import com.govee.base_h71xx.base.vm.PluginOpViewModel;
import com.govee.base_h71xx.light71xx.repository.IotCmdStatusParseV1;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.base_h71xx.sku_base.adjust.BaseCommandOp;
import com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter;
import com.govee.base_h71xx.sku_base.ble.controller.BindTemperatureController;
import com.govee.base_h71xx.sku_base.ble.controller.UnBindTemperatureEvent;
import com.govee.base_h71xx.sku_base.ble.controller.UnbindTemperatureController;
import com.govee.base_h71xx.sku_base.ble.heart.HeartPluginImpl;
import com.govee.base_h71xx.sku_base.ble.heart.HeartPluginRouter;
import com.govee.base_h71xx.sku_base.ble.heart.IParserCallback;
import com.govee.base_h71xx.sku_base.iot.CmdPtReal;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.govee.base_h71xx.utils.RecordUtilsKt;
import com.govee.base_h71xx.utils.UtlisKt;
import com.govee.data.SkuCons;
import com.govee.ui.R;
import com.ihoment.base2app.ext.MainThreadLiveData;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.ResUtil;
import com.liveeventbus.LiveEventBus;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nAirBindCtrShareVm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AirBindCtrShareVm.kt\ncom/govee/base_h71xx/airBind71xx/viewModel/AirBindCtrShareVm\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 LiveEventBusUtils.kt\ncom/govee/base_h71xx/utils/LiveEventBusUtilsKt\n*L\n1#1,762:1\n32#2,4:763\n18#2,4:767\n18#2,4:771\n18#2,4:775\n18#2,4:780\n32#2,4:784\n32#2,4:788\n18#2,4:792\n18#2,4:796\n32#2,4:800\n18#2,4:804\n32#2,4:808\n70#2,4:812\n70#2,4:816\n18#2,4:820\n46#2,4:824\n63#2,4:828\n18#2,4:832\n32#2,4:836\n70#2,4:840\n18#2,4:844\n32#2,4:848\n70#2,4:852\n70#2,4:858\n18#2,4:862\n18#2,4:866\n32#2,4:870\n1#3:779\n12#4,2:856\n*S KotlinDebug\n*F\n+ 1 AirBindCtrShareVm.kt\ncom/govee/base_h71xx/airBind71xx/viewModel/AirBindCtrShareVm\n*L\n141#1:763,4\n309#1:767,4\n320#1:771,4\n342#1:775,4\n366#1:780,4\n376#1:784,4\n382#1:788,4\n387#1:792,4\n410#1:796,4\n419#1:800,4\n444#1:804,4\n527#1:808,4\n544#1:812,4\n557#1:816,4\n566#1:820,4\n575#1:824,4\n585#1:828,4\n596#1:832,4\n602#1:836,4\n608#1:840,4\n617#1:844,4\n661#1:848,4\n680#1:852,4\n433#1:858,4\n487#1:862,4\n509#1:866,4\n670#1:870,4\n710#1:856,2\n*E\n"})
/* loaded from: classes8.dex */
public final class AirBindCtrShareVm extends PluginOpViewModel<AirBindRepo> implements IParserCallback<Object>, IAirDialogPlugin {

    @NotNull
    public static final Companion W = new Companion(null);

    @Nullable
    private IotGetAirValueHelper L;
    private boolean N;

    @Nullable
    private AirBindHelper P;

    @Nullable
    private ResponseSupportDevice.Device Q;
    private boolean R;
    public IAirBindConfig S;

    @NotNull
    private AtomicBoolean M = new AtomicBoolean(false);

    @NotNull
    private final AirExpandInfo T = new AirExpandInfo() { // from class: com.govee.base_h71xx.airBind71xx.viewModel.AirBindCtrShareVm$mAirExpandInfo$1
        @Override // com.govee.base_h71xx.airBind71xx.model.AirExpandInfo, com.govee.base_h71xx.airBind71xx.model.IAirExpend
        public void onSensorChange(boolean z2) {
            super.onSensorChange(z2);
            if (z2 && I()) {
                SafeLog.Companion companion = SafeLog.Companion;
                String strH = H();
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.e(strH, "如果是绑定切换到未绑定，可能是另一个手机解绑的");
                }
                PluginOpViewModel.excuSingle$default(this.f76098n, new BindTemperatureController(null, 1, null), false, null, null, 14, null);
            }
        }
    };

    @Nullable
    private IPlugOpCallbackAdapter V = new AirBindCtrShareVm$mIPlugOpCallbackAdapter$1(this);

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AirBindCtrShareVm a(@NotNull IAirBindConfig skuConfig, @NotNull ComponentActivity activity) {
            Intrinsics.checkNotNullParameter(skuConfig, "skuConfig");
            Intrinsics.checkNotNullParameter(activity, "activity");
            AirBindCtrShareVm airBindCtrShareVm = (AirBindCtrShareVm) new ViewModelProvider(activity).get(AirBindCtrShareVm.class);
            new AirDialogPlugin().e(activity, airBindCtrShareVm, skuConfig);
            airBindCtrShareVm.l0(skuConfig, HeartPluginImpl.f78637d.a(activity));
            return airBindCtrShareVm;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C0() {
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            AbsIotOpV1 absIotOpV1Q = q();
            LogInfra.Log.w(TAG, "---------startIotTimer iot:" + (absIotOpV1Q != null ? Boolean.valueOf(absIotOpV1Q.isOpCommEnable()) : null));
        }
        if (this.L == null) {
            IotGetAirValueHelper iotGetAirValueHelper = new IotGetAirValueHelper();
            this.L = iotGetAirValueHelper;
            iotGetAirValueHelper.h(new Function0() { // from class: com.govee.base_h71xx.airBind71xx.viewModel.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AirBindCtrShareVm.D0(this.f76116c);
                }
            });
            IotGetAirValueHelper iotGetAirValueHelper2 = this.L;
            if (iotGetAirValueHelper2 != null) {
                iotGetAirValueHelper2.i();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D0(AirBindCtrShareVm airBindCtrShareVm) {
        AbsIotOpV1 absIotOpV1Q;
        AbsIotOpV1 absIotOpV1Q2 = airBindCtrShareVm.q();
        if (absIotOpV1Q2 == null || !absIotOpV1Q2.isOpCommEnable()) {
            SafeLog.Companion companion = SafeLog.Companion;
            String TAG = airBindCtrShareVm.f25844c;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.w(TAG, "---------cancelTimer by disconnect");
            }
            IotGetAirValueHelper iotGetAirValueHelper = airBindCtrShareVm.L;
            if (iotGetAirValueHelper != null) {
                iotGetAirValueHelper.d();
            }
            airBindCtrShareVm.L = null;
        } else {
            AbsBleOp absBleOpL = airBindCtrShareVm.l();
            if (absBleOpL != null && !absBleOpL.isOpCommEnable() && (absIotOpV1Q = airBindCtrShareVm.q()) != null) {
                absIotOpV1Q.writeCmd(new CmdPtReal(new IotAirQualityReadController(airBindCtrShareVm.j0().getIotAirQualityReadCmd())));
            }
        }
        return Unit.f141676a;
    }

    private final void E0() {
        ResponseSupportDevice.Device device = this.Q;
        if (device != null) {
            BleIotInfo bleIotInfoP = p();
            if (bleIotInfoP != null) {
                AirBindKVImpl airBindKVImplA = AirBindKVImpl.Companion.a();
                String sku = bleIotInfoP.sku;
                Intrinsics.checkNotNullExpressionValue(sku, "sku");
                String device2 = bleIotInfoP.device;
                Intrinsics.checkNotNullExpressionValue(device2, "device");
                airBindKVImplA.saveBindDevice(sku, device2, device);
            }
            AirBindEventMgr airBindEventMgrE0 = e0();
            if (airBindEventMgrE0 != null) {
                airBindEventMgrE0.l();
            }
        }
        ResponseSupportDevice.Device device3 = this.Q;
        if (device3 != null) {
            SafeLog.Companion companion = SafeLog.Companion;
            String TAG = this.f25844c;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(TAG, "-------绑定温度计成功后---bindAirDev");
            }
            BleIotInfo bleIotInfoP2 = p();
            if (bleIotInfoP2 != null) {
                r().a(bleIotInfoP2, device3);
            }
        }
        String strS = s();
        if (strS != null) {
            RecordUtilsKt.recordUseCount(strS, ParamFixedValue.O4);
        }
    }

    private final void U() {
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.e(TAG, "---------cancleIotTimer");
        }
        IotGetAirValueHelper iotGetAirValueHelper = this.L;
        if (iotGetAirValueHelper != null) {
            iotGetAirValueHelper.d();
        }
        this.L = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void V(String str) {
        AirBindHelper airBindHelper = this.P;
        if (airBindHelper != null) {
            airBindHelper.a(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean W(byte b3, boolean z2) {
        BleProtocolConstants bleProtocolConstants = BleProtocolConstants.f77953a;
        if (b3 == bleProtocolConstants.A()) {
            if (z2) {
                SafeLog.Companion companion = SafeLog.Companion;
                String TAG = this.f25844c;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.d(TAG, "蓝牙绑定设备成功回调");
                }
                E0();
                this.T.w().postValue(Boolean.TRUE);
            }
            AirBindEventMgr airBindEventMgrE0 = e0();
            if (airBindEventMgrE0 != null) {
                airBindEventMgrE0.k(z2, "");
            }
            this.Q = null;
            return false;
        }
        if (b3 != bleProtocolConstants.m1()) {
            return false;
        }
        if (z2) {
            this.T.w().postValue(Boolean.FALSE);
            SafeLog.Companion companion2 = SafeLog.Companion;
            String TAG2 = this.f25844c;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(TAG2, "蓝牙解除绑定设备成功回调");
            }
            this.T.Z();
            U();
        }
        AirBindEventMgr airBindEventMgrE02 = e0();
        if (airBindEventMgrE02 == null) {
            return false;
        }
        airBindEventMgrE02.m(z2, "");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y(Function1 function1, ModeAuto modeAuto) {
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(modeAuto.h()));
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z(Function1 function1, ModeAuto modeAuto) {
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(modeAuto.h()));
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a0(Function1 function1, ModeAuto modeAuto) {
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(modeAuto.h()));
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b0(final boolean z2) {
        PluginOpViewModel.excuSingle$default(this, new UnbindTemperatureController(), false, new Function0() { // from class: com.govee.base_h71xx.airBind71xx.viewModel.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AirBindCtrShareVm.c0(z2, this);
            }
        }, new Function0() { // from class: com.govee.base_h71xx.airBind71xx.viewModel.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AirBindCtrShareVm.d0();
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c0(boolean z2, AirBindCtrShareVm airBindCtrShareVm) {
        if (z2) {
            AirBindEventMgr airBindEventMgrE0 = airBindCtrShareVm.e0();
            if (airBindEventMgrE0 != null) {
                airBindEventMgrE0.m(false, ResUtil.getString(R.string.h721214_iot_disconnect));
            }
        } else {
            airBindCtrShareVm.M.set(true);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d0() {
        return Unit.f141676a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void excuAutoMode$default(AirBindCtrShareVm airBindCtrShareVm, ModeAuto modeAuto, Function1 function1, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function1 = null;
        }
        airBindCtrShareVm.X(modeAuto, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m0(byte[] bArr) {
        ModeAuto modeAutoG;
        byte b3 = bArr[0];
        BleProtocolConstants bleProtocolConstants = BleProtocolConstants.f77953a;
        if (b3 == bleProtocolConstants.t1()) {
            return;
        }
        byte[] validBleBytes = BleUtil.parseValidBleBytes(bArr);
        byte b5 = bArr[1];
        if (b5 == bleProtocolConstants.A()) {
            Intrinsics.checkNotNull(validBleBytes);
            byte[] bArrCopyOfRange = ArraysKt.copyOfRange(validBleBytes, 0, 6);
            boolean z2 = BleUtil.getSignedInt(bArrCopyOfRange, false) != 0;
            this.T.w().postValue(Boolean.valueOf(z2));
            if (z2) {
                String addressBytes = BleUtil.toAddressBytes(bArrCopyOfRange, false);
                SafeLog.Companion companion = SafeLog.Companion;
                String TAG = this.f25844c;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.d(TAG, "iot read-------读绑定空气净化器回调 mac:" + addressBytes);
                }
                this.T.O();
                Intrinsics.checkNotNull(addressBytes);
                V(addressBytes);
            } else {
                SafeLog.Companion companion2 = SafeLog.Companion;
                String TAG2 = this.f25844c;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.w(TAG2, "iot read-------当前无绑定空气净化器");
                }
                this.T.Z();
            }
        } else if (b5 == j0().getIotAirQualityReadCmd()) {
            SafeLog.Companion companion3 = SafeLog.Companion;
            String TAG3 = this.f25844c;
            Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.w(TAG3, "iot read---数据返回：" + BleUtil.bytesToHexString(bArr));
            }
            IAirBindConfig iAirBindConfigJ0 = j0();
            Intrinsics.checkNotNull(validBleBytes);
            q0(iAirBindConfigJ0.parseIotAirQualityBytes(validBleBytes));
        } else if (b5 == 26) {
            SafeLog.Companion companion4 = SafeLog.Companion;
            String TAG4 = this.f25844c;
            Intrinsics.checkNotNullExpressionValue(TAG4, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(TAG4, "读----自动模式参数返回：" + BleUtil.bytesToHexString(validBleBytes));
            }
            if (j0().getGoodsType() == 160 || j0().getGoodsType() == 254) {
                ModeAuto.Companion companion5 = ModeAuto.f;
                Intrinsics.checkNotNull(validBleBytes);
                modeAutoG = companion5.g(validBleBytes, 0);
            } else if (Intrinsics.areEqual(j0().getGoodsName(), SkuCons.L)) {
                ModeAuto.Companion companion6 = ModeAuto.f;
                Intrinsics.checkNotNull(validBleBytes);
                modeAutoG = companion6.h(validBleBytes, 0);
            } else {
                ModeAuto.Companion companion7 = ModeAuto.f;
                Intrinsics.checkNotNull(validBleBytes);
                modeAutoG = companion7.e(validBleBytes, 0);
            }
            modeAutoG.n(RangesKt.coerceAtLeast(RangesKt.coerceAtMost(modeAutoG.g(), j0().maxEfficientArea()), j0().minEfficientArea()));
            this.T.y().postValue(modeAutoG);
        }
        v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n0(byte[] bArr, String str, boolean z2) {
        byte[] validBleBytes = BleUtil.parseValidBleBytes(bArr);
        byte b3 = bArr[1];
        BleProtocolConstants bleProtocolConstants = BleProtocolConstants.f77953a;
        if (b3 == bleProtocolConstants.A()) {
            SafeLog.Companion companion = SafeLog.Companion;
            String TAG = this.f25844c;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(TAG, "iot 绑定结果反馈");
            }
            this.T.w().postValue(Boolean.TRUE);
            C0();
            E0();
            AirBindEventMgr airBindEventMgrE0 = e0();
            if (airBindEventMgrE0 != null) {
                airBindEventMgrE0.k(true, "");
            }
            this.Q = null;
            return;
        }
        if (b3 == bleProtocolConstants.m1()) {
            SafeLog.Companion companion2 = SafeLog.Companion;
            String TAG2 = this.f25844c;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.w(TAG2, "iot 解除绑定结果反馈");
            }
            this.T.w().postValue(Boolean.FALSE);
            this.T.Z();
            AirBindEventMgr airBindEventMgrE02 = e0();
            if (airBindEventMgrE02 != null) {
                airBindEventMgrE02.m(true, "");
            }
            U();
            return;
        }
        if (b3 == j0().getIotAirQualityReadCmd()) {
            if (!z2) {
                IotCmdStatusParseV1.f77608a.a(str, new Function2() { // from class: com.govee.base_h71xx.airBind71xx.viewModel.h
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AirBindCtrShareVm.o0(this.f76120c, ((Boolean) obj).booleanValue(), (byte[]) obj2);
                    }
                });
                return;
            } else {
                Intrinsics.checkNotNull(validBleBytes);
                p0(validBleBytes);
                return;
            }
        }
        if (b3 == 26) {
            SafeLog.Companion companion3 = SafeLog.Companion;
            String TAG3 = this.f25844c;
            Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(TAG3, "写----自动模式参数返回：" + BleUtil.bytesToHexString(validBleBytes));
            }
            if (j0().getGoodsType() == 160 || j0().getGoodsType() == 254) {
                MainThreadLiveData<ModeAuto> mainThreadLiveDataY = this.T.y();
                ModeAuto.Companion companion4 = ModeAuto.f;
                Intrinsics.checkNotNull(validBleBytes);
                mainThreadLiveDataY.postValue(companion4.g(validBleBytes, 0));
                return;
            }
            if (Intrinsics.areEqual(j0().getGoodsName(), SkuCons.L)) {
                MainThreadLiveData<ModeAuto> mainThreadLiveDataY2 = this.T.y();
                ModeAuto.Companion companion5 = ModeAuto.f;
                Intrinsics.checkNotNull(validBleBytes);
                mainThreadLiveDataY2.postValue(companion5.h(validBleBytes, 0));
                return;
            }
            MainThreadLiveData<ModeAuto> mainThreadLiveDataY3 = this.T.y();
            ModeAuto.Companion companion6 = ModeAuto.f;
            Intrinsics.checkNotNull(validBleBytes);
            mainThreadLiveDataY3.postValue(companion6.e(validBleBytes, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o0(AirBindCtrShareVm airBindCtrShareVm, boolean z2, byte[] bArr) {
        if (!z2) {
            SafeLog.Companion companion = SafeLog.Companion;
            String TAG = airBindCtrShareVm.f25844c;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.e(TAG, "----iot write---数据返回 解析数据失败");
            }
        }
        if (bArr != null) {
            if (bArr[1] != airBindCtrShareVm.j0().getIotAirQualityReadCmd()) {
                bArr = null;
            }
            if (bArr != null) {
                byte[] validBleBytes = BleUtil.parseValidBleBytes(bArr);
                Intrinsics.checkNotNullExpressionValue(validBleBytes, "parseValidBleBytes(...)");
                airBindCtrShareVm.p0(validBleBytes);
            }
        }
        return Unit.f141676a;
    }

    private final void p0(byte[] bArr) {
        q0(j0().parseIotAirQualityBytes(bArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q0(AirSensorInfo airSensorInfo) {
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.v(TAG, "刷新传递最新空气质量信息 " + KtExKt.toJson(airSensorInfo));
        }
        this.T.W(airSensorInfo);
        if (this.T.x().hasActiveObservers()) {
            return;
        }
        f0();
    }

    private final void r0() {
        AirBindEventMgr airBindEventMgrE0 = e0();
        if (airBindEventMgrE0 != null) {
            airBindEventMgrE0.p(new Function1() { // from class: com.govee.base_h71xx.airBind71xx.viewModel.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AirBindCtrShareVm.s0(this.f76113c, (ResponseSupportDevice.Device) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s0(final AirBindCtrShareVm airBindCtrShareVm, ResponseSupportDevice.Device bindDev) {
        Intrinsics.checkNotNullParameter(bindDev, "bindDev");
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = airBindCtrShareVm.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "执行绑定设备 :" + bindDev.getBleAddress());
        }
        airBindCtrShareVm.Q = bindDev;
        airBindCtrShareVm.T.X(bindDev);
        airBindCtrShareVm.k(new BindTemperatureController(bindDev.getBleAddress()), airBindCtrShareVm.j0().isMultiSync(), new Function0() { // from class: com.govee.base_h71xx.airBind71xx.viewModel.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AirBindCtrShareVm.t0(this.f76118c);
            }
        }, new Function0() { // from class: com.govee.base_h71xx.airBind71xx.viewModel.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AirBindCtrShareVm.u0();
            }
        });
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t0(AirBindCtrShareVm airBindCtrShareVm) {
        AirBindEventMgr airBindEventMgrE0 = airBindCtrShareVm.e0();
        if (airBindEventMgrE0 != null) {
            airBindEventMgrE0.k(false, ResUtil.getString(R.string.h721214_iot_disconnect));
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u0() {
        return Unit.f141676a;
    }

    private final void v0() {
        AirBindEventMgr airBindEventMgrE0 = e0();
        if (airBindEventMgrE0 != null) {
            airBindEventMgrE0.q(new Function1() { // from class: com.govee.base_h71xx.airBind71xx.viewModel.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AirBindCtrShareVm.w0(this.f76117c, (String) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w0(final AirBindCtrShareVm airBindCtrShareVm, String unBindBleAddress) {
        Intrinsics.checkNotNullParameter(unBindBleAddress, "unBindBleAddress");
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = airBindCtrShareVm.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "onSendUnbindThEvent() bleAddress = " + unBindBleAddress);
        }
        PluginOpViewModel.excuSingle$default(airBindCtrShareVm, new UnbindTemperatureController(), false, new Function0() { // from class: com.govee.base_h71xx.airBind71xx.viewModel.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AirBindCtrShareVm.x0(this.f76119c);
            }
        }, null, 10, null);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x0(AirBindCtrShareVm airBindCtrShareVm) {
        AirBindEventMgr airBindEventMgrE0 = airBindCtrShareVm.e0();
        if (airBindEventMgrE0 != null) {
            airBindEventMgrE0.m(false, ResUtil.getString(R.string.h721214_iot_disconnect));
        }
        return Unit.f141676a;
    }

    public final void A0(@NotNull IAirBindConfig iAirBindConfig) {
        Intrinsics.checkNotNullParameter(iAirBindConfig, "<set-?>");
        this.S = iAirBindConfig;
    }

    @Override // com.govee.base_h71xx.base.vm.PluginOpViewModel
    public void B(@Nullable IPlugOpCallbackAdapter iPlugOpCallbackAdapter) {
        this.V = iPlugOpCallbackAdapter;
    }

    public final void B0(boolean z2) {
        this.N = z2;
    }

    @Override // com.govee.base_h71xx.base.vm.PluginOpViewModel
    public void H(boolean z2) {
        super.H(z2);
        if (z2) {
            this.N = z2;
            if (this.M.get()) {
                SafeLog.Companion companion = SafeLog.Companion;
                String TAG = this.f25844c;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.w(TAG, "---------updateUiVisible:解除已删除的温度计绑定");
                }
                this.M.set(false);
                b0(true);
            }
        }
    }

    public final void X(@NotNull final ModeAuto auto, @Nullable final Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(auto, "auto");
        if (j0().getGoodsType() == 160 || j0().getGoodsType() == 254) {
            auto.o(true);
            PluginOpViewModel.excuSingle$default(this, new AutoModeControllerV2(auto), j0().isMultiSync(), null, new Function0() { // from class: com.govee.base_h71xx.airBind71xx.viewModel.k
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AirBindCtrShareVm.Y(function1, auto);
                }
            }, 4, null);
        } else if (!Intrinsics.areEqual(j0().getGoodsName(), SkuCons.L)) {
            PluginOpViewModel.excuSingle$default(this, new AutoModeController(auto), j0().isMultiSync(), null, new Function0() { // from class: com.govee.base_h71xx.airBind71xx.viewModel.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AirBindCtrShareVm.a0(function1, auto);
                }
            }, 4, null);
        } else {
            auto.o(true);
            PluginOpViewModel.excuSingle$default(this, new AutoModeControllerV3(auto), j0().isMultiSync(), null, new Function0() { // from class: com.govee.base_h71xx.airBind71xx.viewModel.l
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AirBindCtrShareVm.Z(function1, auto);
                }
            }, 4, null);
        }
    }

    @Nullable
    public final AirBindEventMgr e0() {
        BleIotInfo bleIotInfoP = p();
        if (bleIotInfoP == null) {
            return null;
        }
        AirBindEventMgr.Companion companion = AirBindEventMgr.f75958x;
        String sku = bleIotInfoP.sku;
        Intrinsics.checkNotNullExpressionValue(sku, "sku");
        String device = bleIotInfoP.device;
        Intrinsics.checkNotNullExpressionValue(device, "device");
        return companion.getInstance(sku, device);
    }

    @NotNull
    public final AirDevCalcuUtils f0() {
        BleIotInfo bleIotInfoP;
        AirDevCalcuUtils value = AirDevCalcuUtils.parseValue(this.T.i() ? this.T.r() : this.T.s());
        AirSensorInfo value2 = this.T.x().getValue();
        if (value2 != null && value2.p() && (bleIotInfoP = p()) != null) {
            AirValueEvent airValueEvent = new AirValueEvent(value.a());
            String sku = bleIotInfoP.sku;
            Intrinsics.checkNotNullExpressionValue(sku, "sku");
            String device = bleIotInfoP.device;
            Intrinsics.checkNotNullExpressionValue(device, "device");
            LiveEventBus.get(EventBusExKt.airBindValueKey(sku, device), AirValueEvent.class).g(airValueEvent);
        }
        return value;
    }

    @NotNull
    public final AirExpandInfo g0() {
        return this.T;
    }

    @Override // com.govee.base_h71xx.airBind71xx.view.IAirDialogPlugin
    @NotNull
    public AirExpandInfo getAirExpandInfo() {
        return this.T;
    }

    public final boolean h0() {
        return this.R;
    }

    @NotNull
    public final AtomicBoolean i0() {
        return this.M;
    }

    @NotNull
    public final IAirBindConfig j0() {
        IAirBindConfig iAirBindConfig = this.S;
        if (iAirBindConfig != null) {
            return iAirBindConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mSkuConfig");
        return null;
    }

    public final boolean k0() {
        return this.N;
    }

    public final void l0(@NotNull IAirBindConfig skuConfig, @NotNull HeartPluginImpl heartPlugin) {
        Intrinsics.checkNotNullParameter(skuConfig, "skuConfig");
        Intrinsics.checkNotNullParameter(heartPlugin, "heartPlugin");
        A0(skuConfig);
        if (this.R) {
            return;
        }
        this.R = true;
        AirBindRepo airBindRepoR = r();
        int goodsType = skuConfig.getGoodsType();
        Protocol protocol = skuConfig.getProtocol();
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.govee.base_h71xx.sku_base.ble.heart.IParserCallback<com.govee.base_h71xx.airBind71xx.model.AirSensorInfo>");
        heartPlugin.registerParser(airBindRepoR.c(goodsType, protocol, this));
        heartPlugin.registerParser(r().b(skuConfig.getGoodsType(), skuConfig.getProtocol(), this));
        HeartPluginRouter.f78639a.e(skuConfig.getGoodsType(), skuConfig.getProtocol(), heartPlugin);
    }

    @Override // com.govee.base_h71xx.base.vm.PluginOpViewModel
    @Nullable
    public IPlugOpCallbackAdapter o() {
        return this.V;
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    @Nullable
    public final Unit onAutoModeEvent(@NotNull AutoModeEvent event) {
        AbsBle ble;
        Intrinsics.checkNotNullParameter(event, "event");
        AbsBleOp absBleOpL = l();
        if (absBleOpL == null || (ble = absBleOpL.getBle()) == null) {
            return null;
        }
        v();
        if (event.d()) {
            if (!event.e()) {
                event.h().n(RangesKt.coerceAtLeast(RangesKt.coerceAtMost(event.h().g(), j0().maxEfficientArea()), j0().minEfficientArea()));
            }
            this.T.y().postValue(event.h());
            if ((j0().getGoodsType() == 160 || j0().getGoodsType() == 254 || Intrinsics.areEqual(j0().getGoodsName(), SkuCons.L)) && event.e()) {
                this.T.z().postValue(Boolean.TRUE);
            }
        }
        ble.n(event);
        return Unit.f141676a;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00c8  */
    @org.greenrobot.eventbus.Subscribe(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN_ORDERED)
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final kotlin.Unit onBindAirEvent(@org.jetbrains.annotations.NotNull com.govee.base_h71xx.sku_base.ble.controller.BindTemperatureEvent r8) {
        /*
            r7 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.govee.base2light.pact.ble.AbsBleOp r0 = r7.l()
            r1 = 0
            if (r0 == 0) goto Lef
            com.govee.base2light.ble.AbsBle r0 = r0.getBle()
            if (r0 == 0) goto Lef
            com.ihoment.base2app.infra.SafeLog$Companion r2 = com.ihoment.base2app.infra.SafeLog.Companion
            java.lang.String r2 = r7.f25844c
            java.lang.String r3 = "TAG"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            boolean r4 = com.ihoment.base2app.infra.LogInfra.openLog()
            if (r4 != 0) goto L25
            boolean r4 = com.ihoment.base2app.infra.SafeLog.BLE_BROADCAST_LOG_OPEN
            if (r4 == 0) goto L3d
        L25:
            java.lang.String r4 = com.govee.base_h71xx.base.utils.KtExKt.toJson(r8)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "onBindAirEvent:  "
            r5.append(r6)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            com.ihoment.base2app.infra.LogInfra.Log.i(r2, r4)
        L3d:
            r7.v()
            boolean r2 = r8.e()
            if (r2 == 0) goto L5f
            com.govee.base2light.pact.ble.AbsBleOp r1 = r7.l()
            if (r1 == 0) goto Le9
            com.govee.base2light.pact.ble.IBleOpResult r1 = r1.x()
            if (r1 == 0) goto Le9
            byte r2 = r8.b()
            boolean r3 = r8.d()
            r1.bleWrite(r2, r3)
            goto Le9
        L5f:
            boolean r2 = r8.d()
            if (r2 == 0) goto Le9
            com.govee.base_h71xx.airBind71xx.model.AirExpandInfo r2 = r7.T
            com.ihoment.base2app.ext.MainThreadLiveData r2 = r2.w()
            boolean r4 = r8.j()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r2.postValue(r4)
            boolean r2 = r8.j()
            if (r2 == 0) goto Ld0
            java.lang.String r2 = r7.f25844c
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            boolean r4 = com.ihoment.base2app.infra.LogInfra.openLog()
            if (r4 != 0) goto L8b
            boolean r4 = com.ihoment.base2app.infra.SafeLog.BLE_BROADCAST_LOG_OPEN
            if (r4 == 0) goto L90
        L8b:
            java.lang.String r4 = "当前设备仍处于bind状态，校验绑定设备是否有效"
            com.ihoment.base2app.infra.LogInfra.Log.d(r2, r4)
        L90:
            com.govee.base_h71xx.airBind71xx.model.AirExpandInfo r2 = r7.T
            r2.O()
            com.govee.base_h71xx.airBind71xx.model.AirExpandInfo r2 = r7.T
            boolean r2 = r2.l()
            if (r2 == 0) goto Lc8
            com.govee.base_h71xx.airBind71xx.model.AirExpandInfo r2 = r7.T
            com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice$Device r2 = r2.t()
            if (r2 == 0) goto La9
            java.lang.String r1 = r2.getBleAddress()
        La9:
            java.lang.String r2 = r8.i()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto Lc8
            java.lang.String r1 = r7.f25844c
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            boolean r2 = com.ihoment.base2app.infra.LogInfra.openLog()
            if (r2 != 0) goto Lc2
            boolean r2 = com.ihoment.base2app.infra.SafeLog.BLE_BROADCAST_LOG_OPEN
            if (r2 == 0) goto Le9
        Lc2:
            java.lang.String r2 = "ble read-------当前设备已在连接中"
            com.ihoment.base2app.infra.LogInfra.Log.w(r1, r2)
            goto Le9
        Lc8:
            java.lang.String r1 = r8.i()
            r7.V(r1)
            goto Le9
        Ld0:
            java.lang.String r1 = r7.f25844c
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            boolean r2 = com.ihoment.base2app.infra.LogInfra.openLog()
            if (r2 != 0) goto Ldf
            boolean r2 = com.ihoment.base2app.infra.SafeLog.BLE_BROADCAST_LOG_OPEN
            if (r2 == 0) goto Le4
        Ldf:
            java.lang.String r2 = "当前设备已解除绑定，刷新状态"
            com.ihoment.base2app.infra.LogInfra.Log.e(r1, r2)
        Le4:
            com.govee.base_h71xx.airBind71xx.model.AirExpandInfo r1 = r7.T
            r1.Z()
        Le9:
            r0.n(r8)
            kotlin.Unit r8 = kotlin.Unit.f141676a
            return r8
        Lef:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.airBind71xx.viewModel.AirBindCtrShareVm.onBindAirEvent(com.govee.base_h71xx.sku_base.ble.controller.BindTemperatureEvent):kotlin.Unit");
    }

    @Override // com.govee.base_h71xx.base.vm.PluginOpViewModel, com.govee.base2home.BaseViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        HeartPluginRouter.f78639a.c();
        AirBindHelper airBindHelper = this.P;
        if (airBindHelper != null) {
            airBindHelper.b();
        }
        this.T.F().removeCallbacksAndMessages(null);
        IotGetAirValueHelper iotGetAirValueHelper = this.L;
        if (iotGetAirValueHelper != null) {
            iotGetAirValueHelper.d();
        }
        this.L = null;
    }

    @Override // com.govee.base_h71xx.sku_base.ble.heart.IParserCallback
    public void onModelBack(@Nullable Object obj) {
        AbsBle ble;
        AbsBle ble2;
        AbsBle ble3;
        AbsBle ble4;
        AbsBle ble5;
        if (obj instanceof AirSensorInfo) {
            q0((AirSensorInfo) obj);
            return;
        }
        if (Intrinsics.areEqual(obj, (Object) 26)) {
            SafeLog.Companion companion = SafeLog.Companion;
            String TAG = this.f25844c;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.e(TAG, "----------->automode refresh");
            }
            if (j0().getGoodsType() == 160 || j0().getGoodsType() == 254) {
                AbsBleOp absBleOpL = l();
                if (absBleOpL == null || (ble3 = absBleOpL.getBle()) == null) {
                    return;
                }
                ble3.i(new AutoModeControllerV2(null, 1, null));
                return;
            }
            if (Intrinsics.areEqual(j0().getGoodsName(), SkuCons.L)) {
                AbsBleOp absBleOpL2 = l();
                if (absBleOpL2 == null || (ble5 = absBleOpL2.getBle()) == null) {
                    return;
                }
                ble5.i(new AutoModeControllerV3(null, 1, null));
                return;
            }
            AbsBleOp absBleOpL3 = l();
            if (absBleOpL3 == null || (ble4 = absBleOpL3.getBle()) == null) {
                return;
            }
            ble4.i(new AutoModeController(null, 1, null));
            return;
        }
        if (Intrinsics.areEqual(obj, Integer.valueOf(BleProtocolConstants.f77953a.A()))) {
            SafeLog.Companion companion2 = SafeLog.Companion;
            String TAG2 = this.f25844c;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.e(TAG2, "----------->bind refresh");
            }
            AbsBleOp absBleOpL4 = l();
            if (absBleOpL4 == null || (ble2 = absBleOpL4.getBle()) == null) {
                return;
            }
            ble2.i(new BindTemperatureController(null, 1, null));
            return;
        }
        if (Intrinsics.areEqual(obj, (Object) 1)) {
            AbsBleOp absBleOpL5 = l();
            if (absBleOpL5 == null || (ble = absBleOpL5.getBle()) == null) {
                return;
            }
            AbsSingleController[] absSingleControllerArrU = u();
            ble.i((AbsSingleController[]) Arrays.copyOf(absSingleControllerArrU, absSingleControllerArrU.length));
            return;
        }
        SafeLog.Companion companion3 = SafeLog.Companion;
        String TAG3 = this.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG3, "----------->onModelBack " + obj);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    @Nullable
    public final Unit onUnbindTemperatureEvent(@NotNull UnBindTemperatureEvent event) {
        AbsBle ble;
        IBleOpResult iBleOpResultX;
        Intrinsics.checkNotNullParameter(event, "event");
        AbsBleOp absBleOpL = l();
        if (absBleOpL == null || (ble = absBleOpL.getBle()) == null) {
            return null;
        }
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "onUnbindTemperatureEvent() result:" + event.d());
        }
        v();
        AbsBleOp absBleOpL2 = l();
        if (absBleOpL2 != null && (iBleOpResultX = absBleOpL2.x()) != null) {
            iBleOpResultX.bleWrite(event.b(), event.d());
        }
        ble.n(event);
        return Unit.f141676a;
    }

    @Override // com.govee.base_h71xx.airBind71xx.view.IAirDialogPlugin
    public void rmBindDevSp() {
        BleIotInfo bleIotInfoP = p();
        if (bleIotInfoP != null) {
            AirBindKVImpl airBindKVImplA = AirBindKVImpl.Companion.a();
            String sku = bleIotInfoP.sku;
            Intrinsics.checkNotNullExpressionValue(sku, "sku");
            String device = bleIotInfoP.device;
            Intrinsics.checkNotNullExpressionValue(device, "device");
            airBindKVImplA.removeBindDevice(sku, device);
        }
    }

    @Override // com.govee.base_h71xx.base.vm.PluginOpViewModel
    @NotNull
    public AbsSingleController[] u() {
        return j0().needLoadAutoByPlugin() ? (j0().getGoodsType() == 160 || j0().getGoodsType() == 254) ? new AbsSingleController[]{new BindTemperatureController(null, 1, null), new AutoModeControllerV2(null, 1, null)} : Intrinsics.areEqual(j0().getGoodsName(), SkuCons.L) ? new AbsSingleController[]{new BindTemperatureController(null, 1, null), new AutoModeControllerV3(null, 1, null)} : new AbsSingleController[]{new BindTemperatureController(null, 1, null), new AutoModeController(null, 1, null)} : new AbsSingleController[]{new BindTemperatureController(null, 1, null)};
    }

    @Override // com.govee.base_h71xx.base.vm.PluginOpViewModel
    public void w(@NotNull BaseCommandOp baseCommandOp) {
        Intrinsics.checkNotNullParameter(baseCommandOp, "baseCommandOp");
        super.w(baseCommandOp);
        BleIotInfo bleIotInfoP = p();
        if (bleIotInfoP != null) {
            this.T.T(bleIotInfoP.sku);
            this.T.S(bleIotInfoP.device);
            AirBindKVImpl airBindKVImplA = AirBindKVImpl.Companion.a();
            String sku = bleIotInfoP.sku;
            Intrinsics.checkNotNullExpressionValue(sku, "sku");
            String device = bleIotInfoP.device;
            Intrinsics.checkNotNullExpressionValue(device, "device");
            ResponseSupportDevice.Device bindDevice = airBindKVImplA.getBindDevice(sku, device);
            if (bindDevice != null && this.T.t() == null) {
                SafeLog.Companion companion = SafeLog.Companion;
                String TAG = this.f25844c;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.w(TAG, "刷新当前绑定温度计");
                }
                this.T.u().postValue(bindDevice);
            }
            r0();
            v0();
            AirBindHelper airBindHelper = new AirBindHelper(bleIotInfoP, new AirBindHelper.AirBindCheckCallback() { // from class: com.govee.base_h71xx.airBind71xx.viewModel.AirBindCtrShareVm$initOpWapper$1$2
                @Override // com.govee.base_h71xx.airBind71xx.viewModel.AirBindHelper.AirBindCheckCallback
                public void onCurBindDevice(ResponseSupportDevice.Device device2) {
                    if (device2 != null) {
                        AirBindCtrShareVm airBindCtrShareVm = this.f76097a;
                        SafeLog.Companion companion2 = SafeLog.Companion;
                        String str = ((BaseViewModel) airBindCtrShareVm).f25844c;
                        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s-932474500(...)");
                        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                            LogInfra.Log.w(str, "air mac校验成功 checkBindThDevice：" + device2.getBleAddress());
                        }
                        airBindCtrShareVm.g0().a0(device2);
                        AirBindEventMgr airBindEventMgrE0 = airBindCtrShareVm.e0();
                        if (airBindEventMgrE0 != null) {
                            airBindEventMgrE0.l();
                        }
                        AbsIotOpV1 absIotOpV1Q = airBindCtrShareVm.q();
                        if (absIotOpV1Q == null || !absIotOpV1Q.isOpCommEnable()) {
                            return;
                        }
                        airBindCtrShareVm.C0();
                    }
                }

                @Override // com.govee.base_h71xx.airBind71xx.viewModel.AirBindHelper.AirBindCheckCallback
                public void onNeedUnbindTh(String bleAddress) {
                    Intrinsics.checkNotNullParameter(bleAddress, "bleAddress");
                    UtlisKt.logi(BaseCommandOp.f78049q, "需要通知设备解绑 bleAddress = " + bleAddress);
                    AirBindCtrShareVm airBindCtrShareVm = this.f76097a;
                    airBindCtrShareVm.b0(airBindCtrShareVm.k0());
                }

                @Override // com.govee.base_h71xx.airBind71xx.viewModel.AirBindHelper.AirBindCheckCallback
                public void showUnbindDialog() {
                    this.f76097a.g0().E().postValue(Boolean.TRUE);
                }
            });
            this.P = airBindHelper;
            String sku2 = bleIotInfoP.sku;
            Intrinsics.checkNotNullExpressionValue(sku2, "sku");
            String device2 = bleIotInfoP.device;
            Intrinsics.checkNotNullExpressionValue(device2, "device");
            airBindHelper.g(sku2, device2);
        }
    }

    public final void y0(boolean z2) {
        this.R = z2;
    }

    public final void z0(@NotNull AtomicBoolean atomicBoolean) {
        Intrinsics.checkNotNullParameter(atomicBoolean, "<set-?>");
        this.M = atomicBoolean;
    }
}