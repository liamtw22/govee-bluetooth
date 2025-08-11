package com.govee.base_h71xx.network;

import com.govee.base_h71xx.network.bean.ChartModeRequest;
import com.govee.base_h71xx.network.bean.ChartModeResponse;
import com.govee.base_h71xx.network.bean.UploadModeInfoRequest;
import com.govee.mvvm.network.BaseStatusResponse;
import java.util.List;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Query;

/* loaded from: classes9.dex */
public interface ChartApiService {
    @PUT("/bff-app/v1/device/data-duration")
    @Nullable
    Object changeChartStorageDay(@Body @NotNull ChartDataDayInfo chartDataDayInfo, @NotNull Continuation<? super BaseStatusResponse<ChangedChartTime>> continuation);

    @POST("/bff-app/v1/device/data-tasks")
    @Nullable
    Object generateChartDownloadTask(@Body @NotNull ChartTaskReq chartTaskReq, @NotNull Continuation<? super BaseStatusResponse<ChartTaskResp>> continuation);

    @GET("/bff-app/v1/device/data-links")
    @Nullable
    Object getChartDataLinks(@NotNull @Query("taskIds") List<Integer> list, @NotNull Continuation<? super BaseStatusResponse<List<ChartTaskLinkInfo>>> continuation);

    @POST("/bff-app/v1/mode-data/list")
    @Nullable
    Object getUploadModeInfo(@Body @NotNull ChartModeRequest chartModeRequest, @NotNull Continuation<? super BaseStatusResponse<ChartModeResponse>> continuation);

    @POST("/bff-app/v1/device/series-datas")
    @Nullable
    Object uploadChartData(@Body @NotNull ChartUploadData chartUploadData, @NotNull Continuation<? super BaseStatusResponse<Object>> continuation);

    @POST("/bff-app/v1/mode-data/upload")
    @Nullable
    Object uploadModeInfo(@Body @NotNull UploadModeInfoRequest uploadModeInfoRequest, @NotNull Continuation<? super BaseStatusResponse<String>> continuation);
}