package com.govee.base_h71xx.airBind71xx.viewModel;

import com.govee.base2home.iot.share.ShareController;
import com.govee.base2light.pact.BleIotInfo;
import com.govee.base_h71xx.airBind71xx.repository.AirBindKVImpl;
import com.govee.base_h71xx.base.utils.KtExKt;
import com.govee.base_h71xx.sku_base.adjust.BaseCommandOp;
import com.govee.base_h71xx.sku_base.net.SkuNet;
import com.govee.base_h71xx.sku_base.net.bean.RequestSupportDevice;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.govee.base_h71xx.utils.UtlisKt;
import com.ihoment.base2app.Cache;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.network.Network;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Call;

@SourceDebugExtension({"SMAP\nAirBindHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AirBindHelper.kt\ncom/govee/base_h71xx/airBind71xx/viewModel/AirBindHelper\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,190:1\n18#2,4:191\n18#2,4:195\n46#2,4:199\n70#2,4:203\n18#2,4:207\n*S KotlinDebug\n*F\n+ 1 AirBindHelper.kt\ncom/govee/base_h71xx/airBind71xx/viewModel/AirBindHelper\n*L\n43#1:191,4\n46#1:195,4\n74#1:199,4\n81#1:203,4\n153#1:207,4\n*E\n"})
/* loaded from: classes8.dex */
public final class AirBindHelper {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private final BleIotInfo f76100a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    private final AirBindCheckCallback f76101b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private final String f76102c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f76103d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    private List<ResponseSupportDevice.Device> f76104e;

    @Nullable
    private String f;

    public interface AirBindCheckCallback {
        void onCurBindDevice(@Nullable ResponseSupportDevice.Device device);

        void onNeedUnbindTh(@NotNull String str);

        void showUnbindDialog();
    }

    public AirBindHelper(@NotNull BleIotInfo bleIotInfo, @NotNull AirBindCheckCallback checkCallback) {
        Intrinsics.checkNotNullParameter(bleIotInfo, "bleIotInfo");
        Intrinsics.checkNotNullParameter(checkCallback, "checkCallback");
        this.f76100a = bleIotInfo;
        this.f76101b = checkCallback;
        this.f76102c = "AirBindCtrShareVm";
        this.f76104e = new ArrayList();
        h(true);
    }

    private final ResponseSupportDevice.Device e(String str) {
        AirBindKVImpl airBindKVImplA = AirBindKVImpl.Companion.a();
        BleIotInfo bleIotInfo = this.f76100a;
        return airBindKVImplA.checkBindThDevice(bleIotInfo.sku, bleIotInfo.device, str);
    }

    private final ResponseSupportDevice.Device f(String str) {
        if (this.f76104e.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            for (ResponseSupportDevice.Device device : this.f76104e) {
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

    private final void i(ResponseSupportDevice.Device device) {
        BleIotInfo bleIotInfo = this.f76100a;
        AirBindKVImpl airBindKVImplA = AirBindKVImpl.Companion.a();
        String sku = bleIotInfo.sku;
        Intrinsics.checkNotNullExpressionValue(sku, "sku");
        String device2 = bleIotInfo.device;
        Intrinsics.checkNotNullExpressionValue(device2, "device");
        airBindKVImplA.saveBindDevice(sku, device2, device);
        SafeLog.Companion companion = SafeLog.Companion;
        String str = this.f76102c;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str, "saveLocalDevice sku:" + this.f76100a.sku + " ");
        }
    }

    public final void a(@NotNull String bleAddress) {
        Intrinsics.checkNotNullParameter(bleAddress, "bleAddress");
        ResponseSupportDevice.Device deviceE = e(bleAddress);
        SafeLog.Companion companion = SafeLog.Companion;
        String str = this.f76102c;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            String bleAddress2 = deviceE != null ? deviceE.getBleAddress() : null;
            LogInfra.Log.d(str, "待校验设备蓝牙地址  = " + bleAddress + " 本地保存的温度计：" + bleAddress2 + " hadSupport:" + this.f76103d);
        }
        if (this.f76103d) {
            ResponseSupportDevice.Device deviceF = f(bleAddress);
            String str2 = this.f76102c;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(str2, "inSupportDeviceList = " + (deviceF != null ? deviceF.getDevice() : null) + "  checkBindThDevice:" + (deviceE != null ? deviceE.getDevice() : null));
            }
            if (deviceF == null) {
                this.f76101b.onNeedUnbindTh(bleAddress);
                if (deviceE != null) {
                    AirBindKVImpl airBindKVImplA = AirBindKVImpl.Companion.a();
                    String sku = this.f76100a.sku;
                    Intrinsics.checkNotNullExpressionValue(sku, "sku");
                    String device = this.f76100a.device;
                    Intrinsics.checkNotNullExpressionValue(device, "device");
                    airBindKVImplA.removeBindDevice(sku, device);
                    this.f76101b.showUnbindDialog();
                    return;
                }
                return;
            }
            i(deviceF);
            deviceE = deviceF;
        } else {
            this.f = bleAddress;
        }
        this.f76101b.onCurBindDevice(deviceE);
    }

    public final void b() {
        h(false);
    }

    @NotNull
    public final BleIotInfo c() {
        return this.f76100a;
    }

    @NotNull
    public final AirBindCheckCallback d() {
        return this.f76101b;
    }

    public final void g(@NotNull String sku, @NotNull String device) {
        Call<ResponseSupportDevice> supportDevices;
        Call<ResponseSupportDevice> supportDevices4Shared;
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        sb.append(jCurrentTimeMillis);
        RequestSupportDevice requestSupportDevice = new RequestSupportDevice(sb.toString());
        if (ShareController.f32975a.l(sku, device)) {
            SkuNet skuNet = (SkuNet) Cache.get(SkuNet.class);
            if (skuNet == null || (supportDevices4Shared = skuNet.getSupportDevices4Shared(sku, device)) == null) {
                return;
            }
            supportDevices4Shared.enqueue(new Network.IHCallBack(requestSupportDevice));
            return;
        }
        SkuNet skuNet2 = (SkuNet) Cache.get(SkuNet.class);
        if (skuNet2 == null || (supportDevices = skuNet2.getSupportDevices(sku, device)) == null) {
            return;
        }
        supportDevices.enqueue(new Network.IHCallBack(requestSupportDevice));
    }

    public final void h(boolean z2) {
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
        String str = this.f76102c;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.v(str, "onResponseSupportDevices :" + KtExKt.toJson(response));
        }
        ResponseSupportDevice.Data data = response.getData();
        List<ResponseSupportDevice.Device> support = data != null ? data.getSupport() : null;
        if (support != null) {
            this.f76103d = true;
            this.f76104e.clear();
            this.f76104e.addAll(support);
            String str2 = this.f;
            if (str2 != null) {
                String str3 = this.f76102c;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.e(str3, "checkBindDevMacAddress by network back");
                }
                if (str2.length() > 0) {
                    a(str2);
                }
            }
            this.f = null;
        }
    }
}