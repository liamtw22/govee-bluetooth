package com.govee.base_h71xx.sku_base.add;

import com.govee.mvvm.network.AppException;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final /* synthetic */ class a implements Function1 {

    /* renamed from: d */
    public final /* synthetic */ BindDeviceServerH71xxImpl f78036d;

    public /* synthetic */ a(BindDeviceServerH71xxImpl bindDeviceServerH71xxImpl) {
        this = bindDeviceServerH71xxImpl;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return BindDeviceServerH71xxImpl.f(deviceBindRequest, this, (AppException) obj);
    }
}