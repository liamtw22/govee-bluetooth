package com.govee.base_h71xx.sku_base.net;

import com.govee.base2home.UrlConstants;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportSku;
import com.govee.base_h71xx.sku_base.net.bean.SettingExtRequest;
import com.govee.base_h71xx.sku_base.net.bean.SettingExtResponse;
import com.govee.base_h71xx.sku_base.net.bean.SettingExtV1Request;
import com.govee.base_h71xx.sku_base.net.bean.SettingExtV1Response;
import com.govee.base_h71xx.sku_base.net.bean.ThermometerBindRequest;
import com.govee.base_h71xx.sku_base.shop.Accessories;
import com.govee.mvvm.network.BaseStatusResponse;
import com.ihoment.base2app.network.BaseResponse;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes9.dex */
public interface SkuNet {

    @NotNull
    public static final Companion Companion = Companion.f79081a;

    @NotNull
    public static final String bind_device = "/appsku/v1/device/sub-support/bind";

    @NotNull
    public static final String sku_accessories = "/appco/v1/sku/accessories";

    @NotNull
    public static final String support_devices = "/appsku/v1/device/sub-support";

    @NotNull
    public static final String support_devices_shared = "/appsku/v1/share-device/sub-support";

    @NotNull
    public static final String support_skus = "/appsku/v1/sku/sub-support";

    public static final class Companion {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f79081a = new Companion();

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public static final String f79082b = "/appco/v1/sku/accessories";

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public static final String f79083c = "/appsku/v1/sku/sub-support";

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public static final String f79084d = "/appsku/v1/device/sub-support";

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public static final String f79085e = "/appsku/v1/share-device/sub-support";

        @NotNull
        public static final String f = "/appsku/v1/device/sub-support/bind";

        private Companion() {
        }
    }

    @POST("/appsku/v1/device/sub-support/bind")
    @NotNull
    Call<BaseResponse> bindThermometer(@Body @NotNull ThermometerBindRequest thermometerBindRequest);

    @GET("/appco/v1/sku/accessories")
    @Nullable
    Object getAccessories(@NotNull @Query("sku") String str, @NotNull Continuation<? super BaseStatusResponse<Accessories>> continuation);

    @GET("/appsku/v1/device/sub-support")
    @NotNull
    Call<ResponseSupportDevice> getSupportDevices(@NotNull @Query("sku") String str, @NotNull @Query("device") String str2);

    @GET("/appsku/v1/share-device/sub-support")
    @NotNull
    Call<ResponseSupportDevice> getSupportDevices4Shared(@NotNull @Query("sku") String str, @NotNull @Query("device") String str2);

    @GET("/appsku/v1/sku/sub-support")
    @NotNull
    Call<ResponseSupportSku> getSupportSkus(@NotNull @Query("sku") String str, @NotNull @Query("device") String str2);

    @POST(UrlConstants.f26531y)
    @NotNull
    Call<SettingExtResponse> updateSettingExt(@Body @NotNull SettingExtRequest settingExtRequest);

    @POST(UrlConstants.f26531y)
    @NotNull
    Call<SettingExtV1Response> updateSettingExtV1(@Body @NotNull SettingExtV1Request settingExtV1Request);
}