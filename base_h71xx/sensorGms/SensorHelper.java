package com.govee.base_h71xx.sensorGms;

import androidx.fragment.app.FragmentActivity;
import com.govee.base_h71xx.sensorGms.view.ISensorViewUpdate;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.govee.base_h71xx.temp71xx.model.BindStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class SensorHelper {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final SensorHelper f77835a = new SensorHelper();

    private SensorHelper() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(ISensorViewUpdate iSensorViewUpdate, BindStatus bindStatus) {
        Intrinsics.checkNotNull(bindStatus);
        iSensorViewUpdate.updateBindStatus(bindStatus);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(ISensorViewUpdate iSensorViewUpdate, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        iSensorViewUpdate.updateTempUnit(bool.booleanValue());
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(ISensorViewUpdate iSensorViewUpdate, ResponseSupportDevice.Device device) {
        iSensorViewUpdate.updateBindDeviceName(device != null ? device.getDeviceName() : null);
        return Unit.f141676a;
    }

    public final void d(@NotNull SensorSkuSubVM<?> sensorSkuSubVM, @NotNull FragmentActivity activity, @NotNull final ISensorViewUpdate sensorViewUpdate) {
        Intrinsics.checkNotNullParameter(sensorSkuSubVM, "sensorSkuSubVM");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sensorViewUpdate, "sensorViewUpdate");
        sensorViewUpdate.updateTempUnitVisible(sensorSkuSubVM.j0().sensorType() == SensorType.NONE);
        sensorViewUpdate.updateTempUnit(sensorSkuSubVM.getMLocalTempUnit());
        sensorSkuSubVM.f0().observe(activity, new SensorHelper$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.sensorGms.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SensorHelper.e(sensorViewUpdate, (BindStatus) obj);
            }
        }));
        sensorSkuSubVM.o0().observe(activity, new SensorHelper$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.sensorGms.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SensorHelper.f(sensorViewUpdate, (Boolean) obj);
            }
        }));
        sensorSkuSubVM.e0().observe(activity, new SensorHelper$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.sensorGms.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SensorHelper.g(sensorViewUpdate, (ResponseSupportDevice.Device) obj);
            }
        }));
    }
}