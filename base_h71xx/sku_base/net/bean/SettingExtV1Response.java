package com.govee.base_h71xx.sku_base.net.bean;

import com.ihoment.base2app.network.BaseRequest;
import com.ihoment.base2app.network.BaseResponse;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class SettingExtV1Response extends BaseResponse {
    @Override // com.ihoment.base2app.network.BaseResponse
    @NotNull
    public SettingExtV1Request getRequest() {
        BaseRequest baseRequest = this.request;
        Intrinsics.checkNotNull(baseRequest, "null cannot be cast to non-null type com.govee.base_h71xx.sku_base.net.bean.SettingExtV1Request");
        return (SettingExtV1Request) baseRequest;
    }
}