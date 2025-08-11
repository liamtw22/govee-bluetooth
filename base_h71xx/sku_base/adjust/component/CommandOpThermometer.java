package com.govee.base_h71xx.sku_base.adjust.component;

import com.govee.base2home.iot.share.ShareController;
import com.govee.base_h71xx.sku_base.adjust.BaseCommandOp;
import com.govee.base_h71xx.sku_base.adjust.component.CommandOpThermometer;
import com.govee.base_h71xx.sku_base.adjust.notify_event.ThermometerEvent;
import com.govee.base_h71xx.sku_base.adjust.thermometer.IotGetThermometerHelper;
import com.govee.base_h71xx.sku_base.net.SkuNet;
import com.govee.base_h71xx.sku_base.net.bean.RequestSupportDevice;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.govee.base_h71xx.utils.UtlisKt;
import com.ihoment.base2app.Cache;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.network.Network;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class CommandOpThermometer {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f78076a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    private final ThermometerCheckCallback f78077b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private final CmdCallback f78078c;

    /* renamed from: d, reason: collision with root package name */
    @Nullable
    private IotGetThermometerHelper f78079d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f78080e;

    @NotNull
    private List<ResponseSupportDevice.Device> f;

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    private ResponseSupportDevice.Device f78081g;

    /* renamed from: h, reason: collision with root package name */
    @Nullable
    private BindStateCallback f78082h;

    public interface BindStateCallback {
        void onBind();

        void onUnBind();
    }

    public interface CmdCallback {
        void exeThermometerBind(@NotNull String str);

        void exeThermometerGetIot();

        void exeThermometerUnBind();
    }

    public interface ThermometerCheckCallback {
        @Nullable
        ResponseSupportDevice.Device getLocalThermometer(@NotNull String str);

        void onCurThermometer(@Nullable ResponseSupportDevice.Device device);

        void saveLocalThermometer(@NotNull ResponseSupportDevice.Device device);

        void showUnbindDialog();

        void startCheckThermometer();
    }

    public CommandOpThermometer(boolean z2, @NotNull ThermometerCheckCallback checkCallback, @NotNull CmdCallback cmdCallback) {
        Intrinsics.checkNotNullParameter(checkCallback, "checkCallback");
        Intrinsics.checkNotNullParameter(cmdCallback, "cmdCallback");
        this.f78076a = z2;
        this.f78077b = checkCallback;
        this.f78078c = cmdCallback;
        this.f = new ArrayList();
    }

    private final ResponseSupportDevice.Device d(String str) {
        if (this.f.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            for (ResponseSupportDevice.Device device : this.f) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(CommandOpThermometer commandOpThermometer) {
        IotGetThermometerHelper iotGetThermometerHelper = commandOpThermometer.f78079d;
        if (iotGetThermometerHelper != null) {
            commandOpThermometer.f78078c.exeThermometerGetIot();
        } else {
            if (iotGetThermometerHelper != null) {
                iotGetThermometerHelper.b();
            }
            commandOpThermometer.f78079d = null;
        }
        return Unit.f141676a;
    }

    public final void b() {
        g(false);
        IotGetThermometerHelper iotGetThermometerHelper = this.f78079d;
        if (iotGetThermometerHelper != null) {
            iotGetThermometerHelper.b();
        }
    }

    @Nullable
    public final ResponseSupportDevice.Device c() {
        return this.f78081g;
    }

    public final boolean e() {
        return this.f78076a;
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

    public final void h(@NotNull BindStateCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f78082h = callback;
    }

    public final void i(@Nullable ResponseSupportDevice.Device device) {
        this.f78081g = device;
    }

    public final void j() {
        if (this.f78079d == null) {
            IotGetThermometerHelper iotGetThermometerHelper = new IotGetThermometerHelper();
            this.f78079d = iotGetThermometerHelper;
            iotGetThermometerHelper.c(new Function0() { // from class: f0.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CommandOpThermometer.k(this.f141475c);
                }
            });
            IotGetThermometerHelper iotGetThermometerHelper2 = this.f78079d;
            if (iotGetThermometerHelper2 != null) {
                iotGetThermometerHelper2.d();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onBindThResult(@NotNull ThermometerEvent.EventBindThResult event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zB = event.b();
        if (LogInfra.openLog()) {
            LogInfra.Log.i(BaseCommandOp.f78049q, "onBindThResult() result = " + zB);
        }
        BindStateCallback bindStateCallback = this.f78082h;
        if (bindStateCallback != null) {
            bindStateCallback.onBind();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onEventBindTh(@NotNull ThermometerEvent.EventBindTh event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ResponseSupportDevice.Device deviceA = event.a();
        UtlisKt.logi(BaseCommandOp.f78049q, "onEventBindTh() deviceName = " + deviceA.getDeviceName() + "; macAddress = " + deviceA.getBleAddress());
        this.f78081g = deviceA;
        this.f78078c.exeThermometerBind(deviceA.getBleAddress());
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onEventThermometerBindCheck(@NotNull ThermometerEvent.EventThermometerBindCheck event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String strA = event.a();
        UtlisKt.logi(BaseCommandOp.f78049q, "onBindDeviceCheckEvent() bleAddress = " + strA + " ; hadSupport = " + this.f78080e);
        ResponseSupportDevice.Device localThermometer = this.f78077b.getLocalThermometer(strA);
        if (this.f78080e) {
            ResponseSupportDevice.Device deviceD = d(strA);
            if (LogInfra.openLog()) {
                UtlisKt.logi(BaseCommandOp.f78049q, "onBindDeviceCheckEvent() inSupportDeviceList = " + deviceD);
            }
            if (localThermometer != null && deviceD == null) {
                this.f78077b.showUnbindDialog();
            }
            if (deviceD == null) {
                ThermometerEvent.f78368a.f(strA);
                return;
            } else {
                this.f78077b.saveLocalThermometer(deviceD);
                localThermometer = deviceD;
            }
        }
        this.f78077b.onCurThermometer(localThermometer);
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onEventUnbindTh(@NotNull ThermometerEvent.EventUnbindTh event) {
        Intrinsics.checkNotNullParameter(event, "event");
        UtlisKt.logi(BaseCommandOp.f78049q, "onEventUnbindTh() bleAddress = " + event.a());
        this.f78078c.exeThermometerUnBind();
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public final void onResponseSupportDevices(@NotNull ResponseSupportDevice response) {
        Intrinsics.checkNotNullParameter(response, "response");
        UtlisKt.logi("CommandOpThermometer", "onResponseSupportDevices()");
        ResponseSupportDevice.Data data = response.getData();
        List<ResponseSupportDevice.Device> support = data != null ? data.getSupport() : null;
        if (support != null) {
            this.f78080e = true;
            this.f.clear();
            this.f.addAll(support);
            this.f78077b.startCheckThermometer();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onUnbindThResult(@NotNull ThermometerEvent.EventUnbindThResult event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zB = event.b();
        if (LogInfra.openLog()) {
            LogInfra.Log.i(BaseCommandOp.f78049q, "onUnbindThResult() result = " + zB);
        }
        BindStateCallback bindStateCallback = this.f78082h;
        if (bindStateCallback != null) {
            bindStateCallback.onUnBind();
        }
    }

    public /* synthetic */ CommandOpThermometer(boolean z2, ThermometerCheckCallback thermometerCheckCallback, CmdCallback cmdCallback, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z2, thermometerCheckCallback, cmdCallback);
    }
}