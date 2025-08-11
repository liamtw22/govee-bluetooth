package com.govee.base_h71xx.temp71xx.viewModel;

import com.govee.base2home.iot.share.ShareController;
import com.govee.base2light.pact.BleIotInfo;
import com.govee.base_h71xx.base.utils.KtExKt;
import com.govee.base_h71xx.sku_base.adjust.BaseCommandOp;
import com.govee.base_h71xx.sku_base.net.SkuNet;
import com.govee.base_h71xx.sku_base.net.bean.RequestSupportDevice;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.govee.base_h71xx.temp71xx.repository.TempKVImpl;
import com.govee.base_h71xx.utils.UtlisKt;
import com.ihoment.base2app.Cache;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.network.Network;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nThermBindHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThermBindHelper.kt\ncom/govee/base_h71xx/temp71xx/viewModel/ThermBindHelper\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,194:1\n18#2,4:195\n18#2,4:199\n46#2,4:203\n70#2,4:207\n18#2,4:211\n*S KotlinDebug\n*F\n+ 1 ThermBindHelper.kt\ncom/govee/base_h71xx/temp71xx/viewModel/ThermBindHelper\n*L\n45#1:195,4\n48#1:199,4\n74#1:203,4\n81#1:207,4\n157#1:211,4\n*E\n"})
/* loaded from: classes9.dex */
public final class ThermBindHelper {

    @NotNull
    public static final Companion f = new Companion(null);

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public static final String f79242g = "TempCtrShareVm";

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private final BleIotInfo f79243a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    private final ThermometerCheckCallback f79244b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f79245c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private List<ResponseSupportDevice.Device> f79246d;

    /* renamed from: e, reason: collision with root package name */
    @Nullable
    private String f79247e;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public interface ThermometerCheckCallback {
        void onCurThermometer(@Nullable ResponseSupportDevice.Device device);

        void onNeedUnbindTh(@NotNull String str);

        void showUnbindDialog();
    }

    public ThermBindHelper(@NotNull BleIotInfo bleIotInfo, @NotNull ThermometerCheckCallback checkCallback) {
        Intrinsics.checkNotNullParameter(bleIotInfo, "bleIotInfo");
        Intrinsics.checkNotNullParameter(checkCallback, "checkCallback");
        this.f79243a = bleIotInfo;
        this.f79244b = checkCallback;
        this.f79246d = new ArrayList();
        g(true);
    }

    private final ResponseSupportDevice.Device d(String str) {
        TempKVImpl tempKVImplA = TempKVImpl.Companion.a();
        BleIotInfo bleIotInfo = this.f79243a;
        return tempKVImplA.checkBindThDevice(bleIotInfo.sku, bleIotInfo.device, str);
    }

    private final ResponseSupportDevice.Device e(String str) {
        if (this.f79246d.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            for (ResponseSupportDevice.Device device : this.f79246d) {
                if (device.isSame(str)) {
                    arrayList.add(device);
                    UtlisKt.logi(BaseCommandOp.f78049q, "isSame device:" + device);
                }
            }
            int size = arrayList.size();
            if (size != 0) {
                if (size == 1) {
                    return (ResponseSupportDevice.Device) arrayList.get(0);
                }
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ResponseSupportDevice.Device device2 = (ResponseSupportDevice.Device) obj;
                    if (device2.isBind()) {
                        return device2;
                    }
                }
                return (ResponseSupportDevice.Device) arrayList.get(0);
            }
        }
        return null;
    }

    private final void h(ResponseSupportDevice.Device device) {
        BleIotInfo bleIotInfo = this.f79243a;
        TempKVImpl.Companion companion = TempKVImpl.Companion;
        TempKVImpl tempKVImplA = companion.a();
        String sku = bleIotInfo.sku;
        Intrinsics.checkNotNullExpressionValue(sku, "sku");
        String device2 = bleIotInfo.device;
        Intrinsics.checkNotNullExpressionValue(device2, "device");
        tempKVImplA.saveBindTemp(sku, device2, device);
        companion.a().saveTempHumCali(device.getSku(), device.getDevice(), device.getHumCali());
        companion.a().saveTempTemCali(device.getSku(), device.getDevice(), device.getTemCali());
        SafeLog.Companion companion2 = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(f79242g, "saveLocalThermometer sku:" + this.f79243a.sku + " >> humCali: " + device.getHumCali() + " >> temCali: " + device.getTemCali());
        }
    }

    public final void a(@NotNull String bleAddress) {
        Intrinsics.checkNotNullParameter(bleAddress, "bleAddress");
        ResponseSupportDevice.Device deviceD = d(bleAddress);
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(f79242g, "待校验设备蓝牙地址  = " + bleAddress + " 本地保存的温度计：" + (deviceD != null ? deviceD.getBleAddress() : null));
        }
        if (this.f79245c) {
            ResponseSupportDevice.Device deviceE = e(bleAddress);
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(f79242g, "inSupportDeviceList = " + (deviceE != null ? deviceE.getDevice() : null) + "  checkBindThDevice:" + (deviceD != null ? deviceD.getDevice() : null));
            }
            if (deviceE == null) {
                this.f79244b.onNeedUnbindTh(bleAddress);
                if (deviceD != null) {
                    TempKVImpl tempKVImplA = TempKVImpl.Companion.a();
                    String sku = this.f79243a.sku;
                    Intrinsics.checkNotNullExpressionValue(sku, "sku");
                    String device = this.f79243a.device;
                    Intrinsics.checkNotNullExpressionValue(device, "device");
                    tempKVImplA.removeBindTemp(sku, device);
                    this.f79244b.showUnbindDialog();
                    return;
                }
                return;
            }
            h(deviceE);
            deviceD = deviceE;
        } else {
            this.f79247e = bleAddress;
        }
        this.f79244b.onCurThermometer(deviceD);
    }

    public final void b() {
        g(false);
    }

    @NotNull
    public final BleIotInfo c() {
        return this.f79243a;
    }

    public final void f(@NotNull String sku, @NotNull String device) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        sb.append(jCurrentTimeMillis);
        RequestSupportDevice requestSupportDevice = new RequestSupportDevice(sb.toString());
        if (ShareController.f32975a.l(sku, device)) {
            ((SkuNet) Cache.get(SkuNet.class)).getSupportDevices4Shared(sku, device).enqueue(new Network.IHCallBack(requestSupportDevice));
        } else {
            ((SkuNet) Cache.get(SkuNet.class)).getSupportDevices(sku, device).enqueue(new Network.IHCallBack(requestSupportDevice));
        }
    }

    public final void g(boolean z2) {
        if (z2) {
            if (EventBus.getDefault().l(this)) {
                return;
            }
            EventBus.getDefault().s(this);
        } else if (EventBus.getDefault().l(this)) {
            EventBus.getDefault().x(this);
        }
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public final void onResponseSupportDevices(@NotNull ResponseSupportDevice response) {
        Intrinsics.checkNotNullParameter(response, "response");
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.v(f79242g, "onResponseSupportDevices :" + KtExKt.toJson(response));
        }
        ResponseSupportDevice.Data data = response.getData();
        List<ResponseSupportDevice.Device> support = data != null ? data.getSupport() : null;
        if (support != null) {
            this.f79245c = true;
            this.f79246d.clear();
            this.f79246d.addAll(support);
            String str = this.f79247e;
            if (str != null) {
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.e(f79242g, "checkBindDevMacAddress by network back");
                }
                if (str.length() > 0) {
                    a(str);
                }
            }
            this.f79247e = null;
        }
    }
}