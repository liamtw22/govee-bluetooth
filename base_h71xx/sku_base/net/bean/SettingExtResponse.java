package com.govee.base_h71xx.sku_base.net.bean;

import com.ihoment.base2app.network.BaseRequest;
import com.ihoment.base2app.network.BaseResponse;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class SettingExtResponse extends BaseResponse {
    @Override // com.ihoment.base2app.network.BaseResponse
    @NotNull
    public SettingExtRequest getRequest() {
        BaseRequest baseRequest = this.request;
        Intrinsics.checkNotNull(baseRequest, "null cannot be cast to non-null type com.govee.base_h71xx.sku_base.net.bean.SettingExtRequest");
        return (SettingExtRequest) baseRequest;
    }
}