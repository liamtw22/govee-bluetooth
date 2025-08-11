package com.govee.base_h71xx.sku_base.chart.viewmodel;

import com.govee.base2newth.UrlConsV1;
import com.govee.base2newth.net.RequestUploadData;
import com.govee.base2newth.net.RequestUploadModeInfo;
import com.govee.mvvm.network.BaseStatusResponse;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes9.dex */
public interface H71xxChartApi {
    @POST(UrlConsV1.f73392g)
    @Nullable
    Object uploadData(@Body @NotNull RequestUploadData requestUploadData, @NotNull Continuation<? super BaseStatusResponse<String>> continuation);

    @POST(UrlConsV1.f73393h)
    @Nullable
    Object uploadModeRecordData(@Body @NotNull RequestUploadModeInfo requestUploadModeInfo, @NotNull Continuation<? super BaseStatusResponse<String>> continuation);
}