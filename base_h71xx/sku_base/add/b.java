package com.govee.base_h71xx.sku_base.add;

import com.govee.bind.bean.DeviceBindResp;
import kotlin.jvm.functions.Function2;

/* loaded from: classes9.dex */
public final /* synthetic */ class b implements Function2 {

    /* renamed from: d */
    public final /* synthetic */ BindDeviceServerH71xxImpl f78038d;

    public /* synthetic */ b(BindDeviceServerH71xxImpl bindDeviceServerH71xxImpl) {
        this = bindDeviceServerH71xxImpl;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return BindDeviceServerH71xxImpl.h(deviceBindRequest, this, (DeviceBindResp) obj, (String) obj2);
    }
}