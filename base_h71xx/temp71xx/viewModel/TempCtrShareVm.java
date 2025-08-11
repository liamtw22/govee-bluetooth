package com.govee.base_h71xx.temp71xx.viewModel;

import androidx.activity.ComponentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.govee.base2home.analytics.ParamFixedValue;
import com.govee.base2home.pact.Protocol;
import com.govee.base2light.ble.AbsBle;
import com.govee.base2light.ble.BleUtil;
import com.govee.base2light.ble.controller.AbsSingleController;
import com.govee.base2light.pact.BleIotInfo;
import com.govee.base2light.pact.ble.AbsBleOp;
import com.govee.base2light.pact.ble.IBleOpResult;
import com.govee.base2light.pact.iot.AbsIotOpV1;
import com.govee.base_h71xx.airBind71xx.model.IotAirQualityReadController;
import com.govee.base_h71xx.base.utils.KtExKt;
import com.govee.base_h71xx.base.vm.PluginOpViewModel;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.base_h71xx.sku_base.adjust.BaseCommandOp;
import com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter;
import com.govee.base_h71xx.sku_base.adjust.component.bean.ThermometerSensorInfo;
import com.govee.base_h71xx.sku_base.adjust.notify_event.ThermometerEvent;
import com.govee.base_h71xx.sku_base.ble.controller.BindTemperatureController;
import com.govee.base_h71xx.sku_base.ble.controller.BindTemperatureEvent;
import com.govee.base_h71xx.sku_base.ble.controller.SensorTempUnitController;
import com.govee.base_h71xx.sku_base.ble.controller.SensorTempUnitEvent;
import com.govee.base_h71xx.sku_base.ble.controller.TempHumCaliCtler;
import com.govee.base_h71xx.sku_base.ble.controller.TempHumCaliCtlerEvent;
import com.govee.base_h71xx.sku_base.ble.controller.UnBindTemperatureEvent;
import com.govee.base_h71xx.sku_base.ble.controller.UnbindTemperatureController;
import com.govee.base_h71xx.sku_base.ble.heart.HeartPluginImpl;
import com.govee.base_h71xx.sku_base.ble.heart.HeartPluginRouter;
import com.govee.base_h71xx.sku_base.ble.heart.IParserCallback;
import com.govee.base_h71xx.sku_base.iot.CmdPtReal;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.govee.base_h71xx.temp71xx.config.ITempConfig;
import com.govee.base_h71xx.temp71xx.config.TempCaliProtocol;
import com.govee.base_h71xx.temp71xx.model.SendTempCaliEvent;
import com.govee.base_h71xx.temp71xx.model.TemHumValueEvent;
import com.govee.base_h71xx.temp71xx.model.TempUnitChangeEvent;
import com.govee.base_h71xx.temp71xx.model.ThermExpandInfo;
import com.govee.base_h71xx.temp71xx.model.ThermFilterExKt;
import com.govee.base_h71xx.temp71xx.repository.TempKVImpl;
import com.govee.base_h71xx.temp71xx.repository.TempRepo;
import com.govee.base_h71xx.temp71xx.utils.IotGetThValueHelper;
import com.govee.base_h71xx.temp71xx.utils.TherCalcuUtils;
import com.govee.base_h71xx.temp71xx.view.ThDialogPlugin;
import com.govee.base_h71xx.utils.RecordUtilsKt;
import com.govee.ui.R;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.ResUtil;
import com.liveeventbus.LiveEventBus;
import com.liveeventbus.core.Observable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nTempCtrShareVm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TempCtrShareVm.kt\ncom/govee/base_h71xx/temp71xx/viewModel/TempCtrShareVm\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 LiveEventBusUtils.kt\ncom/govee/base_h71xx/utils/LiveEventBusUtilsKt\n*L\n1#1,953:1\n32#2,4:954\n18#2,4:958\n18#2,4:962\n18#2,4:967\n32#2,4:971\n32#2,4:975\n32#2,4:979\n18#2,4:983\n18#2,4:987\n32#2,4:991\n18#2,4:995\n18#2,4:999\n18#2,4:1003\n32#2,4:1007\n70#2,4:1011\n32#2,4:1015\n32#2,4:1019\n18#2,4:1023\n46#2,4:1027\n63#2,4:1031\n18#2,4:1035\n32#2,4:1039\n70#2,4:1043\n18#2,4:1047\n18#2,4:1051\n18#2,4:1055\n18#2,4:1061\n46#2,4:1067\n70#2,4:1071\n70#2,4:1077\n70#2,4:1083\n70#2,4:1087\n32#2,4:1093\n70#2,4:1097\n32#2,4:1103\n18#2,4:1107\n32#2,4:1111\n1#3:966\n12#4,2:1059\n12#4,2:1065\n12#4,2:1075\n12#4,2:1081\n12#4,2:1091\n12#4,2:1101\n*S KotlinDebug\n*F\n+ 1 TempCtrShareVm.kt\ncom/govee/base_h71xx/temp71xx/viewModel/TempCtrShareVm\n*L\n165#1:954,4\n355#1:958,4\n363#1:962,4\n426#1:967,4\n431#1:971,4\n436#1:975,4\n441#1:979,4\n445#1:983,4\n500#1:987,4\n507#1:991,4\n515#1:995,4\n522#1:999,4\n550#1:1003,4\n584#1:1007,4\n588#1:1011,4\n607#1:1015,4\n626#1:1019,4\n640#1:1023,4\n650#1:1027,4\n670#1:1031,4\n679#1:1035,4\n685#1:1039,4\n691#1:1043,4\n701#1:1047,4\n721#1:1051,4\n747#1:1055,4\n756#1:1061,4\n773#1:1067,4\n782#1:1071,4\n789#1:1077,4\n805#1:1083,4\n809#1:1087,4\n864#1:1093,4\n883#1:1097,4\n124#1:1103,4\n869#1:1107,4\n873#1:1111,4\n751#1:1059,2\n760#1:1065,2\n784#1:1075,2\n791#1:1081,2\n812#1:1091,2\n941#1:1101,2\n*E\n"})
/* loaded from: classes9.dex */
public final class TempCtrShareVm extends PluginOpViewModel<TempRepo> implements IParserCallback<Object> {

    @NotNull
    public static final Companion V0 = new Companion(null);

    @Nullable
    private IotGetThValueHelper L;
    private boolean P;

    @Nullable
    private ThermBindHelper S;

    @Nullable
    private ResponseSupportDevice.Device T;
    private boolean V;
    public ITempConfig W;

    @NotNull
    private AtomicBoolean M = new AtomicBoolean(true);

    @NotNull
    private AtomicBoolean N = new AtomicBoolean(false);
    private int Q = -1;
    private int R = -1;

    @NotNull
    private final Lazy X = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.temp71xx.viewModel.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TempCtrShareVm.i0();
        }
    });

    @NotNull
    private final ThermExpandInfo Y = new ThermExpandInfo() { // from class: com.govee.base_h71xx.temp71xx.viewModel.TempCtrShareVm$mThermExpandInfo$1
        @Override // com.govee.base_h71xx.temp71xx.model.ThermExpandInfo, com.govee.base_h71xx.temp71xx.model.IThermExpand
        public void onSensorChange(boolean z2) {
            super.onSensorChange(z2);
            if (z2 && E()) {
                SafeLog.Companion companion = SafeLog.Companion;
                String strC = C();
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.e(strC, "如果是绑定切换到未绑定，可能是另一个手机解绑的");
                }
                PluginOpViewModel.excuSingle$default(this.f79241k, new BindTemperatureController(null, 1, null), false, null, null, 14, null);
                return;
            }
            if (!this.f79241k.c0().supportDynamicCheckBindByHeart() || z2 || E()) {
                return;
            }
            SafeLog.Companion companion2 = SafeLog.Companion;
            String strC2 = C();
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.e(strC2, "已经切换为绑定温度计了，但是任显示未绑定设备");
            }
            PluginOpViewModel.excuSingle$default(this.f79241k, new BindTemperatureController(null, 1, null), false, null, null, 14, null);
        }

        @Override // com.govee.base_h71xx.temp71xx.model.ThermExpandInfo, com.govee.base_h71xx.temp71xx.model.IThermExpand
        public void onSensorUnitChange(boolean z2) {
            String str;
            String str2;
            super.onSensorUnitChange(z2);
            if (this.f79241k.c0().needUnificationSensorUnit()) {
                TempKVImpl tempKVImplA = TempKVImpl.Companion.a();
                BleIotInfo bleIotInfoP = this.f79241k.p();
                String str3 = "";
                if (bleIotInfoP == null || (str = bleIotInfoP.sku) == null) {
                    str = "";
                }
                BleIotInfo bleIotInfoP2 = this.f79241k.p();
                if (bleIotInfoP2 != null && (str2 = bleIotInfoP2.device) != null) {
                    str3 = str2;
                }
                tempKVImplA.saveIsFaq(str, str3, z2);
                y().postValue(Boolean.valueOf(z2));
            }
        }
    };

    @NotNull
    private final Lazy Z = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.temp71xx.viewModel.d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TempCtrShareVm.j0(this.f79250c);
        }
    });

    /* renamed from: k0, reason: collision with root package name */
    @Nullable
    private IPlugOpCallbackAdapter f79237k0 = new TempCtrShareVm$mIPlugOpCallbackAdapter$1(this);

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TempCtrShareVm a(@NotNull ITempConfig skuConfig, @NotNull ComponentActivity activity) {
            Intrinsics.checkNotNullParameter(skuConfig, "skuConfig");
            Intrinsics.checkNotNullParameter(activity, "activity");
            TempCtrShareVm tempCtrShareVm = (TempCtrShareVm) new ViewModelProvider(activity).get(TempCtrShareVm.class);
            new ThDialogPlugin().g(activity, tempCtrShareVm, skuConfig);
            tempCtrShareVm.h0(skuConfig, HeartPluginImpl.f78637d.a(activity));
            return tempCtrShareVm;
        }

        private Companion() {
        }
    }

    public /* synthetic */ class WhenMappings {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f79238a;

        static {
            int[] iArr = new int[TempCaliProtocol.values().length];
            try {
                iArr[TempCaliProtocol.PROTOCOL_V1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TempCaliProtocol.PROTOCOL_V2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TempCaliProtocol.PROTOCOL_V3.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f79238a = iArr;
        }
    }

    private final void R() {
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.e(TAG, "---------关闭iot定时查询");
        }
        IotGetThValueHelper iotGetThValueHelper = this.L;
        if (iotGetThValueHelper != null) {
            iotGetThValueHelper.b();
        }
        this.L = null;
    }

    private final void S(String str) {
        ThermBindHelper thermBindHelper = this.S;
        if (thermBindHelper != null) {
            thermBindHelper.a(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean T(byte b3, boolean z2) {
        BleProtocolConstants bleProtocolConstants = BleProtocolConstants.f77953a;
        if (b3 == bleProtocolConstants.A()) {
            if (z2) {
                SafeLog.Companion companion = SafeLog.Companion;
                String TAG = this.f25844c;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.d(TAG, "蓝牙绑定设备成功回调");
                }
                v0();
            }
            ThermometerEvent.f78368a.c(z2, "");
            this.T = null;
            return false;
        }
        if (b3 != bleProtocolConstants.m1()) {
            return false;
        }
        if (z2) {
            SafeLog.Companion companion2 = SafeLog.Companion;
            String TAG2 = this.f25844c;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(TAG2, "蓝牙解除绑定设备成功回调");
            }
            this.Y.W();
            if (!c0().needGetIotByTimer()) {
                R();
            }
        }
        ThermometerEvent.f78368a.g(z2, "");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U() {
        ThermometerEvent.f78368a.c(false, ResUtil.getString(R.string.h721214_iot_disconnect));
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V() {
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void X(final boolean z2) {
        PluginOpViewModel.excuSingle$default(this, new UnbindTemperatureController(), false, new Function0() { // from class: com.govee.base_h71xx.temp71xx.viewModel.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TempCtrShareVm.Y(z2, this);
            }
        }, new Function0() { // from class: com.govee.base_h71xx.temp71xx.viewModel.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TempCtrShareVm.Z();
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y(boolean z2, TempCtrShareVm tempCtrShareVm) {
        if (z2) {
            ThermometerEvent.f78368a.g(false, ResUtil.getString(R.string.h721214_iot_disconnect));
        } else {
            tempCtrShareVm.N.set(true);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z() {
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a0() {
        ThermometerEvent.f78368a.g(false, ResUtil.getString(R.string.h721214_iot_disconnect));
        return Unit.f141676a;
    }

    private final Observable<TempUnitChangeEvent> e0() {
        return (Observable) this.X.getValue();
    }

    private final Observer<TempUnitChangeEvent> f0() {
        return (Observer) this.Z.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable i0() {
        return LiveEventBus.get("setting_unit_change");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observer j0(final TempCtrShareVm tempCtrShareVm) {
        return new Observer() { // from class: com.govee.base_h71xx.temp71xx.viewModel.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TempCtrShareVm.k0(this.f79249c, (TempUnitChangeEvent) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k0(TempCtrShareVm tempCtrShareVm, TempUnitChangeEvent it2) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(it2, "it");
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = tempCtrShareVm.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(TAG, "VM监听到 温度单位变化 isFaq：" + KtExKt.toJson(it2));
        }
        PluginOpViewModel.excuSingle$default(tempCtrShareVm, new TempHumCaliCtler(true, (int) (it2.a() * 100), true, tempCtrShareVm.c0().supportTempCaliProtocol(), true), false, null, null, 14, null);
        if (tempCtrShareVm.c0().support4ThempUnitSet()) {
            PluginOpViewModel.excuSingle$default(tempCtrShareVm, new SensorTempUnitController(it2.b(), true), tempCtrShareVm.c0().support4MutilyChangeUnit(), null, null, 12, null);
        }
        tempCtrShareVm.Y.y().postValue(Boolean.valueOf(it2.b()));
        TempKVImpl tempKVImplA = TempKVImpl.Companion.a();
        BleIotInfo bleIotInfoP = tempCtrShareVm.p();
        String str3 = "";
        if (bleIotInfoP == null || (str = bleIotInfoP.sku) == null) {
            str = "";
        }
        BleIotInfo bleIotInfoP2 = tempCtrShareVm.p();
        if (bleIotInfoP2 != null && (str2 = bleIotInfoP2.device) != null) {
            str3 = str2;
        }
        tempKVImplA.saveIsFaq(str, str3, it2.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l0(byte[] bArr) {
        String str;
        String str2;
        byte[] validBleBytes = BleUtil.parseValidBleBytes(bArr);
        byte b3 = bArr[1];
        BleProtocolConstants bleProtocolConstants = BleProtocolConstants.f77953a;
        if (b3 == bleProtocolConstants.A()) {
            Intrinsics.checkNotNull(validBleBytes);
            byte[] bArrCopyOfRange = ArraysKt.copyOfRange(validBleBytes, 0, 6);
            if (BleUtil.getSignedInt(bArrCopyOfRange, false) == 0) {
                SafeLog.Companion companion = SafeLog.Companion;
                String TAG = this.f25844c;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.w(TAG, "iot read-------当前无绑定温度计");
                }
                this.Y.W();
                return;
            }
            String addressBytes = BleUtil.toAddressBytes(bArrCopyOfRange, false);
            SafeLog.Companion companion2 = SafeLog.Companion;
            String TAG2 = this.f25844c;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(TAG2, "iot read-------读绑定温度计回调 mac:" + addressBytes);
            }
            this.Y.I();
            if (this.Y.j()) {
                ResponseSupportDevice.Device deviceO = this.Y.o();
                if (Intrinsics.areEqual(deviceO != null ? deviceO.getBleAddress() : null, addressBytes)) {
                    String TAG3 = this.f25844c;
                    Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
                    if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                        LogInfra.Log.w(TAG3, "iot read-------当前设备已在连接中");
                        return;
                    }
                    return;
                }
            }
            Intrinsics.checkNotNull(addressBytes);
            S(addressBytes);
            return;
        }
        if (b3 == bleProtocolConstants.P()) {
            SafeLog.Companion companion3 = SafeLog.Companion;
            String TAG4 = this.f25844c;
            Intrinsics.checkNotNullExpressionValue(TAG4, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.w(TAG4, "iot read-------SINGLE_GET_THERMOMETER");
            }
            ThermometerSensorInfo.Companion companion4 = ThermometerSensorInfo.f78239g;
            Intrinsics.checkNotNull(validBleBytes);
            o0(companion4.d(validBleBytes));
            return;
        }
        if (b3 == bleProtocolConstants.i1()) {
            SafeLog.Companion companion5 = SafeLog.Companion;
            String TAG5 = this.f25844c;
            Intrinsics.checkNotNullExpressionValue(TAG5, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(TAG5, "-------读绑定温度计校准值返回 ");
            }
            Intrinsics.checkNotNull(validBleBytes);
            n0(validBleBytes);
            return;
        }
        if (b3 == bleProtocolConstants.D() && c0().support4ThempUnitSet()) {
            boolean z2 = BleUtil.getUnsignedByte(validBleBytes[7]) == 1;
            this.Y.y().postValue(Boolean.valueOf(z2));
            TempKVImpl tempKVImplA = TempKVImpl.Companion.a();
            BleIotInfo bleIotInfoP = p();
            String str3 = "";
            if (bleIotInfoP == null || (str = bleIotInfoP.sku) == null) {
                str = "";
            }
            BleIotInfo bleIotInfoP2 = p();
            if (bleIotInfoP2 != null && (str2 = bleIotInfoP2.device) != null) {
                str3 = str2;
            }
            tempKVImplA.saveIsFaq(str, str3, z2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m0(byte[] bArr, boolean z2) {
        String str;
        String str2;
        AbsBleOp absBleOpL;
        byte[] validBleBytes = BleUtil.parseValidBleBytes(bArr);
        byte b3 = bArr[1];
        BleProtocolConstants bleProtocolConstants = BleProtocolConstants.f77953a;
        String str3 = "";
        if (b3 == bleProtocolConstants.A()) {
            SafeLog.Companion companion = SafeLog.Companion;
            String TAG = this.f25844c;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(TAG, "iot 绑定结果反馈");
            }
            t0();
            v0();
            ThermometerEvent.f78368a.c(true, "");
            this.T = null;
            return;
        }
        if (b3 == bleProtocolConstants.m1()) {
            SafeLog.Companion companion2 = SafeLog.Companion;
            String TAG2 = this.f25844c;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.w(TAG2, "iot 解除绑定结果反馈");
            }
            this.Y.W();
            ThermometerEvent.f78368a.g(true, "");
            if (!c0().needGetIotByTimer()) {
                R();
                return;
            }
            AbsIotOpV1 absIotOpV1Q = q();
            if (absIotOpV1Q == null || !absIotOpV1Q.isOpCommEnable() || (absBleOpL = l()) == null || absBleOpL.isOpCommEnable()) {
                return;
            }
            String TAG3 = this.f25844c;
            Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(TAG3, "---------断开绑定，执行iot查询");
            }
            AbsIotOpV1 absIotOpV1Q2 = q();
            if (absIotOpV1Q2 != null) {
                absIotOpV1Q2.writeCmd(new CmdPtReal(new IotAirQualityReadController(bleProtocolConstants.P())));
                return;
            }
            return;
        }
        if (b3 == bleProtocolConstants.i1()) {
            SafeLog.Companion companion3 = SafeLog.Companion;
            String TAG4 = this.f25844c;
            Intrinsics.checkNotNullExpressionValue(TAG4, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(TAG4, "操作-------绑定温度计校准值返回");
            }
            Intrinsics.checkNotNull(validBleBytes);
            n0(validBleBytes);
            return;
        }
        if (b3 == bleProtocolConstants.D() && z2 && c0().support4ThempUnitSet()) {
            boolean z5 = BleUtil.getUnsignedByte(validBleBytes[7]) == 1;
            this.Y.y().postValue(Boolean.valueOf(z5));
            TempKVImpl tempKVImplA = TempKVImpl.Companion.a();
            BleIotInfo bleIotInfoP = p();
            if (bleIotInfoP == null || (str = bleIotInfoP.sku) == null) {
                str = "";
            }
            BleIotInfo bleIotInfoP2 = p();
            if (bleIotInfoP2 != null && (str2 = bleIotInfoP2.device) != null) {
                str3 = str2;
            }
            tempKVImplA.saveIsFaq(str, str3, z5);
        }
    }

    private final void n0(byte[] bArr) {
        int i2 = WhenMappings.f79238a[c0().supportTempCaliProtocol().ordinal()];
        if (i2 == 1) {
            int unsignedByte = BleUtil.getUnsignedByte(bArr[1]);
            BleProtocolConstants bleProtocolConstants = BleProtocolConstants.f77953a;
            q0(unsignedByte == bleProtocolConstants.Q0(), bArr[2] == bleProtocolConstants.R0(), BleUtil.getSignedShort(bArr[3], bArr[4]));
        } else if (i2 == 2) {
            int unsignedByte2 = BleUtil.getUnsignedByte(bArr[0]);
            BleProtocolConstants bleProtocolConstants2 = BleProtocolConstants.f77953a;
            q0(unsignedByte2 == bleProtocolConstants2.Q0(), bArr[1] == bleProtocolConstants2.R0(), BleUtil.getSignedShort(bArr[2], bArr[3]));
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            int unsignedByte3 = BleUtil.getUnsignedByte(bArr[1]);
            BleProtocolConstants bleProtocolConstants3 = BleProtocolConstants.f77953a;
            q0(unsignedByte3 == bleProtocolConstants3.Q0(), bArr[0] == bleProtocolConstants3.R0(), BleUtil.getSignedShort(bArr[2], bArr[3]));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o0(ThermometerSensorInfo thermometerSensorInfo) {
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.v(TAG, "刷新传递最新温度信息 " + KtExKt.toJson(thermometerSensorInfo));
        }
        this.Y.V(thermometerSensorInfo);
        if (this.Y.w().hasActiveObservers()) {
            return;
        }
        g0();
    }

    private final void p0(byte[] bArr, boolean z2) {
        BleIotInfo bleIotInfoP;
        BleIotInfo bleIotInfoP2;
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.v(TAG, "-----saveCaliInfo:  " + BleUtil.bytesToHexString(bArr));
        }
        if (!c0().support4SensorHum() || !c0().support4SensorTemp()) {
            boolean z5 = BleUtil.getUnsignedByte(bArr[1]) == BleProtocolConstants.f77953a.Q0();
            short signedShort = BleUtil.getSignedShort(bArr[2], bArr[3]);
            if (!z5 || (bleIotInfoP = p()) == null) {
                return;
            }
            if (z2) {
                TempKVImpl tempKVImplA = TempKVImpl.Companion.a();
                String sku = bleIotInfoP.sku;
                Intrinsics.checkNotNullExpressionValue(sku, "sku");
                String device = bleIotInfoP.device;
                Intrinsics.checkNotNullExpressionValue(device, "device");
                tempKVImplA.saveTempTemCali(sku, device, signedShort);
                String TAG2 = this.f25844c;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.e(TAG2, "sensor温度校准查询：" + ((int) signedShort));
                }
                this.Q = signedShort;
            } else {
                TempKVImpl tempKVImplA2 = TempKVImpl.Companion.a();
                String sku2 = bleIotInfoP.sku;
                Intrinsics.checkNotNullExpressionValue(sku2, "sku");
                String device2 = bleIotInfoP.device;
                Intrinsics.checkNotNullExpressionValue(device2, "device");
                tempKVImplA2.saveTempHumCali(sku2, device2, signedShort);
                String TAG3 = this.f25844c;
                Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.e(TAG3, "sensor湿度校准查询：" + ((int) signedShort));
                }
                this.R = signedShort;
            }
            Float fValueOf = Float.valueOf(signedShort / 100.0f);
            String sku3 = bleIotInfoP.sku;
            Intrinsics.checkNotNullExpressionValue(sku3, "sku");
            String device3 = bleIotInfoP.device;
            Intrinsics.checkNotNullExpressionValue(device3, "device");
            LiveEventBus.get(ThermFilterExKt.filterTemHumCaliKey(sku3, device3, z2), Float.class).g(fValueOf);
            return;
        }
        int unsignedByte = BleUtil.getUnsignedByte(bArr[1]);
        BleProtocolConstants bleProtocolConstants = BleProtocolConstants.f77953a;
        boolean z6 = unsignedByte == bleProtocolConstants.Q0();
        short signedShort2 = BleUtil.getSignedShort(bArr[3], bArr[4]);
        if (!z6 || (bleIotInfoP2 = p()) == null) {
            return;
        }
        if (bArr[2] == bleProtocolConstants.R0()) {
            TempKVImpl tempKVImplA3 = TempKVImpl.Companion.a();
            String sku4 = bleIotInfoP2.sku;
            Intrinsics.checkNotNullExpressionValue(sku4, "sku");
            String device4 = bleIotInfoP2.device;
            Intrinsics.checkNotNullExpressionValue(device4, "device");
            tempKVImplA3.saveTempTemCali(sku4, device4, signedShort2);
            String TAG4 = this.f25844c;
            Intrinsics.checkNotNullExpressionValue(TAG4, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.e(TAG4, "sensor温度校准查询：" + ((int) signedShort2));
            }
            this.Q = signedShort2;
            Float fValueOf2 = Float.valueOf(signedShort2 / 100.0f);
            String sku5 = bleIotInfoP2.sku;
            Intrinsics.checkNotNullExpressionValue(sku5, "sku");
            String device5 = bleIotInfoP2.device;
            Intrinsics.checkNotNullExpressionValue(device5, "device");
            LiveEventBus.get(ThermFilterExKt.filterTemHumCaliKey(sku5, device5, true), Float.class).g(fValueOf2);
            return;
        }
        if (bArr[2] == bleProtocolConstants.P0()) {
            TempKVImpl tempKVImplA4 = TempKVImpl.Companion.a();
            String sku6 = bleIotInfoP2.sku;
            Intrinsics.checkNotNullExpressionValue(sku6, "sku");
            String device6 = bleIotInfoP2.device;
            Intrinsics.checkNotNullExpressionValue(device6, "device");
            tempKVImplA4.saveTempHumCali(sku6, device6, signedShort2);
            String TAG5 = this.f25844c;
            Intrinsics.checkNotNullExpressionValue(TAG5, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.e(TAG5, "sensor湿度校准查询：" + ((int) signedShort2));
            }
            this.R = signedShort2;
            Float fValueOf3 = Float.valueOf(signedShort2 / 100.0f);
            String sku7 = bleIotInfoP2.sku;
            Intrinsics.checkNotNullExpressionValue(sku7, "sku");
            String device7 = bleIotInfoP2.device;
            Intrinsics.checkNotNullExpressionValue(device7, "device");
            LiveEventBus.get(ThermFilterExKt.filterTemHumCaliKey(sku7, device7, false), Float.class).g(fValueOf3);
        }
    }

    private final void q0(boolean z2, boolean z5, int i2) {
        BleIotInfo bleIotInfoP;
        if (!z2 || (bleIotInfoP = p()) == null) {
            return;
        }
        if (z5) {
            SafeLog.Companion companion = SafeLog.Companion;
            String TAG = this.f25844c;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(TAG, "校准成功 温度：" + i2 + "  mTemCaliTemp：" + this.Q);
            }
            this.Q = i2;
            TempKVImpl tempKVImplA = TempKVImpl.Companion.a();
            String sku = bleIotInfoP.sku;
            Intrinsics.checkNotNullExpressionValue(sku, "sku");
            String device = bleIotInfoP.device;
            Intrinsics.checkNotNullExpressionValue(device, "device");
            tempKVImplA.saveTempTemCali(sku, device, i2);
            Float fValueOf = Float.valueOf(i2 / 100.0f);
            String sku2 = bleIotInfoP.sku;
            Intrinsics.checkNotNullExpressionValue(sku2, "sku");
            String device2 = bleIotInfoP.device;
            Intrinsics.checkNotNullExpressionValue(device2, "device");
            LiveEventBus.get(ThermFilterExKt.filterTemHumCaliKey(sku2, device2, true), Float.class).g(fValueOf);
            return;
        }
        SafeLog.Companion companion2 = SafeLog.Companion;
        String TAG2 = this.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG2, "校准成功 湿度：" + i2 + "  mHumCaliTemp：" + this.R);
        }
        this.R = i2;
        TempKVImpl tempKVImplA2 = TempKVImpl.Companion.a();
        String sku3 = bleIotInfoP.sku;
        Intrinsics.checkNotNullExpressionValue(sku3, "sku");
        String device3 = bleIotInfoP.device;
        Intrinsics.checkNotNullExpressionValue(device3, "device");
        tempKVImplA2.saveTempHumCali(sku3, device3, i2);
        Float fValueOf2 = Float.valueOf(i2 / 100.0f);
        String sku4 = bleIotInfoP.sku;
        Intrinsics.checkNotNullExpressionValue(sku4, "sku");
        String device4 = bleIotInfoP.device;
        Intrinsics.checkNotNullExpressionValue(device4, "device");
        LiveEventBus.get(ThermFilterExKt.filterTemHumCaliKey(sku4, device4, false), Float.class).g(fValueOf2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t0() {
        if (this.L == null) {
            SafeLog.Companion companion = SafeLog.Companion;
            String TAG = this.f25844c;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.w(TAG, "---------启动iot定时查询");
            }
            IotGetThValueHelper iotGetThValueHelper = new IotGetThValueHelper();
            this.L = iotGetThValueHelper;
            iotGetThValueHelper.c(new Function0() { // from class: com.govee.base_h71xx.temp71xx.viewModel.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TempCtrShareVm.u0(this.f79248c);
                }
            });
            IotGetThValueHelper iotGetThValueHelper2 = this.L;
            if (iotGetThValueHelper2 != null) {
                IotGetThValueHelper.startTimer$default(iotGetThValueHelper2, false, 1, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u0(TempCtrShareVm tempCtrShareVm) {
        AbsIotOpV1 absIotOpV1Q = tempCtrShareVm.q();
        if (absIotOpV1Q == null || !absIotOpV1Q.isOpCommEnable()) {
            SafeLog.Companion companion = SafeLog.Companion;
            String TAG = tempCtrShareVm.f25844c;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.w(TAG, "---------cancelTimer by disconnect");
            }
            IotGetThValueHelper iotGetThValueHelper = tempCtrShareVm.L;
            if (iotGetThValueHelper != null) {
                iotGetThValueHelper.b();
            }
            tempCtrShareVm.L = null;
        } else {
            AbsBleOp absBleOpL = tempCtrShareVm.l();
            if (absBleOpL != null && !absBleOpL.isOpCommEnable()) {
                SafeLog.Companion companion2 = SafeLog.Companion;
                String TAG2 = tempCtrShareVm.f25844c;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.d(TAG2, "---------执行iot定时查询");
                }
                AbsIotOpV1 absIotOpV1Q2 = tempCtrShareVm.q();
                if (absIotOpV1Q2 != null) {
                    absIotOpV1Q2.writeCmd(new CmdPtReal(new IotAirQualityReadController(BleProtocolConstants.f77953a.P())));
                }
            }
        }
        return Unit.f141676a;
    }

    private final void v0() {
        ResponseSupportDevice.Device device = this.T;
        if (device != null) {
            BleIotInfo bleIotInfoP = p();
            if (bleIotInfoP != null) {
                TempKVImpl tempKVImplA = TempKVImpl.Companion.a();
                String sku = bleIotInfoP.sku;
                Intrinsics.checkNotNullExpressionValue(sku, "sku");
                String device2 = bleIotInfoP.device;
                Intrinsics.checkNotNullExpressionValue(device2, "device");
                tempKVImplA.saveBindTemp(sku, device2, device);
            }
            TempKVImpl.Companion companion = TempKVImpl.Companion;
            companion.a().saveTempTemCali(device.getSku(), device.getDevice(), device.getTemCali());
            companion.a().saveTempHumCali(device.getSku(), device.getDevice(), device.getHumCali());
            ThermometerEvent.f78368a.d();
        }
        ResponseSupportDevice.Device device3 = this.T;
        if (device3 != null) {
            if (c0().support4SensorTemp()) {
                PluginOpViewModel.excuSingle$default(this, new TempHumCaliCtler(false, device3.getTemCali(), true, c0().supportTempCaliProtocol(), true), false, null, null, 14, null);
            }
            if (c0().support4SensorHum()) {
                PluginOpViewModel.excuSingle$default(this, new TempHumCaliCtler(false, device3.getHumCali(), false, c0().supportTempCaliProtocol(), true), false, null, null, 14, null);
            }
            BleIotInfo bleIotInfoP2 = p();
            if (bleIotInfoP2 != null) {
                r().a(bleIotInfoP2, device3);
            }
        }
        String strS = s();
        if (strS != null) {
            String bind_thermometer_suc = ParamFixedValue.N4;
            Intrinsics.checkNotNullExpressionValue(bind_thermometer_suc, "bind_thermometer_suc");
            RecordUtilsKt.recordUseCount(strS, bind_thermometer_suc);
        }
    }

    @Override // com.govee.base_h71xx.base.vm.PluginOpViewModel
    public void B(@Nullable IPlugOpCallbackAdapter iPlugOpCallbackAdapter) {
        this.f79237k0 = iPlugOpCallbackAdapter;
    }

    @Override // com.govee.base_h71xx.base.vm.PluginOpViewModel
    public void H(boolean z2) {
        TempCtrShareVm tempCtrShareVm = this;
        super.H(z2);
        if (z2) {
            tempCtrShareVm.P = true;
            if (tempCtrShareVm.M.get()) {
                SafeLog.Companion companion = SafeLog.Companion;
                String TAG = tempCtrShareVm.f25844c;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.w(TAG, "---------updateUiVisible:设置绑定温度计校准值");
                }
                tempCtrShareVm.M.set(false);
                BleIotInfo bleIotInfoP = tempCtrShareVm.p();
                if (bleIotInfoP != null) {
                    TempKVImpl tempKVImplA = TempKVImpl.Companion.a();
                    String sku = bleIotInfoP.sku;
                    Intrinsics.checkNotNullExpressionValue(sku, "sku");
                    String device = bleIotInfoP.device;
                    Intrinsics.checkNotNullExpressionValue(device, "device");
                    ResponseSupportDevice.Device bindTemp = tempKVImplA.getBindTemp(sku, device);
                    if (bindTemp != null) {
                        String TAG2 = tempCtrShareVm.f25844c;
                        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                            LogInfra.Log.e(TAG2, "已绑定设备，infoover-读取完成后，执行温度校准 temCali:" + bindTemp.getTemCali() + "  humCali:" + bindTemp.getHumCali());
                        }
                        if (tempCtrShareVm.c0().support4SensorTemp()) {
                            PluginOpViewModel.excuSingle$default(tempCtrShareVm, new TempHumCaliCtler(false, bindTemp.getTemCali(), true, tempCtrShareVm.c0().supportTempCaliProtocol(), true), false, null, null, 14, null);
                        }
                        if (c0().support4SensorHum()) {
                            tempCtrShareVm = this;
                            PluginOpViewModel.excuSingle$default(tempCtrShareVm, new TempHumCaliCtler(false, bindTemp.getHumCali(), false, c0().supportTempCaliProtocol(), true), false, null, null, 14, null);
                        } else {
                            tempCtrShareVm = this;
                        }
                    }
                }
            }
            if (tempCtrShareVm.N.get()) {
                SafeLog.Companion companion2 = SafeLog.Companion;
                String TAG3 = tempCtrShareVm.f25844c;
                Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.w(TAG3, "---------updateUiVisible:解除已删除的温度计绑定");
                }
                tempCtrShareVm.N.set(false);
                tempCtrShareVm.X(true);
            }
        }
    }

    public final void W(boolean z2) {
        BleIotInfo bleIotInfoP = p();
        if (bleIotInfoP != null) {
            TempKVImpl tempKVImplA = TempKVImpl.Companion.a();
            String sku = bleIotInfoP.sku;
            Intrinsics.checkNotNullExpressionValue(sku, "sku");
            String device = bleIotInfoP.device;
            Intrinsics.checkNotNullExpressionValue(device, "device");
            tempKVImplA.saveIsFaq(sku, device, z2);
        }
        this.Y.y().postValue(Boolean.valueOf(z2));
    }

    public final boolean b0() {
        return this.V;
    }

    @NotNull
    public final ITempConfig c0() {
        ITempConfig iTempConfig = this.W;
        if (iTempConfig != null) {
            return iTempConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mSkuConfig");
        return null;
    }

    @NotNull
    public final ThermExpandInfo d0() {
        return this.Y;
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void excuBindTh(@NotNull ThermometerEvent.EventBindTh event) {
        Intrinsics.checkNotNullParameter(event, "event");
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "执行绑定温度计设备 :" + KtExKt.toJson(event));
        }
        this.T = event.a();
        String strS = s();
        if (strS != null) {
            String bind_thermometer_suc = ParamFixedValue.N4;
            Intrinsics.checkNotNullExpressionValue(bind_thermometer_suc, "bind_thermometer_suc");
            RecordUtilsKt.recordUseCount(strS, bind_thermometer_suc);
        }
        this.Y.R(event.a());
        PluginOpViewModel.excuSingle$default(this, new BindTemperatureController(event.a().getBleAddress()), false, new Function0() { // from class: com.govee.base_h71xx.temp71xx.viewModel.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TempCtrShareVm.U();
            }
        }, new Function0() { // from class: com.govee.base_h71xx.temp71xx.viewModel.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TempCtrShareVm.V();
            }
        }, 2, null);
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void excuUnbindThResult(@NotNull ThermometerEvent.EventUnbindTh event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String strA = event.a();
        if (LogInfra.openLog()) {
            LogInfra.Log.i(this.f25844c, "onSendUnbindThEvent() bleAddress = " + strA);
        }
        PluginOpViewModel.excuSingle$default(this, new UnbindTemperatureController(), false, new Function0() { // from class: com.govee.base_h71xx.temp71xx.viewModel.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TempCtrShareVm.a0();
            }
        }, null, 10, null);
    }

    @NotNull
    public final TherCalcuUtils g0() {
        int tempHumCali;
        int tempTemCali;
        boolean z2;
        int iA;
        BleIotInfo bleIotInfoP;
        TempKVImpl tempKVImplA = TempKVImpl.Companion.a();
        if (this.Y.g()) {
            ResponseSupportDevice.Device deviceO = this.Y.o();
            if (deviceO != null) {
                tempTemCali = tempKVImplA.getTempTemCali(deviceO.getSku(), deviceO.getDevice());
                tempHumCali = tempKVImplA.getTempHumCali(deviceO.getSku(), deviceO.getDevice());
            } else {
                tempHumCali = 0;
                tempTemCali = 0;
            }
            iA = this.Y.r();
            z2 = false;
        } else {
            boolean zTempCalcu4Faq = c0().tempCalcu4Faq();
            BleIotInfo bleIotInfoP2 = p();
            if (bleIotInfoP2 != null) {
                int tempTemCali2 = this.Q;
                if (tempTemCali2 == -1) {
                    String sku = bleIotInfoP2.sku;
                    Intrinsics.checkNotNullExpressionValue(sku, "sku");
                    String device = bleIotInfoP2.device;
                    Intrinsics.checkNotNullExpressionValue(device, "device");
                    tempTemCali2 = tempKVImplA.getTempTemCali(sku, device);
                }
                int tempHumCali2 = this.R;
                if (tempHumCali2 == -1) {
                    String sku2 = bleIotInfoP2.sku;
                    Intrinsics.checkNotNullExpressionValue(sku2, "sku");
                    String device2 = bleIotInfoP2.device;
                    Intrinsics.checkNotNullExpressionValue(device2, "device");
                    tempHumCali2 = tempKVImplA.getTempHumCali(sku2, device2);
                }
                tempTemCali = tempTemCali2;
                tempHumCali = tempHumCali2;
            } else {
                tempHumCali = 0;
                tempTemCali = 0;
            }
            z2 = zTempCalcu4Faq;
            iA = this.Y.A();
        }
        TherCalcuUtils value = TherCalcuUtils.parseValue(s(), iA, tempTemCali, tempHumCali, z2, c0().support4SensorTemp() || this.Y.g());
        ThermometerSensorInfo value2 = this.Y.w().getValue();
        if (value2 != null && (bleIotInfoP = p()) != null) {
            TemHumValueEvent temHumValueEvent = new TemHumValueEvent(value.b(), value.d(), value.f(), this.Y.F(), value2.m());
            String sku3 = bleIotInfoP.sku;
            Intrinsics.checkNotNullExpressionValue(sku3, "sku");
            String device3 = bleIotInfoP.device;
            Intrinsics.checkNotNullExpressionValue(device3, "device");
            LiveEventBus.get(ThermFilterExKt.filterTemHumValueKey(sku3, device3), TemHumValueEvent.class).g(temHumValueEvent);
        }
        return value;
    }

    public final void h0(@NotNull ITempConfig skuConfig, @NotNull HeartPluginImpl heartPlugin) {
        Intrinsics.checkNotNullParameter(skuConfig, "skuConfig");
        Intrinsics.checkNotNullParameter(heartPlugin, "heartPlugin");
        s0(skuConfig);
        if (this.V) {
            return;
        }
        this.V = true;
        TempRepo tempRepoR = r();
        int goodsType = skuConfig.getGoodsType();
        Protocol protocol = skuConfig.getProtocol();
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.govee.base_h71xx.sku_base.ble.heart.IParserCallback<com.govee.base_h71xx.sku_base.adjust.component.bean.ThermometerSensorInfo>");
        heartPlugin.registerParser(tempRepoR.c(goodsType, protocol, this));
        heartPlugin.registerParser(r().b(skuConfig.getGoodsType(), skuConfig.getProtocol(), this));
        HeartPluginRouter.f78639a.e(skuConfig.getGoodsType(), skuConfig.getProtocol(), heartPlugin);
    }

    @Override // com.govee.base_h71xx.base.vm.PluginOpViewModel
    @Nullable
    public IPlugOpCallbackAdapter o() {
        return this.f79237k0;
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onBindTemperatureEvent(@NotNull BindTemperatureEvent event) {
        IBleOpResult iBleOpResultX;
        AbsBle ble;
        Intrinsics.checkNotNullParameter(event, "event");
        AbsBleOp absBleOpL = l();
        if (absBleOpL != null && (ble = absBleOpL.getBle()) != null) {
            ble.n(event);
        }
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(TAG, "onBindTemperatureEvent:  " + KtExKt.toJson(event));
        }
        if (event.e()) {
            AbsBleOp absBleOpL2 = l();
            if (absBleOpL2 == null || (iBleOpResultX = absBleOpL2.x()) == null) {
                return;
            }
            iBleOpResultX.bleWrite(event.b(), event.d());
            return;
        }
        if (event.d()) {
            if (!event.j()) {
                String TAG2 = this.f25844c;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.e(TAG2, "当前设备已解除绑定，刷新状态");
                }
                this.Y.W();
                return;
            }
            String TAG3 = this.f25844c;
            Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(TAG3, "当前设备仍处于bind状态，校验绑定设备是否有效");
            }
            this.Y.I();
            if (this.Y.j()) {
                ResponseSupportDevice.Device deviceO = this.Y.o();
                if (Intrinsics.areEqual(deviceO != null ? deviceO.getBleAddress() : null, event.i())) {
                    String TAG4 = this.f25844c;
                    Intrinsics.checkNotNullExpressionValue(TAG4, "TAG");
                    if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                        LogInfra.Log.w(TAG4, "iot read-------当前设备已在连接中");
                        return;
                    }
                    return;
                }
            }
            S(event.i());
        }
    }

    @Override // com.govee.base_h71xx.base.vm.PluginOpViewModel, com.govee.base2home.BaseViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        HeartPluginRouter.f78639a.c();
        ThermBindHelper thermBindHelper = this.S;
        if (thermBindHelper != null) {
            thermBindHelper.b();
        }
        e0().f(f0());
        this.Y.z().removeCallbacksAndMessages(null);
        R();
    }

    @Override // com.govee.base_h71xx.sku_base.ble.heart.IParserCallback
    public void onModelBack(@Nullable Object obj) {
        AbsBle ble;
        AbsBle ble2;
        AbsBleOp absBleOpL;
        AbsBle ble3;
        AbsBle ble4;
        if (obj instanceof ThermometerSensorInfo) {
            o0((ThermometerSensorInfo) obj);
            return;
        }
        BleProtocolConstants bleProtocolConstants = BleProtocolConstants.f77953a;
        if (Intrinsics.areEqual(obj, Integer.valueOf(bleProtocolConstants.A()))) {
            AbsBleOp absBleOpL2 = l();
            if (absBleOpL2 == null || (ble4 = absBleOpL2.getBle()) == null) {
                return;
            }
            ble4.i(new BindTemperatureController(null, 1, null));
            return;
        }
        if (!Intrinsics.areEqual(obj, Integer.valueOf(bleProtocolConstants.i1()))) {
            if (Intrinsics.areEqual(obj, (Object) 1)) {
                SafeLog.Companion companion = SafeLog.Companion;
                String TAG = this.f25844c;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.d(TAG, "----------->onStatusChange");
                }
                AbsBleOp absBleOpL3 = l();
                if (absBleOpL3 == null || (ble = absBleOpL3.getBle()) == null) {
                    return;
                }
                AbsSingleController[] absSingleControllerArrU = u();
                ble.i((AbsSingleController[]) Arrays.copyOf(absSingleControllerArrU, absSingleControllerArrU.length));
                return;
            }
            return;
        }
        SafeLog.Companion companion2 = SafeLog.Companion;
        String TAG2 = this.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(TAG2, "----读温度计校准值");
        }
        ThermometerSensorInfo value = this.Y.w().getValue();
        boolean z2 = value != null && value.m();
        if (c0().support4SensorTemp() && (absBleOpL = l()) != null && (ble3 = absBleOpL.getBle()) != null) {
            ble3.i(new TempHumCaliCtler(z2, 0, true, c0().supportTempCaliProtocol(), false, 18, null));
        }
        AbsBleOp absBleOpL4 = l();
        if (absBleOpL4 == null || (ble2 = absBleOpL4.getBle()) == null) {
            return;
        }
        ble2.i(new TempHumCaliCtler(z2, 0, false, c0().supportTempCaliProtocol(), false, 18, null));
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onSendTempCaliEvent(@NotNull SendTempCaliEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.a()) {
            this.Q = (int) (event.c() * 100);
            SafeLog.Companion companion = SafeLog.Companion;
            String TAG = this.f25844c;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(TAG, "setting-温度校准 value = " + event.c());
            }
        } else {
            this.R = (int) (event.b() * 100);
        }
        PluginOpViewModel.excuSingle$default(this, new TempHumCaliCtler(true, event.a() ? this.Q : this.R, event.a(), c0().supportTempCaliProtocol(), true), false, null, null, 14, null);
        g0();
        MutableLiveData<ThermometerSensorInfo> mutableLiveDataW = this.Y.w();
        mutableLiveDataW.postValue(mutableLiveDataW.getValue());
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    @Nullable
    public final Unit onSensorTempUnitEvent(@NotNull SensorTempUnitEvent event) {
        AbsBle ble;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(event, "event");
        AbsBleOp absBleOpL = l();
        if (absBleOpL == null || (ble = absBleOpL.getBle()) == null) {
            return null;
        }
        if (event.d()) {
            this.Y.y().postValue(Boolean.valueOf(event.h()));
            TempKVImpl tempKVImplA = TempKVImpl.Companion.a();
            BleIotInfo bleIotInfoP = p();
            String str3 = "";
            if (bleIotInfoP == null || (str = bleIotInfoP.sku) == null) {
                str = "";
            }
            BleIotInfo bleIotInfoP2 = p();
            if (bleIotInfoP2 != null && (str2 = bleIotInfoP2.device) != null) {
                str3 = str2;
            }
            tempKVImplA.saveIsFaq(str, str3, event.h());
        }
        ble.n(event);
        return Unit.f141676a;
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onTempHumCaliCtlerEvent(@NotNull TempHumCaliCtlerEvent event) {
        AbsBle ble;
        Intrinsics.checkNotNullParameter(event, "event");
        AbsBleOp absBleOpL = l();
        if (absBleOpL == null || (ble = absBleOpL.getBle()) == null) {
            return;
        }
        if (event.d()) {
            q0(event.j(), event.h(), event.i());
        }
        ble.n(event);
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
        AbsBleOp absBleOpL2 = l();
        if (absBleOpL2 != null && (iBleOpResultX = absBleOpL2.x()) != null) {
            iBleOpResultX.bleWrite(event.b(), event.d());
        }
        ble.n(event);
        return Unit.f141676a;
    }

    public final void r0(boolean z2) {
        this.V = z2;
    }

    public final void rmBindDevSp() {
        BleIotInfo bleIotInfoP = p();
        if (bleIotInfoP != null) {
            TempKVImpl tempKVImplA = TempKVImpl.Companion.a();
            String sku = bleIotInfoP.sku;
            Intrinsics.checkNotNullExpressionValue(sku, "sku");
            String device = bleIotInfoP.device;
            Intrinsics.checkNotNullExpressionValue(device, "device");
            tempKVImplA.removeBindTemp(sku, device);
        }
    }

    public final void s0(@NotNull ITempConfig iTempConfig) {
        Intrinsics.checkNotNullParameter(iTempConfig, "<set-?>");
        this.W = iTempConfig;
    }

    @Override // com.govee.base_h71xx.base.vm.PluginOpViewModel
    @NotNull
    public AbsSingleController[] u() {
        ThermometerSensorInfo value = this.Y.w().getValue();
        boolean z2 = value != null && value.m();
        AbsSingleController[] absSingleControllerArr = c0().support4SensorHum() ? !c0().support4SensorTemp() ? new AbsSingleController[]{new BindTemperatureController(null, 1, null), new TempHumCaliCtler(z2, 0, false, c0().supportTempCaliProtocol(), false, 18, null)} : new AbsSingleController[]{new BindTemperatureController(null, 1, null), new TempHumCaliCtler(z2, 0, true, c0().supportTempCaliProtocol(), false, 18, null), new TempHumCaliCtler(z2, 0, false, c0().supportTempCaliProtocol(), false, 18, null)} : new AbsSingleController[]{new BindTemperatureController(null, 1, null), new TempHumCaliCtler(z2, 0, true, c0().supportTempCaliProtocol(), false, 18, null)};
        return (c0().needUnificationSensorUnit() && c0().support4ThempUnitSet()) ? (AbsSingleController[]) ArraysKt.plus((SensorTempUnitController[]) absSingleControllerArr, new SensorTempUnitController(false, false, 3, null)) : absSingleControllerArr;
    }

    @Override // com.govee.base_h71xx.base.vm.PluginOpViewModel
    public void w(@NotNull BaseCommandOp baseCommandOp) {
        Intrinsics.checkNotNullParameter(baseCommandOp, "baseCommandOp");
        super.w(baseCommandOp);
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(TAG, "----initOpWapper");
        }
        e0().l(f0());
        BleIotInfo bleIotInfoP = p();
        if (bleIotInfoP != null) {
            this.Y.M(bleIotInfoP.sku);
            this.Y.L(bleIotInfoP.device);
            MutableLiveData<Boolean> mutableLiveDataY = this.Y.y();
            TempKVImpl tempKVImplA = TempKVImpl.Companion.a();
            String sku = bleIotInfoP.sku;
            Intrinsics.checkNotNullExpressionValue(sku, "sku");
            String device = bleIotInfoP.device;
            Intrinsics.checkNotNullExpressionValue(device, "device");
            mutableLiveDataY.postValue(Boolean.valueOf(tempKVImplA.getIsFaq(sku, device)));
            ThermBindHelper thermBindHelper = new ThermBindHelper(bleIotInfoP, new TempCtrShareVm$initOpWapper$2$1(this));
            this.S = thermBindHelper;
            String sku2 = bleIotInfoP.sku;
            Intrinsics.checkNotNullExpressionValue(sku2, "sku");
            String device2 = bleIotInfoP.device;
            Intrinsics.checkNotNullExpressionValue(device2, "device");
            thermBindHelper.f(sku2, device2);
        }
    }
}