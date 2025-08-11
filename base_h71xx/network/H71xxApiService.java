package com.govee.base_h71xx.network;

import com.govee.base2home.UrlConstants;
import com.govee.base_h71xx.network.bean.WaterStorageOnOffInfo;
import com.govee.base_h71xx.network.bean.WaterStorageOnOffResponse;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportSku;
import com.govee.mvvm.network.BaseStatusResponse;
import kotlin.coroutines.Continuation;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes9.dex */
public interface H71xxApiService {
    @POST("/appsku/v1/device/sub-support/bind")
    @Nullable
    Object bindThermometer(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BaseStatusResponse<Object>> continuation);

    @GET("/appsku/v1/device/sub-support")
    @Nullable
    Object getBindSupportDevices(@NotNull @Query("sku") String str, @NotNull @Query("device") String str2, @NotNull Continuation<? super BaseStatusResponse<ResponseSupportDevice.Data>> continuation);

    @GET("/appsku/v1/share-device/sub-support")
    @Nullable
    Object getBindSupportDevices4Shared(@NotNull @Query("sku") String str, @NotNull @Query("device") String str2, @NotNull Continuation<? super BaseStatusResponse<ResponseSupportDevice.Data>> continuation);

    @GET("/appsku/v1/device/sub-support")
    @Nullable
    Object getSupportDevices(@NotNull @Query("sku") String str, @NotNull @Query("device") String str2, @NotNull Continuation<? super BaseStatusResponse<ResponseSupportDevice.Data>> continuation);

    @GET("/appsku/v1/sku/sub-support")
    @Nullable
    Object getSupportSkus(@NotNull @Query("sku") String str, @NotNull @Query("device") String str2, @NotNull Continuation<? super BaseStatusResponse<ResponseSupportSku.Data>> continuation);

    @POST("/device/rest/devices/v1/settings")
    @Nullable
    Object savePushSwitch(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BaseStatusResponse<Object>> continuation);

    @POST("/device/rest/devices/v1/settings")
    @Nullable
    Object updateDeviceFilter(@Body @NotNull UpdateDeviceFilterRequest updateDeviceFilterRequest, @NotNull Continuation<? super BaseStatusResponse<Object>> continuation);

    @POST(UrlConstants.f26531y)
    @Nullable
    Object updateWaterStorageOnOff(@Body @NotNull WaterStorageOnOffInfo waterStorageOnOffInfo, @NotNull Continuation<? super WaterStorageOnOffResponse> continuation);
}