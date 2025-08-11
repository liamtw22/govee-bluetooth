package com.govee.base_h71xx;

import com.govee.base2light.ac.diy.DiyM;
import com.govee.base_h71xx.pact.LightHolder4Sensor;
import com.govee.base_h71xx.sku_base.scenes.builder.SmartRoomOp471xx;
import com.govee.kt.ui.device.DevicesOp;
import com.govee.kt.ui.device.IDeviceHolder;
import com.govee.lifecycle.annotation.AppLifecycle;
import com.ihoment.base2app.IApplication;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.jvm.functions.Function0;

@AppLifecycle
/* loaded from: classes.dex */
public final class H71xxApplicationImp implements IApplication {
    /* JADX INFO: Access modifiers changed from: private */
    public static final IDeviceHolder b() {
        return new LightHolder4Sensor();
    }

    @Override // com.ihoment.base2app.IApplication
    public void create() {
        SafeLog.Companion.i("AppLifecycle", "H71xxApplicationImp onCreate()");
        DevicesOp.f119170a.x(LightHolder4Sensor.class, new Function0() { // from class: com.govee.base_h71xx.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return H71xxApplicationImp.b();
            }
        });
        DiyM.f36928t.d(new SmartRoomOp471xx());
    }
}